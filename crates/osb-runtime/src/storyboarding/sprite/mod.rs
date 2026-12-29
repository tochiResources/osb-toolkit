use std::collections::HashMap;

use crate::animations::{CubicBezierEasing, OsbEasing};
use crate::math::{Box2, Color4, Vec2};

use super::command::{Command, CommandType, CommandValue, ParameterTypeValue};
use super::effect::StoryboardEffect;
use super::spans::{ActiveSpan, Activity};
use super::types::{OsbLoopType, OsbOrigin, ParameterType};

/// A group of commands repeated over a time range.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct Loop {
    pub start_time: f64,
    pub end_time: f64,
    pub loop_type: OsbLoopType,
    pub count: i32,
    commands: HashMap<CommandType, Vec<Command>>,
}

/// A command group fired by a matching hit object.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct Trigger {
    pub trigger_name: String,
    pub start_time: f64,
    pub end_time: f64,
    pub group: i32,
    commands: HashMap<CommandType, Vec<Command>>,
}

impl Trigger {
    /// The nested command timelines, keyed by command type.
    pub fn commands(&self) -> &HashMap<CommandType, Vec<Command>> {
        &self.commands
    }

    /// Mutable access to the nested command timelines.
    pub fn commands_mut(&mut self) -> &mut HashMap<CommandType, Vec<Command>> {
        &mut self.commands
    }
}

/// A command group a sprite is currently authoring into (`StartLoopGroup` /
/// `StartTriggerGroup`), closed by [`OsbSprite::end_group`].
#[derive(Debug, Clone, Copy, PartialEq)]
enum ActiveGroup {
    Loop(usize),
    Trigger(usize),
}

/// Frame-cycling metadata for an animation (`CreateAnimation` / `.osb` `Animation`).
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct AnimationMeta {
    pub frame_count: i32,
    pub frame_delay: f64,
    pub loop_type: OsbLoopType,
}

/// A storyboard sprite with its initial state and command timelines.
#[derive(Debug, Clone, PartialEq)]
pub struct OsbSprite {
    /// The sprite's name (authoring metadata; empty by default).
    pub name: String,
    pub texture_path: String,
    pub origin: OsbOrigin,
    /// An animatable origin offset in texture pixels, added to the enum
    /// [`origin`](Self::origin) anchor. Defaults to zero.
    pub anchor_point: Vec2,
    pub initial_position: Vec2,
    pub initial_scale: Vec2,
    pub initial_rotation: f64,
    pub initial_opacity: f64,
    pub initial_color: Color4,
    pub additive: bool,
    pub flip_h: bool,
    pub flip_v: bool,
    /// Whether the sprite is excluded from output (`DiscardSprite`).
    pub exclude: bool,
    /// The command split threshold (used only for `.osb` export splitting).
    pub command_split_threshold: f64,
    /// Animation frame-cycling metadata, or `None` for a plain sprite.
    pub animation: Option<AnimationMeta>,
    /// The in/out point pairs the sprite is active in (see [`ActiveSpan`]):
    /// output keeps one sprite per resolved span, drops commands outside it and
    /// holds the state at its edges (like an After Effects layer). Empty: active
    /// for the whole command span.
    pub active_spans: Vec<ActiveSpan>,
    /// Effects attached to this sprite (including effects inherited from an
    /// effect layer it was created on).
    pub effects: Vec<StoryboardEffect>,
    /// DOF/LOD or baked texture swaps to materialize as swapped sprites when the
    /// storyboard is written.
    pub texture_swaps: Vec<crate::storyboarding::TextureSwap>,
    commands: HashMap<CommandType, Vec<Command>>,
    loops: Vec<Loop>,
    triggers: Vec<Trigger>,
    /// The loop/trigger currently receiving commands.
    active_group: Option<ActiveGroup>,
}

impl Loop {
    /// A loop group spanning `[start_time, end_time]`, repeated `count` times.
    pub fn new(start_time: f64, end_time: f64, count: i32, loop_type: OsbLoopType) -> Self {
        Loop {
            start_time,
            end_time,
            loop_type,
            count,
            commands: HashMap::new(),
        }
    }
}

impl OsbSprite {
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        OsbSprite {
            name: String::new(),
            texture_path: texture_path.into(),
            origin,
            anchor_point: Vec2::ZERO,
            initial_position: Vec2::ZERO,
            initial_scale: Vec2::ONE,
            initial_rotation: 0.0,
            initial_opacity: 1.0,
            initial_color: Color4::WHITE,
            additive: false,
            flip_h: false,
            flip_v: false,
            exclude: false,
            command_split_threshold: 0.0,
            animation: None,
            active_spans: Vec::new(),
            effects: Vec::new(),
            texture_swaps: Vec::new(),
            commands: HashMap::new(),
            loops: Vec::new(),
            triggers: Vec::new(),
            active_group: None,
        }
    }

    /// The effects attached to this sprite.
    pub fn effects(&self) -> &[StoryboardEffect] {
        &self.effects
    }

    /// Mutable access to the sprite's effects.
    pub fn effects_mut(&mut self) -> &mut Vec<StoryboardEffect> {
        &mut self.effects
    }

    pub fn loops(&self) -> &[Loop] {
        &self.loops
    }

    pub fn triggers(&self) -> &[Trigger] {
        &self.triggers
    }

    /// Mutable access to the sprite's loop groups.
    pub fn loops_mut(&mut self) -> &mut [Loop] {
        &mut self.loops
    }

    /// Removes and returns the sprite's loop groups.
    pub fn take_loops(&mut self) -> Vec<Loop> {
        std::mem::take(&mut self.loops)
    }

    /// Removes and returns the sprite's trigger groups.
    pub fn take_triggers(&mut self) -> Vec<Trigger> {
        std::mem::take(&mut self.triggers)
    }

    /// Mutable access to the sprite's trigger groups.
    pub fn triggers_mut(&mut self) -> &mut [Trigger] {
        &mut self.triggers
    }

    /// The sprite's top-level command timelines, keyed by command type.
    pub fn commands(&self) -> &HashMap<CommandType, Vec<Command>> {
        &self.commands
    }

    /// Mutable access to the sprite's top-level command timelines.
    pub fn commands_mut(&mut self) -> &mut HashMap<CommandType, Vec<Command>> {
        &mut self.commands
    }

    fn push(&mut self, kind: CommandType, command: Command) {
        match self.active_group {
            Some(ActiveGroup::Loop(index)) => {
                self.loops[index]
                    .commands
                    .entry(kind)
                    .or_default()
                    .push(command);
            }
            Some(ActiveGroup::Trigger(index)) => {
                self.triggers[index]
                    .commands
                    .entry(kind)
                    .or_default()
                    .push(command);
            }
            None => {
                self.commands.entry(kind).or_default().push(command);
            }
        }
    }

    /// Appends a command to the active group (or the top-level timeline),
    /// used when converting a storyboard model back into the runtime model.
    pub fn push_command(&mut self, kind: CommandType, command: Command) {
        self.push(kind, command);
    }

    /// Appends a finished loop group.
    pub fn push_loop(&mut self, group: Loop) {
        self.loops.push(group);
    }

    /// Appends a finished trigger group.
    pub fn push_trigger(&mut self, group: Trigger) {
        self.triggers.push(group);
    }

    /// Removes and returns every top-level command, keyed by command type.
    pub fn take_commands(&mut self) -> HashMap<CommandType, Vec<Command>> {
        std::mem::take(&mut self.commands)
    }

    /// `StartLoopGroup(startTime, loopCount)`: subsequent commands are
    /// added to the loop until [`end_group`](Self::end_group).
    pub fn start_loop_group(
        &mut self,
        start_time: impl Into<f64>,
        count: impl Into<f64>,
    ) -> &mut Self {
        self.loops.push(Loop {
            start_time: start_time.into(),
            end_time: f64::INFINITY,
            loop_type: OsbLoopType::LoopOnce,
            count: count.into() as i32,
            commands: HashMap::new(),
        });
        self.active_group = Some(ActiveGroup::Loop(self.loops.len() - 1));
        self
    }

    /// `StartTriggerGroup(name, startTime, endTime, group)`: subsequent
    /// commands are added to the trigger until [`end_group`](Self::end_group).
    pub fn start_trigger_group(
        &mut self,
        name: impl Into<String>,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        group: i32,
    ) -> &mut Self {
        self.triggers.push(Trigger {
            trigger_name: name.into(),
            start_time: start_time.into(),
            end_time: end_time.into(),
            group,
            commands: HashMap::new(),
        });
        self.active_group = Some(ActiveGroup::Trigger(self.triggers.len() - 1));
        self
    }

    /// `EndGroup`: closes the active loop or trigger. A loop fixes its
    /// active window from its commands and repeat count.
    pub fn end_group(&mut self) -> &mut Self {
        if let Some(ActiveGroup::Loop(index)) = self.active_group.take() {
            let group = &self.loops[index];
            // The last iteration's last command end (osu! expansion).
            let end = group.start_time
                + group.commands_start()
                + group.iteration_span() * f64::from(group.count.max(1));
            self.loops[index].end_time = end;
        }
        self
    }

    /// `OsbSprite.GetOriginVector`.
    pub fn get_origin_vector(origin: OsbOrigin, width: f64, height: f64) -> Vec2 {
        let (x, y) = origin.anchor();
        Vec2::new(x * width, y * height)
    }

    /// `OsbSprite.InScreenBounds`: whether the rotated sprite's
    /// bounding box intersects the widescreen storyboard area.
    pub fn in_screen_bounds(position: Vec2, size: Vec2, rotation: f64, origin: Vec2) -> bool {
        let (sin, cos) = rotation.sin_cos();
        let corners = [
            Vec2::new(-origin.x, -origin.y),
            Vec2::new(size.x - origin.x, -origin.y),
            Vec2::new(-origin.x, size.y - origin.y),
            Vec2::new(size.x - origin.x, size.y - origin.y),
        ];
        let mut min = Vec2::new(f64::MAX, f64::MAX);
        let mut max = Vec2::new(f64::MIN, f64::MIN);
        for corner in corners {
            let rotated = Vec2::new(
                corner.x * cos - corner.y * sin,
                corner.x * sin + corner.y * cos,
            );
            let point = position + rotated;
            min.x = min.x.min(point.x);
            min.y = min.y.min(point.y);
            max.x = max.x.max(point.x);
            max.y = max.y.max(point.y);
        }
        let bounds = crate::common::OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS;
        let bounds_min = Vec2::new(bounds.min.x, bounds.min.y);
        let bounds_max = Vec2::new(bounds.max.x, bounds.max.y);
        min.x <= bounds_max.x
            && max.x >= bounds_min.x
            && min.y <= bounds_max.y
            && max.y >= bounds_min.y
    }
}

#[cfg(test)]
mod tests;

mod commands;
mod state;

mod analysis;

mod cuts;
mod fallback;
pub use fallback::{
    fallback_opacity, select_fallback, ActiveFallback, FallbackKind, SpriteFallback, TextureSwap,
};
