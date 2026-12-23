use super::*;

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
fn rejects_missing_files() {
    if !available() {
        return;
    }
    assert!(media_info("does-not-exist.mp4").is_err());
}
