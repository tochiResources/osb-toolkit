#[allow(unused_imports)]
use super::*;

// commands
impl OsbSprite {
    pub fn move_(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Move,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ),
        );
        self
    }

    pub fn move_x(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::MoveX,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn move_y(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::MoveY,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn scale(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Scale,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn scale_vec(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::ScaleVec,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ),
        );
        self
    }

    pub fn rotate(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Rotate,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn fade(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Fade,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ),
        );
        self
    }

    pub fn color(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Color,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Color(start),
                CommandValue::Color(end),
            ),
        );
        self
    }

    pub fn color_hsb(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Color4,
        end: Color4,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::ColorHsb,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Color(start),
                CommandValue::Color(end),
            ),
        );
        self
    }

    pub fn parameter(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        parameter: ParameterType,
        start: f64,
        end: f64,
        easing: OsbEasing,
    ) -> &mut Self {
        let wrap = |value: f64| match parameter {
            ParameterType::FlipHorizontal => ParameterTypeValue::FlipHorizontal(value),
            ParameterType::FlipVertical => ParameterTypeValue::FlipVertical(value),
            ParameterType::Additive => ParameterTypeValue::Additive(value),
        };
        self.push(
            CommandType::Parameter,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Parameter(wrap(start)),
                CommandValue::Parameter(wrap(end)),
            ),
        );
        self
    }

    /// Sets the sprite's initial origin offset in texture pixels.
    pub fn set_anchor(&mut self, point: Vec2) -> &mut Self {
        self.anchor_point = point;
        self
    }

    /// `Anchor(startTime, endTime, start, end, easing)`: animates the origin
    /// offset over a time range.
    pub fn anchor(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.push(
            CommandType::Anchor,
            Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ),
        );
        self
    }

    /// Starts a loop group and returns it for nested command authoring.
    pub fn loop_(
        &mut self,
        start_time: f64,
        end_time: f64,
        count: i32,
        loop_type: OsbLoopType,
    ) -> &mut Loop {
        self.loops.push(Loop {
            start_time,
            end_time,
            loop_type,
            count,
            commands: HashMap::new(),
        });
        self.loops.last_mut().unwrap()
    }

    pub fn start_trigger(&mut self, name: impl Into<String>, group: i32) -> &mut Trigger {
        self.triggers.push(Trigger {
            trigger_name: name.into(),
            start_time: 0.0,
            end_time: f64::INFINITY,
            group,
            commands: HashMap::new(),
        });
        self.triggers.last_mut().unwrap()
    }

    /// Attaches a custom cubic-bezier easing to the most recently added
    /// command of `kind` (top-level or in the active loop/trigger group).
    pub fn set_last_cubic_bezier(
        &mut self,
        kind: CommandType,
        cubic_bezier: Option<CubicBezierEasing>,
    ) {
        let map = match self.active_group {
            Some(ActiveGroup::Loop(index)) => &mut self.loops[index].commands,
            Some(ActiveGroup::Trigger(index)) => &mut self.triggers[index].commands,
            None => &mut self.commands,
        };
        if let Some(command) = map.get_mut(&kind).and_then(|commands| commands.last_mut()) {
            command.cubic_bezier = cubic_bezier;
        }
    }

    /// Sets the named-easing intensity on the most recently added command of
    /// `kind` (top-level or in the active loop/trigger group).
    pub fn set_last_easing_intensity(&mut self, kind: CommandType, intensity: f64) {
        let map = match self.active_group {
            Some(ActiveGroup::Loop(index)) => &mut self.loops[index].commands,
            Some(ActiveGroup::Trigger(index)) => &mut self.triggers[index].commands,
            None => &mut self.commands,
        };
        if let Some(command) = map.get_mut(&kind).and_then(|commands| commands.last_mut()) {
            command.easing_intensity = intensity;
        }
    }
}

impl Loop {
    /// The earliest start time among the loop's commands (relative to the
    /// loop start; osu!'s `CommandsStartTime`), or 0 when it has none.
    pub fn commands_start(&self) -> f64 {
        let start = self
            .commands
            .values()
            .flatten()
            .map(|command| command.start_time)
            .fold(f64::INFINITY, f64::min);
        if start.is_finite() {
            start
        } else {
            0.0
        }
    }

    /// One iteration's length, osu!'s `CommandsDuration`: from the earliest
    /// command start to the latest command end. Iteration `k` plays the
    /// commands shifted by `start_time + k * iteration_span()`.
    pub fn iteration_span(&self) -> f64 {
        let end = self
            .commands
            .values()
            .flatten()
            .map(|command| command.end_time)
            .fold(f64::NEG_INFINITY, f64::max);
        if end.is_finite() {
            (end - self.commands_start()).max(0.0)
        } else {
            0.0
        }
    }

    /// The number of iterations played: osu! plays `max(count, 1)`. A loop
    /// built with `count <= 0` and a finite end time (`loop_`) repeats until
    /// that end instead.
    pub fn iterations(&self) -> i32 {
        if self.count > 0 {
            return self.count;
        }
        let span = self.iteration_span();
        if self.end_time.is_finite() && span > 0.0 {
            let window = self.end_time - self.start_time - self.commands_start();
            return ((window / span).ceil().max(1.0)).min(f64::from(i32::MAX)) as i32;
        }
        1
    }

    /// The time offsets (added to the loop's relative command times) of the
    /// iterations that decide a value at `time`: the iteration `time` falls
    /// in, clamped to the played ones, and the one before it. This samples
    /// the loop exactly as osu!'s expansion into the timeline would: before
    /// the loop the first iteration's start values apply, after it the last
    /// iteration's end values hold.
    pub fn sampling_offsets(&self, time: f64) -> ([f64; 2], usize) {
        let span = self.iteration_span();
        let last = f64::from(self.iterations() - 1);
        let iteration = if span > 0.0 {
            ((time - self.start_time - self.commands_start()) / span)
                .floor()
                .clamp(0.0, last)
        } else {
            0.0
        };
        let current = self.start_time + iteration * span;
        if iteration >= 1.0 {
            ([current - span, current], 2)
        } else {
            ([current, current], 1)
        }
    }

    /// The loop's nested command timelines, keyed by command type.
    pub fn commands(&self) -> &HashMap<CommandType, Vec<Command>> {
        &self.commands
    }

    /// Mutable access to the loop's nested command timelines.
    pub fn commands_mut(&mut self) -> &mut HashMap<CommandType, Vec<Command>> {
        &mut self.commands
    }

    pub fn move_(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Move)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ));
        self
    }

    pub fn fade(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Fade)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ));
        self
    }

    pub fn rotate(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Rotate)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ));
        self
    }

    pub fn scale(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: impl Into<f64>,
        end: impl Into<f64>,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Scale)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Scalar(start.into()),
                CommandValue::Scalar(end.into()),
            ));
        self
    }

    /// `Anchor(startTime, endTime, start, end, easing)` inside a loop group.
    pub fn anchor(
        &mut self,
        start_time: impl Into<f64>,
        end_time: impl Into<f64>,
        start: Vec2,
        end: Vec2,
        easing: OsbEasing,
    ) -> &mut Self {
        self.commands
            .entry(CommandType::Anchor)
            .or_default()
            .push(Command::new(
                start_time.into(),
                end_time.into(),
                easing,
                CommandValue::Vector2(start),
                CommandValue::Vector2(end),
            ));
        self
    }
}
