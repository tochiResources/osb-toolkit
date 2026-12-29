//! Lossless `.aep` writer.

use std::io::Write;

use crate::error::{AeError, AeResult};

use super::{AepFile, Body, Chunk};

const MAX_WRITE_DEPTH: usize = 256;

/// Serialise an [`AepFile`]: `RIFX`, the recomputed container size, `Egg!`,
/// the chunks and the trailer. A parsed, unmodified file writes back byte for
/// byte.
pub fn write(file: &AepFile) -> AeResult<Vec<u8>> {
    let mut out = Vec::new();
    if let Some(len) = sequence_len(&file.chunks, 1) {
        if u32::try_from(len.saturating_add(4)).is_err() {
            return Err(AeError::TooLarge);
        }
        if let Some(total) = len
            .checked_add(12)
            .and_then(|n| n.checked_add(file.trailer.len()))
        {
            let _ = out.try_reserve_exact(total);
        }
    }
    out.extend_from_slice(b"RIFX");
    out.extend_from_slice(&[0; 4]);
    out.extend_from_slice(b"Egg!");
    write_sequence(&mut out, &file.chunks, 1)?;
    let size = u32::try_from(out.len().saturating_sub(8)).map_err(|_| AeError::TooLarge)?;
    out[4..8].copy_from_slice(&size.to_be_bytes());
    out.extend_from_slice(&file.trailer);
    Ok(out)
}

/// Stream an [`AepFile`] into `writer` without building the whole file in
/// memory: chunk sizes are computed from the tree up front. Writes the same
/// bytes as [`write`] and returns how many were written. Wrap unbuffered
/// writers (files) in a [`std::io::BufWriter`].
pub fn write_to(file: &AepFile, writer: &mut impl Write) -> AeResult<u64> {
    let len = sequence_len(&file.chunks, 1).ok_or(AeError::TooDeep)?;
    let size = len
        .checked_add(4)
        .and_then(|size| u32::try_from(size).ok())
        .ok_or(AeError::TooLarge)?;
    let mut out = Counted { writer, written: 0 };
    out.put(b"RIFX")?;
    out.put(&size.to_be_bytes())?;
    out.put(b"Egg!")?;
    stream_sequence(&mut out, &file.chunks, 1)?;
    out.put(&file.trailer)?;
    Ok(out.written)
}

/// The byte length [`write`] and [`write_to`] produce for `file`.
pub fn encoded_len(file: &AepFile) -> AeResult<u64> {
    let len = sequence_len(&file.chunks, 1).ok_or(AeError::TooDeep)?;
    Ok((len + 12 + file.trailer.len()) as u64)
}

struct Counted<'a, W: Write> {
    writer: &'a mut W,
    written: u64,
}

impl<W: Write> Counted<'_, W> {
    fn put(&mut self, bytes: &[u8]) -> AeResult<()> {
        self.writer.write_all(bytes).map_err(AeError::IO)?;
        self.written += bytes.len() as u64;
        Ok(())
    }
}

fn body_len(chunk: &Chunk, depth: usize) -> AeResult<usize> {
    let len = match &chunk.body {
        Body::Data(data) => Some(data.len()),
        Body::Chunks(children) => sequence_len(children, depth + 1),
        Body::List { children, .. } => {
            sequence_len(children, depth + 1).and_then(|len| len.checked_add(4))
        }
        Body::OpaqueList { data, .. } => data.len().checked_add(4),
    };
    len.ok_or(AeError::TooDeep)
}

fn stream_sequence<W: Write>(
    out: &mut Counted<'_, W>,
    chunks: &[Chunk],
    depth: usize,
) -> AeResult<()> {
    if depth > MAX_WRITE_DEPTH {
        return Err(AeError::TooDeep);
    }
    let count = chunks.len();
    for (index, chunk) in chunks.iter().enumerate() {
        let len = body_len(chunk, depth)?;
        let size = u32::try_from(len).map_err(|_| AeError::TooLarge)?;
        out.put(&chunk.id)?;
        out.put(&size.to_be_bytes())?;
        match &chunk.body {
            Body::Data(data) => out.put(data)?,
            Body::Chunks(children) => stream_sequence(out, children, depth + 1)?,
            Body::List {
                list_type,
                children,
            } => {
                out.put(list_type)?;
                stream_sequence(out, children, depth + 1)?;
            }
            Body::OpaqueList { list_type, data } => {
                out.put(list_type)?;
                out.put(data)?;
            }
        }
        if len % 2 == 1 {
            match chunk.pad {
                Some(pad) => out.put(&[pad])?,
                None if index + 1 != count => out.put(&[0])?,
                None => {}
            }
        }
    }
    Ok(())
}

/// Encode a `LIST` chunk's children into an opaque list that writes the same
/// bytes, trading the chunk tree's per-chunk overhead for one buffer. Other
/// chunks are returned unchanged.
pub fn compact(chunk: Chunk) -> AeResult<Chunk> {
    let Chunk { id, body, pad } = chunk;
    match body {
        Body::List {
            list_type,
            children,
        } => {
            let mut data = Vec::new();
            if let Some(len) = sequence_len(&children, 2) {
                let _ = data.try_reserve_exact(len);
            }
            write_sequence(&mut data, &children, 2)?;
            drop(children);
            Ok(Chunk {
                id,
                body: Body::OpaqueList { list_type, data },
                pad,
            })
        }
        body => Ok(Chunk { id, body, pad }),
    }
}

fn sequence_len(chunks: &[Chunk], depth: usize) -> Option<usize> {
    if depth > MAX_WRITE_DEPTH {
        return None;
    }
    let count = chunks.len();
    let mut total = 0usize;
    for (index, chunk) in chunks.iter().enumerate() {
        let body_len = match &chunk.body {
            Body::Data(data) => data.len(),
            Body::Chunks(children) => sequence_len(children, depth + 1)?,
            Body::List { children, .. } => sequence_len(children, depth + 1)?.checked_add(4)?,
            Body::OpaqueList { data, .. } => data.len().checked_add(4)?,
        };
        let pad = usize::from(body_len % 2 == 1 && (chunk.pad.is_some() || index + 1 != count));
        total = total
            .checked_add(8)?
            .checked_add(body_len)?
            .checked_add(pad)?;
    }
    Some(total)
}

fn write_sequence(out: &mut Vec<u8>, chunks: &[Chunk], depth: usize) -> AeResult<()> {
    if depth > MAX_WRITE_DEPTH {
        return Err(AeError::TooDeep);
    }
    let count = chunks.len();
    for (index, chunk) in chunks.iter().enumerate() {
        write_chunk(out, chunk, index + 1 == count, depth)?;
    }
    Ok(())
}

fn write_chunk(out: &mut Vec<u8>, chunk: &Chunk, is_last: bool, depth: usize) -> AeResult<()> {
    out.extend_from_slice(&chunk.id);
    let size_at = out.len();
    out.extend_from_slice(&[0; 4]);
    let body_start = out.len();
    match &chunk.body {
        Body::Data(data) => out.extend_from_slice(data),
        Body::Chunks(children) => write_sequence(out, children, depth + 1)?,
        Body::List {
            list_type,
            children,
        } => {
            out.extend_from_slice(list_type);
            write_sequence(out, children, depth + 1)?;
        }
        Body::OpaqueList { list_type, data } => {
            out.extend_from_slice(list_type);
            out.extend_from_slice(data);
        }
    }
    let len = out.len().saturating_sub(body_start);
    let size = u32::try_from(len).map_err(|_| AeError::TooLarge)?;
    out[size_at..size_at + 4].copy_from_slice(&size.to_be_bytes());
    if len % 2 == 1 {
        match chunk.pad {
            Some(pad) => out.push(pad),
            None if !is_last => out.push(0),
            None => {}
        }
    }
    Ok(())
}
