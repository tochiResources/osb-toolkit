//! Flat borrowed index of a chunk tree, for read-only import.

use crate::error::{AeError, AeResult};

use super::parse::{parse_borrowed, BorrowedBody, BorrowedChunk};
use super::{AepFile, Body, Chunk, Limits};

/// What a [`IndexEntry`]'s body is.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum EntryKind {
    /// Opaque bytes.
    Data,
    /// A nested chunk sequence (`tdsn`/`pdnm`/`fnam`).
    Nested,
    /// A parsed `LIST`.
    List,
    /// An opaque `LIST`.
    OpaqueList,
}

/// One entry of a [`TreeIndex`].
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct IndexEntry<'a> {
    /// The four-byte chunk id.
    pub id: [u8; 4],
    /// The list type for parsed or opaque lists, zero otherwise.
    pub list_type: [u8; 4],
    /// The body bytes of a data or opaque list; empty for lists/nested chunks.
    pub data: &'a [u8],
    /// The kind of body.
    pub kind: EntryKind,
    /// The odd-size pad byte, when present.
    pub pad: Option<u8>,
    /// One past the last entry of this chunk's subtree.
    pub end: u32,
    /// Nesting depth (top level is 1).
    pub depth: u16,
}

impl IndexEntry<'_> {
    /// The four-byte id as a string.
    pub fn id_str(&self) -> String {
        String::from_utf8_lossy(&self.id).into_owned()
    }

    /// Whether this is a parsed or opaque `LIST` of the given type.
    pub fn is_list(&self, list_type: &[u8; 4]) -> bool {
        matches!(self.kind, EntryKind::List | EntryKind::OpaqueList) && &self.list_type == list_type
    }
}

/// An index entry before its body bytes are placed in a shared buffer (used by
/// the `.aepx` reader).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct Draft {
    /// Start of the body in the shared buffer.
    pub start: usize,
    /// Length of the body in the shared buffer.
    pub len: usize,
    /// The four-byte chunk id.
    pub id: [u8; 4],
    /// The list type for lists, zero otherwise.
    pub list_type: [u8; 4],
    /// One past the last entry of this chunk's subtree.
    pub end: u32,
    /// The kind of body.
    pub kind: EntryKind,
    /// The odd-size pad byte.
    pub pad: Option<u8>,
    /// Nesting depth (top level is 1).
    pub depth: u16,
}

/// A read-only flat array of every chunk in depth-first order.
#[derive(Debug, Clone)]
pub struct TreeIndex<'a> {
    entries: Vec<IndexEntry<'a>>,
    trailer: &'a [u8],
}

impl<'a> TreeIndex<'a> {
    /// Indexes an `.aep` with the default [`Limits`].
    pub fn parse(data: &'a [u8]) -> AeResult<Self> {
        Self::parse_with_limits(data, Limits::default())
    }

    /// Indexes an `.aep` with explicit [`Limits`].
    pub fn parse_with_limits(data: &'a [u8], limits: Limits) -> AeResult<Self> {
        let file = parse_borrowed(data, limits)?;
        let mut entries = Vec::new();
        let _ = entries.try_reserve_exact(file.chunks.len());
        push_chunks(&file.chunks, 1, &mut entries)?;
        Ok(TreeIndex {
            entries,
            trailer: file.trailer,
        })
    }

    /// Turns decoded drafts (bodies as ranges of `buffer`) into an index that
    /// borrows the buffer and its trailer range.
    pub fn from_drafts(buffer: &'a [u8], drafts: Vec<Draft>, trailer: (usize, usize)) -> Self {
        let slice = |start: usize, len: usize| {
            start
                .checked_add(len)
                .and_then(|end| buffer.get(start..end))
                .unwrap_or(&[])
        };
        let entries = drafts
            .into_iter()
            .map(|draft| IndexEntry {
                id: draft.id,
                list_type: draft.list_type,
                data: slice(draft.start, draft.len),
                kind: draft.kind,
                pad: draft.pad,
                end: draft.end,
                depth: draft.depth,
            })
            .collect();
        let trailer = buffer.get(trailer.0..trailer.1).unwrap_or(&[]);
        TreeIndex { entries, trailer }
    }

    /// Indexes an already parsed tree.
    pub fn from_file(file: &'a AepFile) -> AeResult<Self> {
        fn borrow_chunk<'a>(
            chunk: &'a Chunk,
            depth: u16,
            entries: &mut Vec<IndexEntry<'a>>,
        ) -> AeResult<()> {
            let at = entries.len();
            let at_u32 = u32::try_from(at).map_err(|_| AeError::TooManyChunks)?;
            let (kind, list_type, data): (EntryKind, [u8; 4], &'a [u8]) = match &chunk.body {
                Body::Data(bytes) => (EntryKind::Data, [0; 4], bytes),
                Body::Chunks(_) => (EntryKind::Nested, [0; 4], &[]),
                Body::List { list_type, .. } => (EntryKind::List, *list_type, &[]),
                Body::OpaqueList { list_type, data } => (EntryKind::OpaqueList, *list_type, data),
            };
            entries.push(IndexEntry {
                id: chunk.id,
                list_type,
                data,
                kind,
                pad: chunk.pad,
                end: at_u32 + 1,
                depth,
            });
            for child in chunk.children() {
                borrow_chunk(child, depth.saturating_add(1), entries)?;
            }
            let end = u32::try_from(entries.len()).map_err(|_| AeError::TooManyChunks)?;
            entries[at].end = end;
            Ok(())
        }
        let mut entries = Vec::new();
        for chunk in &file.chunks {
            borrow_chunk(chunk, 1, &mut entries)?;
        }
        Ok(TreeIndex {
            entries,
            trailer: &file.trailer,
        })
    }

    /// Number of chunks in the tree (all depths).
    pub fn len(&self) -> usize {
        self.entries.len()
    }

    /// Whether the container has no chunks.
    pub fn is_empty(&self) -> bool {
        self.entries.is_empty()
    }

    /// Bytes after the declared container end.
    pub fn trailer(&self) -> &'a [u8] {
        self.trailer
    }

    /// Every entry, depth-first.
    pub fn entries(&self) -> &[IndexEntry<'a>] {
        &self.entries
    }

    /// The first top-level chunk with this id.
    pub fn chunk(&self, id: &[u8; 4]) -> Option<&IndexEntry<'a>> {
        self.entries
            .iter()
            .take_while(|entry| entry.depth == 1)
            .find(|entry| &entry.id == id)
    }

    /// The first top-level `LIST` of this type.
    pub fn list(&self, list_type: &[u8; 4]) -> Option<&IndexEntry<'a>> {
        self.entries
            .iter()
            .take_while(|entry| entry.depth == 1)
            .find(|entry| entry.is_list(list_type))
    }

    /// Direct children of the entry at `at`.
    pub fn children(&self, at: usize) -> Vec<&IndexEntry<'a>> {
        let Some(parent) = self.entries.get(at) else {
            return Vec::new();
        };
        let mut out = Vec::new();
        let mut cursor = at + 1;
        let end = parent.end as usize;
        while cursor < end {
            if let Some(child) = self.entries.get(cursor) {
                out.push(child);
                cursor = child.end as usize;
            } else {
                break;
            }
        }
        out
    }

    /// Rebuild the owned chunk tree from the index.
    pub fn to_file(&self) -> AepFile {
        let end = u32::try_from(self.entries.len()).unwrap_or(u32::MAX);
        AepFile {
            chunks: self
                .entries
                .first()
                .map(|_| build_chunks(&self.entries, 0, end))
                .unwrap_or_default(),
            trailer: self.trailer.to_vec(),
        }
    }
}

fn push_chunks<'a>(
    chunks: &[BorrowedChunk<'a>],
    depth: u16,
    out: &mut Vec<IndexEntry<'a>>,
) -> AeResult<()> {
    for chunk in chunks {
        let at = out.len();
        let at_u32 = u32::try_from(at).map_err(|_| AeError::TooManyChunks)?;
        let (kind, list_type, data) = match &chunk.body {
            BorrowedBody::Data(data) => (EntryKind::Data, [0; 4], *data),
            BorrowedBody::Chunks(_) => (EntryKind::Nested, [0; 4], &[][..]),
            BorrowedBody::List { list_type, .. } => (EntryKind::List, *list_type, &[][..]),
            BorrowedBody::OpaqueList { list_type, data } => {
                (EntryKind::OpaqueList, *list_type, *data)
            }
        };
        out.push(IndexEntry {
            id: chunk.id,
            list_type,
            data,
            kind,
            pad: chunk.pad,
            end: at_u32 + 1,
            depth,
        });
        push_chunks(chunk.children(), depth.saturating_add(1), out)?;
        let end = u32::try_from(out.len()).map_err(|_| AeError::TooManyChunks)?;
        out[at].end = end;
    }
    Ok(())
}

fn build_chunks(entries: &[IndexEntry<'_>], start: usize, end: u32) -> Vec<Chunk> {
    let mut out = Vec::new();
    let mut cursor = start;
    let end = end as usize;
    while cursor < end {
        let Some(entry) = entries.get(cursor) else {
            break;
        };
        let children = if matches!(entry.kind, EntryKind::List | EntryKind::Nested) {
            build_chunks(entries, cursor + 1, entry.end)
        } else {
            Vec::new()
        };
        let body = match entry.kind {
            EntryKind::Data => Body::Data(entry.data.to_vec()),
            EntryKind::Nested => Body::Chunks(children),
            EntryKind::List => Body::List {
                list_type: entry.list_type,
                children,
            },
            EntryKind::OpaqueList => Body::OpaqueList {
                list_type: entry.list_type,
                data: entry.data.to_vec(),
            },
        };
        out.push(Chunk {
            id: entry.id,
            body,
            pad: entry.pad,
        });
        cursor = entry.end as usize;
    }
    out
}
