//! Line-level `.osb` text handling, following osu!'s `LegacyStoryboardDecoder`:
//! comments, `[Variables]` substitution, indentation depth and field splitting.

use std::borrow::Cow;

/// Passes over one line before variable substitution stops (osu! stops once
/// a pass changes nothing; this also bounds self-expanding variables).
const MAX_VARIABLE_PASSES: usize = 32;
/// Substitution stops once a line grows past this many bytes.
const MAX_DECODED_LEN: usize = 1 << 16;

/// The fields of one event line, without a heap allocation for typical lines.
pub(super) type Fields<'a> = smallvec::SmallVec<[&'a str; 12]>;

/// The `[Variables]` section: keys in first-definition order, as osu!'s
/// dictionary keeps them, with later definitions replacing the value.
#[derive(Debug, Default)]
pub(super) struct Variables {
    entries: Vec<(String, String)>,
}

impl Variables {
    /// Adds a `key=value` line. Neither side is trimmed: a value's leading
    /// spaces are indentation once substituted (`$G= F,0,`).
    pub(super) fn define(&mut self, line: &str) {
        let (key, value) = line.split_once('=').unwrap_or((line, ""));
        if key.is_empty() {
            return;
        }
        match self
            .entries
            .iter_mut()
            .find(|(existing, _)| existing == key)
        {
            Some((_, existing)) => *existing = value.to_string(),
            None => self.entries.push((key.to_string(), value.to_string())),
        }
    }

    /// Substitutes variables in `line` the way osu! does: while the line holds
    /// a `$`, replace every variable in order, stopping once a pass changes
    /// nothing. Lines without `$` are returned as they are.
    pub(super) fn decode<'a>(&self, line: &'a str) -> Cow<'a, str> {
        if self.entries.is_empty() || !line.contains('$') {
            return Cow::Borrowed(line);
        }
        let mut current = Cow::Borrowed(line);
        let mut dollars = Vec::new();
        for _ in 0..MAX_VARIABLE_PASSES {
            let start = current.clone();
            dollar_positions(&current, &mut dollars);
            for (key, value) in &self.entries {
                if occurs(&current, &dollars, key) {
                    current = Cow::Owned(current.replace(key.as_str(), value));
                    dollar_positions(&current, &mut dollars);
                }
            }
            if current == start || !current.contains('$') || current.len() > MAX_DECODED_LEN {
                break;
            }
        }
        current
    }
}

fn dollar_positions(line: &str, out: &mut Vec<usize>) {
    out.clear();
    out.extend(
        line.bytes()
            .enumerate()
            .filter(|(_, byte)| *byte == b'$')
            .map(|(index, _)| index),
    );
}

/// Whether `key` occurs in `line`; keys starting with `$` are only checked at
/// the line's `$` positions.
fn occurs(line: &str, dollars: &[usize], key: &str) -> bool {
    if key.starts_with('$') {
        let bytes = line.as_bytes();
        dollars
            .iter()
            .any(|&index| bytes[index..].starts_with(key.as_bytes()))
    } else {
        line.contains(key)
    }
}

/// A line with an inline `//` comment removed (osu! keeps a line that starts
/// with `//` for the skip check and strips comments found later in the line).
pub(super) fn strip_comment(line: &str) -> &str {
    match line.find("//") {
        Some(index) if index > 0 => &line[..index],
        _ => line,
    }
}

/// Splits a decoded event line into its indentation depth (leading spaces and
/// underscores, as osu! counts them) and the rest.
pub(super) fn split_depth(line: &str) -> (usize, &str) {
    let depth = line
        .bytes()
        .take_while(|b| *b == b' ' || *b == b'_')
        .count();
    (depth, &line[depth..])
}

/// Splits an `.osb` event line on commas outside double-quoted fields, so
/// asset paths containing commas survive parsing.
pub(super) fn split_fields(line: &str) -> Fields<'_> {
    let bytes = line.as_bytes();
    let mut fields = Fields::new();
    let mut start = 0usize;
    let mut index = 0usize;
    let mut quoted = false;
    while index < bytes.len() {
        match bytes[index] {
            b'"' => {
                if quoted && bytes.get(index + 1) == Some(&b'"') {
                    index += 2;
                    continue;
                }
                quoted = !quoted;
            }
            b',' if !quoted => {
                fields.push(line[start..index].trim());
                start = index + 1;
            }
            _ => {}
        }
        index += 1;
    }
    fields.push(line[start..].trim());
    fields
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn variables_follow_osu_substitution() {
        let mut variables = Variables::default();
        for line in [
            "$d=Foreground",
            "$5=Centre",
            "$z=Sprite,$d,$5,",
            "$G= F,0,",
            "$d=Background",
        ] {
            variables.define(line);
        }
        // Nested variables resolve on later passes; the redefinition wins.
        assert_eq!(
            variables.decode("$z\"a.png\",1,2"),
            "Sprite,Background,Centre,\"a.png\",1,2"
        );
        // A value's leading space survives as indentation.
        let decoded = variables.decode(" $G0,100,1,0");
        assert_eq!(split_depth(&decoded), (2, "F,0,0,100,1,0"));
        // Lines without variables are not copied.
        assert!(matches!(variables.decode(" F,0,0"), Cow::Borrowed(_)));
        // Self-expanding variables stop.
        let mut looping = Variables::default();
        looping.define("$a=$a$a");
        let decoded = looping.decode("$a");
        assert!(decoded.len() > 2 && decoded.len() <= 2 * MAX_DECODED_LEN);
    }

    #[test]
    fn depth_counts_spaces_and_underscores() {
        assert_eq!(split_depth("__F,0"), (2, "F,0"));
        assert_eq!(split_depth(" _M,0"), (2, "M,0"));
        assert_eq!(split_depth("Sprite"), (0, "Sprite"));
        assert_eq!(strip_comment("Sprite,a // note"), "Sprite,a ");
        assert_eq!(strip_comment("// whole line"), "// whole line");
    }
}
