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

/// Serialise into any writer.
pub fn write_to(file: &AepFile, writer: &mut impl Write) -> std::io::Result<()> {
    let bytes = write(file)
        .map_err(|error| std::io::Error::new(std::io::ErrorKind::InvalidData, error.to_string()))?;
    writer.write_all(&bytes)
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
