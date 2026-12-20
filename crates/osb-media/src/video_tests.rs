use super::*;
use osb_api::media::{StoryboardVideoRequest, VideoPreset};

#[test]
fn exports_a_storyboard_to_video() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir().join("osbtk-media-video");
    osb_core::io::create_dir_all(&directory).unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let output = directory.join("storyboard.mp4");
    let info = export_storyboard_video(&StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,500,1,1\n"
            .to_string(),
        resource_dir: directory.to_str().unwrap().to_string(),
        output: output.to_str().unwrap().to_string(),
        audio_path: None,
        width: 32,
        height: 32,
        fps: Some(5.0),
        end: Some(0.4),
        crf: Some(30),
        ..Default::default()
    })
    .unwrap();
    assert_eq!(info.width, 32);
    assert!(output.exists());
}

fn storyboard(output: &str) -> StoryboardVideoRequest {
    StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,500,1,1\n"
            .to_string(),
        output: output.to_string(),
        width: 32,
        height: 32,
        fps: Some(10.0),
        ..Default::default()
    }
}

#[test]
fn builds_ffmpeg_arguments_from_the_settings() {
    let mut request = storyboard("out.webm");
    request.start = Some(0.2);
    request.end = Some(1.0);
    request.audio_path = Some("song.mp3".to_string());
    request.audio_bitrate = Some(96);
    request.crf = Some(33);
    request.preset = Some(VideoPreset::Slow);
    let frames = StoryboardFrames::new(&request).unwrap();
    assert_eq!(frames.frame_count(), 8);
    let args = frames.ffmpeg_args(&request).join(" ");
    // The soundtrack starts where the video does, in the container's codec.
    assert!(args.contains("-ss 0.2 -i song.mp3"), "{args}");
    assert!(args.contains("-c:a libopus -b:a 96k"), "{args}");
    // `.webm` defaults to VP9, which needs `-b:v 0` for constant quality.
    assert!(args.contains("-c:v libvpx-vp9"), "{args}");
    assert!(
        args.contains("-crf 33 -b:v 0 -preset slow -shortest out.webm"),
        "{args}"
    );

    let mut request = storyboard("out.mp4");
    request.codec = Some(VideoCodec::Libx265);
    request.video_bitrate = Some(2500);
    request.audio_path = Some("song.mp3".to_string());
    let args = StoryboardFrames::new(&request)
        .unwrap()
        .ffmpeg_args(&request)
        .join(" ");
    assert!(args.contains("-c:a aac"), "{args}");
    assert!(
        args.contains("-c:v libx265 -pix_fmt yuv420p -b:v 2500k"),
        "{args}"
    );
    assert!(!args.contains("-ss"), "{args}");
}

#[test]
fn defaults_to_the_storyboard_command_range() {
    let request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,500,1500,1,1\n"
            .to_string(),
        output: "x.mp4".to_string(),
        width: 32,
        height: 32,
        fps: Some(10.0),
        ..Default::default()
    };
    let frames = StoryboardFrames::new(&request).unwrap();
    assert_eq!(frames.start(), 0.5);
    assert_eq!(frames.frame_count(), 10);
    let negative = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,-500,500,1,1\n"
            .to_string(),
        ..request.clone()
    };
    let frames = StoryboardFrames::new(&negative).unwrap();
    assert_eq!(frames.start(), 0.0);
    // The -500ms pre-roll is shifted to 0 and the end extended by 500ms.
    assert_eq!(frames.frame_count(), 10);
    let mut clipped = request.clone();
    clipped.start = Some(0.75);
    clipped.end = Some(1.25);
    let frames = StoryboardFrames::new(&clipped).unwrap();
    assert_eq!(frames.start(), 0.75);
    assert_eq!(frames.frame_count(), 5);
}

#[test]
fn maps_the_settings_for_the_browser() {
    let mut request = storyboard("clip.MP4");
    request.video_bitrate = Some(4000);
    request.audio_bitrate = Some(128);
    request.crf = Some(23);
    let settings = StoryboardFrames::new(&request)
        .unwrap()
        .web_settings(&request)
        .unwrap();
    assert_eq!(settings.container, "mp4");
    assert_eq!(settings.video_codec, "avc");
    assert_eq!(settings.audio_codec, "aac");
    assert_eq!(settings.video_bitrate, Some(4_000_000));
    assert_eq!(settings.audio_bitrate, Some(128_000));
    assert_eq!(settings.quantizer, Some(23));

    let request = storyboard("clip.webm");
    let settings = StoryboardFrames::new(&request)
        .unwrap()
        .web_settings(&request)
        .unwrap();
    assert_eq!(
        (settings.video_codec.as_str(), settings.audio_codec.as_str()),
        ("vp9", "opus")
    );

    for (output, codec) in [
        ("clip.webm", Some(VideoCodec::Libx264)),
        ("clip.mp4", Some(VideoCodec::Gif)),
        ("clip.avi", None),
    ] {
        let mut request = storyboard(output);
        request.codec = codec;
        let frames = StoryboardFrames::new(&request).unwrap();
        assert!(frames.web_settings(&request).is_err(), "{output} {codec:?}");
    }
}

#[test]
fn exports_webm_with_a_trimmed_soundtrack() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir().join("osbtk-media-settings");
    osb_core::io::create_dir_all(&directory).unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([0, 128, 255, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let audio = directory.join("tone.wav");
    let status = Command::new(tools::ffmpeg(None).unwrap())
        .args([
            "-y",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "sine=frequency=440:duration=2",
        ])
        .arg(&audio)
        .status()
        .unwrap();
    assert!(status.success());

    let output = directory.join("storyboard.webm");
    let mut request = storyboard(output.to_str().unwrap());
    request.resource_dir = directory.to_str().unwrap().to_string();
    request.audio_path = Some(audio.to_str().unwrap().to_string());
    request.audio_bitrate = Some(64);
    request.start = Some(0.5);
    request.end = Some(1.5);
    request.crf = Some(40);
    request.preset = Some(VideoPreset::Ultrafast);
    let info = export_storyboard_video(&request).unwrap();
    assert_eq!(info.video_codec.as_deref(), Some("vp9"));
    assert_eq!(info.audio_codec.as_deref(), Some("opus"));
    assert!((info.duration - 1.0).abs() < 0.15, "{}", info.duration);
}

#[test]
fn exports_storyboard_gif_and_frames() {
    let directory = osb_core::io::temp_path("osbtk-media-gif-frames");
    osb_core::io::create_dir_all(&directory).unwrap();
    let dot = directory.join("dot.png");
    image::RgbaImage::from_pixel(8, 8, image::Rgba([0, 200, 100, 255]))
        .save(&dot)
        .unwrap();
    let gif = directory.join("storyboard.gif");
    let request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: gif.to_string_lossy().into_owned(),
        width: 16,
        height: 16,
        fps: Some(5.0),
        ..Default::default()
    };
    let info = export_storyboard_gif(&request).unwrap();
    assert_eq!(info.format, "gif");
    assert_eq!((info.width, info.height), (16, 16));
    assert!((info.duration - 0.4).abs() < 0.01, "{}", info.duration);
    let bytes = osb_core::io::read(&gif).unwrap();
    assert!(bytes.starts_with(b"GIF89a") || bytes.starts_with(b"GIF87a"));

    let png_dir = directory.join("png-frames");
    let mut png_request = request.clone();
    png_request.output = png_dir.to_string_lossy().into_owned();
    png_request.format = Some(osb_api::media::FrameImageFormat::Png);
    let result = export_storyboard_frames(&png_request).unwrap();
    assert_eq!(result.count, 2);
    assert_eq!(result.pattern, "frame_%04d.png");
    assert!(osb_core::io::is_file(png_dir.join("frame_0000.png")));
    assert!(osb_core::io::is_file(png_dir.join("frame_0001.png")));

    let jpg_dir = directory.join("jpg-frames");
    let mut jpg_request = request;
    jpg_request.output = jpg_dir.to_string_lossy().into_owned();
    jpg_request.format = Some(osb_api::media::FrameImageFormat::Jpeg);
    jpg_request.jpeg_quality = Some(80);
    let result = export_storyboard_frames(&jpg_request).unwrap();
    assert_eq!(result.count, 2);
    assert_eq!(result.pattern, "frame_%04d.jpg");
    let jpg = osb_core::io::read(jpg_dir.join("frame_0000.jpg")).unwrap();
    assert!(jpg.starts_with(&[0xFF, 0xD8]));
    let _ = osb_core::io::remove_dir_all(&directory);
}

#[test]
fn mixes_beatmap_hitsounds_and_pre_roll_into_a_video() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir().join("osbtk-media-hitsounds");
    osb_core::io::create_dir_all(&directory).unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 255, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let audio = directory.join("song.wav");
    let status = Command::new(tools::ffmpeg(None).unwrap())
        .args([
            "-y",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "sine=frequency=440:duration=1",
        ])
        .arg(&audio)
        .status()
        .unwrap();
    assert!(status.success());
    let runtime = osb_runtime::mapset::parse_osu(
            "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Metadata]\nTitle:Sound\nArtist:Test\n\n[TimingPoints]\n0,500,4,1,0,70,1,0\n\n[HitObjects]\n256,192,200,1,0,0:0:0:0:\n",
        )
        .unwrap();
    let beatmap = osb_api::Beatmap::from(&runtime);
    let output = directory.join("storyboard.mp4");
    let request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,-500,500,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: output.to_string_lossy().into_owned(),
        beatmap: Some(beatmap),
        width: 16,
        height: 16,
        fps: Some(10.0),
        preset: Some(VideoPreset::Ultrafast),
        hitsounds: Some(true),
        ..Default::default()
    };
    let frames = StoryboardFrames::new(&request).unwrap();
    let args = frames.ffmpeg_args(&request).join(" ");
    assert!(args.contains("-filter_complex"), "{args}");
    assert!(args.contains("amix=inputs=2"), "{args}");
    assert_eq!(frames.start(), 0.0);
    drop(frames);
    let info = export_storyboard_video(&request).unwrap();
    assert_eq!(info.audio_codec.as_deref(), Some("aac"));
    assert!((info.duration - 1.0).abs() < 0.2, "{}", info.duration);
}

#[test]
fn embeds_metadata_and_the_background_thumbnail_with_hitsounds() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir().join("osbtk-media-metadata");
    osb_core::io::create_dir_all(&directory).unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([10, 20, 30, 255]))
        .save(directory.join("bg.png"))
        .unwrap();
    let audio = directory.join("song.wav");
    let status = Command::new(tools::ffmpeg(None).unwrap())
        .args([
            "-y",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "sine=frequency=220:duration=1",
        ])
        .arg(&audio)
        .status()
        .unwrap();
    assert!(status.success());
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Metadata]\nTitle:Sound\nArtist:Test\n\n[Events]\n0,0,\"bg.png\",0,0\n\n[TimingPoints]\n0,500,4,1,0,70,1,0\n\n[HitObjects]\n256,192,200,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"bg.png\",320,240\n F,0,0,400,1,1\n".to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: directory.join("out.mp4").to_string_lossy().into_owned(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        audio_path: Some(audio.to_string_lossy().into_owned()),
        hitsounds: Some(true),
        width: 16,
        height: 16,
        fps: Some(5.0),
        end: Some(0.6),
        preset: Some(VideoPreset::Ultrafast),
        ..Default::default()
    };
    let frames = StoryboardFrames::new(&request).unwrap();
    assert!(frames.thumbnail_path().is_some());
    let args = frames.ffmpeg_args(&request).join(" ");
    assert!(args.contains("attached_pic"), "{args}");
    assert!(args.contains("amix=inputs=2"), "{args}");
    assert!(args.contains("-metadata title=Sound"), "{args}");
    drop(frames);
    let info = export_storyboard_video(&request).unwrap();
    assert_eq!(info.audio_codec.as_deref(), Some("aac"));
}

#[test]
fn keeps_the_video_duration_when_the_soundtrack_is_shorter() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir().join("osbtk-media-short-audio");
    osb_core::io::create_dir_all(&directory).unwrap();
    let audio = directory.join("short.wav");
    let status = Command::new(tools::ffmpeg(None).unwrap())
        .args([
            "-y",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "sine=frequency=440:duration=0.5",
        ])
        .arg(&audio)
        .status()
        .unwrap();
    assert!(status.success());
    let output = directory.join("storyboard.mp4");
    let mut request = storyboard(output.to_str().unwrap());
    request.resource_dir = directory.to_str().unwrap().to_string();
    request.audio_path = Some(audio.to_str().unwrap().to_string());
    request.fps = Some(10.0);
    request.end = Some(2.0);
    request.preset = Some(VideoPreset::Ultrafast);
    let info = export_storyboard_video(&request).unwrap();
    assert!((info.duration - 2.0).abs() < 0.2, "{}", info.duration);
}

#[test]
fn says_where_to_get_ffmpeg_when_it_is_missing() {
    let error = export_storyboard_video(&StoryboardVideoRequest {
        ffmpeg_path: Some("Z:/nowhere/ffmpeg.exe".to_string()),
        ..storyboard("x.mp4")
    })
    .unwrap_err();
    assert!(
        error.contains("`ffmpegPath`") && error.contains("Z:/nowhere"),
        "{error}"
    );
    let error = probe(&MediaInfoRequest {
        path: "x.mp4".to_string(),
        ffprobe_path: Some("Z:/nowhere/ffprobe".to_string()),
    })
    .unwrap_err();
    assert!(error.contains("`ffprobePath`"), "{error}");
}
