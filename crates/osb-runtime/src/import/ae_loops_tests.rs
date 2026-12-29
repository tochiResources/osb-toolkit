use super::*;
use crate::after_effects::{
    AeChannel, AeExpression, AeItem, AeItemKind, AeKeyframe, AeLayer, AeLayerType, AeProject,
};
use crate::storyboarding::{CommandType, OsbOrigin};

#[test]
fn recognizes_plain_cycling_loop_out() {
    for source in [
        "loopOut()",
        "loopOut(\"cycle\")",
        "loopOut('cycle');",
        "  loopOut( type = \"cycle\" )  ",
        "loopOut(\"cycle\", 0)",
        "loopOut(\"cycle\", numKeyframes = 0)",
    ] {
        assert!(is_cycle_loop_out(source), "{source}");
        assert!(is_loop_expression(source), "{source}");
    }
    for source in [
        "loopOut(\"pingpong\")",
        "loopOut(\"offset\")",
        "loopOut(\"continue\")",
        "loopOut(\"cycle\", 2)",
        "loopIn(\"cycle\")",
        "loopOut(\"cycle\") + 10",
        "x = loopOut(); x",
        "wiggle(2, 10)",
    ] {
        assert!(!is_cycle_loop_out(source), "{source}");
    }
}

/// An image layer whose opacity keys 0 → 1 over `[0, 500]` ms and whose opacity
/// carries `source`, visible until `end` ms.
fn looping_project(source: &str, end: f64) -> AeProject {
    let keys = [(0.0, 0.0), (500.0, 1.0)]
        .iter()
        .map(|&(time, value)| AeKeyframe {
            time,
            value,
            ..AeKeyframe::default()
        })
        .collect();
    let layer = AeLayer {
        id: 1,
        index: 1,
        name: "dot".to_string(),
        layer_type: AeLayerType::Image,
        path: Some("sb/dot.png".to_string()),
        visible: true,
        start_time: 0.0,
        end_time: end,
        origin: OsbOrigin::Centre,
        osb_layer: Some(OsbLayer::Foreground),
        channels: vec![AeChannel {
            property: "opacity".to_string(),
            axis: String::new(),
            keyframes: keys,
        }],
        expressions: vec![AeExpression {
            property: "Opacity".to_string(),
            match_name: Some("ADBE Opacity".to_string()),
            source: source.to_string(),
            enabled: true,
            ..AeExpression::default()
        }],
        ..AeLayer::default()
    };
    AeProject {
        items: vec![AeItem {
            id: 1,
            name: "Main".to_string(),
            kind: AeItemKind::Composition,
            width: 640,
            height: 480,
            layers: vec![layer],
            ..AeItem::default()
        }],
        ..AeProject::default()
    }
}

fn baked_sprite(project: &AeProject) -> OsbSprite {
    let (mut storyboard, _report) =
        from_ae_project_with(project, &AeStoryboardOptions::default(), None).unwrap();
    let sprites = storyboard.layer(OsbLayer::Foreground).sprites();
    assert_eq!(sprites.len(), 1);
    sprites[0].clone()
}

#[test]
fn folds_a_cycling_loop_out_into_an_l_group() {
    let sprite = baked_sprite(&looping_project("loopOut(\"cycle\")", 2000.0));
    assert_eq!(sprite.loops().len(), 1, "{sprite:?}");
    let group = &sprite.loops()[0];
    assert_eq!(group.start_time, 0.0);
    assert_eq!(group.count, 4);
    let fades = &group.commands()[&CommandType::Fade];
    assert_eq!(fades.len(), 1);
    assert_eq!((fades[0].start_time, fades[0].end_time), (0.0, 500.0));
    // The keyed iteration moved into the group.
    assert!(sprite
        .commands()
        .get(&CommandType::Fade)
        .is_none_or(|fades| fades.is_empty()));
}

#[test]
fn keeps_keys_when_the_layer_ends_with_the_keyed_span() {
    let sprite = baked_sprite(&looping_project("loopOut()", 500.0));
    assert!(sprite.loops().is_empty());
    assert!(!sprite.commands()[&CommandType::Fade].is_empty());
}

#[test]
fn samples_loop_modes_without_an_l_equivalent() {
    // `pingpong` isn't folded: the expression engine samples it past the keys
    // (and the baker's loop detection may compress the samples into a group).
    let sprite = baked_sprite(&looping_project("loopOut(\"pingpong\")", 2000.0));
    let commands_end = sprite
        .commands()
        .get(&CommandType::Fade)
        .into_iter()
        .flatten()
        .map(|command| command.end_time)
        .fold(0.0, f64::max);
    let loops_end = sprite
        .loops()
        .iter()
        .map(|group| group.end_time)
        .fold(0.0, f64::max);
    let end = commands_end.max(loops_end);
    assert!(end > 1500.0, "pingpong should animate past the keys: {end}");
}
