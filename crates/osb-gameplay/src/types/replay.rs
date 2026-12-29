use osb_runtime::math::Vec2;

/// One osu! replay button/action bitfield (`ReplayButtonState` in osu!stable).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub struct ReplayButtons(pub u8);

impl ReplayButtons {
    pub const NONE: ReplayButtons = ReplayButtons(0);
    pub const LEFT1: ReplayButtons = ReplayButtons(1);
    pub const RIGHT1: ReplayButtons = ReplayButtons(2);
    pub const LEFT2: ReplayButtons = ReplayButtons(4);
    pub const RIGHT2: ReplayButtons = ReplayButtons(8);
    pub const SMOKE: ReplayButtons = ReplayButtons(16);

    pub fn left(self) -> bool {
        self.0 & (Self::LEFT1.0 | Self::LEFT2.0) != 0
    }

    pub fn right(self) -> bool {
        self.0 & (Self::RIGHT1.0 | Self::RIGHT2.0) != 0
    }

    pub fn any_click(self) -> bool {
        self.left() || self.right()
    }

    pub fn smoke(self) -> bool {
        self.0 & Self::SMOKE.0 != 0
    }
}

/// One replay frame: a cursor position in playfield coordinates and the
/// pressed actions at that time.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ReplayFrame {
    /// Time in milliseconds on the beatmap audio timeline.
    pub time: f64,
    /// Cursor position in osu! playfield coordinates (`512x384`).
    pub position: Vec2,
    /// Pressed actions.
    pub buttons: ReplayButtons,
}

/// A parsed osu! replay (an `.osr` file).
#[derive(Debug, Clone, Default)]
pub struct Replay {
    /// The ruleset mode (`0` = osu!standard, `1` = taiko, `2` = catch, `3` = mania).
    pub mode: u8,
    /// The `.osr` format version.
    pub version: i32,
    pub beatmap_hash: String,
    pub player: String,
    pub mods: i32,
    pub total_score: i32,
    /// The replay frames in chronological order.
    pub frames: Vec<ReplayFrame>,
}

impl Replay {
    /// Builds a replay from already parsed frames.
    pub fn from_frames(frames: Vec<ReplayFrame>) -> Self {
        Replay {
            mode: 0,
            frames,
            ..Default::default()
        }
    }

    /// The replay's first and last frame times in milliseconds.
    pub fn time_range(&self) -> Option<(f64, f64)> {
        let first = self.frames.first()?.time;
        let last = self.frames.last()?.time;
        Some((first, last))
    }

    /// The cursor's playfield position at `time`, linearly interpolated between
    /// the surrounding frames (matching osu!'s replay input handler).
    pub fn position_at(&self, time: f64) -> Option<Vec2> {
        let first = self.frames.first()?;
        if time <= first.time {
            return Some(first.position);
        }
        let last = self.frames.last()?;
        if time >= last.time {
            return Some(last.position);
        }
        let index = self
            .frames
            .partition_point(|frame| frame.time < time)
            .min(self.frames.len() - 1);
        let end = self.frames[index];
        let start = self.frames[index - 1];
        let span = end.time - start.time;
        if span <= 0.0 {
            return Some(end.position);
        }
        let t = ((time - start.time) / span).clamp(0.0, 1.0);
        Some(start.position.lerp(end.position, t))
    }

    /// Whether any click button is pressed at `time`.
    pub fn clicking_at(&self, time: f64) -> bool {
        let Some(first) = self.frames.first() else {
            return false;
        };
        if time < first.time {
            return false;
        }
        let index = self
            .frames
            .partition_point(|frame| frame.time <= time)
            .saturating_sub(1);
        self.frames
            .get(index)
            .map(|frame| frame.buttons.any_click())
            .unwrap_or(false)
    }
}
