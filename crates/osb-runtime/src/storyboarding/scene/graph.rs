#[allow(unused_imports)]
use super::*;

/// Options controlling the 2D scene resolution.
#[derive(Debug, Clone)]
pub struct Scene2dOptions {
    /// The sample range start; when `end_time <= start_time` the scene's natural
    /// range is used instead.
    pub start_time: f64,
    /// The sample range end.
    pub end_time: f64,
    /// The fixed sampling step in milliseconds.
    pub time_step: f64,
    /// Douglas-Peucker tolerance for position/scale, in pixels.
    pub tolerance_2d: f64,
    /// Tolerance for rotation/opacity.
    pub tolerance_1d: f64,
    /// Decimal places each simplified value is rounded to.
    pub decimals: u32,
    /// Per-command-kind sampling; unset kinds use the tolerances above with
    /// Douglas-Peucker.
    pub sampling: SceneSampling,
    /// Resolve leaves concurrently (default on).
    pub multithreaded: bool,
}

impl Scene2dOptions {
    /// The channel reducers these options describe.
    pub fn reducers(&self) -> ChannelReducers {
        ChannelReducers {
            tolerance_2d: self.tolerance_2d,
            tolerance_1d: self.tolerance_1d,
            decimals: self.decimals,
            sampling: self.sampling,
        }
    }
}

impl Default for Scene2dOptions {
    fn default() -> Self {
        Scene2dOptions {
            start_time: 0.0,
            end_time: 0.0,
            time_step: 16.0,
            tolerance_2d: 0.1,
            tolerance_1d: 0.001,
            decimals: 3,
            sampling: SceneSampling::default(),
            multithreaded: true,
        }
    }
}

/// A sprite resolved from the scene: its texture, origin, layer and command set.
#[derive(Debug, Clone, PartialEq)]
pub struct ResolvedSprite2d {
    /// The sprite texture path.
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The osu! layer the sprite is written to.
    pub layer: OsbLayer,
    /// Whether the sprite is additive.
    pub additive: bool,
    /// Whether the sprite is horizontally flipped.
    pub flip_h: bool,
    /// The resolved commands, in time order.
    pub commands: Vec<KindedCommand>,
    /// The resolved `[start, end]` time range.
    pub time_range: (f64, f64),
    /// DOF/LOD texture swaps for this sprite.
    pub texture_swaps: Vec<crate::storyboarding::TextureSwap>,
}

/// A sprite resolved from the scene as keyframe **channels** (before they are
/// flattened to commands). This is what the 3D embed consumes, so a 2D sprite can
/// be placed in a 3D scene with its motion intact.
#[derive(Debug, Clone)]
pub struct ResolvedChannels2d {
    /// The sprite texture path.
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The osu! layer the sprite is written to.
    pub layer: OsbLayer,
    /// Whether `layer` came from an explicit node/ancestor layer rather than
    /// the default.
    pub layer_explicit: bool,
    /// Whether the sprite is additive.
    pub additive: bool,
    /// Whether the sprite is horizontally flipped.
    pub flip_h: bool,
    /// Resolved position.
    pub position: KeyframedValue<Vec2>,
    /// Resolved scale.
    pub scale: KeyframedValue<Vec2>,
    /// Resolved rotation (radians).
    pub rotation: KeyframedValue<f64>,
    /// Resolved opacity.
    pub opacity: KeyframedValue<f64>,
    /// Resolved tint.
    pub color: KeyframedValue<Color4>,
    /// Extra non-transform commands (e.g. additive parameters).
    pub extra_commands: Vec<KindedCommand>,
    /// The resolved `[start, end]` time range.
    pub time_range: (f64, f64),
    /// DOF/LOD texture swaps for this sprite.
    pub texture_swaps: Vec<crate::storyboarding::TextureSwap>,
}

/// A 2D scene: a root [`Node2d`] and a time range. Cameras belong to worlds
/// (`see crate::storyboarding3d::World3d`) rather than scenes.
#[derive(Debug, Clone)]
pub struct Scene2d {
    /// A label for the scene.
    pub name: String,
    /// The scene's selection index (largest active index wins among scenes).
    pub index: Option<i64>,
    /// The scene's root node.
    pub root: Node2d,
    /// The scene's start time (used when the options leave the range open).
    pub start_time: f64,
    /// The scene's end time.
    pub end_time: f64,
}

impl Default for Scene2d {
    fn default() -> Self {
        Scene2d::new()
    }
}

/// A named 2D scene value (scenes are hosted by a world or timeline).
pub type SceneGraph2d = Scene2d;

impl Scene2d {
    /// An empty scene with an identity root.
    pub fn new() -> Self {
        Scene2d {
            name: String::new(),
            index: None,
            root: Node2d::default(),
            start_time: 0.0,
            end_time: 0.0,
        }
    }

    /// Whether the scene has active commands (nodes or children).
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        let in_range = |range: Option<(f64, f64)>| match (range, time) {
            (Some((start, end)), Some(time)) => time >= start && time <= end,
            (Some(_), None) => true,
            _ => false,
        };
        let node_range = self.root.time_range();
        match time {
            Some(time) => in_range(node_range) && node_has_animated_commands(&self.root, time),
            None => in_range(node_range) && node_has_any_commands(&self.root),
        }
    }

    /// A scene rooted at `root`.
    pub fn from_root(root: Node2d) -> Self {
        Scene2d {
            root,
            ..Scene2d::new()
        }
    }

    /// A named scene/world.
    pub fn named(name: impl Into<String>) -> Self {
        Scene2d {
            name: name.into(),
            ..Scene2d::new()
        }
    }

    /// Adds a child to the root.
    pub fn add(&mut self, child: Box<dyn Object2d>) -> &mut Self {
        self.root.add(child);
        self
    }

    /// The scene's occupied `[start, end]` range (nodes).
    pub fn time_range(&self) -> Option<(f64, f64)> {
        self.root.time_range()
    }

    /// Resolves the scene into per-sprite command sets by sampling the composed
    /// node transforms over the sample range.
    pub fn resolve(&self, options: &Scene2dOptions) -> Vec<ResolvedSprite2d> {
        self.resolve_channels(options)
            .iter()
            .map(channels_to_resolved_sprite)
            .collect()
    }

    /// Resolves the scene into per-sprite keyframe channels with an identity camera.
    pub fn resolve_channels(&self, options: &Scene2dOptions) -> Vec<ResolvedChannels2d> {
        self.resolve_channels_with(&Camera2d::identity(), options)
    }

    /// Resolves the scene into per-sprite keyframe channels with an explicit
    /// camera (the 3D embed uses an identity camera to get local transforms).
    pub fn resolve_channels_with(
        &self,
        camera: &Camera2d,
        options: &Scene2dOptions,
    ) -> Vec<ResolvedChannels2d> {
        let times = self.sample_times(options);
        let mut leaves = Vec::new();
        collect_leaves(&self.root, None, &mut Vec::new(), &mut leaves);
        for child in &camera.children {
            collect_leaves(child.as_ref(), None, &mut Vec::new(), &mut leaves);
        }
        let resolve = |(chain, leaf, layer, layer_explicit): &Leaf<'_>| {
            // One sprite per active span, sampled exactly inside it.
            span_times(&times, &chain_activity(chain))
                .into_iter()
                .flat_map(|times| {
                    resolve_leaf(
                        camera,
                        chain,
                        *leaf,
                        *layer,
                        *layer_explicit,
                        &times,
                        options,
                    )
                })
                .collect::<Vec<_>>()
        };
        let resolved: Vec<Vec<ResolvedChannels2d>> = if options.multithreaded && leaves.len() > 1 {
            use rayon::prelude::*;
            leaves.par_iter().map(resolve).collect()
        } else {
            leaves.iter().map(resolve).collect()
        };
        resolved.into_iter().flatten().collect()
    }

    /// The sample times for `options` (the scene's range when the options are open).
    pub fn sample_times(&self, options: &Scene2dOptions) -> Vec<f64> {
        let (start, end) = if options.end_time > options.start_time {
            (options.start_time, options.end_time)
        } else if self.end_time > self.start_time {
            (self.start_time, self.end_time)
        } else {
            self.time_range().unwrap_or((0.0, 0.0))
        };
        let step = options.time_step.max(1.0);
        let mut times = Vec::new();
        if end > start {
            let mut t = start;
            while t < end {
                times.push(t);
                t += step;
            }
            times.push(end);
        } else {
            times.push(start);
            times.push(start + step);
        }
        times
    }

    /// Bakes the scene into a fresh [`Storyboard`], writing each sprite onto the
    /// osu! layer of the node it came from.
    pub fn bake(&self, options: &Scene2dOptions) -> Storyboard {
        let mut storyboard = Storyboard::new();
        self.bake_into(&mut storyboard, options);
        storyboard
    }

    /// Bakes the scene into an existing [`Storyboard`] (so several worlds compose).
    pub fn bake_into(&self, storyboard: &mut Storyboard, options: &Scene2dOptions) {
        self.bake_into_with_camera(storyboard, &Camera2d::identity(), options);
    }

    /// Bakes the scene into an existing [`Storyboard`] using an explicit camera
    /// supplied by the hosting world.
    pub fn bake_into_with_camera(
        &self,
        storyboard: &mut Storyboard,
        camera: &Camera2d,
        options: &Scene2dOptions,
    ) {
        for resolved in self
            .resolve_channels_with(camera, options)
            .iter()
            .map(channels_to_resolved_sprite)
        {
            let mut sprite = crate::storyboarding::OsbSprite::new(
                resolved.texture_path.clone(),
                resolved.origin,
            );
            sprite.additive = resolved.additive;
            sprite.flip_h = resolved.flip_h;
            {
                let commands = sprite.commands_mut();
                for (kind, command) in resolved.commands {
                    commands.entry(kind).or_default().push(command);
                }
            }
            let layer = storyboard.layer(resolved.layer);
            for piece in sprite.split_texture_swaps(&resolved.texture_swaps) {
                layer.add_sprite(piece);
            }
        }
    }

    /// Resolves the scene and writes each sprite onto `target` in `storyboard`,
    /// overriding the per-node layers.
    pub fn write_to<S: SpriteTarget + Copy>(
        &self,
        storyboard: &mut Storyboard,
        target: S,
        options: &Scene2dOptions,
    ) {
        let layer = target.resolve(storyboard);
        for resolved in self.resolve(options) {
            let mut sprite = crate::storyboarding::OsbSprite::new(
                resolved.texture_path.clone(),
                resolved.origin,
            );
            sprite.additive = resolved.additive;
            sprite.flip_h = resolved.flip_h;
            {
                let commands = sprite.commands_mut();
                for (kind, command) in resolved.commands {
                    commands.entry(kind).or_default().push(command);
                }
            }
            let target_layer = storyboard.group_mut(crate::storyboarding::LayerHandle(layer));
            for piece in sprite.split_texture_swaps(&resolved.texture_swaps) {
                target_layer.add_sprite(piece);
            }
        }
    }
}
