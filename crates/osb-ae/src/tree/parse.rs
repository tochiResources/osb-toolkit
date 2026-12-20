//! `.aep` reader: borrowed parse tree, converted to the owned [`AepFile`] or
//! the flat [`TreeIndex`].

use crate::error::{AeError, AeResult};

use super::{container_end, AepFile, Body, Chunk, Limits, LIST_ID, NESTED_IDS};

pub(super) struct BorrowedFile<'a> {
    pub(super) chunks: Vec<BorrowedChunk<'a>>,
    pub(super) trailer: &'a [u8],
}

pub(super) struct BorrowedChunk<'a> {
    pub(super) id: [u8; 4],
    pub(super) body: BorrowedBody<'a>,
    pub(super) pad: Option<u8>,
}

pub(super) enum BorrowedBody<'a> {
    Data(&'a [u8]),
    Chunks(Vec<BorrowedChunk<'a>>),
    List {
        list_type: [u8; 4],
        children: Vec<BorrowedChunk<'a>>,
    },
    OpaqueList {
        list_type: [u8; 4],
        data: &'a [u8],
    },
}

impl<'a> BorrowedChunk<'a> {
    pub(super) fn children(&self) -> &[BorrowedChunk<'a>] {
        match &self.body {
            BorrowedBody::Chunks(children) | BorrowedBody::List { children, .. } => children,
            _ => &[],
        }
    }
}

/// Parses an `.aep` with the default [`Limits`].
pub fn parse(data: &[u8]) -> AeResult<AepFile> {
    parse_with_limits(data, Limits::default())
}

/// Parses an `.aep` with explicit [`Limits`].
pub fn parse_with_limits(data: &[u8], limits: Limits) -> AeResult<AepFile> {
    let file = parse_borrowed(data, limits)?;
    Ok(AepFile {
        chunks: file.chunks.into_iter().map(owned_chunk).collect(),
        trailer: file.trailer.to_vec(),
    })
}

fn owned_chunk(chunk: BorrowedChunk<'_>) -> Chunk {
    let body = match chunk.body {
        BorrowedBody::Data(data) => Body::Data(data.to_vec()),
        BorrowedBody::Chunks(children) => {
            Body::Chunks(children.into_iter().map(owned_chunk).collect())
        }
        BorrowedBody::List {
            list_type,
            children,
        } => Body::List {
            list_type,
            children: children.into_iter().map(owned_chunk).collect(),
        },
        BorrowedBody::OpaqueList { list_type, data } => Body::OpaqueList {
            list_type,
            data: data.to_vec(),
        },
    };
    Chunk {
        id: chunk.id,
        body,
        pad: chunk.pad,
    }
}

pub(super) fn parse_borrowed(data: &[u8], limits: Limits) -> AeResult<BorrowedFile<'_>> {
    let end = container_end(data)?;
    let mut parser = Parser {
        data,
        limits,
        count: 0,
    };
    let chunks = parser.sequence(12, end, 1)?;
    Ok(BorrowedFile {
        chunks,
        trailer: data.get(end..).unwrap_or(&[]),
    })
}

struct Parser<'a> {
    data: &'a [u8],
    limits: Limits,
    count: usize,
}

impl<'a> Parser<'a> {
    fn sequence(
        &mut self,
        start: usize,
        end: usize,
        depth: usize,
    ) -> AeResult<Vec<BorrowedChunk<'a>>> {
        let capacity = self
            .count_siblings(start, end)
            .min(self.limits.max_chunks.saturating_sub(self.count));
        let mut out = Vec::new();
        let _ = out.try_reserve_exact(capacity);
        let mut pos = start;
        while pos < end {
            let Some(body_start) = pos.checked_add(8).filter(|b| *b <= end) else {
                return Err(AeError::Malformed(format!(
                    "bytes at {pos} are too short for a chunk header"
                )));
            };
            let header = self
                .data
                .get(pos..body_start)
                .ok_or_else(|| AeError::Malformed(format!("short read at {pos}")))?;
            let id = [header[0], header[1], header[2], header[3]];
            let size = u32::from_be_bytes([header[4], header[5], header[6], header[7]]) as usize;
            let available = end - body_start;
            if size > available {
                return Err(AeError::Malformed(format!(
                    "chunk at {pos} declares {size} bytes, only {available} available"
                )));
            }
            self.count = self.count.saturating_add(1);
            if self.count > self.limits.max_chunks {
                return Err(AeError::TooManyChunks);
            }
            let body_end = body_start + size;
            let body = self.body(id, body_start, body_end, depth)?;
            let mut next = body_end;
            let mut pad = None;
            if size % 2 == 1 && next < end {
                pad = self.data.get(next).copied();
                next += 1;
            }
            out.push(BorrowedChunk { id, body, pad });
            pos = next;
        }
        Ok(out)
    }

    fn count_siblings(&self, start: usize, end: usize) -> usize {
        let mut count = 0usize;
        let mut pos = start;
        while let Some(body_start) = pos.checked_add(8).filter(|b| *b <= end) {
            let Some(header) = self.data.get(pos..body_start) else {
                break;
            };
            let size = u32::from_be_bytes([header[4], header[5], header[6], header[7]]) as usize;
            let Some(next) = body_start.checked_add(size).filter(|next| *next <= end) else {
                break;
            };
            count = count.saturating_add(1);
            pos = if size % 2 == 1 && next < end {
                next.saturating_add(1)
            } else {
                next
            };
        }
        count
    }

    fn body(
        &mut self,
        id: [u8; 4],
        start: usize,
        end: usize,
        depth: usize,
    ) -> AeResult<BorrowedBody<'a>> {
        let len = end - start;
        if id == LIST_ID && len >= 4 {
            let list_type = self
                .data
                .get(start..start + 4)
                .map(|slice| [slice[0], slice[1], slice[2], slice[3]])
                .ok_or_else(|| AeError::Malformed(format!("short list type at {start}")))?;
            let opaque_data = self.data.get(start + 4..end).unwrap_or(&[]);
            if depth >= self.limits.max_depth {
                return Ok(BorrowedBody::OpaqueList {
                    list_type,
                    data: opaque_data,
                });
            }
            return match self.sequence(start + 4, end, depth + 1) {
                Ok(children) => Ok(BorrowedBody::List {
                    list_type,
                    children,
                }),
                Err(error) if error.is_structural() => Ok(BorrowedBody::OpaqueList {
                    list_type,
                    data: opaque_data,
                }),
                Err(error) => Err(error),
            };
        }
        if NESTED_IDS.contains(&id) && len >= 8 && depth < self.limits.max_depth {
            match self.sequence(start, end, depth + 1) {
                Ok(children) if !children.is_empty() => {
                    return Ok(BorrowedBody::Chunks(children));
                }
                Ok(_) => {}
                Err(error) if error.is_structural() => {}
                Err(error) => return Err(error),
            }
        }
        Ok(BorrowedBody::Data(self.data.get(start..end).unwrap_or(&[])))
    }
}
