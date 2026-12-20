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
//! allocating. The mapping follows craft-libs' `craft-aep` `.aepx` reader
//! (MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`).

use crate::error::{AeError, AeResult};
use crate::tree::{AepFile, Body, Chunk, Limits, LIST_ID, NESTED_IDS};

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

/// Parse `.aepx` bytes into the lossless chunk tree with the default limits.
pub fn parse(data: &[u8]) -> AeResult<AepFile> {
    parse_with_limits(data, Limits::default())
}

/// Parse `.aepx` bytes with explicit limits.
pub fn parse_with_limits(data: &[u8], limits: Limits) -> AeResult<AepFile> {
    let text = std::str::from_utf8(data)
        .map_err(|error| xml(error.valid_up_to(), "the document is not valid UTF-8"))?;
    Reader::new(text.as_bytes(), limits).run()
}

/// Parse `.aepx` text into the legacy list tree (for tests and adapters).
#[cfg(test)]
pub(crate) fn read_root(text: &str) -> AeResult<crate::rifx::List> {
    parse(text.as_bytes()).map(|file| file.to_legacy_list())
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
    bdata: Option<Vec<u8>>,
    attrs: Vec<(String, String)>,
    text: Vec<u8>,
    children: Vec<Chunk>,
}

struct Reader<'a> {
    data: &'a [u8],
    pos: usize,
    limits: Limits,
    count: usize,
    stack: Vec<Frame>,
    top: Option<Vec<Chunk>>,
    trailer: Option<Vec<u8>>,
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
            top: None,
            trailer: None,
        }
    }

    fn run(mut self) -> AeResult<AepFile> {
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
        let chunks = self
            .top
            .ok_or_else(|| xml(self.data.len(), "no AfterEffectsProject root element"))?;
        Ok(AepFile {
            chunks,
            trailer: self.trailer.unwrap_or_default(),
        })
    }

    fn rest(&self) -> &'a [u8] {
        self.data.get(self.pos..).unwrap_or(&[])
    }

    fn find_from(&self, from: usize, needle: &[u8]) -> Option<usize> {
        let hay = self.data.get(from..)?;
        hay.windows(needle.len())
            .position(|w| w == needle)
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
            match self.stack.last_mut() {
                Some(frame) => {
                    if matches!(frame.kind, Kind::Utf8 | Kind::Xmp) {
                        frame.text.extend_from_slice(content);
                    }
                }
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
        if kind != Kind::Root {
            self.count = self.count.saturating_add(1);
            if self.count > self.limits.max_chunks {
                return Err(AeError::TooManyChunks);
            }
            if self.stack.len() > self.limits.max_depth {
                return Err(AeError::TooDeep);
            }
        }
        let mut frame = Frame {
            kind,
            at,
            name,
            bdata: None,
            attrs: Vec::new(),
            text: Vec::new(),
            children: Vec::new(),
        };
        if matches!(kind, Kind::Chunk(_)) {
            if let Some((_, value)) = attrs.iter().find(|(key, _)| key == "bdata") {
                frame.bdata = Some(decode_hex(value.as_bytes(), at)?);
            }
        } else if kind == Kind::Alias {
            frame.attrs = attrs;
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
            if self.top.is_some() {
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
        let mut frame = self
            .stack
            .pop()
            .ok_or_else(|| xml(self.pos, "a closing tag has no start tag"))?;
        let chunk = match frame.kind {
            Kind::Root => {
                self.top = Some(frame.children);
                return Ok(());
            }
            Kind::Skip => return Ok(()),
            Kind::Xmp => {
                if self.trailer.is_none() {
                    self.trailer = Some(std::mem::take(&mut frame.text));
                }
                return Ok(());
            }
            Kind::Utf8 => Chunk::data(*b"Utf8", std::mem::take(&mut frame.text)),
            Kind::Alias => Chunk::data(*b"alas", alias_json(&frame.attrs).into_bytes()),
            Kind::Chunk(id) => chunk_of(id, frame)?,
        };
        if let Some(parent) = self.stack.last_mut() {
            parent.children.push(chunk);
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
        match self.stack.last_mut() {
            Some(frame) if matches!(frame.kind, Kind::Utf8 | Kind::Xmp) => {
                let decoded = decode_entities(raw, start)?;
                frame.text.extend_from_slice(&decoded);
            }
            Some(_) => {}
            None if raw.iter().all(u8::is_ascii_whitespace) => {}
            None => return Err(xml(start, "text outside the root element")),
        }
        Ok(())
    }
}

fn chunk_of(id: [u8; 4], frame: Frame) -> AeResult<Chunk> {
    if let Some(bytes) = frame.bdata {
        if id == *b"btdk" {
            let pad = (bytes.len() % 2 == 1).then_some(0);
            return Ok(Chunk {
                id: LIST_ID,
                body: Body::OpaqueList {
                    list_type: id,
                    data: bytes,
                },
                pad,
            });
        }
        return Ok(Chunk::data(id, bytes));
    }
    if id == *b"numS" || id == *b"ppSn" {
        let text = match frame.children.as_slice() {
            [only] if only.id == *b"Utf8" => only
                .bytes()
                .ok_or_else(|| xml(frame.at, "a number is missing"))?,
            _ => return Err(xml(frame.at, "a numS or ppSn element without its number")),
        };
        let text = std::str::from_utf8(text)
            .map_err(|_| xml(frame.at, "a number is not text"))?
            .trim();
        let bytes = if id == *b"numS" {
            let value = text
                .parse::<i64>()
                .ok()
                .filter(|value| (i64::from(i32::MIN)..=i64::from(u32::MAX)).contains(value))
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
        return Ok(Chunk::data(id, bytes));
    }
    if NESTED_IDS.contains(&id) {
        if frame.children.is_empty() {
            return Ok(Chunk::data(id, Vec::new()));
        }
        return Ok(Chunk {
            id,
            body: Body::Chunks(frame.children),
            pad: None,
        });
    }
    Ok(Chunk::list(id, frame.children))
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

fn decode_hex(raw: &[u8], offset: usize) -> AeResult<Vec<u8>> {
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
    let mut out = Vec::new();
    out.try_reserve_exact(count)
        .map_err(|_| xml(offset, "bdata is too large to hold in memory"))?;
    for [hi, lo] in digits.as_chunks::<2>().0 {
        out.push((digit(*hi)? << 4) | digit(*lo)?);
    }
    Ok(out)
}

fn decode_entities(raw: &[u8], offset: usize) -> AeResult<Vec<u8>> {
    if !raw.contains(&b'&') {
        return Ok(raw.to_vec());
    }
    let mut out = Vec::with_capacity(raw.len());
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
    Ok(out)
}

fn alias_json(attrs: &[(String, String)]) -> String {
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
mod tests {
    use super::*;

    fn doc(body: &str) -> String {
        format!(
            "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<AfterEffectsProject xmlns=\"x\">{body}</AfterEffectsProject>\n"
        )
    }

    #[test]
    fn rebuilds_the_chunk_tree() {
        let xml = r#"<?xml version="1.0"?>
<AfterEffectsProject xmlns="http://www.adobe.com/products/aftereffects">
  <!-- comment -->
  <ExEn><string>javascript-1.0</string></ExEn>
  <nhed bdata="00 01 0a ff"/>
  <Fold><string>Root &amp; co</string></Fold>
</AfterEffectsProject>"#;
        let root = read_root(xml).unwrap();
        assert_eq!(root.identifier, "Egg!");
        assert_eq!(
            root.sublist_find("ExEn").unwrap().blocks[0].text(),
            "javascript-1.0"
        );
        assert_eq!(
            root.find_type("nhed").unwrap().bytes().unwrap(),
            &[0, 1, 10, 255]
        );
        assert_eq!(
            root.sublist_find("Fold").unwrap().blocks[0].text(),
            "Root & co"
        );
    }

    #[test]
    fn maps_special_elements_and_trailer() {
        let xml = doc(concat!(
            "<head bdata=\"00ff\"/><Pin><sspc bdata=\"01\"/></Pin><Pefl>\n</Pefl>",
            "<tdsn><string>A &amp; B&#x41;</string></tdsn><numS><string>-3</string></numS>",
            "<ppSn><string>150.000000000</string></ppSn><btdk bdata=\"414243\"/>",
            "<Comment>x<a bdata=\"00\"/></Comment>",
            "<ProjectXMPMetadata><![CDATA[<?xpacket begin?>]]></ProjectXMPMetadata>"
        ));
        let file = parse(xml.as_bytes()).unwrap();
        assert_eq!(file.trailer, b"<?xpacket begin?>");
        assert_eq!(file.chunks[0].id, *b"head");
        assert_eq!(
            file.list(b"Pin ").unwrap().children()[0].bytes(),
            Some(&[1u8][..])
        );
        assert_eq!(file.chunks[3].id, *b"tdsn");
        assert_eq!(file.chunks[3].text(), "A & BA");
        assert_eq!(file.chunks[4].bytes(), Some(&(-3i32).to_be_bytes()[..]));
        assert_eq!(file.chunks[5].bytes(), Some(&150f64.to_be_bytes()[..]));
        assert_eq!(file.list(b"btdk").unwrap().bytes(), Some(&b"ABC"[..]));
        let bytes = crate::tree::write(&file).unwrap();
        assert_eq!(crate::tree::parse(&bytes).unwrap(), file);
    }

    #[test]
    fn file_reference_becomes_alias_json() {
        let xml = doc(concat!(
            "<Als2><fileReference ascendcount_base=\"1\" ascendcount_target=\"1\" fullpath=\"C:\\a\\&quot;b.png\" ",
            "platform=\"Win\" server_name=\"N\" server_volume_name=\"V\" target_is_folder=\"0\"/></Als2>"
        ));
        let file = parse(xml.as_bytes()).unwrap();
        let alas = file.chunks[0].children()[0].bytes().unwrap();
        assert_eq!(
            std::str::from_utf8(alas).unwrap(),
            r#"{"ascendcount_base":1,"ascendcount_target":1,"fullpath":"C:\\a\\\"b.png","platform":1,"server_name":"N","server_volume_name":"V","target_is_folder":false}"#
        );
    }

    #[test]
    fn rejects_bad_and_hostile_documents() {
        let bad = [
            doc("<a bdata=\"0\"/>"),
            doc("<a bdata=\"zz\"/>"),
            doc("<string>&nbsp;</string>"),
            doc("<string>&#0;</string>"),
            doc("<string>&amp</string>"),
            doc("<a>"),
            doc("<a></b>"),
            doc("<numS><string>x</string></numS>"),
            doc("<numS></numS>"),
            doc("<ppSn><string>1e400</string></ppSn>"),
            doc("<a b></a>"),
            doc("<a b=c></a>"),
            "<?xml version=\"1.0\"?><!DOCTYPE x [<!ENTITY a \"b\">]><AfterEffectsProject/>".into(),
            "<?xml version=\"1.0\"?><Other/>".into(),
            "<?xml version=\"1.0\"?>".into(),
            "<AfterEffectsProject/><AfterEffectsProject/>".into(),
            "<AfterEffectsProject/>junk".into(),
            "<AfterEffectsProject><!-- x".into(),
        ];
        for input in &bad {
            assert!(
                matches!(parse(input.as_bytes()), Err(AeError::Xml { .. })),
                "{input}"
            );
        }
        assert!(parse(b"<AfterEffectsProject>\xff</AfterEffectsProject>").is_err());
        assert!(matches!(read_root("<svg/>"), Err(AeError::Xml { .. })));
        assert!(matches!(
            read_root("<AfterEffectsProject><Fold>"),
            Err(AeError::Xml { .. })
        ));
    }

    #[test]
    fn enforces_depth_and_chunk_limits() {
        let mut xml = String::from("<AfterEffectsProject>");
        for _ in 0..70 {
            xml.push_str("<a>");
        }
        xml.push_str("</a>");
        for _ in 0..70 {
            xml.push_str("</a>");
        }
        xml.push_str("</AfterEffectsProject>");
        assert!(matches!(parse(xml.as_bytes()), Err(AeError::TooDeep)));
        let many = doc("<a/><a/><a/>");
        assert!(matches!(
            parse_with_limits(
                many.as_bytes(),
                Limits {
                    max_depth: 64,
                    max_chunks: 2
                }
            ),
            Err(AeError::TooManyChunks)
        ));
        assert!(is_aepx(b"\xef\xbb\xbf  <?xml version=\"1.0\"?>"));
        assert!(is_aepx(b"<AfterEffectsProject>"));
        assert!(!is_aepx(b"RIFX\0\0\0\x04Egg!"));
    }
}
