//! Lossless RIFX chunk tree, writer and flat index for After Effects
//! `.aep` files.
//!
//! The reader keeps odd-body pad bytes, opaque `LIST` bodies (such as
//! `LIST btdk`) and the bytes after the declared container end (the XMP
//! trailer), so [`write`] reproduces a parsed file byte for byte. Input sizes
//! are checked before allocation and nesting is bounded by [`Limits`].
//!
//! The compact tree and bounds follow the behaviour of craft-libs' `craft-aep`
//! container reader/writer (MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`).

use crate::error::{AeError, AeResult};
use crate::rifx::{self, Block, Data, List};
use std::borrow::Cow;

mod index;
mod parse;
mod write;

pub use index::{Draft, EntryKind, IndexEntry, TreeIndex};
pub use parse::{parse, parse_with_limits};
pub use write::{compact, encoded_len, write, write_to};

/// The `LIST` chunk id.
pub const LIST_ID: [u8; 4] = *b"LIST";

/// Non-`LIST` chunk ids whose body may itself be a chunk sequence (they carry
/// a wrapped `Utf8` chunk).
pub const NESTED_IDS: [[u8; 4]; 3] = [*b"tdsn", *b"pdnm", *b"fnam"];

/// Bounds for hostile input.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct Limits {
    /// Deepest list nesting that is parsed (the top level is depth 1). Lists
    /// deeper than this are kept as [`Body::OpaqueList`].
    pub max_depth: usize,
    /// Most chunks a file may contain before parsing fails.
    pub max_chunks: usize,
}

impl Default for Limits {
    fn default() -> Self {
        Limits {
            max_depth: 64,
            max_chunks: 10_000_000,
        }
    }
}

/// The body of a [`Chunk`].
#[derive(Debug, Clone, PartialEq, Eq)]
pub enum Body {
    /// Opaque chunk bytes.
    Data(Vec<u8>),
    /// A non-`LIST` chunk whose body is a chunk sequence (`tdsn`/`pdnm`/`fnam`).
    Chunks(Vec<Chunk>),
    /// A `LIST`: a four-byte list type followed by child chunks.
    List {
        /// The list type (`Egg!`, `Fold`, `Pin `, ...).
        list_type: [u8; 4],
        /// The child chunks.
        children: Vec<Chunk>,
    },
    /// A `LIST` whose body is not a well-formed chunk sequence, or was nested
    /// deeper than [`Limits::max_depth`]; kept as bytes after the list type.
    OpaqueList {
        /// The list type.
        list_type: [u8; 4],
        /// The raw bytes after the list type.
        data: Vec<u8>,
    },
}

/// One chunk: a four-byte id, its body and the optional odd-size pad byte.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Chunk {
    /// The stored four-byte id (case and trailing spaces matter).
    pub id: [u8; 4],
    /// The chunk body.
    pub body: Body,
    /// The pad byte after an odd-sized body when one is present.
    pub pad: Option<u8>,
}

impl Chunk {
    /// A data chunk with the pad byte its length needs.
    pub fn data(id: [u8; 4], data: impl Into<Vec<u8>>) -> Chunk {
        let data = data.into();
        let pad = (data.len() % 2 == 1).then_some(0);
        Chunk {
            id,
            body: Body::Data(data),
            pad,
        }
    }

    /// A `LIST` chunk.
    pub fn list(list_type: [u8; 4], children: Vec<Chunk>) -> Chunk {
        Chunk {
            id: LIST_ID,
            body: Body::List {
                list_type,
                children,
            },
            pad: None,
        }
    }

    /// The raw bytes of a data chunk, or the bytes after a list type of an
    /// opaque list.
    pub fn bytes(&self) -> Option<&[u8]> {
        match &self.body {
            Body::Data(data) => Some(data),
            Body::OpaqueList { data, .. } => Some(data),
            _ => None,
        }
    }

    /// The child chunks of a list or nested chunk.
    pub fn children(&self) -> &[Chunk] {
        match &self.body {
            Body::Chunks(children) | Body::List { children, .. } => children,
            _ => &[],
        }
    }

    /// The list type of a parsed or opaque `LIST`.
    pub fn list_type(&self) -> Option<[u8; 4]> {
        match &self.body {
            Body::List { list_type, .. } | Body::OpaqueList { list_type, .. } => Some(*list_type),
            _ => None,
        }
    }

    /// The four-byte id as a string (lossy for non-ASCII bytes).
    pub fn id_str(&self) -> String {
        String::from_utf8_lossy(&self.id).into_owned()
    }

    /// Decode the body as text, unwrapping an embedded `Utf8` header when
    /// present (matching [`Block::text`]).
    pub fn text(&self) -> String {
        match &self.body {
            Body::Data(data) => rifx::block_text(data),
            Body::Chunks(children) => children.first().map(Chunk::text).unwrap_or_default(),
            _ => String::new(),
        }
    }

    /// Convert to the legacy tree type used by the normalized project parser.
    /// A legacy view of this chunk that borrows its bytes (only bodies that
    /// must be re-encoded are copied).
    pub(crate) fn to_legacy_block(&self) -> Block<'_> {
        let id = match std::str::from_utf8(&self.id) {
            Ok(id) => Cow::Borrowed(id),
            Err(_) => Cow::Owned(self.id_str()),
        };
        match &self.body {
            Body::Data(data) => Block {
                id,
                size: data.len() as u32,
                data: Data::Bytes(Cow::Borrowed(data)),
            },
            Body::Chunks(children) => {
                let mut bytes = Vec::new();
                for child in children {
                    write_legacy_chunk(&mut bytes, child);
                }
                Block {
                    id,
                    size: bytes.len() as u32,
                    data: Data::Bytes(Cow::Owned(bytes)),
                }
            }
            Body::List {
                list_type,
                children,
            } => Block {
                id: Cow::Borrowed("LIST"),
                size: 0,
                data: Data::List(List {
                    identifier: String::from_utf8_lossy(list_type),
                    blocks: children.iter().map(Chunk::to_legacy_block).collect(),
                }),
            },
            Body::OpaqueList { list_type, data } => Block {
                id: Cow::Borrowed("LIST"),
                size: 0,
                data: Data::List(List {
                    identifier: String::from_utf8_lossy(list_type),
                    blocks: vec![Block {
                        id: Cow::Borrowed("ANON"),
                        size: data.len() as u32,
                        data: Data::Bytes(Cow::Borrowed(data)),
                    }],
                }),
            },
        }
    }
}

fn write_legacy_chunk(out: &mut Vec<u8>, chunk: &Chunk) {
    out.extend_from_slice(&chunk.id);
    let body_start = out.len() + 4;
    out.extend_from_slice(&[0; 4]);
    match &chunk.body {
        Body::Data(data) => out.extend_from_slice(data),
        Body::Chunks(children) => {
            for child in children {
                write_legacy_chunk(out, child);
            }
        }
        Body::List {
            list_type,
            children,
        } => {
            out.extend_from_slice(list_type);
            for child in children {
                write_legacy_chunk(out, child);
            }
        }
        Body::OpaqueList { list_type, data } => {
            out.extend_from_slice(list_type);
            out.extend_from_slice(data);
        }
    }
    let len = (out.len() - body_start) as u32;
    out[body_start - 4..body_start].copy_from_slice(&len.to_be_bytes());
    if let Some(pad) = chunk.pad {
        out.push(pad);
    }
}

/// A parsed `.aep`: its top-level chunks and the bytes after the declared
/// container end (usually an XMP packet).
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct AepFile {
    /// The top-level chunks (`nhed`, `Fold`, ...).
    pub chunks: Vec<Chunk>,
    /// The bytes after the declared RIFX container.
    pub trailer: Vec<u8>,
}

impl AepFile {
    /// The first top-level chunk with this id.
    pub fn chunk(&self, id: &[u8; 4]) -> Option<&Chunk> {
        self.chunks.iter().find(|chunk| &chunk.id == id)
    }

    /// The first top-level `LIST` of this type.
    pub fn list(&self, list_type: &[u8; 4]) -> Option<&Chunk> {
        self.chunks
            .iter()
            .find(|chunk| chunk.list_type() == Some(*list_type))
    }

    /// The XMP packet in the trailer, when present.
    pub fn xmp(&self) -> Option<&[u8]> {
        let start = find_bytes(&self.trailer, b"<?xpacket begin")?;
        let rest = self.trailer.get(start..)?;
        let end = find_bytes(rest, b"<?xpacket end")?;
        let tail = rest.get(end..)?;
        let close = find_bytes(tail, b"?>")?;
        rest.get(..end.checked_add(close)?.checked_add(2)?)
    }

    /// Iterate all chunks depth-first with their depth (top level is 1).
    pub fn walk(&self) -> Vec<(usize, &Chunk)> {
        let mut out = Vec::new();
        fn push<'a>(chunks: &'a [Chunk], depth: usize, out: &mut Vec<(usize, &'a Chunk)>) {
            for chunk in chunks {
                out.push((depth, chunk));
                push(chunk.children(), depth + 1, out);
            }
        }
        push(&self.chunks, 1, &mut out);
        out
    }

    /// Convert to the legacy list tree consumed by the project parser.
    pub(crate) fn to_legacy_list(&self) -> List<'_> {
        List {
            identifier: Cow::Borrowed("Egg!"),
            blocks: self.chunks.iter().map(Chunk::to_legacy_block).collect(),
        }
    }
}

fn find_bytes(haystack: &[u8], needle: &[u8]) -> Option<usize> {
    if needle.is_empty() {
        return Some(0);
    }
    haystack
        .windows(needle.len())
        .position(|window| window == needle)
}

/// Validate the `RIFX`/`Egg!` header and return the container end and trailer
/// slice start (the declared size includes the four-byte form type).
#[cfg(test)]
mod tests;

pub(crate) fn container_end(data: &[u8]) -> AeResult<usize> {
    if data.get(..4) != Some(b"RIFX") {
        return Err(AeError::NotRifx);
    }
    let Some(size_bytes) = data.get(4..8) else {
        return Err(AeError::NotRifx);
    };
    let declared =
        u32::from_be_bytes([size_bytes[0], size_bytes[1], size_bytes[2], size_bytes[3]]) as u64;
    let form = data.get(8..12).ok_or(AeError::NotRifx)?;
    if form != b"Egg!" {
        return Err(AeError::BadFormType([form[0], form[1], form[2], form[3]]));
    }
    let available = (data.len() as u64).saturating_sub(8);
    if declared < 4 || declared > available {
        return Err(AeError::Truncated {
            declared,
            available,
        });
    }
    let end = usize::try_from(declared)
        .map_err(|_| AeError::TooLarge)?
        .checked_add(8)
        .ok_or(AeError::TooLarge)?;
    Ok(end)
}
