use osb_runtime::animations::OsbEasing;
use osb_runtime::diagnostics::{diagnose_osb_text, diagnose_storyboard, summarize};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::optimize::export_osb;
use osb_runtime::storyboarding::{
    import_osb, OsbLayer, OsbLoopType, OsbOrigin, ParameterType, Storyboard,
};

#[test]
fn rich_storyboard_exports_cleanly_and_stably() {
    let mut sb = Storyboard::new();

    // Background with slow zoom/fade and color.
    let bg = sb.create_sprite(OsbLayer::Background, "sb/bg.png", OsbOrigin::Centre);
    let bg_sprite = sb.sprite_mut(bg);
    bg_sprite.move_(
        0.0,
        60000.0,
        Vec2::new(320.0, 240.0),
        Vec2::new(320.0, 240.0),
        OsbEasing::None,
    );
    bg_sprite.scale(0.0, 60000.0, 1.0, 1.1, OsbEasing::OutSine);
    bg_sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::OutQuad);
    bg_sprite.color(
        0.0,
        5000.0,
        Color4::new(1.0, 1.0, 1.0, 1.0),
        Color4::new(0.5, 0.5, 1.0, 1.0),
        OsbEasing::InOutQuad,
    );

    // Spectrum: 64 bars on Foreground with loops, scale/color/fade, triggers and additive.
    for i in 0..16 {
        let x = 40.0 + i as f64 * 15.0;
        let handle = sb.create_sprite(OsbLayer::Foreground, "sb/bar.png", OsbOrigin::BottomCentre);
        let s = sb.sprite_mut(handle);
        s.initial_position = Vec2::new(x, 430.0);
        s.scale_vec(
            0.0,
            5000.0,
            Vec2::new(0.0, 0.1),
            Vec2::new(0.0, 1.0),
            OsbEasing::OutQuart,
        );
        s.rotate(
            0.0,
            5000.0,
            0.0,
            std::f64::consts::TAU,
            OsbEasing::InOutCubic,
        );
        s.color_hsb(
            0.0,
            5000.0,
            Color4::new(1.0, 0.0, 0.0, 1.0),
            Color4::new(0.0, 0.0, 1.0, 1.0),
            OsbEasing::InOutSine,
        );
        s.parameter(
            0.0,
            1000.0,
            ParameterType::Additive,
            0.0,
            1.0,
            OsbEasing::OutQuad,
        );
        s.parameter(
            0.0,
            1000.0,
            ParameterType::FlipHorizontal,
            0.0,
            1.0,
            OsbEasing::OutQuad,
        );
        s.parameter(
            0.0,
            1000.0,
            ParameterType::FlipVertical,
            0.0,
            1.0,
            OsbEasing::OutQuad,
        );
        s.move_x(0.0, 2500.0, x, x + 3.0, OsbEasing::InOutQuad);
        s.move_y(0.0, 2500.0, 430.0, 420.0, OsbEasing::OutQuad);
        s.start_loop_group(3000.0, 2);
        s.fade(0.0, 250.0, 0.2, 1.0, OsbEasing::OutQuad);
        s.fade(250.0, 500.0, 1.0, 0.2, OsbEasing::InQuad);
        s.scale_vec(
            0.0,
            500.0,
            Vec2::new(0.5, 0.5),
            Vec2::new(1.5, 1.5),
            OsbEasing::OutQuad,
        );
        s.end_group();
        s.start_trigger_group("Passing", 1000.0, 2000.0, 1);
        s.fade(0.0, 100.0, 1.0, 0.0, OsbEasing::None);
        s.end_group();
    }

    // Particles: many sprites with independent motion, animation and triggers.
    for i in 0..12 {
        let handle = sb.create_animation(
            OsbLayer::Pass,
            "sb/particle.png",
            4,
            50.0,
            OsbLoopType::LoopForever,
            OsbOrigin::Centre,
            Vec2::new(100.0 + i as f64 * 25.0, 200.0),
        );
        let s = sb.sprite_mut(handle);
        s.move_(
            0.0,
            4000.0,
            Vec2::new(100.0 + i as f64 * 25.0, 240.0),
            Vec2::new(100.0 + i as f64 * 25.0 + (i as f64 % 2.0) * 20.0, 0.0),
            OsbEasing::OutExpo,
        );
        s.scale(0.0, 4000.0, 1.0, 0.0, OsbEasing::InCirc);
        s.fade(0.0, 4000.0, 1.0, 0.0, OsbEasing::OutQuad);
        s.rotate(0.0, 4000.0, 0.0, 2.0, OsbEasing::InSine);
    }

    // Lyrics: named layer with text sprites, fade/slide/scale.
    for (i, line) in ["hello", "world"].iter().enumerate() {
        let handle = sb.create_sprite_at(
            "Lyrics",
            format!("sb/{line}.png"),
            OsbOrigin::Centre,
            Vec2::new(320.0, 200.0 + i as f64 * 40.0),
        );
        let s = sb.sprite_mut(handle);
        s.initial_opacity = 0.0;
        s.scale_vec(
            0.0,
            80.0,
            Vec2::new(0.8, 0.8),
            Vec2::new(1.0, 1.0),
            OsbEasing::OutBack,
        );
        s.fade(0.0, 500.0, 0.0, 1.0, OsbEasing::OutQuad);
        s.fade(1500.0, 2000.0, 1.0, 0.0, OsbEasing::InQuad);
        s.move_y(0.0, 2000.0, 240.0, 200.0, OsbEasing::OutSine);
    }

    // Nested group and sample.
    let root_handle = sb.layer_handle(OsbLayer::Foreground);
    let seg = sb.create_group(root_handle);
    let sh = sb.create_sprite_at(seg, "sb/seg.png", OsbOrigin::TopLeft, Vec2::new(10.0, 10.0));
    let seg_sprite = sb.sprite_mut(sh);
    seg_sprite.anchor(
        0.0,
        1000.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(20.0, 10.0),
        OsbEasing::OutQuad,
    );
    seg_sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
    sb.layer("Pass")
        .create_sample("audio/hit.wav", 1500.0, 80.0);

    let text = export_osb(&sb);
    assert!(text.contains("Sprite,Foreground"), "{text}");
    assert!(text.contains("sb/hello.png"), "{text}");
    assert!(text.contains("Animation,Pass"), "{text}");
    assert!(text.contains("Sample,1500,Pass"), "{text}");
    assert!(text.contains("L,3000,2"), "{text}");
    assert!(text.contains("T,Passing,1000,2000,1"), "{text}");
    assert!(text.contains("P,4,0,1000,A"), "{text}");
    assert!(text.contains("P,4,0,1000,H"), "{text}");
    assert!(text.contains("P,4,0,1000,V"), "{text}");
    let report = summarize(diagnose_storyboard(&sb));
    assert_eq!(report.error_count, 0);
    assert_eq!(report.warning_count, 0, "{:?}", report.diagnostics);
    let diagnostics = diagnose_osb_text(&text);
    assert!(diagnostics.is_empty(), "{diagnostics:?}");

    let mut reparsed = Storyboard::new();
    import_osb(&mut reparsed, &text);
    let text2 = export_osb(&reparsed);
    assert_eq!(text, text2, "export should be stable across import");
}
