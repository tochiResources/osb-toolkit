#[allow(unused_imports)]
use super::*;

/// A generic storyboard sprite parsed with defaults for omitted optional state.
#[derive(Debug, Clone, Deserialize)]
#[serde(rename_all = "camelCase")]
pub(super) struct SpriteInput {
    #[serde(default)]
    pub(super) name: String,
    #[serde(default)]
    pub(super) texture_path: String,
    #[serde(default)]
    pub(super) origin: OsbOrigin,
    #[serde(default)]
    pub(super) anchor: Vector2,
    #[serde(default)]
    pub(super) position: Vector2,
    #[serde(default = "one_vector2")]
    pub(super) scale: Vector2,
    #[serde(default)]
    pub(super) rotation: f64,
    #[serde(default = "one")]
    pub(super) opacity: f64,
    #[serde(default = "white")]
    pub(super) color: Color4,
    #[serde(default)]
    pub(super) additive: bool,
    #[serde(default)]
    pub(super) flip_h: bool,
    #[serde(default)]
    pub(super) flip_v: bool,
    #[serde(default)]
    pub(super) exclude: bool,
    #[serde(default)]
    pub(super) command_split_threshold: f64,
    #[serde(default)]
    pub(super) animation: Option<AnimationMeta>,
    #[serde(default)]
    pub(super) commands: Vec<StoryboardCommand>,
    #[serde(default)]
    pub(super) loops: Vec<StoryboardLoop>,
    #[serde(default)]
    pub(super) triggers: Vec<StoryboardTrigger>,
    #[serde(default)]
    pub(super) effects: Vec<crate::effect::Effect>,
}

pub(super) fn one() -> f64 {
    1.0
}

pub(super) fn one_vector2() -> Vector2 {
    Vector2::ONE
}

pub(super) fn white() -> Color4 {
    Color4::WHITE
}

impl From<SpriteInput> for StoryboardSprite {
    fn from(input: SpriteInput) -> Self {
        StoryboardSprite {
            index: 0,
            name: input.name,
            texture_path: input.texture_path,
            origin: input.origin,
            initial: crate::model::SpriteState {
                anchor: input.anchor,
                position: input.position,
                scale: input.scale,
                rotation: input.rotation,
                opacity: input.opacity,
                color: input.color,
                additive: input.additive,
                flip_h: input.flip_h,
                flip_v: input.flip_v,
            },
            exclude: input.exclude,
            command_split_threshold: input.command_split_threshold,
            animation: input.animation,
            commands: input.commands,
            loops: input.loops,
            triggers: input.triggers,
            effects: input.effects,
        }
    }
}

/// A sprite group/layer parsed with defaults for omitted collection fields.
#[derive(Debug, Clone, Deserialize)]
#[serde(rename_all = "camelCase")]
pub(super) struct LayerInput {
    #[serde(default)]
    pub(super) identifier: String,
    #[serde(default)]
    pub(super) osb_layer: OsbLayer,
    #[serde(default)]
    pub(super) reverse_depth: bool,
    #[serde(default)]
    pub(super) sprites: Vec<Value>,
    #[serde(default)]
    pub(super) effects: Vec<crate::effect::Effect>,
}

impl LayerInput {
    pub(super) fn into_layer(self) -> Result<StoryboardLayer, String> {
        let mut sprites = Vec::with_capacity(self.sprites.len());
        for sprite in self.sprites {
            sprites.push(parse_sprite_value(&sprite)?);
        }
        Ok(StoryboardLayer {
            index: 0,
            identifier: self.identifier,
            osb_layer: self.osb_layer,
            reverse_depth: self.reverse_depth,
            sprites,
            samples: Vec::new(),
            effects: self.effects,
        })
    }
}

pub(super) fn parse_sprite_value(value: &Value) -> Result<StoryboardSprite, String> {
    let input: SpriteInput = serde_json::from_value(value.clone()).map_err(|e| e.to_string())?;
    Ok(input.into())
}

/// Classifies and decodes a 2D child input.
impl<'de> Deserialize<'de> for Node2dChild {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let value = Value::deserialize(deserializer)?;
        let object = value
            .as_object()
            .ok_or_else(|| D::Error::custom("a 2D child must be an object"))?;
        if object.contains_key("texturePath") {
            let input: SpriteInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            return Ok(Node2dChild::StoryboardSprite(input.into()));
        }
        if object.contains_key("sprites")
            || object.contains_key("samples")
            || object.contains_key("identifier")
        {
            let input: LayerInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            let layer = input.into_layer().map_err(D::Error::custom)?;
            return Ok(Node2dChild::StoryboardLayer(layer));
        }
        let node: Node2d =
            serde_json::from_value(value).map_err(|error| D::Error::custom(error.to_string()))?;
        Ok(Node2dChild::Node2d(node))
    }
}

/// Classifies and decodes a 3D child input.
impl<'de> Deserialize<'de> for Node3dChild {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let value = Value::deserialize(deserializer)?;
        let object = value
            .as_object()
            .ok_or_else(|| D::Error::custom("a 3D child must be an object"))?;
        if object.contains_key("texturePath") {
            let input: SpriteInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            return Ok(Node3dChild::StoryboardSprite(input.into()));
        }
        if object.contains_key("sprites")
            || object.contains_key("samples")
            || object.contains_key("identifier")
        {
            let input: LayerInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            let layer = input.into_layer().map_err(D::Error::custom)?;
            return Ok(Node3dChild::StoryboardLayer(layer));
        }
        let node: Node3d =
            serde_json::from_value(value).map_err(|error| D::Error::custom(error.to_string()))?;
        Ok(Node3dChild::Node3d(node))
    }
}
