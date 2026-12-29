//! Inverse `.aepx` writer for the lossless chunk tree.

use crate::aepx::alias_json;
use crate::error::{AeError, AeResult};
use crate::report::AeReport;
use crate::tree::{AepFile, Body, Chunk, NESTED_IDS};

const MAX_DEPTH: usize = 256;

pub(crate) fn write(file: &AepFile) -> AeResult<(Vec<u8>, AeReport)> {
    let mut report = AeReport::new();
    let mut out = Vec::new();
    out.extend_from_slice(b"<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
    out.extend_from_slice(
        b"<AfterEffectsProject xmlns=\"http://www.adobe.com/products/aftereffects\">\n",
    );
    for chunk in &file.chunks {
        write_chunk(&mut out, chunk, 1, &mut report)?;
    }
    if !file.trailer.is_empty() {
        if let Some(text) = xml_text(&file.trailer) {
            out.extend_from_slice(b"<ProjectXMPMetadata><![CDATA[");
            write_cdata(&mut out, text);
            out.extend_from_slice(b"]]></ProjectXMPMetadata>\n");
        } else {
            report.loss("trailer", "the XMP trailer is not valid XML text");
        }
    }
    out.extend_from_slice(b"</AfterEffectsProject>\n");
    Ok((out, report))
}

fn write_chunk(
    out: &mut Vec<u8>,
    chunk: &Chunk,
    depth: usize,
    report: &mut AeReport,
) -> AeResult<()> {
    if depth > MAX_DEPTH {
        return Err(AeError::TooDeep);
    }
    check_pad(chunk, report);
    let id_text = String::from_utf8_lossy(&chunk.id).into_owned();
    match &chunk.body {
        Body::List {
            list_type,
            children,
        } => {
            let Some(name) = element_name(list_type) else {
                report.loss(
                    "chunk-id",
                    format!("LIST list type {list_type:?} is not an XML element name"),
                );
                return Ok(());
            };
            write_element(out, &name, None, |out| {
                for child in children {
                    write_chunk(out, child, depth + 1, report)?;
                }
                Ok(())
            })?;
        }
        Body::OpaqueList { list_type, data } => {
            if list_type == b"btdk" {
                let Some(name) = element_name(list_type) else {
                    report.loss("chunk-id", "opaque btdk list type is not an XML name");
                    return Ok(());
                };
                write_bdata(out, &name, data);
            } else {
                report.loss(
                    "opaque-list",
                    format!(
                        "opaque LIST {} cannot be represented as XML",
                        String::from_utf8_lossy(list_type)
                    ),
                );
                if let Some(name) = element_name(list_type) {
                    write_bdata(out, &name, data);
                }
            }
        }
        Body::Chunks(children) => {
            let Some(name) = element_name(&chunk.id) else {
                report.loss(
                    "chunk-id",
                    format!("nested chunk id {id_text:?} is not an XML element name"),
                );
                return Ok(());
            };
            if !NESTED_IDS.contains(&chunk.id) {
                report.loss(
                    "nested-chunk",
                    format!(
                        "nested chunk {} is not in the XML nested-id set",
                        chunk.id_str()
                    ),
                );
            } else if children.is_empty() {
                report.loss(
                    "nested-chunk",
                    format!(
                        "empty nested chunk {} becomes a data chunk in XML",
                        chunk.id_str()
                    ),
                );
            }
            write_element(out, &name, None, |out| {
                for child in children {
                    write_chunk(out, child, depth + 1, report)?;
                }
                Ok(())
            })?;
        }
        Body::Data(data) => write_data(out, chunk, data, report)?,
    }
    Ok(())
}

fn write_data(
    out: &mut Vec<u8>,
    chunk: &Chunk,
    data: &[u8],
    report: &mut AeReport,
) -> AeResult<()> {
    if chunk.id == *b"Utf8" {
        if let Some(text) = xml_text(data) {
            out.extend_from_slice(b"<string>");
            write_escaped(out, text, false);
            out.extend_from_slice(b"</string>\n");
        } else {
            report.loss(
                "utf8-bdata",
                "Utf8 chunk is not valid XML text; written as bdata",
            );
            write_bdata(out, "Utf8", data);
        }
        return Ok(());
    }
    if chunk.id == *b"alas" {
        if let Some(attrs) = canonical_alias_attrs(data) {
            let mut attrs_text = Vec::new();
            for (key, value) in &attrs {
                attrs_text.extend_from_slice(b" ");
                attrs_text.extend_from_slice(key.as_bytes());
                attrs_text.extend_from_slice(b"=\"");
                write_escaped(&mut attrs_text, value, true);
                attrs_text.extend_from_slice(b"\"");
            }
            out.extend_from_slice(b"<fileReference");
            out.extend_from_slice(&attrs_text);
            out.extend_from_slice(b"/>\n");
        } else {
            report.loss(
                "alas-bdata",
                "non-canonical alias JSON written as <alas bdata>",
            );
            write_bdata(out, "alas", data);
        }
        return Ok(());
    }
    if chunk.id == *b"numS" && data.len() == 4 {
        let value = u32::from_be_bytes([data[0], data[1], data[2], data[3]]);
        let text = value.to_string();
        out.extend_from_slice(b"<numS><string>");
        out.extend_from_slice(text.as_bytes());
        out.extend_from_slice(b"</string></numS>\n");
        return Ok(());
    }
    if chunk.id == *b"ppSn" && data.len() == 8 {
        let bits = u64::from_be_bytes(data.try_into().unwrap_or([0; 8]));
        let value = f64::from_bits(bits);
        let text = format!("{value:?}");
        if value.is_finite()
            && text
                .parse::<f64>()
                .is_ok_and(|parsed| parsed.to_bits() == bits)
        {
            out.extend_from_slice(b"<ppSn><string>");
            out.extend_from_slice(text.as_bytes());
            out.extend_from_slice(b"</string></ppSn>\n");
            return Ok(());
        }
        report.loss("ppsn-bdata", "ppSn value cannot be formatted losslessly");
        let id = chunk.id_str();
        write_bdata(out, id.trim_end_matches(' '), data);
        return Ok(());
    }
    if chunk.id == *b"btdk" {
        report.loss(
            "btdk-data",
            "a data chunk named btdk would be read back as an opaque list",
        );
    }
    let Some(name) = element_name(&chunk.id) else {
        report.loss(
            "chunk-id",
            format!("chunk id {:?} is not an XML element name", chunk.id_str()),
        );
        return Ok(());
    };
    write_bdata(out, &name, data);
    Ok(())
}

fn write_element(
    out: &mut Vec<u8>,
    name: &str,
    attrs: Option<&[u8]>,
    body: impl FnOnce(&mut Vec<u8>) -> AeResult<()>,
) -> AeResult<()> {
    out.push(b'<');
    out.extend_from_slice(name.as_bytes());
    if let Some(attrs) = attrs {
        out.extend_from_slice(attrs);
    }
    out.extend_from_slice(b">\n");
    body(out)?;
    out.extend_from_slice(b"</");
    out.extend_from_slice(name.as_bytes());
    out.extend_from_slice(b">\n");
    Ok(())
}

fn write_bdata(out: &mut Vec<u8>, name: &str, data: &[u8]) {
    out.push(b'<');
    out.extend_from_slice(name.as_bytes());
    out.extend_from_slice(b" bdata=\"");
    const HEX: &[u8; 16] = b"0123456789abcdef";
    for byte in data {
        out.push(HEX[usize::from(byte >> 4)]);
        out.push(HEX[usize::from(byte & 0x0f)]);
    }
    out.extend_from_slice(b"\"/>\n");
}

fn check_pad(chunk: &Chunk, report: &mut AeReport) {
    let expected = match &chunk.body {
        Body::Data(data) => (data.len() % 2 == 1).then_some(0),
        Body::OpaqueList { data, .. } => (data.len() % 2 == 1).then_some(0),
        Body::List { .. } | Body::Chunks(_) => None,
    };
    if chunk.pad != expected {
        report.loss(
            "pad-byte",
            format!(
                "chunk {} has pad {:?}, XML encodes {:?}",
                chunk.id_str(),
                chunk.pad,
                expected
            ),
        );
    }
}

fn element_name(id: &[u8; 4]) -> Option<String> {
    let bytes = id
        .iter()
        .rposition(|byte| *byte != b' ' && *byte != 0)
        .map(|end| &id[..=end])?;
    if bytes.len() > 4 {
        return None;
    }
    if !bytes.iter().all(|byte| {
        byte.is_ascii_graphic() && !matches!(byte, b'<' | b'>' | b'/' | b'=' | b'"' | b'\'' | b'&')
    }) {
        return None;
    }
    Some(String::from_utf8_lossy(bytes).into_owned())
}

fn xml_text(data: &[u8]) -> Option<&str> {
    let text = std::str::from_utf8(data).ok()?;
    text.chars().all(|ch| {
        matches!(ch as u32, 0x9 | 0xA | 0xD | 0x20..=0xD7FF | 0xE000..=0xFFFD | 0x10000..=0x10FFFF)
    });
    Some(text)
}

fn write_escaped(out: &mut Vec<u8>, text: &str, attribute: bool) {
    for ch in text.chars() {
        match ch {
            '&' => out.extend_from_slice(b"&amp;"),
            '<' => out.extend_from_slice(b"&lt;"),
            '>' => out.extend_from_slice(b"&gt;"),
            '"' if attribute => out.extend_from_slice(b"&quot;"),
            '\'' if attribute => out.extend_from_slice(b"&apos;"),
            '\n' if attribute => out.extend_from_slice(b"&#10;"),
            '\r' if attribute => out.extend_from_slice(b"&#13;"),
            '\t' if attribute => out.extend_from_slice(b"&#9;"),
            other => {
                let mut buffer = [0u8; 4];
                out.extend_from_slice(other.encode_utf8(&mut buffer).as_bytes());
            }
        }
    }
}

fn write_cdata(out: &mut Vec<u8>, text: &str) {
    let mut rest = text;
    while let Some(index) = rest.find("]]>") {
        out.extend_from_slice(&rest.as_bytes()[..index]);
        out.extend_from_slice(b"]]]]><![CDATA[>");
        rest = &rest[index + 3..];
    }
    out.extend_from_slice(rest.as_bytes());
}

/// Parses the canonical flat JSON object emitted by [`crate::aepx::alias_json`]
/// and returns the attributes only when re-encoding reproduces the exact bytes.
fn canonical_alias_attrs(json: &[u8]) -> Option<Vec<(String, String)>> {
    let text = std::str::from_utf8(json).ok()?;
    let mut parser = JsonParser {
        bytes: text.as_bytes(),
        pos: 0,
    };
    let attrs = parser.object()?;
    parser.skip_ws();
    if parser.pos != parser.bytes.len() {
        return None;
    }
    (alias_json(&attrs).as_bytes() == json).then_some(attrs)
}

struct JsonParser<'a> {
    bytes: &'a [u8],
    pos: usize,
}

impl JsonParser<'_> {
    fn skip_ws(&mut self) {
        while self
            .bytes
            .get(self.pos)
            .is_some_and(|byte| byte.is_ascii_whitespace())
        {
            self.pos += 1;
        }
    }

    fn expect(&mut self, byte: u8) -> Option<()> {
        self.skip_ws();
        if self.bytes.get(self.pos) == Some(&byte) {
            self.pos += 1;
            Some(())
        } else {
            None
        }
    }

    fn parse_string(&mut self) -> Option<String> {
        self.expect(b'"')?;
        let mut out = Vec::new();
        loop {
            let byte = *self.bytes.get(self.pos)?;
            self.pos += 1;
            match byte {
                b'"' => return String::from_utf8(out).ok(),
                b'\\' => {
                    let escape = *self.bytes.get(self.pos)?;
                    self.pos += 1;
                    match escape {
                        b'"' => out.push(b'"'),
                        b'\\' => out.push(b'\\'),
                        b'/' => out.push(b'/'),
                        b'b' => out.push(8),
                        b'f' => out.push(12),
                        b'n' => out.push(b'\n'),
                        b'r' => out.push(b'\r'),
                        b't' => out.push(b'\t'),
                        b'u' => {
                            let code = self.hex4()?;
                            let ch = char::from_u32(code)?;
                            let mut buffer = [0u8; 4];
                            out.extend_from_slice(ch.encode_utf8(&mut buffer).as_bytes());
                        }
                        _ => return None,
                    }
                }
                other => out.push(other),
            }
        }
    }

    fn hex4(&mut self) -> Option<u32> {
        let slice = self.bytes.get(self.pos..self.pos + 4)?;
        self.pos += 4;
        std::str::from_utf8(slice)
            .ok()
            .and_then(|text| u32::from_str_radix(text, 16).ok())
    }

    fn object(&mut self) -> Option<Vec<(String, String)>> {
        self.expect(b'{')?;
        let mut attrs = Vec::new();
        self.skip_ws();
        if self.bytes.get(self.pos) == Some(&b'}') {
            self.pos += 1;
            return Some(attrs);
        }
        loop {
            let key = self.parse_string()?;
            self.expect(b':')?;
            self.skip_ws();
            let value = match *self.bytes.get(self.pos)? {
                b'"' => self.parse_string()?,
                b't' => {
                    if self.bytes.get(self.pos..self.pos + 4) == Some(b"true") {
                        self.pos += 4;
                        "true".into()
                    } else {
                        return None;
                    }
                }
                b'f' => {
                    if self.bytes.get(self.pos..self.pos + 5) == Some(b"false") {
                        self.pos += 5;
                        "false".into()
                    } else {
                        return None;
                    }
                }
                b'-' | b'0'..=b'9' => {
                    let start = self.pos;
                    while self.bytes.get(self.pos).is_some_and(|byte| {
                        byte.is_ascii_digit() || matches!(byte, b'-' | b'+' | b'.' | b'e' | b'E')
                    }) {
                        self.pos += 1;
                    }
                    String::from_utf8_lossy(&self.bytes[start..self.pos]).into_owned()
                }
                _ => return None,
            };
            attrs.push((key, value));
            self.skip_ws();
            match *self.bytes.get(self.pos)? {
                b',' => self.pos += 1,
                b'}' => {
                    self.pos += 1;
                    return Some(attrs);
                }
                _ => return None,
            }
        }
    }
}
