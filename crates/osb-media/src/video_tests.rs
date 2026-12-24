use super::*;
use osb_api::media::{StoryboardVideoRequest, VideoPreset};

#[test]
fn exports_a_storyboard_to_video() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir_guard("osbtk-media-video").unwrap();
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
        args.contains("-crf 33 -b:v 0 -preset slow out.webm"),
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
    let directory = osb_core::io::temp_dir_guard("osbtk-media-settings").unwrap();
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
    let directory = osb_core::io::temp_dir_guard("osbtk-media-gif-frames").unwrap();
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
    let directory = osb_core::io::temp_dir_guard("osbtk-media-hitsounds").unwrap();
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
    let directory = osb_core::io::temp_dir_guard("osbtk-media-metadata").unwrap();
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

fn beatmap_request(output: &str) -> StoryboardVideoRequest {
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[TimingPoints]\n0,500,4,1,0,70,1,0\n\n[HitObjects]\n128,96,500,1,0,0:0:0:0:\n256,192,1000,2,0,L|356:192,1,200,0:0:0:0:\n",
    )
    .unwrap();
    StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        output: output.to_string(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        width: 32,
        height: 32,
        fps: Some(10.0),
        ..Default::default()
    }
}

fn sprite_paths(frames: &StoryboardFrames) -> Vec<String> {
    frames
        .storyboard
        .layers()
        .flat_map(|layer| layer.sprites())
        .map(|sprite| sprite.texture_path.clone())
        .collect()
}

#[test]
fn gameplay_exports_include_spinner_sprites_and_mod_effects() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-spinner").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Difficulty]\nApproachRate: 8\nCircleSize: 4\nOverallDifficulty: 7\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n256,192,500,8,0,1500,0:0:0:0:\n",
    )
    .unwrap();
    let mut request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: directory.join("spinner.mp4").to_string_lossy().into_owned(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        width: 32,
        height: 32,
        fps: Some(10.0),
        mods: Some(Vec::new()),
        ..Default::default()
    };
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        paths.iter().any(|path| path.contains("spinner-")),
        "{paths:?}"
    );
    request.mods = Some(vec!["HD".to_string(), "DT".to_string()]);
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        paths.iter().any(|path| path.contains("spinner-")),
        "{paths:?}"
    );
    let _ = osb_core::io::remove_dir_all(&directory);
}

#[test]
fn cinema_is_the_default_mod_and_auto_replay_mode_shows_the_cursor() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-mods").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let mut request = beatmap_request("out.mp4");
    request.resource_dir = directory.to_string_lossy().into_owned();
    // Default: Cinema hides gameplay/auto cursor.
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert_eq!(paths.len(), 1, "{paths:?}");
    // Empty mods shows gameplay hit objects, but no cursor without a replay.
    request.mods = Some(Vec::new());
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert!(paths.len() > 1, "{paths:?}");
    assert!(
        paths.iter().any(|path| path.contains("hitcircle")),
        "{paths:?}"
    );
    assert!(
        !paths.iter().any(|path| path.contains("cursor")),
        "{paths:?}"
    );
    // Explicit auto replay mode generates and draws the cursor.
    request.mods = None;
    request.replay_mode = Some(osb_api::media::ReplayMode::Auto);
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        paths.iter().any(|path| path.contains("cursor")),
        "{paths:?}"
    );
    // Cinema disables the auto cursor even with an explicit replay mode.
    request.mods = Some(vec!["CN".to_string()]);
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert_eq!(paths.len(), 1, "{paths:?}");
    // Flashlight draws its spotlight overlay over the generated replay.
    request.mods = Some(vec!["FL".to_string()]);
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        paths.iter().any(|path| path.contains("flashlight")),
        "{paths:?}"
    );
    // Hidden/Spin In/Grow/Deflate and Traceable alter the gameplay sprites.
    for mods in [vec!["HD"], vec!["SI"], vec!["GR"], vec!["DF"]] {
        request.mods = Some(mods.iter().map(|name| name.to_string()).collect());
        request.replay_mode = Some(osb_api::media::ReplayMode::None);
        let frames = StoryboardFrames::new(&request).unwrap();
        let paths = sprite_paths(&frames);
        assert!(
            paths.iter().any(|path| path.contains("hitcircle")),
            "{mods:?}: {paths:?}"
        );
        // Approach circles are hidden by these mods.
        assert!(
            !paths.iter().any(|path| path.contains("approachcircle")),
            "{mods:?}: {paths:?}"
        );
    }
    request.mods = Some(vec!["TC".to_string()]);
    let frames = StoryboardFrames::new(&request).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        paths.iter().any(|path| path.contains("approachcircle")),
        "{paths:?}"
    );
    assert!(
        !paths.iter().any(|path| path.contains("hitcircle")),
        "{paths:?}"
    );
    // Incompatible mods are rejected.
    request.mods = Some(vec!["RX".to_string(), "AP".to_string()]);
    let error = StoryboardFrames::new(&request).err().unwrap();
    assert!(error.contains("incompatible"), "{error}");
    let _ = osb_core::io::remove_dir_all(&directory);
}

#[test]
fn rate_mods_scale_the_export_timeline_and_audio() {
    let mut request = storyboard("out.mp4");
    request.mods = Some(vec!["DT".to_string()]);
    request.audio_path = Some("song.mp3".to_string());
    let frames = StoryboardFrames::new(&request).unwrap();
    assert_eq!(frames.frame_count(), 4);
    let args = frames.ffmpeg_args(&request).join(" ");
    assert!(args.contains("atempo=1.5"), "{args}");
    assert!(!args.contains("-ss "), "{args}");
    let settings = frames.web_settings(&request).unwrap();
    assert_eq!(settings.audio_rate, 1.5);

    request.mods = Some(vec!["HT".to_string()]);
    let frames = StoryboardFrames::new(&request).unwrap();
    assert_eq!(frames.frame_count(), 7);
    let args = frames.ffmpeg_args(&request).join(" ");
    assert!(args.contains("atempo=0.75"), "{args}");

    request.mods = Some(vec!["NC".to_string()]);
    let frames = StoryboardFrames::new(&request).unwrap();
    let args = frames.ffmpeg_args(&request).join(" ");
    assert!(args.contains("asetrate=66150"), "{args}");
    assert!(frames.web_settings(&request).unwrap().audio_pitch_shift);
}

#[test]
fn keeps_the_video_duration_when_the_soundtrack_is_shorter() {
    if !available() {
        return;
    }
    let directory = osb_core::io::temp_dir_guard("osbtk-media-short-audio").unwrap();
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

fn native_request(
    directory: &Path,
    output: &str,
    codec: Option<osb_api::media::VideoCodec>,
) -> StoryboardVideoRequest {
    StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: directory.join(output).to_string_lossy().into_owned(),
        width: 8,
        height: 8,
        fps: Some(5.0),
        end: Some(0.4),
        codec,
        ..Default::default()
    }
}

#[test]
fn pure_rust_export_covers_mp4_mov_and_webm_codecs() {
    use osb_api::media::VideoCodec;
    let directory = osb_core::io::temp_dir_guard("osbtk-native-codecs").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([200, 40, 20, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let cases = [
        ("h264.mp4", VideoCodec::Libx264, "mp4", "h264"),
        ("hevc.mp4", VideoCodec::Libx265, "mp4", "hevc"),
        ("av1.mp4", VideoCodec::LibaomAv1, "mp4", "av1"),
        ("prores.mov", VideoCodec::ProResKs, "mov", "prores"),
        ("vp9.webm", VideoCodec::LibvpxVp9, "webm", "vp9"),
        ("vp8.webm", VideoCodec::Libvpx, "webm", "vp8"),
        ("av1.webm", VideoCodec::LibaomAv1, "webm", "av1"),
    ];
    for (name, codec, expected_format, expected_codec) in cases {
        let request = native_request(&directory, name, Some(codec));
        assert!(crate::native_video::handles(&request), "{name}");
        let frames = StoryboardFrames::new(&request).unwrap();
        let info = crate::native_video::export(&request, &frames).unwrap();
        assert_eq!(info.format, expected_format, "{name}");
        assert_eq!(info.video_codec.as_deref(), Some(expected_codec), "{name}");
        assert_eq!((info.width, info.height), (8, 8), "{name}");
        let probed = crate::probe_path(&request.output).unwrap();
        assert_eq!(
            probed.video_codec.as_deref(),
            Some(expected_codec),
            "{name}"
        );
        assert!(
            (probed.duration - 0.4).abs() < 0.2,
            "{name}: {}",
            probed.duration
        );
    }
}

#[test]
fn pure_rust_export_embeds_metadata_and_cover_art() {
    use craft_media::isobmff::boxes::{boxes, find};
    let directory = osb_core::io::temp_dir_guard("osbtk-native-metadata").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([10, 20, 30, 255]))
        .save(directory.join("bg.png"))
        .unwrap();
    let audio = directory.join("song.wav");
    let tone = craft_audio::encode(
        &craft_audio::AudioBuffer::new(48_000, 2, 48_000),
        &craft_audio::EncodeOptions::new(craft_audio::EncodeFormat::Wav),
    )
    .unwrap();
    osb_core::io::write(&audio, &tone).unwrap();
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Metadata]\nTitle:Sound\nArtist:Test\nCreator:Mapper\nVersion:v1\nSource:src\nTags:a b\nBeatmapID:12\nBeatmapSetID:34\n\n[Events]\n0,0,\"bg.png\",0,0\n\n[TimingPoints]\n0,500,4,1,0,70,1,0\n\n[HitObjects]\n128,96,500,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let beatmap = osb_api::Beatmap::from(&runtime);
    let mut request = native_request(&directory, "metadata.mp4", None);
    request.beatmap = Some(beatmap.clone());
    request.audio_path = Some(audio.to_string_lossy().into_owned());
    let frames = StoryboardFrames::new(&request).unwrap();
    let thumbnail = osb_core::io::read(frames.thumbnail_path().unwrap()).unwrap();
    let info = crate::native_video::export(&request, &frames).unwrap();
    assert_eq!(info.audio_codec.as_deref(), Some("aac"));
    let bytes = osb_core::io::read(&request.output).unwrap();
    let file = craft_media::isobmff::open(bytes.as_slice()).unwrap();
    assert_eq!(file.metadata.get("\u{00A9}nam"), Some("Sound"));
    assert_eq!(file.metadata.get("\u{00A9}ART"), Some("Test"));
    let moov = boxes(&bytes)
        .map_while(|b| b.ok())
        .find(|b| b.kind == b"moov")
        .unwrap();
    let udta = find(moov.payload, b"udta").unwrap();
    let meta = find(udta, b"meta").unwrap();
    let ilst = find(&meta[4..], b"ilst").unwrap();
    let covr = find(ilst, b"covr").unwrap();
    let data = find(covr, b"data").unwrap();
    assert_eq!(&data[8..], thumbnail.as_slice());

    let mut webm = native_request(&directory, "metadata.webm", None);
    webm.beatmap = Some(beatmap);
    webm.audio_path = Some(audio.to_string_lossy().into_owned());
    let webm_frames = StoryboardFrames::new(&webm).unwrap();
    crate::native_video::export(&webm, &webm_frames).unwrap();
    let bytes = osb_core::io::read(&webm.output).unwrap();
    let file = craft_media::matroska::open(bytes.as_slice()).unwrap();
    assert_eq!(file.info.title.as_deref(), Some("Sound"));
    let tag = &file.tags[0];
    assert!(tag
        .simple
        .iter()
        .any(|t| t.name == "TITLE" && t.string.as_deref() == Some("Sound")));
    assert!(tag
        .simple
        .iter()
        .any(|t| t.name == "ARTIST" && t.string.as_deref() == Some("Test")));
    let attachment = file.attachments.first().unwrap();
    assert_eq!(attachment.name, "cover.png");
    assert_eq!(attachment.media_type, "image/png");
    let start = attachment.data_offset as usize;
    let end = start + attachment.data_size as usize;
    assert_eq!(&bytes[start..end], thumbnail.as_slice());
}

#[test]
fn pure_rust_export_covers_mp4_aac_pcm_and_webm_opus_audio() {
    use osb_api::media::AudioCodec;
    let directory = osb_core::io::temp_dir_guard("osbtk-native-audio").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([0, 180, 80, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let audio_path = directory.join("tone.wav");
    let tone = craft_audio::encode(
        &craft_audio::AudioBuffer::new(48_000, 2, 96_000),
        &craft_audio::EncodeOptions::new(craft_audio::EncodeFormat::Wav),
    )
    .unwrap();
    osb_core::io::write(&audio_path, &tone).unwrap();

    let mut aac = native_request(&directory, "aac.mp4", None);
    aac.audio_path = Some(audio_path.to_string_lossy().into_owned());
    let frames = StoryboardFrames::new(&aac).unwrap();
    let info = crate::native_video::export(&aac, &frames).unwrap();
    assert_eq!(info.audio_codec.as_deref(), Some("aac"));
    let probed = crate::probe_path(&aac.output).unwrap();
    assert_eq!(probed.audio_codec.as_deref(), Some("aac"));

    let mut pcm = native_request(
        &directory,
        "pcm.mov",
        Some(osb_api::media::VideoCodec::ProResKs),
    );
    pcm.audio_path = Some(audio_path.to_string_lossy().into_owned());
    pcm.audio_codec = Some(AudioCodec::Pcm);
    let frames = StoryboardFrames::new(&pcm).unwrap();
    let info = crate::native_video::export(&pcm, &frames).unwrap();
    assert_eq!(info.audio_codec.as_deref(), Some("pcm_s16le"));

    let mut opus = native_request(&directory, "opus.webm", None);
    opus.audio_path = Some(audio_path.to_string_lossy().into_owned());
    let frames = StoryboardFrames::new(&opus).unwrap();
    let info = crate::native_video::export(&opus, &frames).unwrap();
    assert_eq!(info.audio_codec.as_deref(), Some("opus"));
    let probed = crate::probe_path(&opus.output).unwrap();
    assert_eq!(probed.audio_codec.as_deref(), Some("opus"));
}

#[test]
fn storyboard_export_resolves_hardware_acceleration_setting() {
    let directory = osb_core::io::temp_dir_guard("osbtk-native-gpu").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let mut request = native_request(&directory, "gpu.gif", None);
    request.hardware_acceleration = false;
    assert!(!StoryboardFrames::new(&request)
        .unwrap()
        .hardware_accelerated());
    request.hardware_acceleration = true;
    let expected = osb_gpu::probe(&osb_gpu::GpuOptions::default()).is_some();
    assert_eq!(
        StoryboardFrames::new(&request)
            .unwrap()
            .hardware_accelerated(),
        expected
    );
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
