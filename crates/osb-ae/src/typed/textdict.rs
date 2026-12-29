//! PostScript-like text dictionary parser for `btdk` bodies.

const MAX_DEPTH: usize = 64;

/// A parsed value of the text dictionary.
#[derive(Debug, Clone, PartialEq)]
pub enum TextValue {
    Dict(Vec<(String, TextValue)>),
    Array(Vec<TextValue>),
    Str(String),
    /// A parenthesized string that was not UTF-16BE (raw bytes preserved).
    RawString(Vec<u8>),
    Bytes(Vec<u8>),
    Name(String),
    Int(i64),
    Float(f64),
    Bool(bool),
    Token(String),
}

impl TextValue {
    pub fn get(&self, key: &str) -> Option<&TextValue> {
        match self {
            TextValue::Dict(pairs) => pairs.iter().rev().find(|(k, _)| k == key).map(|(_, v)| v),
            _ => None,
        }
    }

    pub fn at(&self, index: usize) -> Option<&TextValue> {
        match self {
            TextValue::Array(items) => items.get(index),
            _ => None,
        }
    }

    pub fn as_str(&self) -> Option<&str> {
        match self {
            TextValue::Str(text) => Some(text),
            _ => None,
        }
    }

    pub fn as_f64(&self) -> Option<f64> {
        match self {
            TextValue::Int(value) => Some(*value as f64),
            TextValue::Float(value) => Some(*value),
            _ => None,
        }
    }

    pub fn as_i64(&self) -> Option<i64> {
        match self {
            TextValue::Int(value) => Some(*value),
            _ => None,
        }
    }

    pub fn get_mut(&mut self, key: &str) -> Option<&mut TextValue> {
        match self {
            TextValue::Dict(pairs) => pairs
                .iter_mut()
                .rev()
                .find(|(k, _)| k == key)
                .map(|(_, v)| v),
            _ => None,
        }
    }

    pub fn set(&mut self, key: &str, value: TextValue) {
        if let TextValue::Dict(pairs) = self {
            if let Some((_, existing)) = pairs.iter_mut().rev().find(|(k, _)| k == key) {
                *existing = value;
            } else {
                pairs.push((key.to_string(), value));
            }
        }
    }

    pub fn remove(&mut self, key: &str) -> Option<TextValue> {
        if let TextValue::Dict(pairs) = self {
            if let Some(index) = pairs.iter().rposition(|(k, _)| k == key) {
                return Some(pairs.remove(index).1);
            }
        }
        None
    }

    pub fn as_array(&self) -> Option<&[TextValue]> {
        match self {
            TextValue::Array(items) => Some(items),
            _ => None,
        }
    }

    pub fn as_array_mut(&mut self) -> Option<&mut Vec<TextValue>> {
        match self {
            TextValue::Array(items) => Some(items),
            _ => None,
        }
    }
}

fn is_ws(byte: u8) -> bool {
    matches!(byte, b' ' | b'\t' | b'\r' | b'\n')
}

fn is_delimiter(byte: u8) -> bool {
    is_ws(byte) || matches!(byte, b'/' | b'[' | b']' | b'<' | b'>' | b'(' | b')')
}

struct Parser<'a> {
    data: &'a [u8],
    pos: usize,
}

impl<'a> Parser<'a> {
    fn new(data: &'a [u8]) -> Self {
        Parser { data, pos: 0 }
    }

    fn peek(&self) -> Option<u8> {
        self.data.get(self.pos).copied()
    }

    fn skip_ws(&mut self) {
        while self.peek().is_some_and(is_ws) {
            self.pos += 1;
        }
    }

    fn starts_with(&self, prefix: &[u8]) -> bool {
        self.data
            .get(self.pos..)
            .is_some_and(|rest| rest.starts_with(prefix))
    }

    fn word(&mut self) -> &'a [u8] {
        let start = self.pos;
        while self.peek().is_some_and(|byte| !is_delimiter(byte)) {
            self.pos += 1;
        }
        self.data.get(start..self.pos).unwrap_or(&[])
    }

    fn string_body(&mut self) -> Option<Vec<u8>> {
        let mut out = Vec::new();
        self.pos += 1; // past '('
        let mut depth = 1usize;
        while let Some(byte) = self.peek() {
            self.pos += 1;
            match byte {
                b'\\' => {
                    let escaped = self.peek()?;
                    self.pos += 1;
                    match escaped {
                        b'n' => out.push(b'\n'),
                        b'r' => out.push(b'\r'),
                        b't' => out.push(b'\t'),
                        other => out.push(other),
                    }
                }
                b'(' => {
                    depth += 1;
                    out.push(byte);
                }
                b')' => {
                    depth -= 1;
                    if depth == 0 {
                        return Some(out);
                    }
                    out.push(byte);
                }
                other => out.push(other),
            }
        }
        None
    }

    fn value(&mut self, depth: usize) -> Option<TextValue> {
        if depth > MAX_DEPTH {
            return None;
        }
        self.skip_ws();
        if self.starts_with(b"<<") {
            self.pos += 2;
            let mut pairs = Vec::new();
            loop {
                self.skip_ws();
                if self.starts_with(b">>") {
                    self.pos += 2;
                    return Some(TextValue::Dict(pairs));
                }
                if self.pos >= self.data.len() {
                    return None;
                }
                let key = self.value(depth + 1)?;
                let key_text = match &key {
                    TextValue::Name(name) | TextValue::Token(name) => name.clone(),
                    TextValue::Str(text) => text.clone(),
                    TextValue::Int(value) => value.to_string(),
                    TextValue::Float(value) => value.to_string(),
                    _ => String::new(),
                };
                let value = self.value(depth + 1)?;
                pairs.push((key_text, value));
            }
        }
        if self.starts_with(b"[") {
            self.pos += 1;
            let mut items = Vec::new();
            loop {
                self.skip_ws();
                if self.starts_with(b"]") {
                    self.pos += 1;
                    return Some(TextValue::Array(items));
                }
                if self.pos >= self.data.len() {
                    return None;
                }
                items.push(self.value(depth + 1)?);
            }
        }
        match self.peek()? {
            b'/' => {
                self.pos += 1;
                let word = self.word();
                Some(TextValue::Name(String::from_utf8_lossy(word).into_owned()))
            }
            b'(' => {
                let body = self.string_body()?;
                if body.len() >= 2 && body[0] == 0xfe && body[1] == 0xff {
                    let units: Vec<u16> = body[2..]
                        .as_chunks::<2>()
                        .0
                        .iter()
                        .map(|pair| u16::from_be_bytes(*pair))
                        .collect();
                    Some(TextValue::Str(String::from_utf16_lossy(&units)))
                } else {
                    Some(TextValue::RawString(body))
                }
            }
            b'<' => {
                self.pos += 1;
                let start = self.pos;
                let end = self.data.get(start..)?.iter().position(|b| *b == b'>')? + start;
                self.pos = end + 1;
                let raw = &self.data[start..end];
                let mut bytes = Vec::new();
                let mut index = 0;
                while index + 1 < raw.len() {
                    let digit = |byte: u8| (byte as char).to_digit(16).map(|d| d as u8);
                    let (Some(hi), Some(lo)) = (digit(raw[index]), digit(raw[index + 1])) else {
                        break;
                    };
                    bytes.push((hi << 4) | lo);
                    index += 2;
                }
                Some(TextValue::Bytes(bytes))
            }
            other => {
                let word = self.word();
                if word.is_empty() {
                    self.pos += 1;
                    let _ = other;
                    return None;
                }
                match word {
                    b"true" => Some(TextValue::Bool(true)),
                    b"false" => Some(TextValue::Bool(false)),
                    _ => {
                        if let Ok(text) = std::str::from_utf8(word) {
                            if let Ok(value) = text.parse::<i64>() {
                                return Some(TextValue::Int(value));
                            }
                            if let Ok(value) = text.parse::<f64>() {
                                return Some(TextValue::Float(value));
                            }
                        }
                        Some(TextValue::Token(String::from_utf8_lossy(word).into_owned()))
                    }
                }
            }
        }
    }
}

/// Parse the body of a `btdk` list into a [`TextValue::Dict`].
pub fn parse_text_dict(body: &[u8]) -> TextValue {
    parse_dict(body)
}

pub(super) fn parse_dict(body: &[u8]) -> TextValue {
    let mut wrapped = Vec::with_capacity(body.len() + 4);
    wrapped.extend_from_slice(b"<<");
    wrapped.extend_from_slice(body);
    wrapped.extend_from_slice(b">>");
    Parser::new(&wrapped)
        .value(0)
        .unwrap_or_else(|| TextValue::Dict(Vec::new()))
}

/// Serialize a parsed text dictionary back to AE's COS binary syntax.
///
/// Mirrors AE 2026's serialization conventions: a leading space before the
/// top-level dictionary contents, no outer `<< >>` at the top level, UTF-16BE
/// strings with BOM, identifiers starting with `/`, and AE's float formatting.
pub fn serialize_text_dict(value: &TextValue) -> Vec<u8> {
    let mut out = vec![b' '];
    write_value(&mut out, value, true);
    out
}

fn write_space(out: &mut Vec<u8>) {
    if out.last().is_some_and(|byte| !is_ws(*byte)) {
        out.push(b' ');
    }
}

fn write_identifier(out: &mut Vec<u8>, name: &str) {
    out.push(b'/');
    for byte in name.bytes() {
        if !(0x21..=0x7e).contains(&byte)
            || matches!(
                byte,
                b'(' | b')' | b'[' | b']' | b'<' | b'>' | b'{' | b'}' | b'/' | b'%' | b'#'
            )
        {
            out.extend_from_slice(format!("#{byte:02x}").as_bytes());
        } else {
            out.push(byte);
        }
    }
}

fn write_escaped(out: &mut Vec<u8>, raw: &[u8]) {
    out.push(b'(');
    for &byte in raw {
        match byte {
            b'(' => out.extend_from_slice(b"\\("),
            b')' => out.extend_from_slice(b"\\)"),
            b'\\' => out.extend_from_slice(b"\\\\"),
            other => out.push(other),
        }
    }
    out.push(b')');
}

fn write_utf16_string(out: &mut Vec<u8>, text: &str) {
    let mut raw = Vec::with_capacity(text.len() * 2 + 2);
    raw.extend_from_slice(b"\xfe\xff");
    for unit in text.encode_utf16() {
        raw.extend_from_slice(&unit.to_be_bytes());
    }
    write_escaped(out, &raw);
}

fn format_float(value: f64) -> String {
    if !value.is_finite() {
        return format!("{value}");
    }
    if value.fract() == 0.0 {
        let normalized = if value == 0.0 { 0.0 } else { value };
        let mut text = format!("{normalized:.1}");
        if text == "-0.0" {
            text = "0.0".to_string();
        }
        return text;
    }
    let mut text = format!("{value:.5}");
    while text.ends_with('0') {
        text.pop();
    }
    if text.ends_with('.') {
        text.push('0');
    }
    if text.starts_with("0.") {
        text.remove(0);
    } else if text.starts_with("-0.") {
        text.remove(1);
    }
    text
}

fn write_value(out: &mut Vec<u8>, value: &TextValue, top_level: bool) {
    match value {
        TextValue::Dict(pairs) => {
            if top_level {
                write_dict_content(out, pairs);
            } else {
                write_space(out);
                out.extend_from_slice(b"<<");
                write_dict_content(out, pairs);
                write_space(out);
                out.extend_from_slice(b">>");
            }
        }
        TextValue::Array(items) => {
            write_space(out);
            out.push(b'[');
            for item in items {
                write_value(out, item, false);
            }
            write_space(out);
            out.push(b']');
        }
        TextValue::Str(text) => {
            write_space(out);
            write_utf16_string(out, text);
        }
        TextValue::RawString(bytes) => {
            write_space(out);
            write_escaped(out, bytes);
        }
        TextValue::Bytes(bytes) => {
            write_space(out);
            out.push(b'<');
            for byte in bytes {
                out.extend_from_slice(format!("{byte:02x}").as_bytes());
            }
            out.push(b'>');
        }
        TextValue::Name(name) => {
            write_space(out);
            write_identifier(out, name);
        }
        TextValue::Int(number) => {
            write_space(out);
            out.extend_from_slice(number.to_string().as_bytes());
        }
        TextValue::Float(number) => {
            write_space(out);
            out.extend_from_slice(format_float(*number).as_bytes());
        }
        TextValue::Bool(flag) => {
            write_space(out);
            out.extend_from_slice(if *flag { b"true" } else { b"false" });
        }
        TextValue::Token(token) => {
            write_space(out);
            out.extend_from_slice(token.as_bytes());
        }
    }
}

fn write_dict_content(out: &mut Vec<u8>, pairs: &[(String, TextValue)]) {
    for (key, value) in pairs {
        write_space(out);
        write_identifier(out, key);
        write_value(out, value, false);
    }
}
