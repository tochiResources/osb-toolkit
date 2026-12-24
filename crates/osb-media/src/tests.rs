use super::*;
use image::GenericImageView as _;

fn work_dir() -> osb_core::io::TempDir {
    osb_core::io::temp_dir_guard("osbtk-media-tests").unwrap()
}

fn make_clip(path: &Path) {
    let status = Command::new("ffmpeg")
        .args([
            "-y",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "testsrc=duration=1:size=64x64:rate=10",
            "-pix_fmt",
            "yuv420p",
            path.to_str().unwrap(),
        ])
        .status()
        .unwrap();
    assert!(status.success(), "failed to synthesize a test clip");
}

#[test]
fn probes_extracts_and_encodes() {
    if !available() {
        return;
    }
    let directory = work_dir();
    let clip = directory.join("clip.mp4");
    make_clip(&clip);

    let info = media_info(clip.to_str().unwrap()).unwrap();
    assert!(info.duration > 0.5);
    assert_eq!(info.width, 64);
    assert_eq!(info.height, 64);

    let frames_dir = directory.join("frames");
    let frames = extract_frames(&ExtractFramesRequest {
        input: clip.to_str().unwrap().to_string(),
        output_dir: frames_dir.to_str().unwrap().to_string(),
        fps: Some(5.0),
        start: None,
        end: None,
        pixel_format: None,
        count: Some(3),
        ..Default::default()
    })
    .unwrap();
    assert_eq!(frames.count, 3);
    assert!(osb_core::io::is_file(frames_dir.join("frame_0000.png")));
    assert!(osb_core::io::is_file(frames_dir.join("frame_0002.png")));

    let output = directory.join("out.mp4");
    let encoded = encode_video(&EncodeVideoRequest {
        input_pattern: format!("{}/frame_%04d.png", frames_dir.to_str().unwrap()),
        output: output.to_str().unwrap().to_string(),
        fps: 5.0,
        codec: None,
        crf: Some(28),
        ..Default::default()
    })
    .unwrap();
    assert_eq!(encoded.width, 64);
}

#[test]
fn extracts_audio_natively_without_ffmpeg() {
    use craft_audio::{AudioBuffer, EncodeFormat, EncodeOptions};
    let directory = work_dir();
    let input = directory.join("tone.wav");
    let output = directory.join("tone.wav");
    let buffer = AudioBuffer {
        sample_rate: 48_000,
        channels: vec![
            (0..4800)
                .map(|index| (index as f32 * 0.05).sin() * 0.25)
                .collect(),
            (0..4800)
                .map(|index| (index as f32 * 0.05).sin() * 0.25)
                .collect(),
        ],
    };
    let source = craft_audio::encode(&buffer, &EncodeOptions::new(EncodeFormat::Wav)).unwrap();
    osb_core::io::write(input.to_str().unwrap(), source).unwrap();

    extract_audio(&ExtractAudioRequest {
        input: input.to_str().unwrap().to_string(),
        output: output.to_str().unwrap().to_string(),
        ffmpeg_path: None,
    })
    .unwrap();
    let info = crate::probe_path(output.to_str().unwrap()).unwrap();
    assert!(info.duration > 0.05);
    assert!(info.audio_codec.is_some());
}

#[test]
fn parses_windows_paths_under_posix_targets() {
    assert_eq!(path_extension(r"D:\songs\mapset\audio.ogg"), Some("ogg"));
    assert_eq!(path_extension("D:/songs/mapset/audio.mp3"), Some("mp3"));
    assert_eq!(path_extension(r"D:\songs\mapset\noextension"), None);
    assert_eq!(
        parent_directory(r"D:\songs\mapset\.aetoosb\ae-audio\Cheer.wav"),
        Some(r"D:\songs\mapset\.aetoosb\ae-audio")
    );
    assert_eq!(
        parent_directory("D:/songs/mapset/.aetoosb/Cheer.wav"),
        Some("D:/songs/mapset/.aetoosb")
    );
    assert_eq!(parent_directory(r"D:\file.wav"), None);
}

fn write_sequence_frames(directory: &Path, count: usize) -> String {
    let frames = directory.join("frames");
    std::fs::create_dir_all(&frames).unwrap();
    for index in 0..count {
        let color = [
            (40 + index * 50) as u8,
            (180 - index * 25) as u8,
            (90 + index * 30) as u8,
            255,
        ];
        image::RgbaImage::from_pixel(32, 24, image::Rgba(color))
            .save(frames.join(format!("frame_{index:04}.png")))
            .unwrap();
    }
    frames.join("frame_%04d.png").to_string_lossy().into_owned()
}

#[test]
fn extracts_frames_natively_from_mp4_without_ffmpeg() {
    let directory = work_dir();
    let pattern = write_sequence_frames(&directory, 4);
    let clip = directory.join("native.mp4");
    encode_video(&EncodeVideoRequest {
        input_pattern: pattern,
        output: clip.to_string_lossy().into_owned(),
        fps: 5.0,
        codec: Some(VideoCodec::Libx264),
        crf: Some(35),
        ..Default::default()
    })
    .unwrap();

    let output_dir = directory.join("extracted");
    let request = ExtractFramesRequest {
        input: clip.to_string_lossy().into_owned(),
        output_dir: output_dir.to_string_lossy().into_owned(),
        fps: Some(2.0),
        end: Some(0.7),
        width: Some(16),
        height: Some(12),
        ..Default::default()
    };
    let result = crate::native_frames::extract(&request).unwrap();
    assert_eq!(result.count, 2);
    assert_eq!(result.pattern, "frame_%04d.png");
    let first = image::open(output_dir.join("frame_0000.png")).unwrap();
    assert_eq!(first.dimensions(), (16, 12));
    assert!(!output_dir.join("frame_0002.png").exists());

    // `start` + `count` limit the output without leaving frame indices other than 0-based.
    let limited_dir = directory.join("limited");
    let result = extract_frames(&ExtractFramesRequest {
        input: clip.to_string_lossy().into_owned(),
        output_dir: limited_dir.to_string_lossy().into_owned(),
        start: Some(0.2),
        count: Some(1),
        ..Default::default()
    })
    .unwrap();
    assert_eq!(result.count, 1);
    assert!(limited_dir.join("frame_0000.png").exists());
    assert!(!limited_dir.join("frame_0001.png").exists());
}

#[test]
fn extracts_frames_natively_from_webm_without_ffmpeg() {
    let directory = work_dir();
    let pattern = write_sequence_frames(&directory, 3);
    let clip = directory.join("native.webm");
    encode_video(&EncodeVideoRequest {
        input_pattern: pattern,
        output: clip.to_string_lossy().into_owned(),
        fps: 5.0,
        codec: Some(VideoCodec::LibvpxVp9),
        crf: Some(40),
        ..Default::default()
    })
    .unwrap();
    let output_dir = directory.join("webm_frames");
    let result = crate::native_frames::extract(&ExtractFramesRequest {
        input: clip.to_string_lossy().into_owned(),
        output_dir: output_dir.to_string_lossy().into_owned(),
        count: Some(2),
        width: Some(20),
        ..Default::default()
    })
    .unwrap();
    assert_eq!(result.count, 2);
    let first = image::open(output_dir.join("frame_0000.png")).unwrap();
    // 32x24 scaled to width 20 -> height 15 rounded to the nearest even (16).
    assert_eq!(first.dimensions(), (20, 16));
}

#[test]
fn encodes_image_sequence_natively_without_ffmpeg() {
    let directory = work_dir();
    let frames = directory.join("frames");
    std::fs::create_dir_all(&frames).unwrap();
    for index in 0..3u8 {
        image::RgbaImage::from_pixel(16, 16, image::Rgba([index * 60, 80, 120, 255]))
            .save(frames.join(format!("frame_{index:04}.png")))
            .unwrap();
    }
    let pattern = frames.join("frame_%04d.png").to_string_lossy().into_owned();
    let output = directory.join("sequence.mp4");
    let request = EncodeVideoRequest {
        input_pattern: pattern,
        output: output.to_string_lossy().into_owned(),
        fps: 5.0,
        codec: Some(VideoCodec::Libx264),
        crf: Some(45),
        pixel_format: None,
        ffmpeg_path: None,
        ffprobe_path: None,
    };
    let info = encode_video(&request).unwrap();
    assert_eq!(info.width, 16);
    assert_eq!(info.height, 16);
    assert_eq!(info.format, "mp4");
    assert!(output.exists());
}

#[test]
fn rejects_missing_files() {
    if !available() {
        return;
    }
    assert!(media_info("does-not-exist.mp4").is_err());
}
