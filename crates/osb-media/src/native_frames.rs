//! Pure-Rust video frame extraction for `Media.extractFrames`.
//!
//! Demuxes ISO BMFF (MP4/MOV), Matroska/WebM, AVI and MPEG transport/program streams through
//! `craft-media`, decodes video tracks through `craft-video::TrackDecoder`, converts frames to
//! RGBA (BT.601/709/2020 and full/limited range, 8/10/16-bit, gray, RGB and alpha planes) and
//! writes `frame_%04d.png` files. Container/codec combinations the native path does not cover
//! fall back to `ffmpeg` in [`crate::extract_frames`].

use std::collections::HashMap;
use std::path::Path;

use craft_media::avi::{AviFile, StreamKind as AviStreamKind};
use craft_media::isobmff::{Mp4File, TrackKind as Mp4TrackKind};
use craft_media::matroska::{MkvFile, TrackKind as MkvTrackKind};
use craft_media::mpegts::{File as TsFile, Kind as TsKind};
use craft_media::{avi, isobmff, matroska, mpegts, CodecParams};
use craft_video::frame::{ColorFamily, Plane, Samples, VideoFrame};
use craft_video::TrackDecoder;
use image::codecs::png::PngEncoder;
use image::{ImageEncoder, RgbaImage};
use osb_api::media::{ExtractFramesRequest, FrameResult};

/// A video sample/access unit in decode order.
struct PacketInfo {
    /// Container sample index (same as the packet list position).
    index: usize,
    /// Raw timestamp passed to the decoder (container timebase).
    pts: i64,
    /// Presentation time in seconds (edit list and timebase applied).
    time: f64,
    /// Random-access sample.
    key: bool,
    /// ISO BMFF sample description index; 0/1 elsewhere.
    description: u32,
}

// One per opened file, so the larger container variants cost nothing.
#[allow(clippy::large_enum_variant)]
enum SourceKind {
    Mp4 {
        file: Mp4File,
        track: usize,
        timescale: f64,
        edit_offset: i64,
    },
    Mkv {
        file: MkvFile,
        track: usize,
        timebase: f64,
    },
    Avi {
        file: AviFile,
        stream: usize,
        scale: f64,
        rate: f64,
    },
    Ts {
        file: TsFile,
        stream: usize,
    },
}

struct TrackSource {
    kind: SourceKind,
    packets: Vec<PacketInfo>,
    sync: Vec<usize>,
}

fn open_source(bytes: &[u8]) -> Result<SourceKind, String> {
    if bytes.len() >= 12
        && (&bytes[4..8] == b"ftyp"
            || matches!(
                &bytes[4..8],
                b"moov" | b"mdat" | b"wide" | b"free" | b"skip"
            ))
    {
        let file = isobmff::open(bytes).map_err(|error| format!("mp4: {error}"))?;
        let track = file
            .tracks
            .iter()
            .enumerate()
            .filter(|(_, track)| track.kind == Mp4TrackKind::Video && !track.samples.is_empty())
            .min_by_key(|(_, track)| !track.enabled)
            .map(|(index, _)| index)
            .ok_or_else(|| "mp4: no video track".to_string())?;
        let info = &file.tracks[track];
        return Ok(SourceKind::Mp4 {
            timescale: if info.timescale == 0 {
                1.0
            } else {
                info.timescale as f64
            },
            edit_offset: info.edit_offset,
            track,
            file,
        });
    }
    if bytes.starts_with(&[0x1A, 0x45, 0xDF, 0xA3]) {
        let file = matroska::open(bytes).map_err(|error| format!("matroska: {error}"))?;
        let track = file
            .tracks
            .iter()
            .enumerate()
            .filter(|(_, track)| track.kind == MkvTrackKind::Video && !track.samples.is_empty())
            .min_by_key(|(_, track)| !track.default)
            .map(|(index, _)| index)
            .ok_or_else(|| "matroska: no video track".to_string())?;
        let (num, den) = file.tracks[track].timebase;
        return Ok(SourceKind::Mkv {
            timebase: if den == 0 {
                0.0
            } else {
                num as f64 / den as f64
            },
            track,
            file,
        });
    }
    if avi::sniff(bytes) {
        let file = avi::open(bytes).map_err(|error| format!("avi: {error}"))?;
        let stream = file
            .streams
            .iter()
            .enumerate()
            .find(|(_, stream)| stream.kind == AviStreamKind::Video && !stream.chunks.is_empty())
            .map(|(index, _)| index)
            .ok_or_else(|| "avi: no video stream".to_string())?;
        let info = &file.streams[stream];
        let rate = if info.rate == 0 {
            if file.header.micro_sec_per_frame > 0 {
                1_000_000.0 / file.header.micro_sec_per_frame as f64
            } else {
                25.0
            }
        } else {
            info.rate as f64
        };
        let scale = if info.scale == 0 {
            1.0
        } else {
            info.scale as f64
        };
        // `rate / scale` frames per second; `scale / rate` seconds per frame.
        return Ok(SourceKind::Avi {
            scale,
            rate,
            stream,
            file,
        });
    }
    if mpegts::sniff(bytes).is_some() {
        let file = mpegts::open(bytes).map_err(|error| format!("mpeg: {error}"))?;
        let stream = file
            .find(TsKind::Video, |_| true)
            .ok_or_else(|| "mpeg: no video stream".to_string())?;
        return Ok(SourceKind::Ts { file, stream });
    }
    Err("unsupported container for native frame extraction".to_string())
}

impl TrackSource {
    fn open(bytes: &[u8]) -> Result<Self, String> {
        let kind = open_source(bytes)?;
        let mut packets = Vec::new();
        let mut sync = Vec::new();
        match &kind {
            SourceKind::Mp4 {
                file,
                track,
                timescale,
                edit_offset,
            } => {
                let info = &file.tracks[*track];
                for (index, sample) in info.samples.iter().enumerate() {
                    let time = (sample.pts.saturating_add(*edit_offset)) as f64 / *timescale;
                    let key = sample.is_sync;
                    packets.push(PacketInfo {
                        index,
                        pts: sample.pts,
                        time,
                        key,
                        description: sample.description_index,
                    });
                    if key {
                        sync.push(index);
                    }
                }
            }
            SourceKind::Mkv {
                file,
                track,
                timebase,
            } => {
                let info = &file.tracks[*track];
                for (index, sample) in info.samples.iter().enumerate() {
                    let time = sample.pts as f64 * *timebase;
                    let key = sample.keyframe;
                    packets.push(PacketInfo {
                        index,
                        pts: sample.pts,
                        time,
                        key,
                        description: 1,
                    });
                    if key {
                        sync.push(index);
                    }
                }
            }
            SourceKind::Avi {
                file,
                stream,
                scale,
                rate,
            } => {
                let info = &file.streams[*stream];
                for (index, chunk) in info.chunks.iter().enumerate() {
                    let key = if info.keyframes_known {
                        chunk.key
                    } else {
                        true
                    };
                    packets.push(PacketInfo {
                        index,
                        pts: index as i64,
                        time: index as f64 * *scale / *rate,
                        key,
                        description: 1,
                    });
                }
                if info.keyframes_known {
                    sync = packets
                        .iter()
                        .filter(|packet| packet.key)
                        .map(|packet| packet.index)
                        .collect();
                }
                if sync.is_empty() {
                    // AVI keys unknown: decode from the beginning when seeking.
                    sync.push(0);
                }
            }
            SourceKind::Ts { file, stream } => {
                let info = &file.streams[*stream];
                let mut fallback = 0i64;
                for (index, unit) in info.units.iter().enumerate() {
                    let pts = match unit.pts {
                        Some(pts) => {
                            fallback = pts;
                            pts
                        }
                        None => {
                            fallback = fallback.saturating_add(3_000);
                            fallback
                        }
                    };
                    let key = unit.key;
                    packets.push(PacketInfo {
                        index,
                        pts,
                        time: pts as f64 / 90_000.0,
                        key,
                        description: 1,
                    });
                    if key {
                        sync.push(index);
                    }
                }
                if sync.is_empty() && !packets.is_empty() {
                    sync.push(0);
                }
            }
        }
        if packets.is_empty() {
            return Err("video track has no samples".to_string());
        }
        Ok(Self {
            kind,
            packets,
            sync,
        })
    }

    fn sync_before(&self, index: usize) -> usize {
        match self.sync.binary_search(&index) {
            Ok(position) => self.sync[position],
            Err(0) => 0,
            Err(position) => self.sync[position - 1],
        }
    }

    fn params(&self, description: u32) -> CodecParams {
        match &self.kind {
            SourceKind::Mp4 { file, track, .. } => {
                file.tracks[*track].codec_params_for(description.max(1))
            }
            SourceKind::Mkv { file, track, .. } => file.tracks[*track].codec_params(),
            SourceKind::Avi { file, stream, .. } => file.streams[*stream].codec_params(),
            SourceKind::Ts { file, stream } => file.streams[*stream].codec_params(),
        }
    }

    fn read(&self, bytes: &[u8], packet: &PacketInfo) -> Result<Vec<u8>, String> {
        match &self.kind {
            SourceKind::Mp4 { file, track, .. } => file
                .read_sample(bytes, *track, packet.index)
                .map_err(|error| format!("mp4 sample {}: {error}", packet.index)),
            SourceKind::Mkv { file, track, .. } => file
                .read_sample(bytes, *track, packet.index)
                .map_err(|error| format!("matroska sample {}: {error}", packet.index)),
            SourceKind::Avi { file, stream, .. } => file
                .read_chunk(bytes, *stream, packet.index)
                .map_err(|error| format!("avi chunk {}: {error}", packet.index)),
            SourceKind::Ts { file, stream } => file
                .read_unit(bytes, *stream, packet.index)
                .map_err(|error| format!("mpeg unit {}: {error}", packet.index)),
        }
    }

    fn time_of_pts(&self, pts: i64) -> f64 {
        match &self.kind {
            SourceKind::Mp4 {
                timescale,
                edit_offset,
                ..
            } => (pts.saturating_add(*edit_offset)) as f64 / *timescale,
            SourceKind::Mkv { timebase, .. } => pts as f64 * *timebase,
            SourceKind::Avi { scale, rate, .. } => pts as f64 * *scale / *rate,
            SourceKind::Ts { .. } => pts as f64 / 90_000.0,
        }
    }
}

/// Extracts frames using the native demuxers/decoders.
pub(crate) fn extract(request: &ExtractFramesRequest) -> Result<FrameResult, String> {
    let input = request.input.trim();
    if input.is_empty() {
        return Err("Media.extractFrames: input path is empty".to_string());
    }
    let output_dir = request.output_dir.trim();
    let output_dir = if output_dir.is_empty() {
        "."
    } else {
        output_dir
    };
    osb_core::io::create_dir_all(output_dir).map_err(|error| error.to_string())?;
    let bytes = osb_core::io::read(input).map_err(|error| format!("{input}: {error}"))?;
    if bytes.is_empty() {
        return Err(format!("{input}: empty media file"));
    }
    let source = TrackSource::open(&bytes)?;
    let start = request.start.unwrap_or(0.0);
    let start = if start.is_finite() {
        start.max(0.0)
    } else {
        0.0
    };
    let end = request.end.filter(|end| end.is_finite() && *end > start);
    let count = request.count;
    if count == Some(0) {
        return Ok(FrameResult {
            segments: Vec::new(),
            files: Vec::new(),
            count: 0,
            output_dir: request.output_dir.clone(),
            pattern: "frame_%04d.png".to_string(),
        });
    }
    let start_index = if start <= 0.0 {
        0
    } else {
        let first = source
            .packets
            .iter()
            .position(|packet| packet.time + 1e-9 >= start)
            .unwrap_or(0);
        source.sync_before(first)
    };

    let mut writer = FrameWriter {
        output_dir,
        width: request.width.filter(|width| *width > 0),
        height: request.height.filter(|height| *height > 0),
        target_fps: request.fps.filter(|fps| fps.is_finite() && *fps > 0.0),
        start,
        end,
        limit: count,
        written: 0,
        period: None,
        next_tick: 0.0,
        pending: None,
        dimensions: None,
    };
    if let Some(fps) = writer.target_fps {
        writer.period = Some(1.0 / fps);
    }

    // Prefer the Rust decoder for the track; unsupported codecs/configurations bubble up so the
    // caller can fall back to the host ffmpeg when present.
    let mut decoders: HashMap<u32, TrackDecoder> = HashMap::new();
    let total = source.packets.len();
    for position in start_index..total {
        if writer.done() {
            break;
        }
        let packet = &source.packets[position];
        if let std::collections::hash_map::Entry::Vacant(slot) = decoders.entry(packet.description)
        {
            let params = source.params(packet.description);
            let decoder = TrackDecoder::new(&params).map_err(|error| {
                format!(
                    "{input}: native decoder for {}: {error}",
                    params.codec.name()
                )
            })?;
            slot.insert(decoder);
        }
        let data = source.read(&bytes, packet)?;
        let decoder = decoders
            .get_mut(&packet.description)
            .ok_or_else(|| "missing decoder".to_string())?;
        let frames = decoder
            .decode(&data, packet.pts)
            .map_err(|error| format!("{input}: native decode: {error}"))?;
        for frame in frames {
            let pts = frame.pts.unwrap_or(packet.pts);
            writer.push(source.time_of_pts(pts), &frame)?;
            if writer.done() {
                break;
            }
        }
        if writer.done() {
            break;
        }
        if let Some(limit) = end {
            // Frames are emitted in presentation order; once past the range we are done.
            if packet.time > limit + 1.0 {
                break;
            }
        }
        let _ = position;
    }
    if !writer.done() {
        for decoder in decoders.values_mut() {
            let frames = decoder
                .flush()
                .map_err(|error| format!("{input}: native decode flush: {error}"))?;
            for frame in frames {
                let pts = frame.pts.unwrap_or(0);
                writer.push(source.time_of_pts(pts), &frame)?;
                if writer.done() {
                    break;
                }
            }
            if writer.done() {
                break;
            }
        }
    }
    writer.finish()?;
    Ok(FrameResult {
        segments: Vec::new(),
        files: Vec::new(),
        count: writer.written,
        output_dir: request.output_dir.clone(),
        pattern: "frame_%04d.png".to_string(),
    })
}

struct FrameWriter<'a> {
    output_dir: &'a str,
    width: Option<u32>,
    height: Option<u32>,
    target_fps: Option<f64>,
    start: f64,
    end: Option<f64>,
    limit: Option<u32>,
    written: u32,
    period: Option<f64>,
    next_tick: f64,
    pending: Option<(f64, Vec<u8>)>,
    dimensions: Option<(u32, u32)>,
}

impl FrameWriter<'_> {
    fn done(&self) -> bool {
        self.limit.is_some_and(|limit| self.written >= limit)
    }

    fn push(&mut self, time: f64, frame: &VideoFrame) -> Result<(), String> {
        if self.done() {
            return Ok(());
        }
        if time + 1e-6 < self.start {
            return Ok(());
        }
        if let Some(end) = self.end {
            if time >= end - 1e-9 {
                return Ok(());
            }
        }
        let rel = (time - self.start).max(0.0);
        let (width, height, pixels) = self.render(frame)?;
        match self.period {
            None => self.write_pixels(width, height, &pixels)?,
            Some(period) => {
                if let Some((previous_time, previous_pixels)) = self.pending.take() {
                    while self.next_tick <= rel + 1e-9 {
                        let use_previous =
                            (self.next_tick - previous_time).abs() <= (rel - self.next_tick).abs();
                        if use_previous {
                            let (w, h) = self.dimensions.unwrap_or((width, height));
                            self.write_pixels(w, h, &previous_pixels)?;
                        } else {
                            self.write_pixels(width, height, &pixels)?;
                        }
                        if self.done() {
                            return Ok(());
                        }
                        self.next_tick += period;
                    }
                    self.pending = Some((rel, pixels));
                } else {
                    self.pending = Some((rel, pixels));
                }
            }
        }
        Ok(())
    }

    fn finish(&mut self) -> Result<(), String> {
        if let (Some(period), Some((last_time, pixels))) = (self.period, self.pending.take()) {
            let (width, height) = self.dimensions.unwrap_or((0, 0));
            while self.next_tick <= last_time + 1e-9 {
                self.write_pixels(width, height, &pixels)?;
                if self.done() {
                    break;
                }
                self.next_tick += period;
            }
        }
        Ok(())
    }

    fn render(&mut self, frame: &VideoFrame) -> Result<(u32, u32, Vec<u8>), String> {
        let width = frame.width();
        let height = frame.height();
        if width == 0 || height == 0 {
            return Err("video frame has no pixels".to_string());
        }
        let source = frame_to_rgba(frame);
        let target = scale_dimensions(width, height, self.width, self.height);
        if target == (width, height) {
            self.dimensions = Some(target);
            return Ok((width, height, source));
        }
        let image = RgbaImage::from_raw(width, height, source)
            .ok_or_else(|| "video frame has the wrong RGBA size".to_string())?;
        let resized = image::imageops::resize(
            &image,
            target.0,
            target.1,
            image::imageops::FilterType::CatmullRom,
        );
        self.dimensions = Some(target);
        Ok((target.0, target.1, resized.into_raw()))
    }

    fn write_pixels(&mut self, width: u32, height: u32, pixels: &[u8]) -> Result<(), String> {
        if self.done() {
            return Ok(());
        }
        let mut png = Vec::new();
        PngEncoder::new(&mut png)
            .write_image(pixels, width, height, image::ExtendedColorType::Rgba8)
            .map_err(|error| format!("png: {error}"))?;
        let path = Path::new(self.output_dir).join(format!("frame_{:04}.png", self.written));
        osb_core::io::write(&path, &png).map_err(|error| error.to_string())?;
        self.written = self.written.saturating_add(1);
        Ok(())
    }
}

fn scale_dimensions(
    width: u32,
    height: u32,
    target_width: Option<u32>,
    target_height: Option<u32>,
) -> (u32, u32) {
    match (target_width, target_height) {
        (Some(w), Some(h)) => (w.max(1), h.max(1)),
        (Some(w), None) => {
            let h = (height as f64 * w as f64 / width as f64).round().max(1.0) as u32;
            (w.max(1), even_dimension(h))
        }
        (None, Some(h)) => {
            let w = (width as f64 * h as f64 / height as f64).round().max(1.0) as u32;
            (even_dimension(w), h.max(1))
        }
        (None, None) => (width, height),
    }
}

fn even_dimension(value: u32) -> u32 {
    let rounded = value.div_ceil(2) * 2;
    rounded.max(2)
}

enum Row<'a> {
    U8(&'a [u8]),
    U16(&'a [u16]),
    Empty,
}

impl Row<'_> {
    fn get(&self, x: usize) -> u32 {
        match self {
            Row::U8(row) => row.get(x).copied().unwrap_or(0) as u32,
            Row::U16(row) => row.get(x).copied().unwrap_or(0) as u32,
            Row::Empty => 0,
        }
    }
}

fn plane_row(plane: &Plane, y: u32) -> Row<'_> {
    match plane.samples() {
        Samples::U8(_) => plane.row_u8(y).map_or(Row::Empty, Row::U8),
        Samples::U16(_) => plane.row_u16(y).map_or(Row::Empty, Row::U16),
    }
}

fn normalize(value: u32, bit_depth: u8) -> f32 {
    let depth = bit_depth.clamp(1, 16);
    let maximum = ((1u32 << depth) - 1) as f32;
    value as f32 / maximum
}

fn to_byte(value: f32) -> u8 {
    (value * 255.0).round().clamp(0.0, 255.0) as u8
}

fn matrix_coefficients(matrix: u8) -> (f32, f32) {
    match matrix {
        1 => (0.2126, 0.0722),      // BT.709
        4 => (0.30, 0.11),          // FCC
        5 | 6 => (0.299, 0.114),    // BT.470BG / SMPTE 170M
        7 => (0.212, 0.087),        // SMPTE 240M
        9 | 10 => (0.2627, 0.0593), // BT.2020
        _ => (0.299, 0.114),        // unspecified: BT.601
    }
}

fn frame_to_rgba(frame: &VideoFrame) -> Vec<u8> {
    let width = frame.width() as usize;
    let height = frame.height() as usize;
    let mut out = vec![0u8; width * height * 4];
    if width == 0 || height == 0 {
        return out;
    }
    let planes = frame.planes();
    let family = frame.family();
    let full_range = frame.color.full_range;
    let (kr, kb) = matrix_coefficients(frame.color.matrix);
    let kg = 1.0 - kr - kb;
    let subsampling = frame.subsampling();
    match family {
        ColorFamily::Rgb => {
            if planes.len() >= 3 {
                let (r_plane, g_plane, b_plane) = (&planes[0], &planes[1], &planes[2]);
                for y in 0..height {
                    let r = plane_row(r_plane, y as u32);
                    let g = plane_row(g_plane, y as u32);
                    let b = plane_row(b_plane, y as u32);
                    for x in 0..width {
                        let i = (y * width + x) * 4;
                        let normalize_rgb = |value: u32, depth: u8| {
                            let unit = normalize(value, depth);
                            if full_range {
                                unit
                            } else {
                                ((unit - 16.0 / 255.0) * (255.0 / 219.0)).clamp(0.0, 1.0)
                            }
                        };
                        out[i] = to_byte(normalize_rgb(r.get(x), r_plane.bit_depth()));
                        out[i + 1] = to_byte(normalize_rgb(g.get(x), g_plane.bit_depth()));
                        out[i + 2] = to_byte(normalize_rgb(b.get(x), b_plane.bit_depth()));
                        out[i + 3] = 255;
                    }
                }
            }
        }
        ColorFamily::Gray => {
            if let Some(y_plane) = planes.first() {
                for y in 0..height {
                    let row = plane_row(y_plane, y as u32);
                    for x in 0..width {
                        let unit = normalize(row.get(x), y_plane.bit_depth());
                        let luma = if full_range {
                            unit
                        } else {
                            ((unit - 16.0 / 255.0) * (255.0 / 219.0)).clamp(0.0, 1.0)
                        };
                        let value = to_byte(luma);
                        let i = (y * width + x) * 4;
                        out[i] = value;
                        out[i + 1] = value;
                        out[i + 2] = value;
                        out[i + 3] = 255;
                    }
                }
            }
        }
        ColorFamily::YCbCr => {
            if planes.len() >= 3 {
                let (y_plane, cb_plane, cr_plane) = (&planes[0], &planes[1], &planes[2]);
                for y in 0..height {
                    let y_row = plane_row(y_plane, y as u32);
                    let cy = y as u32 >> subsampling.y.min(3);
                    let cb_row = plane_row(cb_plane, cy);
                    let cr_row = plane_row(cr_plane, cy);
                    for x in 0..width {
                        let cx = x as u32 >> subsampling.x.min(3);
                        let y_unit = normalize(y_row.get(x), y_plane.bit_depth());
                        let cb_unit = normalize(cb_row.get(cx as usize), cb_plane.bit_depth());
                        let cr_unit = normalize(cr_row.get(cx as usize), cr_plane.bit_depth());
                        let (luma, cb, cr) = if full_range {
                            (y_unit, cb_unit - 0.5, cr_unit - 0.5)
                        } else {
                            (
                                (y_unit - 16.0 / 255.0) * (255.0 / 219.0),
                                (cb_unit - 128.0 / 255.0) * (255.0 / 224.0),
                                (cr_unit - 128.0 / 255.0) * (255.0 / 224.0),
                            )
                        };
                        let red = luma + 2.0 * (1.0 - kr) * cr;
                        let blue = luma + 2.0 * (1.0 - kb) * cb;
                        let green = luma
                            - (2.0 * (1.0 - kb) * kb / kg) * cb
                            - (2.0 * (1.0 - kr) * kr / kg) * cr;
                        let i = (y * width + x) * 4;
                        out[i] = to_byte(red);
                        out[i + 1] = to_byte(green);
                        out[i + 2] = to_byte(blue);
                        out[i + 3] = 255;
                    }
                }
            }
        }
    }
    if let Some(alpha) = frame.alpha() {
        for y in 0..height {
            let row = plane_row(alpha, y as u32);
            for x in 0..width {
                let value = to_byte(normalize(row.get(x), alpha.bit_depth()));
                out[(y * width + x) * 4 + 3] = value;
            }
        }
    }
    out
}

#[cfg(test)]
mod tests {
    use super::*;
    use craft_video::frame::{ColorTags, Subsampling, VideoFrame};

    fn frame(
        width: u32,
        height: u32,
        family: ColorFamily,
        sub: Subsampling,
        planes: Vec<Plane>,
    ) -> VideoFrame {
        VideoFrame::new(width, height, family, sub, planes, None).unwrap()
    }

    #[test]
    fn converts_rgb_gray_and_alpha_frames() {
        let rgb = frame(
            2,
            1,
            ColorFamily::Rgb,
            Subsampling::S444,
            vec![
                Plane::packed(2, 1, 8, Samples::U8(vec![255, 0])).unwrap(),
                Plane::packed(2, 1, 8, Samples::U8(vec![128, 255])).unwrap(),
                Plane::packed(2, 1, 8, Samples::U8(vec![0, 64])).unwrap(),
            ],
        );
        assert_eq!(frame_to_rgba(&rgb), vec![255, 128, 0, 255, 0, 255, 64, 255]);

        let gray = frame(
            2,
            1,
            ColorFamily::Gray,
            Subsampling::S444,
            vec![Plane::packed(2, 1, 8, Samples::U8(vec![255, 16])).unwrap()],
        );
        assert_eq!(frame_to_rgba(&gray), vec![255, 255, 255, 255, 0, 0, 0, 255]);

        let mut alpha = frame(
            1,
            1,
            ColorFamily::Rgb,
            Subsampling::S444,
            vec![
                Plane::packed(1, 1, 8, Samples::U8(vec![10])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![20])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![30])).unwrap(),
            ],
        );
        alpha = VideoFrame::new(
            1,
            1,
            ColorFamily::Rgb,
            Subsampling::S444,
            alpha.planes().to_vec(),
            Some(Plane::packed(1, 1, 8, Samples::U8(vec![128])).unwrap()),
        )
        .unwrap();
        assert_eq!(frame_to_rgba(&alpha), vec![10, 20, 30, 128]);
    }

    #[test]
    fn converts_limited_and_full_range_ycbcr() {
        let mut black = frame(
            2,
            2,
            ColorFamily::YCbCr,
            Subsampling::S420,
            vec![
                Plane::packed(2, 2, 8, Samples::U8(vec![16; 4])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![128])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![128])).unwrap(),
            ],
        );
        black.color = ColorTags {
            matrix: 1,
            full_range: false,
            ..ColorTags::UNSPECIFIED
        };
        assert_eq!(frame_to_rgba(&black), [0, 0, 0, 255].repeat(4));

        let mut white = VideoFrame::new(
            2,
            2,
            ColorFamily::YCbCr,
            Subsampling::S420,
            vec![
                Plane::packed(2, 2, 8, Samples::U8(vec![235; 4])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![128])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![128])).unwrap(),
            ],
            None,
        )
        .unwrap();
        white.color = ColorTags {
            matrix: 1,
            full_range: false,
            ..ColorTags::UNSPECIFIED
        };
        assert_eq!(frame_to_rgba(&white), [255, 255, 255, 255].repeat(4));

        let mut red = frame(
            2,
            2,
            ColorFamily::YCbCr,
            Subsampling::S420,
            vec![
                Plane::packed(2, 2, 8, Samples::U8(vec![63; 4])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![102])).unwrap(),
                Plane::packed(1, 1, 8, Samples::U8(vec![240])).unwrap(),
            ],
        );
        red.color = ColorTags {
            matrix: 1,
            full_range: false,
            ..ColorTags::UNSPECIFIED
        };
        let rgba = frame_to_rgba(&red);
        assert!(rgba[0] > 245 && rgba[1] < 10 && rgba[2] < 10, "{rgba:?}");
    }
}
