#[allow(unused_imports)]
use super::*;

// ---------------------------------------------------------------------------
// After Effects project -> storyboard
// ---------------------------------------------------------------------------

/// Options for [`from_ae_project`].
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeStoryboardOptions {
    /// Bake only the composition with this name (every composition when unset).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub composition: Option<String>,
    /// Include layers that are not visible.
    pub include_invisible: bool,
    /// The osu! layer for layers without an assigned one (`Background`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub default_layer: Option<OsbLayer>,
    /// Removed from the start of each asset path when present (e.g. `assets/`).
    pub asset_strip_prefix: String,
    /// Prepended to each asset path (e.g. `sb/`).
    pub asset_prefix: String,
    /// Clip each sprite's commands to its layer's in/out points.
    pub clip_to_layer: bool,
}

pub(super) fn channel<'a>(layer: &'a AeLayer, property: &str, axis: &str) -> &'a [AeKeyframe] {
    layer
        .channels
        .iter()
        .find(|channel: &&AeChannel| channel.property == property && channel.axis == axis)
        .map(|channel| channel.keyframes.as_slice())
        .unwrap_or(&[])
}

/// `(start, end)` keyframe pairs; a single keyframe is a static command.
pub(super) fn segments(keys: &[AeKeyframe]) -> Vec<(&AeKeyframe, Option<&AeKeyframe>)> {
    match keys.len() {
        0 => Vec::new(),
        1 => vec![(&keys[0], None)],
        _ => keys
            .windows(2)
            .map(|pair| (&pair[0], Some(&pair[1])))
            .collect(),
    }
}

pub(super) fn parse_hex_color(text: Option<&str>) -> Color4 {
    let hex = text.unwrap_or("#ffffff").trim().trim_start_matches('#');
    let hex: String = if hex.len() == 3 {
        hex.chars().flat_map(|c| [c, c]).collect()
    } else {
        hex.to_string()
    };
    let byte = |index: usize| {
        hex.get(index..index + 2)
            .and_then(|digits| u8::from_str_radix(digits, 16).ok())
            .unwrap_or(255)
    };
    Color4::from_rgb(
        f64::from(byte(0)) / 255.0,
        f64::from(byte(2)) / 255.0,
        f64::from(byte(4)) / 255.0,
    )
}

/// Push one segment command, honoring hold segments and exact AE eases.
pub(super) fn push_segment(
    sprite: &mut OsbSprite,
    kind: CommandType,
    start: &AeKeyframe,
    end: Option<&AeKeyframe>,
    value: impl Fn(&AeKeyframe) -> CommandValue,
) {
    let from = value(start);
    let (end_time, to) = match end {
        Some(end) if start.hold => (end.time, from),
        Some(end) => (end.time, value(end)),
        None => (start.time, from),
    };
    let mut command = Command::new(start.time, end_time, start.easing, from, to);
    if end.is_some() && !start.hold {
        command.cubic_bezier = start.bezier;
    }
    sprite.push_command(kind, command);
}

pub(super) fn scalar_commands(sprite: &mut OsbSprite, kind: CommandType, keys: &[AeKeyframe]) {
    for (start, end) in segments(keys) {
        push_segment(sprite, kind, start, end, |key| {
            CommandValue::Scalar(key.value)
        });
    }
}

pub(super) fn color_commands(sprite: &mut OsbSprite, keys: &[AeKeyframe]) {
    for (start, end) in segments(keys) {
        push_segment(sprite, CommandType::Color, start, end, |key| {
            CommandValue::Color(parse_hex_color(key.text.as_deref()))
        });
    }
}

/// Whether two axes' segments line up in time.
pub(super) fn axes_align(x: &[AeKeyframe], y: &[AeKeyframe]) -> bool {
    !x.is_empty() && x.len() == y.len() && x.iter().zip(y).all(|(a, b)| a.time == b.time)
}

pub(super) fn vector_commands(
    sprite: &mut OsbSprite,
    kind: CommandType,
    x: &[AeKeyframe],
    y: &[AeKeyframe],
) {
    for (index, (start, end)) in segments(x).into_iter().enumerate() {
        let start_y = &y[index];
        let end_y = end.map(|_| &y[index + 1]);
        let from = CommandValue::Vector2(Vec2::new(start.value, start_y.value));
        let to = match (end, end_y) {
            (Some(end), Some(end_y)) if !start.hold => {
                CommandValue::Vector2(Vec2::new(end.value, end_y.value))
            }
            _ => from,
        };
        let end_time = end.map_or(start.time, |end| end.time);
        let mut command = Command::new(start.time, end_time, start.easing, from, to);
        if end.is_some() && !start.hold {
            command.cubic_bezier = start.bezier;
        }
        sprite.push_command(kind, command);
    }
}

pub(super) fn resolve_path(layer: &AeLayer, options: &AeStoryboardOptions) -> String {
    let raw = layer.path.clone().unwrap_or_else(|| layer.name.clone());
    let stripped = if !options.asset_strip_prefix.is_empty() {
        raw.strip_prefix(&options.asset_strip_prefix)
            .unwrap_or(&raw)
            .to_string()
    } else {
        raw
    };
    format!("{}{}", options.asset_prefix, stripped)
}

/// A baked storyboard object.
#[derive(Debug, Clone, PartialEq)]
pub enum BakedObject {
    /// A sprite or animation.
    Sprite(Box<OsbSprite>),
    /// A sound sample.
    Sample(OsbSample),
}

/// One baked After Effects layer.
#[derive(Debug, Clone, PartialEq)]
pub struct BakedLayer {
    /// The composition the layer belongs to.
    pub composition: String,
    /// The osu! layer it is written to.
    pub osb_layer: OsbLayer,
    /// The layer name.
    pub name: String,
    /// The baked object.
    pub object: BakedObject,
}

pub(super) fn bake_layer(
    layer: &AeLayer,
    options: &AeStoryboardOptions,
) -> (OsbLayer, BakedObject) {
    let path = resolve_path(layer, options);
    let osb_layer = layer
        .osb_layer
        .or(options.default_layer)
        .unwrap_or(OsbLayer::Background);

    if layer.layer_type == AeLayerType::Audio {
        return (
            osb_layer,
            BakedObject::Sample(OsbSample {
                path,
                time: layer.start_time,
                volume: 100.0,
                ..OsbSample::default()
            }),
        );
    }

    let position_x = channel(layer, "position", "x");
    let position_y = channel(layer, "position", "y");
    let is_static = position_x.len() <= 1 && position_y.len() <= 1;
    let position = if is_static {
        Vec2::new(
            position_x.first().map_or(0.0, |key| key.value),
            position_y.first().map_or(0.0, |key| key.value),
        )
    } else {
        Vec2::ZERO
    };

    let mut sprite = OsbSprite::new(path, layer.origin);
    sprite.initial_position = position;
    if layer.layer_type == AeLayerType::Sequence || layer.auto_gen {
        let frame_rate = layer.frame_rate.filter(|rate| *rate > 0.0).unwrap_or(30.0);
        let frame_delay = (1000.0 / frame_rate).round().max(1.0);
        let frame_count = ((layer.end_time - layer.start_time) / frame_delay)
            .round()
            .max(1.0) as i32;
        sprite.animation = Some(crate::storyboarding::AnimationMeta {
            frame_count,
            frame_delay,
            loop_type: OsbLoopType::LoopForever,
        });
    }
    sprite.name = layer.name.clone();
    let sprite = &mut sprite;

    if layer.additive {
        sprite.parameter(
            layer.start_time,
            layer.end_time,
            ParameterType::Additive,
            1.0,
            1.0,
            OsbEasing::None,
        );
    }
    scalar_commands(sprite, CommandType::Fade, channel(layer, "opacity", ""));
    scalar_commands(sprite, CommandType::Rotate, channel(layer, "rotation", ""));
    let scale_x = channel(layer, "scale", "x");
    let scale_y = channel(layer, "scale", "y");
    if axes_align(scale_x, scale_y) {
        vector_commands(sprite, CommandType::ScaleVec, scale_x, scale_y);
    } else if !scale_x.is_empty() {
        scalar_commands(sprite, CommandType::Scale, scale_x);
    } else {
        scalar_commands(sprite, CommandType::Scale, scale_y);
    }
    color_commands(sprite, channel(layer, "fillColor", ""));
    color_commands(sprite, channel(layer, "strokeColor", ""));
    if !is_static {
        if axes_align(position_x, position_y) {
            vector_commands(sprite, CommandType::Move, position_x, position_y);
        } else {
            scalar_commands(sprite, CommandType::MoveX, position_x);
            scalar_commands(sprite, CommandType::MoveY, position_y);
        }
    }
    if options.clip_to_layer {
        sprite.clip_to(Some(layer.start_time), Some(layer.end_time));
    }
    (osb_layer, BakedObject::Sprite(Box::new(sprite.clone())))
}

/// Bake every supported, visible layer of every composition (or of
/// `options.composition`), in composition then layer order.
pub fn bake_ae_layers(project: &AeProject, options: &AeStoryboardOptions) -> Vec<BakedLayer> {
    let mut out = Vec::new();
    for composition in project.compositions() {
        if options
            .composition
            .as_ref()
            .is_some_and(|name| *name != composition.name)
        {
            continue;
        }
        for layer in &composition.layers {
            if !layer.layer_type.is_supported() || (!options.include_invisible && !layer.visible) {
                continue;
            }
            let (osb_layer, object) = bake_layer(layer, options);
            out.push(BakedLayer {
                composition: composition.name.clone(),
                osb_layer,
                name: layer.name.clone(),
                object,
            });
        }
    }
    out
}

/// Bake an After Effects project into a storyboard: every supported, visible
/// layer of every composition (or of `options.composition`) becomes a sprite,
/// animation or sample, in composition then layer order.
pub fn from_ae_project(project: &AeProject, options: &AeStoryboardOptions) -> Storyboard {
    let mut storyboard = Storyboard::new();
    for baked in bake_ae_layers(project, options) {
        let layer = storyboard.layer(baked.osb_layer);
        match baked.object {
            BakedObject::Sprite(sprite) => {
                layer.add_sprite(*sprite);
            }
            BakedObject::Sample(sample) => {
                layer.create_sample(sample.path, sample.time, sample.volume);
            }
        }
    }
    storyboard
}
