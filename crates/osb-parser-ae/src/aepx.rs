//! After Effects XML projects (`*.aepx`).
//!
//! An `.aepx` file is the RIFX chunk tree written as XML: each element is named
//! after its chunk, binary chunks carry their payload as hex in a `bdata`
//! attribute, `<string>` elements are `Utf8` chunks, and every other element is a
//! `LIST` whose identifier is the element name. This module rebuilds that tree,
//! so `.aepx` projects go through exactly the same item/layer/property parsing
//! as binary `.aep` files.

use crate::error::{AeError, AeResult};
use crate::rifx::{Block, Data, List};

/// One parsed XML element.
struct Element {
    name: String,
    bdata: Option<String>,
    text: String,
    children: Vec<Element>,
}

/// Rebuild the RIFX root list of an `.aepx` document.
pub(crate) fn read_root(text: &str) -> AeResult<List> {
    let root = parse_xml(text)?;
    if root.name != "AfterEffectsProject" {
        return Err(AeError::Malformed(format!(
            "expected an <AfterEffectsProject> root, found <{}>",
            root.name
        )));
    }
    Ok(List {
        identifier: "Egg!".to_string(),
        blocks: root
            .children
            .iter()
            .map(to_block)
            .collect::<AeResult<_>>()?,
    })
}

fn to_block(element: &Element) -> AeResult<Block> {
    if let Some(hex) = &element.bdata {
        let bytes = decode_hex(hex)?;
        return Ok(Block {
            id: element.name.clone(),
            size: bytes.len() as u32,
            data: Data::Bytes(bytes),
        });
    }
    if element.name == "string" {
        let bytes = element.text.as_bytes().to_vec();
        return Ok(Block {
            id: "Utf8".to_string(),
            size: bytes.len() as u32,
            data: Data::Bytes(bytes),
        });
    }
    let blocks = element
        .children
        .iter()
        .map(to_block)
        .collect::<AeResult<Vec<_>>>()?;
    Ok(Block {
        id: "LIST".to_string(),
        size: 0,
        data: Data::List(List {
            identifier: element.name.clone(),
            blocks,
        }),
    })
}

fn decode_hex(hex: &str) -> AeResult<Vec<u8>> {
    let digits: Vec<u8> = hex
        .bytes()
        .filter(|byte| !byte.is_ascii_whitespace())
        .collect();
    if digits.len() % 2 != 0 {
        return Err(AeError::Malformed("odd-length bdata".into()));
    }
    let value = |digit: u8| -> AeResult<u8> {
        (digit as char)
            .to_digit(16)
            .map(|value| value as u8)
            .ok_or_else(|| AeError::Malformed(format!("invalid bdata digit `{}`", digit as char)))
    };
    digits
        .chunks(2)
        .map(|pair| Ok((value(pair[0])? << 4) | value(pair[1])?))
        .collect()
}

/// A minimal XML reader: elements, attributes, text, entities, CDATA; comments,
/// processing instructions and doctypes are skipped.
fn parse_xml(text: &str) -> AeResult<Element> {
    let mut parser = Parser { text, pos: 0 };
    let mut stack: Vec<Element> = Vec::new();
    loop {
        let Some(start) = parser.rest().find('<') else {
            break;
        };
        let chunk = &parser.rest()[..start];
        if let Some(open) = stack.last_mut() {
            open.text.push_str(&unescape(chunk));
        }
        parser.pos += start;
        let rest = parser.rest();
        if rest.starts_with("<!--") {
            parser.skip_past("-->")?;
        } else if rest.starts_with("<![CDATA[") {
            let body_start = parser.pos + "<![CDATA[".len();
            parser.skip_past("]]>")?;
            let body = &parser.text[body_start..parser.pos - "]]>".len()];
            if let Some(open) = stack.last_mut() {
                open.text.push_str(body);
            }
        } else if rest.starts_with("<?") {
            parser.skip_past("?>")?;
        } else if rest.starts_with("<!") {
            parser.skip_past(">")?;
        } else if rest.starts_with("</") {
            parser.skip_past(">")?;
            let element = stack
                .pop()
                .ok_or_else(|| AeError::Malformed("unbalanced closing tag".into()))?;
            match stack.last_mut() {
                Some(parent) => parent.children.push(element),
                None => return Ok(element),
            }
        } else {
            let tag_start = parser.pos + 1;
            parser.skip_past(">")?;
            let tag = &parser.text[tag_start..parser.pos - 1];
            let self_closing = tag.ends_with('/');
            let tag = tag.trim_end_matches('/');
            let element = parse_tag(tag);
            if self_closing {
                match stack.last_mut() {
                    Some(parent) => parent.children.push(element),
                    None => return Ok(element),
                }
            } else {
                stack.push(element);
            }
        }
    }
    Err(AeError::Malformed("unterminated XML document".into()))
}

struct Parser<'a> {
    text: &'a str,
    pos: usize,
}

impl Parser<'_> {
    fn rest(&self) -> &str {
        &self.text[self.pos..]
    }

    fn skip_past(&mut self, marker: &str) -> AeResult<()> {
        let index = self
            .rest()
            .find(marker)
            .ok_or_else(|| AeError::Malformed(format!("missing `{marker}`")))?;
        self.pos += index + marker.len();
        Ok(())
    }
}

fn parse_tag(tag: &str) -> Element {
    let tag = tag.trim();
    let name_end = tag.find(char::is_whitespace).unwrap_or(tag.len());
    let name = tag[..name_end].to_string();
    let mut bdata = None;
    let mut rest = &tag[name_end..];
    while let Some(eq) = rest.find('=') {
        let key = rest[..eq].trim();
        let after = rest[eq + 1..].trim_start();
        let Some(quote) = after.chars().next().filter(|c| *c == '"' || *c == '\'') else {
            break;
        };
        let Some(close) = after[1..].find(quote) else {
            break;
        };
        if key == "bdata" {
            bdata = Some(unescape(&after[1..1 + close]));
        }
        rest = &after[close + 2..];
    }
    Element {
        name,
        bdata,
        text: String::new(),
        children: Vec::new(),
    }
}

fn unescape(text: &str) -> String {
    if !text.contains('&') {
        return text.to_string();
    }
    let mut out = String::with_capacity(text.len());
    let mut rest = text;
    while let Some(amp) = rest.find('&') {
        out.push_str(&rest[..amp]);
        let after = &rest[amp..];
        let Some(semi) = after.find(';') else {
            out.push_str(after);
            return out;
        };
        let entity = &after[1..semi];
        let decoded = match entity {
            "amp" => Some('&'),
            "lt" => Some('<'),
            "gt" => Some('>'),
            "quot" => Some('"'),
            "apos" => Some('\''),
            _ if entity.starts_with("#x") => u32::from_str_radix(&entity[2..], 16)
                .ok()
                .and_then(char::from_u32),
            _ if entity.starts_with('#') => entity[1..].parse().ok().and_then(char::from_u32),
            _ => None,
        };
        match decoded {
            Some(c) => out.push(c),
            None => out.push_str(&after[..=semi]),
        }
        rest = &after[semi + 1..];
    }
    out.push_str(rest);
    out
}

#[cfg(test)]
mod tests {
    use super::*;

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
    fn rejects_other_documents() {
        assert!(read_root("<svg/>").is_err());
        assert!(read_root("<AfterEffectsProject><Fold>").is_err());
    }
}
