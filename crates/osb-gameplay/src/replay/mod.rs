//! osu! replay parsing (`.osr`) and autoplay generation.

mod auto;

use std::io::{Cursor, Read};

use osb_runtime::math::Vec2;

use crate::types::replay::{Replay, ReplayButtons, ReplayFrame};

pub use auto::generate_auto_replay;

/// Parses an `.osr` replay from bytes (with no legacy beatmap timing offset).
pub fn parse_replay(bytes: &[u8]) -> Result<Replay, String> {
    parse_replay_with_offset(bytes, 0.0)
}

/// Parses an `.osr` replay, adding `offset_ms` to the frame times (osu! applies
/// `+24ms` to beatmaps older than format version 5).
pub fn parse_replay_with_offset(bytes: &[u8], offset_ms: f64) -> Result<Replay, String> {
    let mut reader = Reader::new(bytes);
    let mode = reader.u8()?;
    let version = reader.i32()?;
    let beatmap_hash = reader.string()?;
    let player = reader.string()?;
    let _replay_md5 = reader.string()?;
    for _ in 0..6 {
        reader.u16()?;
    }
    let total_score = reader.i32()?;
    let _max_combo = reader.u16()?;
    let _perfect = reader.u8()?;
    let mods = reader.i32()?;
    let _hp_graph = reader.string()?;
    let _date = reader.i64()?;
    let compressed = reader.byte_array()?;
    let mut replay = Replay {
        mode,
        version,
        beatmap_hash,
        player,
        mods,
        total_score,
        frames: Vec::new(),
    };
    if compressed.is_empty() {
        return Ok(replay);
    }
    let mut input = Cursor::new(compressed.as_slice());
    let mut output = Vec::new();
    lzma_rs::lzma_decompress(&mut input, &mut output)
        .map_err(|error| format!("failed to decompress replay data: {error}"))?;
    replay.frames = parse_frames(&output, offset_ms)?;
    Ok(replay)
}

/// Reads and parses an `.osr` replay file.
pub fn parse_replay_file(path: impl AsRef<std::path::Path>) -> Result<Replay, String> {
    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    parse_replay(&bytes)
}

/// Parses the legacy comma-separated frame stream (`diff|x|y|buttons,...`).
fn parse_frames(data: &[u8], offset_ms: f64) -> Result<Vec<ReplayFrame>, String> {
    let text = String::from_utf8_lossy(data);
    let mut frames = Vec::new();
    let mut last_time = offset_ms;
    for (index, part) in text.split(',').enumerate() {
        let fields: Vec<&str> = part.split('|').collect();
        if fields.len() < 4 {
            continue;
        }
        if fields[0].trim() == "-12345" {
            continue;
        }
        let diff = parse_f64(fields[0]);
        let x = parse_f64(fields[1]);
        let y = parse_f64(fields[2]);
        let buttons = fields[3].trim().parse::<i32>().unwrap_or(0) as u8;
        last_time += diff;
        if index < 2 && (x - 256.0).abs() < 1e-6 && (y + 500.0).abs() < 1e-6 {
            continue;
        }
        if diff < 0.0 {
            continue;
        }
        frames.push(ReplayFrame {
            time: last_time,
            position: Vec2::new(x, y),
            buttons: ReplayButtons(buttons),
        });
    }
    Ok(frames)
}

fn parse_f64(value: &str) -> f64 {
    value.trim().parse::<f64>().unwrap_or(0.0).clamp(-1e9, 1e9)
}

struct Reader<'a> {
    cursor: Cursor<&'a [u8]>,
}

impl<'a> Reader<'a> {
    fn new(bytes: &'a [u8]) -> Self {
        Reader {
            cursor: Cursor::new(bytes),
        }
    }

    fn read_exact(&mut self, length: usize) -> Result<Vec<u8>, String> {
        let mut buffer = vec![0u8; length];
        self.cursor
            .read_exact(&mut buffer)
            .map_err(|error| format!("truncated replay file: {error}"))?;
        Ok(buffer)
    }

    fn u8(&mut self) -> Result<u8, String> {
        Ok(self.read_exact(1)?[0])
    }

    fn u16(&mut self) -> Result<u16, String> {
        let bytes = self.read_exact(2)?;
        Ok(u16::from_le_bytes([bytes[0], bytes[1]]))
    }

    fn i32(&mut self) -> Result<i32, String> {
        let bytes = self.read_exact(4)?;
        Ok(i32::from_le_bytes([bytes[0], bytes[1], bytes[2], bytes[3]]))
    }

    fn i64(&mut self) -> Result<i64, String> {
        let bytes = self.read_exact(8)?;
        Ok(i64::from_le_bytes([
            bytes[0], bytes[1], bytes[2], bytes[3], bytes[4], bytes[5], bytes[6], bytes[7],
        ]))
    }

    fn byte_array(&mut self) -> Result<Vec<u8>, String> {
        let length = self.i32()?;
        if length <= 0 {
            return Ok(Vec::new());
        }
        self.read_exact(length as usize)
    }

    fn string(&mut self) -> Result<String, String> {
        let marker = self.u8()?;
        if marker == 0 {
            return Ok(String::new());
        }
        let length = if marker == 0x0b {
            self.varint()?
        } else {
            self.varint_with_first(marker)?
        };
        if length <= 0 {
            return Ok(String::new());
        }
        let bytes = self.read_exact(length as usize)?;
        Ok(String::from_utf8_lossy(&bytes).into_owned())
    }

    fn varint(&mut self) -> Result<i32, String> {
        let first = self.u8()?;
        self.varint_with_first(first)
    }

    fn varint_with_first(&mut self, first: u8) -> Result<i32, String> {
        let mut result = (first & 0x7f) as i32;
        let mut shift = 7;
        let mut current = first;
        while current & 0x80 != 0 {
            if shift > 28 {
                return Err("invalid replay string length".to_string());
            }
            current = self.u8()?;
            result |= ((current & 0x7f) as i32) << shift;
            shift += 7;
        }
        Ok(result)
    }
}
