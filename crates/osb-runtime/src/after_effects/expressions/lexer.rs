//! Lexer for the ExtendScript/JavaScript expression subset.

use super::ExprError;

#[derive(Debug, Clone, PartialEq)]
pub enum TokenKind {
    Number(f64),
    String(String),
    Ident(String),
    Punct(String),
}

#[derive(Debug, Clone, PartialEq)]
pub struct Token {
    pub kind: TokenKind,
    pub offset: usize,
}

pub fn tokenize(source: &str) -> Result<Vec<Token>, ExprError> {
    let chars: Vec<char> = source.chars().collect();
    let mut index = 0usize;
    let mut out = Vec::new();
    let hex_value = |ch: char| ch.to_digit(16);
    while index < chars.len() {
        let ch = chars[index];
        if ch.is_whitespace() {
            index += 1;
            continue;
        }
        if ch == '/' && chars.get(index + 1) == Some(&'/') {
            index += 2;
            while index < chars.len() && chars[index] != '\n' {
                index += 1;
            }
            continue;
        }
        if ch == '/' && chars.get(index + 1) == Some(&'*') {
            let start = index;
            index += 2;
            let mut closed = false;
            while index + 1 < chars.len() {
                if chars[index] == '*' && chars[index + 1] == '/' {
                    index += 2;
                    closed = true;
                    break;
                }
                index += 1;
            }
            if !closed {
                return Err(ExprError::parse("unterminated block comment", start));
            }
            continue;
        }
        let start = index;
        if ch.is_ascii_digit()
            || (ch == '.' && chars.get(index + 1).is_some_and(|c| c.is_ascii_digit()))
        {
            let mut text = String::new();
            if ch == '0' && matches!(chars.get(index + 1), Some('x' | 'X')) {
                index += 2;
                while index < chars.len() && chars[index].is_ascii_hexdigit() {
                    text.push(chars[index]);
                    index += 1;
                }
                if text.is_empty() {
                    return Err(ExprError::parse("invalid hexadecimal number", start));
                }
                let value = u64::from_str_radix(&text, 16)
                    .map(|value| value as f64)
                    .map_err(|_| ExprError::parse("invalid hexadecimal number", start))?;
                out.push(Token {
                    kind: TokenKind::Number(value),
                    offset: start,
                });
                continue;
            }
            while index < chars.len() && chars[index].is_ascii_digit() {
                text.push(chars[index]);
                index += 1;
            }
            if index < chars.len() && chars[index] == '.' {
                text.push('.');
                index += 1;
                while index < chars.len() && chars[index].is_ascii_digit() {
                    text.push(chars[index]);
                    index += 1;
                }
            }
            if index < chars.len() && matches!(chars[index], 'e' | 'E') {
                text.push(chars[index]);
                index += 1;
                if index < chars.len() && matches!(chars[index], '+' | '-') {
                    text.push(chars[index]);
                    index += 1;
                }
                let exp_start = index;
                while index < chars.len() && chars[index].is_ascii_digit() {
                    text.push(chars[index]);
                    index += 1;
                }
                if index == exp_start {
                    return Err(ExprError::parse("invalid exponent", start));
                }
            }
            let value = text
                .parse::<f64>()
                .map_err(|_| ExprError::parse("invalid number", start))?;
            out.push(Token {
                kind: TokenKind::Number(value),
                offset: start,
            });
            continue;
        }
        if ch == '"' || ch == '\'' {
            let quote = ch;
            index += 1;
            let mut value = String::new();
            let mut closed = false;
            while index < chars.len() {
                let ch = chars[index];
                index += 1;
                if ch == quote {
                    closed = true;
                    break;
                }
                if ch == '\n' || ch == '\r' {
                    return Err(ExprError::parse("unterminated string literal", start));
                }
                if ch != '\\' {
                    value.push(ch);
                    continue;
                }
                let escape = *chars
                    .get(index)
                    .ok_or_else(|| ExprError::parse("unterminated escape", start))?;
                index += 1;
                match escape {
                    'n' => value.push('\n'),
                    'r' => value.push('\r'),
                    't' => value.push('\t'),
                    'b' => value.push('\u{0008}'),
                    'f' => value.push('\u{000c}'),
                    'v' => value.push('\u{000b}'),
                    '0' => value.push('\0'),
                    '\\' => value.push('\\'),
                    '\'' => value.push('\''),
                    '"' => value.push('"'),
                    'x' => {
                        let digits: String =
                            chars.get(index..index + 2).unwrap_or(&[]).iter().collect();
                        if digits.len() != 2 || !digits.chars().all(|c| hex_value(c).is_some()) {
                            return Err(ExprError::parse("invalid \\x escape", start));
                        }
                        let code = u32::from_str_radix(&digits, 16)
                            .map_err(|_| ExprError::parse("invalid \\x escape", start))?;
                        value.push(char::from_u32(code).unwrap_or('\u{fffd}'));
                        index += 2;
                    }
                    'u' => {
                        let digits: String =
                            chars.get(index..index + 4).unwrap_or(&[]).iter().collect();
                        if digits.len() != 4 || !digits.chars().all(|c| hex_value(c).is_some()) {
                            return Err(ExprError::parse("invalid \\u escape", start));
                        }
                        let code = u32::from_str_radix(&digits, 16)
                            .map_err(|_| ExprError::parse("invalid \\u escape", start))?;
                        value.push(char::from_u32(code).unwrap_or('\u{fffd}'));
                        index += 4;
                    }
                    '\n' => {}
                    other => value.push(other),
                }
            }
            if !closed {
                return Err(ExprError::parse("unterminated string literal", start));
            }
            out.push(Token {
                kind: TokenKind::String(value),
                offset: start,
            });
            continue;
        }
        if ch.is_alphabetic() || ch == '_' || ch == '$' {
            let mut ident = String::new();
            while index < chars.len()
                && (chars[index].is_alphanumeric() || chars[index] == '_' || chars[index] == '$')
            {
                ident.push(chars[index]);
                index += 1;
            }
            out.push(Token {
                kind: TokenKind::Ident(ident),
                offset: start,
            });
            continue;
        }
        const OPERATORS: [&str; 23] = [
            ">>>", "===", "!==", "**=", "&&=", "||=", "<<=", ">>=", "==", "!=", "<=", ">=", "&&",
            "||", "**", "++", "--", "+=", "-=", "*=", "/=", "%=", "??",
        ];
        let mut matched: Option<&str> = None;
        for op in OPERATORS {
            if op.len() <= 4 {
                let candidate: String = chars
                    .get(index..(index + op.len()).min(chars.len()))
                    .unwrap_or(&[])
                    .iter()
                    .collect();
                if candidate == op {
                    matched = Some(op);
                    break;
                }
            }
        }
        if let Some(op) = matched {
            out.push(Token {
                kind: TokenKind::Punct(op.to_string()),
                offset: start,
            });
            index += op.chars().count();
            continue;
        }
        if "{}()[];,.?:".contains(ch) || "+-*/%<>=!&|^~".contains(ch) {
            out.push(Token {
                kind: TokenKind::Punct(ch.to_string()),
                offset: start,
            });
            index += 1;
            continue;
        }
        return Err(ExprError::parse(
            format!("unexpected character `{ch}`"),
            start,
        ));
    }
    Ok(out)
}
