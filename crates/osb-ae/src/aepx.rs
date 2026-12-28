//! Bounded reader for After Effects XML projects (`*.aepx`).
//!
//! An `.aepx` is the RIFX chunk tree written as XML: elements are named after
//! chunk/list ids (padded with spaces to four bytes), binary bodies are hex in
//! a `bdata` attribute, `<string>` is a `Utf8` chunk, `<fileReference>` is the
//! JSON body of an `alas` chunk, `<numS>`/`<ppSn>` hold numbers, and
//! `<ProjectXMPMetadata>` is the XMP trailer of the `.aep` container.
//!
//! The parser is non-recursive, bounded by [`Limits`], refuses document type
//! declarations and unknown entities, and checks hex digits and numbers before
//! allocating. It records chunks as flat drafts into one decoded buffer (see
//! [`AepxDrafts`] and [`TreeIndex::from_drafts`]), so both the owned tree and
//! the low-allocation flat index come from the same pass. The mapping follows
//! craft-libs' `craft-aep` `.aepx` reader (MIT OR Apache-2.0; see
//! `THIRD_PARTY_NOTICES.md`).

use crate::error::{AeError, AeResult};
use crate::tree::{AepFile, Draft, EntryKind, Limits, TreeIndex, LIST_ID, NESTED_IDS};

const ROOT_NAME: &[u8] = b"AfterEffectsProject";

fn xml(offset: usize, what: impl Into<String>) -> AeError {
    AeError::Xml {
        offset,
        what: what.into(),
    }
}

/// True when the bytes look like an `.aepx` XML document.
pub fn is_aepx(data: &[u8]) -> bool {
    let rest = data.strip_prefix(&[0xef, 0xbb, 0xbf]).unwrap_or(data);
    let start = rest
        .iter()
        .position(|byte| !byte.is_ascii_whitespace())
        .unwrap_or(rest.len());
    let rest = rest.get(start..).unwrap_or(&[]);
    rest.starts_with(b"<?xml") || rest.starts_with(b"<AfterEffectsProject")
}

/// Parse an `.aep` or `.aepx` by content.
pub fn parse_any(data: &[u8]) -> AeResult<AepFile> {
    if is_aepx(data) {
        parse(data)
    } else {
        crate::tree::parse(data)
    }
}

/// The result of [`index_aepx`]: all decoded chunk bodies in one buffer, plus
/// the chunks as flat [`Draft`]s in depth-first order.
pub struct AepxDrafts {
    /// Decoded bodies (hex, text, alias JSON, numbers) and the XMP trailer.
    pub buffer: Vec<u8>,
    /// The chunks in depth-first order, with bodies as ranges of `buffer`.
    pub nodes: Vec<Draft>,
    /// The XMP trailer as a range of `buffer` (empty without one).
    pub trailer: (usize, usize),
}

impl AepxDrafts {
    /// Build the borrowed flat index over this buffer.
    pub fn index(&self) -> TreeIndex<'_> {
        TreeIndex::from_drafts(&self.buffer, self.nodes.clone(), self.trailer)
    }

    /// Rebuild the owned tree (the same one [`parse`] returns).
    pub fn to_file(&self) -> AepFile {
        self.index().to_file()
    }
}

/// Parse `.aepx` bytes into the lossless chunk tree with the default limits.
pub fn parse(data: &[u8]) -> AeResult<AepFile> {
    parse_with_limits(data, Limits::default())
}

/// Parse `.aepx` bytes with explicit limits.
pub fn parse_with_limits(data: &[u8], limits: Limits) -> AeResult<AepFile> {
    let drafts = index_aepx(data, limits)?;
    let index = TreeIndex::from_drafts(&drafts.buffer, drafts.nodes, drafts.trailer);
    Ok(index.to_file())
}

/// Decode `.aepx` bytes into one buffer of chunk bodies and a flat draft list,
/// without one allocation per chunk.
pub fn index_aepx(data: &[u8], limits: Limits) -> AeResult<AepxDrafts> {
    let text = std::str::from_utf8(data)
        .map_err(|error| xml(error.valid_up_to(), "the document is not valid UTF-8"))?;
    Reader::new(text.as_bytes(), limits).run()
}

/// Parse `.aepx` text into the legacy list tree (tests and adapters).
#[cfg(test)]
pub(crate) fn read_root(text: &str) -> AeResult<crate::rifx::List<'static>> {
    parse(text.as_bytes()).map(|file| file.to_legacy_list().into_owned())
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum Kind {
    Root,
    Chunk([u8; 4]),
    Utf8,
    Alias,
    Xmp,
    Skip,
}

struct Frame {
    kind: Kind,
    at: usize,
    name: (usize, usize),
    entry: Option<usize>,
    mark: usize,
    bdata_end: Option<usize>,
    attrs: Vec<(String, String)>,
}

struct Reader<'a> {
    data: &'a [u8],
    pos: usize,
    limits: Limits,
    count: usize,
    stack: Vec<Frame>,
    top_end: Option<usize>,
    nodes: Vec<Draft>,
    buffer: Vec<u8>,
    trailer: Option<(usize, usize)>,
}

impl<'a> Reader<'a> {
    fn new(data: &'a [u8], limits: Limits) -> Self {
        Reader {
            data,
            pos: if data.starts_with(&[0xef, 0xbb, 0xbf]) {
                3
            } else {
                0
            },
            limits,
            count: 0,
            stack: Vec::new(),
            top_end: None,
            nodes: Vec::new(),
            buffer: Vec::new(),
            trailer: None,
        }
    }

    fn run(mut self) -> AeResult<AepxDrafts> {
        let _ = self
            .nodes
            .try_reserve_exact((self.data.len() / 3).min(self.limits.max_chunks).min(1024));
        let _ = self.buffer.try_reserve_exact(self.data.len() / 2);
        while self.pos < self.data.len() {
            if self.rest().starts_with(b"<") {
                self.markup()?;
            } else {
                self.text()?;
            }
        }
        if let Some(open) = self.stack.last() {
            return Err(xml(open.at, "an element is not closed"));
        }
        if self.top_end.is_none() {
            return Err(xml(self.data.len(), "no AfterEffectsProject root element"));
        }
        Ok(AepxDrafts {
            buffer: self.buffer,
            nodes: self.nodes,
            trailer: self.trailer.unwrap_or((0, 0)),
        })
    }

    fn rest(&self) -> &'a [u8] {
        self.data.get(self.pos..).unwrap_or(&[])
    }

    fn find_from(&self, from: usize, needle: &[u8]) -> Option<usize> {
        let hay = self.data.get(from..)?;
        hay.windows(needle.len())
            .position(|window| window == needle)
            .map(|at| from + at)
    }

    fn skip_past(&mut self, close: &[u8], what: &str) -> AeResult<usize> {
        let at = self
            .find_from(self.pos, close)
            .ok_or_else(|| xml(self.pos, what))?;
        self.pos = at + close.len();
        Ok(at)
    }

    fn is_name_byte(byte: u8) -> bool {
        !(byte.is_ascii_whitespace()
            || matches!(byte, b'<' | b'>' | b'/' | b'=' | b'"' | b'\'' | b'&'))
    }

    fn skip_ws(&mut self) {
        let len = self
            .rest()
            .iter()
            .position(|byte| !byte.is_ascii_whitespace())
            .unwrap_or(self.rest().len());
        self.pos += len;
    }

    fn name(&mut self) -> AeResult<(usize, usize)> {
        let start = self.pos;
        let len = self
            .rest()
            .iter()
            .position(|byte| !Self::is_name_byte(*byte))
            .unwrap_or(self.rest().len());
        if len == 0 {
            return Err(xml(start, "a tag or attribute has no name"));
        }
        self.pos += len;
        Ok((start, self.pos))
    }

    fn slice(&self, (start, end): (usize, usize)) -> &'a [u8] {
        self.data.get(start..end).unwrap_or(&[])
    }

    fn markup(&mut self) -> AeResult<()> {
        let rest = self.rest();
        if rest.starts_with(b"<?") {
            self.skip_past(b"?>", "a processing instruction is not closed")?;
        } else if rest.starts_with(b"<!--") {
            self.skip_past(b"-->", "a comment is not closed")?;
        } else if rest.starts_with(b"<![CDATA[") {
            let start = self.pos + 9;
            self.pos = start;
            let end = self.skip_past(b"]]>", "a CDATA section is not closed")?;
            let content = self.data.get(start..end).unwrap_or(&[]);
            match self.stack.last() {
                Some(frame) if matches!(frame.kind, Kind::Utf8 | Kind::Xmp) => {
                    self.buffer.extend_from_slice(content);
                }
                Some(_) => {}
                None => return Err(xml(start, "CDATA outside the root element")),
            }
        } else if rest.starts_with(b"<!") {
            return Err(xml(
                self.pos,
                "document type declarations are not supported",
            ));
        } else if rest.starts_with(b"</") {
            self.end_tag()?;
        } else {
            self.start_tag()?;
        }
        Ok(())
    }

    fn start_tag(&mut self) -> AeResult<()> {
        let at = self.pos;
        self.pos += 1;
        let name = self.name()?;
        let mut attrs: Vec<(String, String)> = Vec::new();
        let self_closing = loop {
            self.skip_ws();
            let rest = self.rest();
            if rest.starts_with(b"/>") {
                self.pos += 2;
                break true;
            }
            if rest.starts_with(b">") {
                self.pos += 1;
                break false;
            }
            if rest.is_empty() {
                return Err(xml(at, "a start tag is not closed"));
            }
            let key_range = self.name()?;
            let key =
                String::from_utf8_lossy(&decode_entities(self.slice(key_range), key_range.0)?)
                    .into_owned();
            self.skip_ws();
            if !self.rest().starts_with(b"=") {
                return Err(xml(self.pos, "an attribute has no value"));
            }
            self.pos += 1;
            self.skip_ws();
            let quote = *self
                .rest()
                .first()
                .ok_or_else(|| xml(self.pos, "a start tag is not closed"))?;
            if quote != b'"' && quote != b'\'' {
                return Err(xml(self.pos, "an attribute value is not quoted"));
            }
            let value_start = self.pos + 1;
            let value_end = self
                .find_from(value_start, &[quote])
                .ok_or_else(|| xml(value_start, "an attribute value is not closed"))?;
            let raw = self.data.get(value_start..value_end).unwrap_or(&[]);
            if raw.contains(&b'<') {
                return Err(xml(value_start, "`<` inside an attribute value"));
            }
            let value = String::from_utf8_lossy(&decode_entities(raw, value_start)?).into_owned();
            self.pos = value_end + 1;
            if attrs.iter().any(|(existing, _)| existing == &key) {
                return Err(xml(key_range.0, "duplicate attribute"));
            }
            attrs.push((key, value));
        };
        let kind = self.kind_of(name, at)?;
        let depth = self.stack.len() as u16;
        if kind != Kind::Root {
            self.count = self.count.saturating_add(1);
            if self.count > self.limits.max_chunks {
                return Err(AeError::TooManyChunks);
            }
            if self.stack.len() > self.limits.max_depth {
                return Err(AeError::TooDeep);
            }
        }
        let mark = self.buffer.len();
        let mut frame = Frame {
            kind,
            at,
            name,
            entry: None,
            mark,
            bdata_end: None,
            attrs: Vec::new(),
        };
        match kind {
            Kind::Chunk(id) => {
                let index = self.nodes.len();
                let bdata = attrs
                    .iter()
                    .find(|(key, _)| key == "bdata")
                    .map(|(_, value)| value);
                if let Some(value) = bdata {
                    decode_hex_into(value.as_bytes(), at, &mut self.buffer)?;
                    let end = self.buffer.len();
                    frame.bdata_end = Some(end);
                    let (id, list_type, kind) = if id == *b"btdk" {
                        (LIST_ID, id, EntryKind::OpaqueList)
                    } else {
                        (id, [0; 4], EntryKind::Data)
                    };
                    self.nodes.push(Draft {
                        start: mark,
                        len: end - mark,
                        id,
                        list_type,
                        end: index as u32 + 1,
                        kind,
                        pad: odd_pad(end - mark),
                        depth,
                    });
                } else {
                    self.nodes.push(Draft {
                        start: mark,
                        len: 0,
                        id,
                        list_type: [0; 4],
                        end: 0,
                        kind: EntryKind::Data,
                        pad: None,
                        depth,
                    });
                }
                frame.entry = Some(index);
            }
            Kind::Utf8 => {
                let index = self.nodes.len();
                self.nodes.push(Draft {
                    start: mark,
                    len: 0,
                    id: *b"Utf8",
                    list_type: [0; 4],
                    end: 0,
                    kind: EntryKind::Data,
                    pad: None,
                    depth,
                });
                frame.entry = Some(index);
            }
            Kind::Alias => {
                let index = self.nodes.len();
                self.nodes.push(Draft {
                    start: mark,
                    len: 0,
                    id: *b"alas",
                    list_type: [0; 4],
                    end: 0,
                    kind: EntryKind::Data,
                    pad: None,
                    depth,
                });
                frame.entry = Some(index);
                frame.attrs = attrs;
            }
            Kind::Root | Kind::Xmp | Kind::Skip => {}
        }
        self.stack.push(frame);
        if self_closing {
            self.close()?;
        }
        Ok(())
    }

    fn kind_of(&self, name: (usize, usize), at: usize) -> AeResult<Kind> {
        let bytes = self.slice(name);
        let Some(parent) = self.stack.last() else {
            if self.top_end.is_some() {
                return Err(xml(at, "a second root element"));
            }
            if bytes != ROOT_NAME {
                return Err(xml(at, "the root element is not AfterEffectsProject"));
            }
            return Ok(Kind::Root);
        };
        Ok(match parent.kind {
            Kind::Skip | Kind::Utf8 | Kind::Xmp | Kind::Alias => Kind::Skip,
            Kind::Root | Kind::Chunk(_) => {
                if bytes == b"string" {
                    Kind::Utf8
                } else if bytes == b"fileReference" {
                    Kind::Alias
                } else if bytes == b"ProjectXMPMetadata" && parent.kind == Kind::Root {
                    Kind::Xmp
                } else if let Some(id) = chunk_id(bytes) {
                    Kind::Chunk(id)
                } else {
                    Kind::Skip
                }
            }
        })
    }

    fn end_tag(&mut self) -> AeResult<()> {
        let at = self.pos;
        self.pos += 2;
        let name = self.name()?;
        self.skip_ws();
        if !self.rest().starts_with(b">") {
            return Err(xml(at, "an end tag is not closed"));
        }
        self.pos += 1;
        let Some(open) = self.stack.last() else {
            return Err(xml(at, "an end tag without a start tag"));
        };
        if self.slice(open.name) != self.slice(name) {
            return Err(xml(at, "an end tag does not match its start tag"));
        }
        self.close()
    }

    fn close(&mut self) -> AeResult<()> {
        let frame = self
            .stack
            .pop()
            .ok_or_else(|| xml(self.pos, "a closing tag has no start tag"))?;
        match frame.kind {
            Kind::Root => {
                self.top_end = Some(self.nodes.len());
                return Ok(());
            }
            Kind::Skip => return Ok(()),
            Kind::Xmp => {
                if self.trailer.is_none() {
                    self.trailer = Some((frame.mark, self.buffer.len()));
                }
                return Ok(());
            }
            Kind::Utf8 => {
                let index = frame.entry.ok_or_else(|| xml(frame.at, "lost chunk"))?;
                let len = self.buffer.len().saturating_sub(frame.mark);
                let end = u32::try_from(self.nodes.len()).map_err(|_| AeError::TooManyChunks)?;
                if let Some(draft) = self.nodes.get_mut(index) {
                    draft.start = frame.mark;
                    draft.len = len;
                    draft.pad = odd_pad(len);
                    draft.end = end;
                }
                return Ok(());
            }
            Kind::Alias => {
                let index = frame.entry.ok_or_else(|| xml(frame.at, "lost chunk"))?;
                self.buffer.truncate(frame.mark);
                self.buffer
                    .extend_from_slice(alias_json(&frame.attrs).as_bytes());
                let len = self.buffer.len().saturating_sub(frame.mark);
                let end = u32::try_from(self.nodes.len()).map_err(|_| AeError::TooManyChunks)?;
                if let Some(draft) = self.nodes.get_mut(index) {
                    draft.start = frame.mark;
                    draft.len = len;
                    draft.pad = odd_pad(len);
                    draft.end = end;
                }
                return Ok(());
            }
            Kind::Chunk(id) => {
                let index = frame.entry.ok_or_else(|| xml(frame.at, "lost chunk"))?;
                if let Some(end) = frame.bdata_end {
                    self.nodes.truncate(index + 1);
                    self.buffer.truncate(end);
                    let end =
                        u32::try_from(self.nodes.len()).map_err(|_| AeError::TooManyChunks)?;
                    if let Some(draft) = self.nodes.get_mut(index) {
                        draft.end = end;
                    }
                    return Ok(());
                }
                if id == *b"numS" || id == *b"ppSn" {
                    let child = self.nodes.get(index + 1).copied();
                    let child = child.filter(|child| {
                        child.id == *b"Utf8"
                            && child.kind == EntryKind::Data
                            && usize::try_from(child.end).ok() == Some(self.nodes.len())
                            && index + 2 == self.nodes.len()
                    });
                    let child = child.ok_or_else(|| {
                        xml(frame.at, "a numS or ppSn element without its number")
                    })?;
                    let raw = self
                        .buffer
                        .get(child.start..child.start + child.len)
                        .unwrap_or(&[]);
                    let text = std::str::from_utf8(raw)
                        .map_err(|_| xml(frame.at, "a number is not text"))?
                        .trim();
                    let bytes = if id == *b"numS" {
                        let value = text
                            .parse::<i64>()
                            .ok()
                            .filter(|value| {
                                (i64::from(i32::MIN)..=i64::from(u32::MAX)).contains(value)
                            })
                            .ok_or_else(|| xml(frame.at, "numS is not a 32-bit integer"))?;
                        (value as u32).to_be_bytes().to_vec()
                    } else {
                        let value = text
                            .parse::<f64>()
                            .map_err(|_| xml(frame.at, "ppSn is not a number"))?;
                        if !value.is_finite() {
                            return Err(xml(frame.at, "ppSn is not a finite number"));
                        }
                        value.to_be_bytes().to_vec()
                    };
                    self.nodes.truncate(index + 1);
                    self.buffer.truncate(frame.mark);
                    self.buffer.extend_from_slice(&bytes);
                    let end =
                        u32::try_from(self.nodes.len()).map_err(|_| AeError::TooManyChunks)?;
                    if let Some(draft) = self.nodes.get_mut(index) {
                        draft.start = frame.mark;
                        draft.len = bytes.len();
                        draft.id = id;
                        draft.list_type = [0; 4];
                        draft.kind = EntryKind::Data;
                        draft.pad = odd_pad(bytes.len());
                        draft.end = end;
                    }
                    return Ok(());
                }
                let len = self.nodes.len();
                let end = u32::try_from(len).map_err(|_| AeError::TooManyChunks)?;
                if let Some(draft) = self.nodes.get_mut(index) {
                    draft.start = frame.mark;
                    draft.len = 0;
                    draft.end = end;
                    if NESTED_IDS.contains(&id) {
                        if len == index + 1 {
                            draft.id = id;
                            draft.kind = EntryKind::Data;
                            draft.list_type = [0; 4];
                            draft.pad = None;
                        } else {
                            draft.id = id;
                            draft.kind = EntryKind::Nested;
                            draft.list_type = [0; 4];
                            draft.pad = None;
                        }
                    } else {
                        draft.id = LIST_ID;
                        draft.kind = EntryKind::List;
                        draft.list_type = id;
                        draft.pad = None;
                    }
                }
            }
        }
        Ok(())
    }

    fn text(&mut self) -> AeResult<()> {
        let start = self.pos;
        let len = self
            .rest()
            .iter()
            .position(|byte| *byte == b'<')
            .unwrap_or(self.rest().len());
        let end = start + len;
        self.pos = end;
        let raw = self.data.get(start..end).unwrap_or(&[]);
        match self.stack.last() {
            Some(frame) if matches!(frame.kind, Kind::Utf8 | Kind::Xmp) => {
                decode_entities_into(raw, start, &mut self.buffer)?;
            }
            Some(_) => {}
            None if raw.iter().all(u8::is_ascii_whitespace) => {}
            None => return Err(xml(start, "text outside the root element")),
        }
        Ok(())
    }
}

fn odd_pad(len: usize) -> Option<u8> {
    (len % 2 == 1).then_some(0)
}

fn chunk_id(name: &[u8]) -> Option<[u8; 4]> {
    if name.is_empty() || name.len() > 4 || !name.iter().all(|byte| byte.is_ascii_graphic()) {
        return None;
    }
    let mut id = [b' '; 4];
    for (target, source) in id.iter_mut().zip(name) {
        *target = *source;
    }
    Some(id)
}

fn decode_hex_into(raw: &[u8], offset: usize, out: &mut Vec<u8>) -> AeResult<()> {
    let digits: Vec<u8> = raw
        .iter()
        .copied()
        .filter(|byte| !byte.is_ascii_whitespace())
        .collect();
    if digits.len() % 2 == 1 {
        return Err(xml(offset, "odd-length bdata"));
    }
    let count = digits.len() / 2;
    if count > u32::MAX as usize {
        return Err(AeError::TooLarge);
    }
    let digit = |byte: u8| -> AeResult<u8> {
        match byte {
            b'0'..=b'9' => Ok(byte - b'0'),
            b'a'..=b'f' => Ok(byte - b'a' + 10),
            b'A'..=b'F' => Ok(byte - b'A' + 10),
            _ => Err(xml(offset, "invalid bdata hex digit")),
        }
    };
    for &byte in &digits {
        digit(byte)?;
    }
    out.try_reserve(count)
        .map_err(|_| xml(offset, "bdata is too large to hold in memory"))?;
    for [hi, lo] in digits.as_chunks::<2>().0 {
        out.push((digit(*hi)? << 4) | digit(*lo)?);
    }
    Ok(())
}

fn decode_entities(raw: &[u8], offset: usize) -> AeResult<Vec<u8>> {
    let mut out = Vec::new();
    decode_entities_into(raw, offset, &mut out)?;
    Ok(out)
}

fn decode_entities_into(raw: &[u8], offset: usize, out: &mut Vec<u8>) -> AeResult<()> {
    if !raw.contains(&b'&') {
        out.extend_from_slice(raw);
        return Ok(());
    }
    let mut index = 0usize;
    while let Some(rest) = raw.get(index..) {
        let Some(amp) = rest.iter().position(|byte| *byte == b'&') else {
            out.extend_from_slice(rest);
            break;
        };
        out.extend_from_slice(&rest[..amp]);
        let at = offset + index + amp;
        let after_amp = &rest[amp + 1..];
        let semi = after_amp
            .iter()
            .take(12)
            .position(|byte| *byte == b';')
            .ok_or_else(|| xml(at, "an entity is not terminated"))?;
        let entity = &after_amp[..semi];
        let decoded = match entity {
            b"amp" => '&',
            b"lt" => '<',
            b"gt" => '>',
            b"quot" => '"',
            b"apos" => '\'',
            _ => {
                let code = if let Some(hex) = entity
                    .strip_prefix(b"#x")
                    .or_else(|| entity.strip_prefix(b"#X"))
                {
                    std::str::from_utf8(hex)
                        .ok()
                        .and_then(|text| u32::from_str_radix(text, 16).ok())
                } else if let Some(dec) = entity.strip_prefix(b"#") {
                    std::str::from_utf8(dec)
                        .ok()
                        .and_then(|text| text.parse::<u32>().ok())
                } else {
                    return Err(xml(at, "an unknown entity"));
                };
                code.filter(|code| *code != 0)
                    .and_then(char::from_u32)
                    .ok_or_else(|| xml(at, "an invalid character reference"))?
            }
        };
        let mut buffer = [0u8; 4];
        out.extend_from_slice(decoded.encode_utf8(&mut buffer).as_bytes());
        index += amp + semi + 2;
    }
    Ok(())
}

pub(crate) fn alias_json(attrs: &[(String, String)]) -> String {
    let mut out = String::from("{");
    for (index, (key, value)) in attrs.iter().enumerate() {
        if index > 0 {
            out.push(',');
        }
        json_string(&mut out, key);
        out.push(':');
        let number = value.parse::<i64>().ok();
        match (key.as_str(), value.as_str()) {
            ("ascendcount_base" | "ascendcount_target", _) if number.is_some() => {
                out.push_str(value)
            }
            ("platform", "Win") => out.push('1'),
            ("platform", _) if number.is_some() => out.push_str(value),
            ("target_is_folder", "0" | "false") => out.push_str("false"),
            ("target_is_folder", "1" | "true") => out.push_str("true"),
            _ => json_string(&mut out, value),
        }
    }
    out.push('}');
    out
}

fn json_string(out: &mut String, value: &str) {
    out.push('"');
    for ch in value.chars() {
        match ch {
            '"' => out.push_str("\\\""),
            '\\' => out.push_str("\\\\"),
            '\n' => out.push_str("\\n"),
            '\r' => out.push_str("\\r"),
            '\t' => out.push_str("\\t"),
            ch if u32::from(ch) < 0x20 => {
                out.push_str(&format!("\\u{:04x}", u32::from(ch)));
            }
            ch => out.push(ch),
        }
    }
    out.push('"');
}

#[cfg(test)]
#[path = "aepx_tests.rs"]
mod tests;
