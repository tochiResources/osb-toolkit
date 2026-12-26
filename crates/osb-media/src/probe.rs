//! Pure-Rust media probing for the containers and codecs `craft-media` reads.
//!
//! The native probe reads the file through `osb_core::io` and inspects it with `craft-media`'s
//! demuxers (ISO BMFF, Matroska/WebM, Ogg) and `craft-audio`'s format probe (WAV, AIFF, FLAC,
//! MP3, ADTS, Ogg, MP4 audio). `ffprobe` remains an explicit fallback when a format is not
//! recognized or the request names a `ffprobePath`.

use osb_api::media::MediaInfo;
use std::io::Cursor;

use craft_audio::{CodecId, Container};

/// Probes `path` with the native container/codec readers.
pub fn probe_path(path: &str) -> Result<MediaInfo, String> {
    let bytes = osb_core::io::read(path).map_err(|error| format!("{path}: {error}"))?;
    let extension = crate::path_extension(path);
    probe_bytes(&bytes, extension)
}

/// Stream metadata read without decoding the audio samples.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct AudioProbeInfo {
    /// The decoded sample rate in hertz.
    pub sample_rate: u32,
    /// The channel count.
    pub channels: u16,
    /// The number of frames (samples per channel).
    pub frames: u64,
}

impl AudioProbeInfo {
    /// Duration in seconds.
    pub fn duration_secs(&self) -> f64 {
        if self.sample_rate == 0 {
            0.0
        } else {
            self.frames as f64 / f64::from(self.sample_rate)
        }
    }
}

/// Reads an audio file's stream metadata through the native decoders.
pub fn audio_probe_path(path: &str) -> Result<AudioProbeInfo, String> {
    let bytes = osb_core::io::read(path).map_err(|error| format!("{path}: {error}"))?;
    let extension = crate::path_extension(path);
    let info = craft_audio::probe(&bytes, extension).map_err(|error| error.to_string())?;
    Ok(AudioProbeInfo {
        sample_rate: info.sample_rate,
        channels: info.channels,
        frames: info.frames,
    })
}

/// Probes `bytes` with the native container/codec readers; `extension` is a hint only.
pub fn probe_bytes(bytes: &[u8], extension: Option<&str>) -> Result<MediaInfo, String> {
    if bytes.is_empty() {
        return Err("empty media file".to_string());
    }
    if let Some(info) = probe_image(bytes)? {
        return Ok(info);
    }
    if bytes.starts_with(&[0x1A, 0x45, 0xDF, 0xA3]) {
        return probe_matroska(bytes);
    }
    if is_isobmff(bytes) {
        return probe_isobmff(bytes);
    }
    if bytes.starts_with(b"OggS") {
        return probe_audio(bytes, extension, "ogg");
    }
    probe_audio(bytes, extension, extension.unwrap_or(""))
}

fn is_isobmff(bytes: &[u8]) -> bool {
    let len = bytes.len();
    (len >= 12 && &bytes[4..8] == b"ftyp")
        || (len >= 8
            && matches!(
                &bytes[4..8],
                b"moov" | b"mdat" | b"wide" | b"free" | b"skip"
            ))
}

fn probe_image(bytes: &[u8]) -> Result<Option<MediaInfo>, String> {
    let Ok(format) = image::guess_format(bytes) else {
        return Ok(None);
    };
    let (format_name, codec) = match format {
        image::ImageFormat::Png => ("png", "png"),
        image::ImageFormat::Jpeg => ("jpeg", "mjpeg"),
        image::ImageFormat::Gif => ("gif", "gif"),
        image::ImageFormat::WebP => ("webp", "webp"),
        image::ImageFormat::Bmp => ("bmp", "bmp"),
        image::ImageFormat::Tiff => ("tiff", "tiff"),
        _ => return Ok(None),
    };
    let reader = image::ImageReader::new(Cursor::new(bytes))
        .with_guessed_format()
        .map_err(|error| format!("image probe: {error}"))?;
    let (width, height) = reader
        .into_dimensions()
        .map_err(|error| format!("image probe: {error}"))?;
    Ok(Some(MediaInfo {
        segments: Vec::new(),
        duration: 0.0,
        width,
        height,
        format: format_name.to_string(),
        video_codec: Some(codec.to_string()),
        audio_codec: None,
    }))
}

fn probe_isobmff(bytes: &[u8]) -> Result<MediaInfo, String> {
    let file = craft_media::isobmff::open(bytes).map_err(|error| error.to_string())?;
    let mut info = MediaInfo {
        segments: Vec::new(),
        duration: if file.timescale > 0 {
            file.duration as f64 / file.timescale as f64
        } else {
            0.0
        },
        width: 0,
        height: 0,
        format: if file.is_quicktime { "mov" } else { "mp4" }.to_string(),
        video_codec: None,
        audio_codec: None,
    };
    for track in &file.tracks {
        let codec = track
            .codec()
            .map(|config| codec_name(config.codec_id()))
            .unwrap_or_else(|| "unknown".to_string());
        match track.kind {
            craft_media::isobmff::TrackKind::Video if info.video_codec.is_none() => {
                info.video_codec = Some(codec);
                info.width = track.width;
                info.height = track.height;
                if info.width == 0 || info.height == 0 {
                    if let Some(video) = track.video() {
                        info.width = u32::from(video.width);
                        info.height = u32::from(video.height);
                    }
                }
            }
            craft_media::isobmff::TrackKind::Audio if info.audio_codec.is_none() => {
                info.audio_codec = Some(codec);
            }
            _ => {}
        }
    }
    Ok(info)
}

fn probe_matroska(bytes: &[u8]) -> Result<MediaInfo, String> {
    let file = craft_media::matroska::open(bytes).map_err(|error| error.to_string())?;
    let mut info = MediaInfo {
        segments: Vec::new(),
        duration: file
            .info
            .duration
            .map(|ticks| ticks * file.info.timestamp_scale as f64 / 1_000_000_000.0)
            .unwrap_or(0.0),
        width: 0,
        height: 0,
        format: if file.doc_type.eq_ignore_ascii_case("webm") {
            "webm".to_string()
        } else {
            "matroska".to_string()
        },
        video_codec: None,
        audio_codec: None,
    };
    for track in &file.tracks {
        let codec = codec_name(track.codec_params().codec);
        match track.kind {
            craft_media::matroska::TrackKind::Video if info.video_codec.is_none() => {
                info.video_codec = Some(codec);
                if let Some(video) = &track.video {
                    info.width = video.pixel_width;
                    info.height = video.pixel_height;
                }
            }
            craft_media::matroska::TrackKind::Audio if info.audio_codec.is_none() => {
                info.audio_codec = Some(codec);
            }
            _ => {}
        }
    }
    Ok(info)
}

fn probe_audio(
    bytes: &[u8],
    extension: Option<&str>,
    fallback_format: &str,
) -> Result<MediaInfo, String> {
    let info = craft_audio::probe(bytes, extension).map_err(|error| error.to_string())?;
    let format = match info.container {
        Container::Wav => "wav",
        Container::Aiff => "aiff",
        Container::Flac => "flac",
        Container::Mp4 => "mp4",
        Container::QuickTime => "mov",
        Container::Matroska => "matroska",
        Container::WebM => "webm",
        Container::Ogg => "ogg",
        Container::Caf => "caf",
        Container::Adts => "aac",
        Container::MpegAudio => "mp3",
        Container::Ac3 => "ac3",
        Container::Avi => "avi",
        Container::Mxf => "mxf",
        Container::MpegTs => "mpegts",
        Container::MpegPs => "mpeg",
        Container::Vmd => "vmd",
        Container::Bink => "bink",
        _ if !fallback_format.is_empty() => fallback_format,
        _ => "unknown",
    };
    Ok(MediaInfo {
        segments: Vec::new(),
        duration: info.duration_secs(),
        width: 0,
        height: 0,
        format: format.to_string(),
        video_codec: None,
        audio_codec: Some(codec_name(info.codec)),
    })
}

fn codec_name(codec: CodecId) -> String {
    match codec {
        CodecId::Pcm => "pcm_s16le",
        CodecId::Adpcm => "adpcm",
        CodecId::ALaw => "pcm_alaw",
        CodecId::MuLaw => "pcm_mulaw",
        CodecId::Flac => "flac",
        CodecId::Alac => "alac",
        CodecId::Aac | CodecId::HeAac => "aac",
        CodecId::Mp1 => "mp1",
        CodecId::Mp2 => "mp2",
        CodecId::Mp3 => "mp3",
        CodecId::Ac3 => "ac3",
        CodecId::Eac3 => "eac3",
        CodecId::Opus => "opus",
        CodecId::Vorbis => "vorbis",
        CodecId::Speex => "speex",
        CodecId::H264 => "h264",
        CodecId::Hevc => "hevc",
        CodecId::Av1 => "av1",
        CodecId::Vp8 => "vp8",
        CodecId::Vp9 => "vp9",
        CodecId::Ffv1 => "ffv1",
        CodecId::ProRes => "prores",
        CodecId::Mjpeg => "mjpeg",
        CodecId::Mpeg2Video => "mpeg2video",
        CodecId::Mpeg4Video => "mpeg4",
        CodecId::Theora => "theora",
        CodecId::Dnxhd => "dnxhd",
        CodecId::Apv => "apv",
        _ => "unknown",
    }
    .to_string()
}

#[cfg(test)]
mod tests {
    use super::*;
    use osb_core::io::TempDir;

    fn temp() -> TempDir {
        osb_core::io::temp_dir_guard("osbtk-native-probe").unwrap()
    }

    #[test]
    fn probes_wav_and_aiff_without_ffprobe() {
        let wav = craft_audio::encode(
            &craft_audio::AudioBuffer::new(48_000, 2, 4_800),
            &craft_audio::EncodeOptions::new(craft_audio::EncodeFormat::Wav),
        )
        .unwrap();
        let info = probe_bytes(&wav, Some("wav")).unwrap();
        assert_eq!(info.format, "wav");
        assert_eq!(info.width, 0);
        assert!((info.duration - 0.1).abs() < 0.001, "{}", info.duration);
        assert_eq!(info.audio_codec.as_deref(), Some("pcm_s16le"));

        let aiff = craft_audio::encode(
            &craft_audio::AudioBuffer::new(44_100, 1, 4_410),
            &craft_audio::EncodeOptions::new(craft_audio::EncodeFormat::Aiff),
        )
        .unwrap();
        let info = probe_bytes(&aiff, Some("aiff")).unwrap();
        assert_eq!(info.format, "aiff");
        assert_eq!(info.audio_codec.as_deref(), Some("pcm_s16le"));
    }

    #[test]
    fn probes_images_without_ffprobe() {
        let directory = temp();
        let path = directory.join("dot.png");
        image::RgbaImage::from_pixel(5, 7, image::Rgba([1, 2, 3, 255]))
            .save(&path)
            .unwrap();
        let info = probe_path(&path.to_string_lossy()).unwrap();
        assert_eq!(
            (info.format.as_str(), info.width, info.height),
            ("png", 5, 7)
        );
    }
}
