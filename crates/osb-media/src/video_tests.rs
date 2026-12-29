use super::*;
use osb_api::media::{StoryboardVideoRequest, VideoPreset};
use osb_runtime::storyboarding::OsbLayer;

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
fn preview_time_is_absolute_and_ignores_lead_in_and_control_point_offsets() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nAudioLeadIn: 2000\nPreviewTime: 5000\n\n[TimingPoints]\n1277,500,4,1,70,1,0\n\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n";
    let beatmap = osb_runtime::mapset::parse_osu(text).unwrap();
    assert_eq!(beatmap.audio_lead_in, 2000.0);
    assert_eq!(beatmap.timing_points[0].time, 1277.0);
    assert_eq!(beatmap.resolved_preview_time_ms(), Some(5000.0));

    let unset = osb_runtime::mapset::parse_osu(
        "osu file format v4\n\n[General]\nAudioFilename: song.mp3\nPreviewTime: -1\n",
    )
    .unwrap();
    assert_eq!(unset.resolved_preview_time_ms(), None);

    // Pre-v5 beatmaps receive osu!'s +24ms legacy timing offset.
    let legacy = osb_runtime::mapset::parse_osu(
        "osu file format v4\n\n[General]\nAudioFilename: song.mp3\nPreviewTime: 5000\n\n[TimingPoints]\n100,500,4,1,0,70,1,0\n",
    )
    .unwrap();
    assert_eq!(legacy.timing_points[0].time, 124.0);
    assert_eq!(legacy.resolved_preview_time_ms(), Some(5024.0));
    let round_trip = osb_runtime::mapset::export_osu(&legacy);
    assert!(round_trip.contains("PreviewTime: 5000"), "{round_trip}");
    assert!(round_trip.contains("100,500,4,1,0,70,1,0"), "{round_trip}");
}

#[test]
fn defaults_video_preview_exports_to_the_beatmap_preview_time() {
    let beatmap_text = |preview: &str, lead_in: Option<&str>, first_hit: &str| {
        format!(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n{}\nPreviewTime: {preview}\n\n[TimingPoints]\n1277,500,4,1,70,1,0\n\n[HitObjects]\n256,192,{first_hit},1,0,0:0:0:0:\n",
            lead_in
                .map(|value| format!("AudioLeadIn: {value}"))
                .unwrap_or_default()
        )
    };
    let request = |beatmap: &str| StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,10000,1,1\n"
            .to_string(),
        resource_dir: ".".to_string(),
        output: "out.mp4".to_string(),
        beatmap: Some(osb_api::Beatmap::from(
            &osb_runtime::mapset::parse_osu(beatmap).unwrap(),
        )),
        width: 16,
        height: 16,
        fps: Some(10.0),
        ..Default::default()
    };

    // No negative pre-roll: PreviewTime is the absolute audio timestamp, even
    // with a positive AudioLeadIn and a first control point offset.
    let plain = request(&beatmap_text("5000", Some("2000"), "5000"));
    let frames = StoryboardFrames::new(&plain).unwrap();
    assert_eq!(frames.start(), 5.0);
    assert_eq!(frames.audio_start, 5.0);
    assert_eq!(frames.frame_count(), 50);
    let gif_frames = StoryboardFrames::new_without_media(&plain).unwrap();
    assert_eq!(gif_frames.start(), 5.0);
    assert_eq!(gif_frames.frame_count(), 50);

    // AudioLeadIn pushes the timeline pre-roll 1s before zero when it exceeds
    // the first hit time; the local frame start (and audio offset) shifts by
    // the same 1s so audio still starts at the preview position.
    let shifted = request(&beatmap_text("5000", Some("2000"), "1000"));
    let frames = StoryboardFrames::new(&shifted).unwrap();
    assert_eq!(frames.start(), 6.0);
    assert_eq!(frames.audio_start, 5.0);
    assert_eq!(frames.frame_count(), 50);

    // An explicit start overrides the beatmap preview.
    let mut explicit = plain.clone();
    explicit.start = Some(2.0);
    let frames = StoryboardFrames::new(&explicit).unwrap();
    assert_eq!(frames.start(), 2.0);
    assert_eq!(frames.audio_start, 2.0);

    // Without PreviewTime the export starts where osu!'s gameplay clock does:
    // the first object minus max(2000, preempt), here 1000 - 2000 = -1 s.
    let no_preview = request(&beatmap_text("-1", Some("0"), "1000"));
    let frames = StoryboardFrames::new(&no_preview).unwrap();
    assert_eq!(frames.start(), 0.0);
    assert_eq!(frames.audio_start, -1.0);

    // A first object after the 2 s ruleset lead-in needs no pre-roll.
    let late = request(&beatmap_text("-1", None, "3000"));
    let frames = StoryboardFrames::new(&late).unwrap();
    assert_eq!(frames.audio_start, 0.0);

    // At DoubleTime the 2 s lead-in is 2 s of track time: 1000 - 2000 = -1 s
    // of track, -2/3 s of output.
    let mut doubled = no_preview.clone();
    doubled.mods = Some(vec!["DT".to_string()]);
    let frames = StoryboardFrames::new(&doubled).unwrap();
    assert!(
        (frames.audio_start + 1.0).abs() < 1e-9,
        "{}",
        frames.audio_start
    );

    // osu!'s audio offset moves the music, not the visuals: +50 ms plays the
    // track 50 real ms later (at DT, 75 ms of track).
    let mut offset = plain.clone();
    offset.gameplay = Some(osb_api::media_options::GameplayOptions {
        audio_offset: 50.0,
        ..Default::default()
    });
    let frames = StoryboardFrames::new(&offset).unwrap();
    assert_eq!(frames.start(), 5.0);
    assert!(
        (frames.audio_start - 4.95).abs() < 1e-9,
        "{}",
        frames.audio_start
    );
    offset.mods = Some(vec!["DT".to_string()]);
    let frames = StoryboardFrames::new(&offset).unwrap();
    assert!(
        (frames.audio_start - (5.0 - 0.075)).abs() < 1e-9,
        "{}",
        frames.audio_start
    );
}

#[test]
fn fractional_preview_window_does_not_round_up_an_extra_frame() {
    let beatmap = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nPreviewTime: 258653\n\n[TimingPoints]\n1277,500,4,1,70,1,0\n",
    )
    .unwrap();
    let request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,300000,1,1\n"
            .to_string(),
        resource_dir: ".".to_string(),
        output: "frames".to_string(),
        beatmap: Some(osb_api::Beatmap::from(&beatmap)),
        width: 16,
        height: 16,
        fps: Some(24.0),
        end: Some(258653.0 / 1000.0 + 0.5),
        ..Default::default()
    };
    let frames = StoryboardFrames::new_without_media(&request).unwrap();
    assert!((frames.start() - 258.653).abs() < 1e-9);
    assert_eq!(frames.frame_count(), 12);
}

#[test]
fn preview_time_defaults_gif_and_frame_exports_to_the_preview_window() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-preview").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nAudioLeadIn: 0\nPreviewTime: 5000\n\n[TimingPoints]\n1277,500,4,1,70,1,0\n\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let beatmap = osb_api::Beatmap::from(&runtime);
    let gif = directory.join("preview.gif");
    let gif_request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,6000,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: gif.to_string_lossy().into_owned(),
        beatmap: Some(beatmap.clone()),
        width: 16,
        height: 16,
        fps: Some(10.0),
        ..Default::default()
    };
    let info = export_storyboard_gif(&gif_request).unwrap();
    assert!((info.duration - 1.0).abs() < 0.01, "{}", info.duration);
    assert!(gif.exists());

    let frames_dir = directory.join("frames");
    let mut frame_request = gif_request;
    frame_request.output = frames_dir.to_string_lossy().into_owned();
    let result = export_storyboard_frames(&frame_request).unwrap();
    assert_eq!(result.count, 10);
    assert!(frames_dir.join("frame_0000.png").exists());
    assert!(frames_dir.join("frame_0009.png").exists());
    assert!(!frames_dir.join("frame_0010.png").exists());
    let _ = osb_core::io::remove_dir_all(&directory);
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
    // osu! starts the gameplay clock 2 s before the first object (200 ms), so
    // the export runs from -1.8 s to the storyboard's end at 0.5 s.
    assert!((info.duration - 2.3).abs() < 0.2, "{}", info.duration);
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
fn gameplay_exports_include_follow_points_and_auto_cursor() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-follow-points").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("dot.png"))
        .unwrap();
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 4\nOverallDifficulty: 5\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,1000,1,0,0:0:0:0:\n300,100,3000,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let request = |follow_points: bool| StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: "follow-points.mp4".to_string(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        mods: Some(Vec::new()),
        replay_mode: Some(osb_api::media::ReplayMode::Auto),
        hitsounds: Some(false),
        gameplay: Some(osb_api::GameplayOptions {
            elements: osb_api::GameplayElementToggles {
                follow_points,
                ..Default::default()
            },
            ..Default::default()
        }),
        width: 32,
        height: 32,
        fps: Some(10.0),
        start: Some(0.0),
        end: Some(4.0),
        ..Default::default()
    };
    let frames = StoryboardFrames::new_without_media(&request(true)).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        paths.iter().any(|path| path.contains("followpoint")),
        "{paths:?}"
    );
    assert!(
        paths.iter().any(|path| path.contains("cursor")),
        "{paths:?}"
    );
    let frames = StoryboardFrames::new_without_media(&request(false)).unwrap();
    let paths = sprite_paths(&frames);
    assert!(
        !paths.iter().any(|path| path.contains("followpoint")),
        "{paths:?}"
    );
    assert!(
        paths.iter().any(|path| path.contains("hitcircle")),
        "{paths:?}"
    );
    assert!(
        paths.iter().any(|path| path.contains("cursor")),
        "{paths:?}"
    );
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
    assert!(request.hardware_acceleration);
    let default_frames = StoryboardFrames::new(&request).unwrap();
    assert_eq!(
        default_frames.resolution,
        osb_runtime::common::StoryboardField::SIZE_WIDESCREEN
    );
    let expected = osb_gpu::probe(&osb_gpu::GpuOptions::default()).is_some();
    assert_eq!(default_frames.hardware_accelerated(), expected);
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

#[test]
fn gif_and_frame_exports_include_skin_gameplay_on_the_foreground_layer() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-gif-gameplay").unwrap();
    let skin = directory.join("skin");
    std::fs::create_dir_all(&skin).unwrap();
    std::fs::write(skin.join("skin.ini"), "[Colours]\nCombo1: 255, 0, 0\n").unwrap();
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Difficulty]\nApproachRate: 8\nCircleSize: 4\nOverallDifficulty: 7\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n128,96,500,1,0,0:0:0:0:\n256,192,1000,2,0,L|356:192,1,100,0:0:0:0:\n",
    )
    .unwrap();
    let mut request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Overlay,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n".to_string(),
        output: directory.join("frames").to_string_lossy().into_owned(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        skin_path: Some(skin.to_string_lossy().into_owned()),
        mods: Some(Vec::new()),
        hitsounds: Some(false),
        width: 16,
        height: 16,
        fps: Some(5.0),
        start: Some(0.0),
        end: Some(0.4),
        ..Default::default()
    };
    let mut frames = StoryboardFrames::new_without_media(&request).unwrap();
    assert_eq!(frames.frame_count(), 2);
    let foreground = frames.storyboard.layer(OsbLayer::Foreground);
    assert!(
        foreground
            .sprites()
            .iter()
            .any(|sprite| sprite.texture_path.contains("hitcircle")),
        "gameplay should be rendered on the Foreground layer by default"
    );
    assert!(
        foreground.sprites().iter().any(|sprite| {
            sprite.texture_path.contains("hitcircle")
                && sprite.initial_color.r > 0.99
                && sprite.initial_color.g < 0.01
        }),
        "skin combo colour should tint hit circles"
    );
    let overlay = frames.storyboard.layer(OsbLayer::Overlay);
    assert!(
        overlay
            .sprites()
            .iter()
            .all(|sprite| !sprite.texture_path.contains("hitcircle")),
        "gameplay should not be drawn on the Overlay layer by default"
    );

    let result = export_storyboard_frames(&request).unwrap();
    assert_eq!(result.count, 2);
    assert!(directory.join("frames/frame_0000.png").exists());
    assert!(directory.join("frames/frame_0001.png").exists());
    let gif = directory.join("storyboard.gif");
    request.output = gif.to_string_lossy().into_owned();
    let info = export_storyboard_gif(&request).unwrap();
    assert_eq!(info.format, "gif");
    assert_eq!((info.width, info.height), (16, 16));
    assert!(gif.exists());
}

#[test]
fn media_gameplay_options_merge_flat_nested_dim_and_element_toggles() {
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Difficulty]\nApproachRate: 8\nCircleSize: 4\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n128,96,500,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let beatmap = osb_api::Beatmap::from(&runtime);
    let mut request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        output: "out.mp4".to_string(),
        beatmap: Some(beatmap),
        mods: Some(Vec::new()),
        hitsounds: Some(false),
        width: 16,
        height: 16,
        fps: Some(5.0),
        start: Some(0.0),
        end: Some(0.2),
        storyboard_dim: Some(50.0),
        ..Default::default()
    };
    request.gameplay = Some(osb_api::GameplayOptions {
        elements: osb_api::GameplayElementToggles {
            approach_circle: false,
            ..Default::default()
        },
        ..Default::default()
    });
    let mut frames = StoryboardFrames::new_without_media(&request).unwrap();
    let sprites: Vec<_> = frames
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .to_vec();
    assert!(!sprites
        .iter()
        .any(|sprite| sprite.texture_path.contains("approachcircle")));
    let dim = sprites
        .iter()
        .find(|sprite| {
            sprite.initial_color.r == 0.0
                && sprite.initial_color.g == 0.0
                && sprite.initial_color.b == 0.0
        })
        .expect("dim overlay");
    assert!((dim.initial_color.a - 0.5).abs() < 1e-9);

    request.storyboard_dim = None;
    request.gameplay = Some(osb_api::GameplayOptions {
        storyboard_dim: Some(25.0),
        approach_circle: false,
        ..Default::default()
    });
    let mut frames = StoryboardFrames::new_without_media(&request).unwrap();
    let sprites: Vec<_> = frames
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .to_vec();
    assert!(!sprites
        .iter()
        .any(|sprite| sprite.texture_path.contains("approachcircle")));
    let dim = sprites
        .iter()
        .find(|sprite| {
            sprite.initial_color.r == 0.0
                && sprite.initial_color.g == 0.0
                && sprite.initial_color.b == 0.0
        })
        .expect("dim overlay");
    assert!((dim.initial_color.a - 0.25).abs() < 1e-9);
}

#[test]
fn storyboard_frames_prepare_slider_hitsounds_with_ticks() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-slider-hitsounds").unwrap();
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[TimingPoints]\n0,500,4,2,0,80,1,0\n\n[HitObjects]\n200,200,500,2,0,L|400:200,2,280,0|8|0,0:0|2:0:2:50|0:0,0:0:0:0:\n",
    )
    .unwrap();
    let request = StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,400,1,1\n"
            .to_string(),
        output: directory.join("out.mp4").to_string_lossy().into_owned(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        mods: Some(Vec::new()),
        hitobjects: Some(false),
        hitsounds: Some(true),
        skin_hitsounds: Some(true),
        width: 16,
        height: 16,
        fps: Some(5.0),
        start: Some(0.0),
        end: Some(2.5),
        embed_metadata: Some(false),
        embed_thumbnail: Some(false),
        ..Default::default()
    };
    let frames = StoryboardFrames::new(&request).unwrap();
    let track = frames.hitsound_path.as_deref().expect("hitsound track");
    assert!(std::path::Path::new(track).exists(), "{track}");
    let args = frames.ffmpeg_args(&request).join(" ");
    assert!(args.contains(track), "{args}");
    assert!(args.contains("-map 1:a:0"), "{args}");
}

#[test]
fn opacity_options_fade_flattened_storyboard_and_gameplay_composites() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-opacity").unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("red.png"))
        .unwrap();
    image::RgbaImage::from_pixel(8, 8, image::Rgba([0, 0, 255, 255]))
        .save(directory.join("blue.png"))
        .unwrap();
    image::RgbaImage::from_pixel(854, 480, image::Rgba([255, 0, 0, 255]))
        .save(directory.join("redbg.png"))
        .unwrap();

    // Two opaque overlapping storyboard sprites grouped at 50% opacity: the
    // blue sprite must hide the red one inside the group rather than blending
    // with the red's per-sprite fade (which would produce purple).
    let request = |storyboard_opacity: Option<f64>| {
        StoryboardVideoRequest {
        text: "[Events]\nSprite,Foreground,Centre,\"red.png\",4,4\nSprite,Foreground,Centre,\"blue.png\",4,4\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: "opacity.png".to_string(),
        width: 8,
        height: 8,
        resolution_x: Some(8.0),
        resolution_y: Some(8.0),
        fps: Some(10.0),
        start: Some(0.0),
        end: Some(0.1),
        storyboard_opacity,
        ..Default::default()
    }
    };
    let frames = StoryboardFrames::new_without_media(&request(None)).unwrap();
    assert_eq!(&frames.render(0)[0..4], &[0, 0, 255, 255]);
    let frames = StoryboardFrames::new_without_media(&request(Some(0.5))).unwrap();
    assert_eq!(&frames.render(0)[0..4], &[0, 0, 255, 128]);
    let frames = StoryboardFrames::new_without_media(&request(Some(0.0))).unwrap();
    assert_eq!(&frames.render(0)[0..4], &[0, 0, 0, 0]);

    // Gameplay composite opacity blends the whole hit-object group over the
    // storyboard background.
    let runtime = osb_runtime::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 0\nOverallDifficulty: 5\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n256,96,1000,1,0,0:0:0:0:\n",
    )
    .unwrap();
    let gameplay_request = |gameplay_opacity: Option<f64>| StoryboardVideoRequest {
        text: "[Events]\nSprite,Background,TopLeft,\"redbg.png\",0,0\n".to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: "gameplay-opacity.png".to_string(),
        beatmap: Some(osb_api::Beatmap::from(&runtime)),
        mods: Some(Vec::new()),
        replay_mode: Some(osb_api::media::ReplayMode::None),
        hitsounds: Some(false),
        width: 320,
        height: 180,
        fps: Some(10.0),
        start: Some(0.0),
        end: Some(1.1),
        gameplay_opacity,
        ..Default::default()
    };
    let pixel = |frame: &[u8], x: usize, y: usize| -> [u8; 4] {
        let index = (y * 320 + x) * 4;
        [
            frame[index],
            frame[index + 1],
            frame[index + 2],
            frame[index + 3],
        ]
    };
    // Playfield (256, 96) maps to storyboard (320, 152) -> output (160, 57).
    let frames = StoryboardFrames::new_without_media(&gameplay_request(None)).unwrap();
    let opaque = pixel(&frames.render(0), 160, 57);
    assert!(opaque[1] > 150, "{opaque:?}");
    let frames = StoryboardFrames::new_without_media(&gameplay_request(Some(0.5))).unwrap();
    let half = pixel(&frames.render(0), 160, 57);
    assert!(
        half[1] > 30 && half[1] < opaque[1] - 20,
        "{half:?} vs {opaque:?}"
    );
    let frames = StoryboardFrames::new_without_media(&gameplay_request(Some(0.0))).unwrap();
    let transparent = pixel(&frames.render(0), 160, 57);
    assert!(
        transparent[0] > 200 && transparent[1] < 40,
        "{transparent:?}"
    );
    let _ = osb_core::io::remove_dir_all(&directory);
}

fn half_visible_request(
    directory: &std::path::Path,
    output: &std::path::Path,
) -> StoryboardVideoRequest {
    // Large enough to cover the whole field, so every output pixel shows it.
    let dot = directory.join("dot.png");
    image::RgbaImage::from_pixel(900, 500, image::Rgba([0, 200, 100, 255]))
        .save(&dot)
        .unwrap();
    StoryboardVideoRequest {
        // Visible only from 200 ms to 400 ms.
        text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,0,0,0\n F,0,200,400,1,1\n"
            .to_string(),
        resource_dir: directory.to_string_lossy().into_owned(),
        output: output.to_string_lossy().into_owned(),
        width: 16,
        height: 16,
        fps: Some(10.0),
        ..Default::default()
    }
}

#[test]
fn exports_one_gif_and_frame_directory_per_segment() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-segments").unwrap();
    let gif = directory.join("clip.gif");
    let mut request = half_visible_request(&directory, &gif);
    request.segments = Some(vec![
        osb_api::media::ExportSegment {
            start: Some(0.0),
            end: Some(0.2),
            output: None,
        },
        osb_api::media::ExportSegment {
            start: Some(0.2),
            end: Some(0.4),
            output: Some(directory.join("second.gif").to_string_lossy().into_owned()),
        },
    ]);
    let info = export_storyboard_gif(&request).unwrap();
    assert_eq!(info.segments.len(), 2);
    assert!((info.duration - 0.4).abs() < 1e-9, "{}", info.duration);
    assert!(osb_core::io::is_file(directory.join("clip_01.gif")));
    assert!(osb_core::io::is_file(directory.join("second.gif")));
    assert!(!osb_core::io::exists(&gif));
    assert!((info.segments[1].start - 0.2).abs() < 1e-9);
    assert!((info.segments[1].end - 0.4).abs() < 1e-9);
    assert_eq!(info.segments[1].frames, 2);

    let frames_dir = directory.join("frames");
    let mut frames_request = request.clone();
    frames_request.output = frames_dir.to_string_lossy().into_owned();
    frames_request.segments.as_mut().unwrap()[1].output = None;
    let result = export_storyboard_frames(&frames_request).unwrap();
    assert_eq!(result.count, 4);
    assert_eq!(result.segments.len(), 2);
    assert!(osb_core::io::is_file(
        frames_dir.join("segment_01").join("frame_0001.png")
    ));
    assert!(osb_core::io::is_file(
        frames_dir.join("segment_02").join("frame_0001.png")
    ));

    request.segments = Some(vec![osb_api::media::ExportSegment {
        start: Some(0.3),
        end: Some(0.1),
        output: None,
    }]);
    assert!(export_storyboard_gif(&request)
        .unwrap_err()
        .contains("must be after"));
    let _ = osb_core::io::remove_dir_all(&directory);
}

#[test]
fn exports_only_the_frames_at_the_given_times() {
    let directory = osb_core::io::temp_dir_guard("osbtk-media-frame-times").unwrap();
    let frames_dir = directory.join("frames");
    let mut request = half_visible_request(&directory, &frames_dir);
    request.time = Some(0.1);
    request.times = Some(vec![0.3]);
    let result = export_storyboard_frames(&request).unwrap();
    assert_eq!(result.count, 2);
    assert_eq!(result.files.len(), 2);
    let centre_alpha = |path: &str| image::open(path).unwrap().to_rgba8().get_pixel(8, 8).0[3];
    // 100 ms is before the sprite fades in; 300 ms is inside its visible range.
    assert_eq!(centre_alpha(&result.files[0]), 0);
    assert!(centre_alpha(&result.files[1]) > 200);
    assert!(!osb_core::io::exists(frames_dir.join("frame_0002.png")));

    request.segments = Some(vec![osb_api::media::ExportSegment::default()]);
    assert!(export_storyboard_frames(&request)
        .unwrap_err()
        .contains("not both"));
    let mut gif_request = request.clone();
    gif_request.segments = None;
    gif_request.output = directory.join("x.gif").to_string_lossy().into_owned();
    assert!(export_storyboard_gif(&gif_request)
        .unwrap_err()
        .contains("only apply"));
    let _ = osb_core::io::remove_dir_all(&directory);
}

#[test]
fn numbers_segment_files_before_the_extension() {
    use crate::segments::numbered_file;
    assert_eq!(numbered_file("out/preview.mp4", 1, 2), "out/preview_01.mp4");
    assert_eq!(numbered_file(r"C:\a.b\clip", 12, 2), r"C:\a.b\clip_12");
    assert_eq!(numbered_file(".hidden", 3, 3), ".hidden_003");
}
