//! osu!standard gameplay mods, their compatibility rules and active-mod state.

use std::fmt;

/// An osu!standard mod from `osu.Game.Rulesets.Osu/Mods`.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, PartialOrd, Ord)]
pub enum Mod {
    ApproachDifferent,
    AccuracyChallenge,
    Alternate,
    Autopilot,
    Autoplay,
    BarrelRoll,
    Blinds,
    Bubbles,
    Classic,
    Cinema,
    Daycore,
    Deflate,
    DifficultyAdjust,
    DoubleTime,
    Easy,
    Flashlight,
    FreezeFrame,
    Grow,
    HalfTime,
    HardRock,
    Hidden,
    Magnetised,
    Mirror,
    Muted,
    Nightcore,
    NoFail,
    NoScope,
    Perfect,
    Random,
    Relax,
    Repel,
    SingleTap,
    SpinIn,
    SpunOut,
    StrictTracking,
    SuddenDeath,
    Synesthesia,
    TouchDevice,
    TargetPractice,
    Traceable,
    Transform,
    Wiggle,
}

impl Mod {
    /// Every supported mod in a stable order.
    pub const ALL: &'static [Mod] = &[
        Mod::ApproachDifferent,
        Mod::AccuracyChallenge,
        Mod::Alternate,
        Mod::Autopilot,
        Mod::Autoplay,
        Mod::BarrelRoll,
        Mod::Blinds,
        Mod::Bubbles,
        Mod::Classic,
        Mod::Cinema,
        Mod::Daycore,
        Mod::Deflate,
        Mod::DifficultyAdjust,
        Mod::DoubleTime,
        Mod::Easy,
        Mod::Flashlight,
        Mod::FreezeFrame,
        Mod::Grow,
        Mod::HalfTime,
        Mod::HardRock,
        Mod::Hidden,
        Mod::Magnetised,
        Mod::Mirror,
        Mod::Muted,
        Mod::Nightcore,
        Mod::NoFail,
        Mod::NoScope,
        Mod::Perfect,
        Mod::Random,
        Mod::Relax,
        Mod::Repel,
        Mod::SingleTap,
        Mod::SpinIn,
        Mod::SpunOut,
        Mod::StrictTracking,
        Mod::SuddenDeath,
        Mod::Synesthesia,
        Mod::TouchDevice,
        Mod::TargetPractice,
        Mod::Traceable,
        Mod::Transform,
        Mod::Wiggle,
    ];

    /// The mod's acronym (as used by osu! and the `mods` request field).
    pub fn acronym(self) -> &'static str {
        match self {
            Mod::ApproachDifferent => "AD",
            Mod::AccuracyChallenge => "AC",
            Mod::Alternate => "AL",
            Mod::Autopilot => "AP",
            Mod::Autoplay => "AT",
            Mod::BarrelRoll => "BR",
            Mod::Blinds => "BL",
            Mod::Bubbles => "BU",
            Mod::Classic => "CL",
            Mod::Cinema => "CN",
            Mod::Daycore => "DC",
            Mod::Deflate => "DF",
            Mod::DifficultyAdjust => "DA",
            Mod::DoubleTime => "DT",
            Mod::Easy => "EZ",
            Mod::Flashlight => "FL",
            Mod::FreezeFrame => "FR",
            Mod::Grow => "GR",
            Mod::HalfTime => "HT",
            Mod::HardRock => "HR",
            Mod::Hidden => "HD",
            Mod::Magnetised => "MG",
            Mod::Mirror => "MR",
            Mod::Muted => "MU",
            Mod::Nightcore => "NC",
            Mod::NoFail => "NF",
            Mod::NoScope => "NS",
            Mod::Perfect => "PF",
            Mod::Random => "RD",
            Mod::Relax => "RX",
            Mod::Repel => "RP",
            Mod::SingleTap => "SG",
            Mod::SpinIn => "SI",
            Mod::SpunOut => "SO",
            Mod::StrictTracking => "ST",
            Mod::SuddenDeath => "SD",
            Mod::Synesthesia => "SY",
            Mod::TouchDevice => "TD",
            Mod::TargetPractice => "TP",
            Mod::Traceable => "TC",
            Mod::Transform => "TR",
            Mod::Wiggle => "WG",
        }
    }

    /// The mod's display name.
    pub fn name(self) -> &'static str {
        match self {
            Mod::ApproachDifferent => "Approach Different",
            Mod::AccuracyChallenge => "Accuracy Challenge",
            Mod::Alternate => "Alternate",
            Mod::Autopilot => "Autopilot",
            Mod::Autoplay => "Autoplay",
            Mod::BarrelRoll => "Barrel Roll",
            Mod::Blinds => "Blinds",
            Mod::Bubbles => "Bubbles",
            Mod::Classic => "Classic",
            Mod::Cinema => "Cinema",
            Mod::Daycore => "Daycore",
            Mod::Deflate => "Deflate",
            Mod::DifficultyAdjust => "Difficulty Adjust",
            Mod::DoubleTime => "Double Time",
            Mod::Easy => "Easy",
            Mod::Flashlight => "Flashlight",
            Mod::FreezeFrame => "Freeze Frame",
            Mod::Grow => "Grow",
            Mod::HalfTime => "Half Time",
            Mod::HardRock => "Hard Rock",
            Mod::Hidden => "Hidden",
            Mod::Magnetised => "Magnetised",
            Mod::Mirror => "Mirror",
            Mod::Muted => "Muted",
            Mod::Nightcore => "Nightcore",
            Mod::NoFail => "No Fail",
            Mod::NoScope => "No Scope",
            Mod::Perfect => "Perfect",
            Mod::Random => "Random",
            Mod::Relax => "Relax",
            Mod::Repel => "Repel",
            Mod::SingleTap => "Single Tap",
            Mod::SpinIn => "Spin In",
            Mod::SpunOut => "Spun Out",
            Mod::StrictTracking => "Strict Tracking",
            Mod::SuddenDeath => "Sudden Death",
            Mod::Synesthesia => "Synesthesia",
            Mod::TouchDevice => "Touch Device",
            Mod::TargetPractice => "Target Practice",
            Mod::Traceable => "Traceable",
            Mod::Transform => "Transform",
            Mod::Wiggle => "Wiggle",
        }
    }

    /// Parses an acronym or display name (case/spacing insensitive).
    pub fn parse(token: &str) -> Option<Mod> {
        let normalized: String = token
            .chars()
            .filter(|character| character.is_ascii_alphanumeric())
            .flat_map(char::to_lowercase)
            .collect();
        if normalized.is_empty() {
            return None;
        }
        Mod::ALL.iter().copied().find(|mod_| {
            normalized == mod_.acronym().to_ascii_lowercase()
                || normalized == normalize(mod_.name())
        })
    }

    /// Mods that cannot be combined with this mod, following osu!'s
    /// `IncompatibleMods` declarations (including marker-interface rules).
    pub fn incompatible_with(self) -> &'static [Mod] {
        match self {
            Mod::ApproachDifferent => &[
                Mod::Hidden,
                Mod::Grow,
                Mod::Deflate,
                Mod::SpinIn,
                Mod::TargetPractice,
                Mod::FreezeFrame,
            ],
            Mod::AccuracyChallenge => &[
                Mod::NoFail,
                Mod::Relax,
                Mod::Autoplay,
                Mod::Easy,
                Mod::Perfect,
                Mod::Autopilot,
            ],
            Mod::Alternate => &[Mod::SingleTap, Mod::Autoplay, Mod::Relax, Mod::Cinema],
            Mod::Autopilot => &[
                Mod::SpunOut,
                Mod::Relax,
                Mod::NoFail,
                Mod::SuddenDeath,
                Mod::Perfect,
                Mod::AccuracyChallenge,
                Mod::Autoplay,
                Mod::Magnetised,
                Mod::Repel,
            ],
            Mod::Autoplay => &[
                Mod::Cinema,
                Mod::Relax,
                Mod::NoFail,
                Mod::SuddenDeath,
                Mod::Perfect,
                Mod::AccuracyChallenge,
                Mod::Magnetised,
                Mod::Repel,
                Mod::Autopilot,
                Mod::SpunOut,
                Mod::Alternate,
                Mod::SingleTap,
            ],
            Mod::BarrelRoll => &[Mod::Bubbles],
            Mod::Blinds => &[Mod::Flashlight],
            Mod::Bubbles => &[Mod::BarrelRoll, Mod::Magnetised, Mod::Repel],
            Mod::Classic => &[Mod::StrictTracking],
            Mod::Cinema => &[
                Mod::Autoplay,
                Mod::Relax,
                Mod::NoFail,
                Mod::SuddenDeath,
                Mod::Perfect,
                Mod::AccuracyChallenge,
                Mod::Magnetised,
                Mod::Autopilot,
                Mod::SpunOut,
                Mod::Alternate,
                Mod::SingleTap,
                Mod::Repel,
            ],
            Mod::Daycore | Mod::DoubleTime | Mod::HalfTime | Mod::Nightcore => {
                &[Mod::Daycore, Mod::DoubleTime, Mod::HalfTime, Mod::Nightcore]
            }
            Mod::Deflate | Mod::Grow => &[
                Mod::ApproachDifferent,
                Mod::Traceable,
                Mod::SpinIn,
                Mod::Grow,
                Mod::Deflate,
            ],
            Mod::DifficultyAdjust => &[Mod::Easy, Mod::HardRock],
            Mod::Easy => &[Mod::HardRock, Mod::DifficultyAdjust, Mod::AccuracyChallenge],
            Mod::Flashlight => &[Mod::Blinds],
            Mod::FreezeFrame => &[Mod::ApproachDifferent],
            Mod::HardRock => &[Mod::Easy, Mod::DifficultyAdjust, Mod::Mirror],
            Mod::Hidden => &[Mod::ApproachDifferent, Mod::Traceable, Mod::SpinIn],
            Mod::Magnetised => &[
                Mod::Autopilot,
                Mod::Wiggle,
                Mod::Transform,
                Mod::Autoplay,
                Mod::Relax,
                Mod::Repel,
                Mod::Bubbles,
            ],
            Mod::Mirror => &[Mod::HardRock],
            Mod::Muted => &[],
            Mod::NoFail => &[
                Mod::Relax,
                Mod::SuddenDeath,
                Mod::Perfect,
                Mod::AccuracyChallenge,
                Mod::Autoplay,
                Mod::Autopilot,
            ],
            Mod::NoScope => &[],
            Mod::Perfect => &[
                Mod::NoFail,
                Mod::Relax,
                Mod::Autoplay,
                Mod::SuddenDeath,
                Mod::AccuracyChallenge,
                Mod::Autopilot,
            ],
            Mod::Random => &[Mod::TargetPractice],
            Mod::Relax => &[
                Mod::NoFail,
                Mod::SuddenDeath,
                Mod::Perfect,
                Mod::AccuracyChallenge,
                Mod::Autoplay,
                Mod::Autopilot,
                Mod::Magnetised,
                Mod::Alternate,
                Mod::SingleTap,
            ],
            Mod::Repel => &[
                Mod::Autopilot,
                Mod::Wiggle,
                Mod::Transform,
                Mod::Autoplay,
                Mod::Magnetised,
                Mod::Bubbles,
            ],
            Mod::SingleTap => &[Mod::Alternate, Mod::Autoplay, Mod::Relax, Mod::Cinema],
            Mod::SpinIn => &[
                Mod::ApproachDifferent,
                Mod::Traceable,
                Mod::Grow,
                Mod::Deflate,
                Mod::Hidden,
            ],
            Mod::SpunOut => &[Mod::Autoplay, Mod::Autopilot, Mod::TargetPractice],
            Mod::StrictTracking => &[Mod::Classic, Mod::TargetPractice],
            Mod::SuddenDeath => &[
                Mod::NoFail,
                Mod::Relax,
                Mod::Autoplay,
                Mod::Perfect,
                Mod::Autopilot,
                Mod::TargetPractice,
            ],
            Mod::Synesthesia => &[],
            Mod::TouchDevice => &[],
            Mod::TargetPractice => &[
                Mod::ApproachDifferent,
                Mod::Traceable,
                Mod::Random,
                Mod::SpunOut,
                Mod::StrictTracking,
                Mod::SuddenDeath,
            ],
            Mod::Traceable => &[
                Mod::Hidden,
                Mod::Grow,
                Mod::Deflate,
                Mod::SpinIn,
                Mod::TargetPractice,
            ],
            Mod::Transform => &[Mod::Wiggle, Mod::Magnetised, Mod::Repel],
            Mod::Wiggle => &[Mod::Transform, Mod::Magnetised, Mod::Repel],
        }
    }

    /// Whether `a` and `b` may be enabled together.
    pub fn compatible(a: Mod, b: Mod) -> bool {
        a != b && !a.incompatible_with().contains(&b) && !b.incompatible_with().contains(&a)
    }
}

impl fmt::Display for Mod {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "{} ({})", self.acronym(), self.name())
    }
}

fn normalize(name: &str) -> String {
    name.chars()
        .filter(|character| character.is_ascii_alphanumeric())
        .flat_map(char::to_lowercase)
        .collect()
}

/// A validated set of active mods.
#[derive(Debug, Clone, Default, PartialEq, Eq)]
pub struct ActiveMods {
    mods: Vec<Mod>,
}

impl ActiveMods {
    pub fn empty() -> Self {
        ActiveMods { mods: Vec::new() }
    }

    pub fn from_mods(mods: Vec<Mod>) -> Result<Self, String> {
        let mut active = Vec::new();
        for mod_ in mods {
            if active.contains(&mod_) {
                continue;
            }
            if let Some(other) = active
                .iter()
                .copied()
                .find(|other| !Mod::compatible(*other, mod_))
            {
                return Err(format!(
                    "mods {} and {} are incompatible",
                    other.acronym(),
                    mod_.acronym()
                ));
            }
            active.push(mod_);
        }
        Ok(ActiveMods { mods: active })
    }

    /// Parses a request's mod list. `NoMod`/`NM`/`None` in a single-item list
    /// produces an empty set.
    pub fn parse(tokens: &[String]) -> Result<Self, String> {
        let mut mods = Vec::new();
        let mut saw_nomod = false;
        for token in tokens {
            let trimmed = token.trim();
            if trimmed.is_empty() {
                continue;
            }
            let normalized = normalize(trimmed);
            if normalized == "nomod" || normalized == "nm" || normalized == "none" {
                saw_nomod = true;
                continue;
            }
            let Some(mod_) = Mod::parse(trimmed) else {
                return Err(format!("unknown mod: {trimmed}"));
            };
            mods.push(mod_);
        }
        if saw_nomod && !mods.is_empty() {
            return Err("NoMod cannot be combined with other mods".to_string());
        }
        Self::from_mods(mods)
    }

    pub fn has(&self, mod_: Mod) -> bool {
        self.mods.contains(&mod_)
    }

    pub fn mods(&self) -> &[Mod] {
        &self.mods
    }

    pub fn is_empty(&self) -> bool {
        self.mods.is_empty()
    }

    /// Playback speed multiplier from DT/NC/HT/DC.
    pub fn rate(&self) -> f64 {
        if self.has(Mod::DoubleTime) || self.has(Mod::Nightcore) {
            1.5
        } else if self.has(Mod::HalfTime) || self.has(Mod::Daycore) {
            0.75
        } else {
            1.0
        }
    }

    /// Whether the rate mod changes pitch (Nightcore/Daycore) instead of
    /// keeping pitch (DoubleTime/HalfTime).
    pub fn pitch_shift(&self) -> bool {
        self.has(Mod::Nightcore) || self.has(Mod::Daycore)
    }

    pub fn cinema(&self) -> bool {
        self.has(Mod::Cinema)
    }
    pub fn autoplay(&self) -> bool {
        self.has(Mod::Autoplay) || self.has(Mod::Cinema)
    }
    pub fn autopilot(&self) -> bool {
        self.has(Mod::Autopilot)
    }
    pub fn relax(&self) -> bool {
        self.has(Mod::Relax)
    }
    pub fn hidden(&self) -> bool {
        self.has(Mod::Hidden)
    }
    pub fn hard_rock(&self) -> bool {
        self.has(Mod::HardRock)
    }
    pub fn easy(&self) -> bool {
        self.has(Mod::Easy)
    }
    pub fn mirror(&self) -> bool {
        self.has(Mod::Mirror)
    }
    pub fn flashlight(&self) -> bool {
        self.has(Mod::Flashlight)
    }
    pub fn blinds(&self) -> bool {
        self.has(Mod::Blinds)
    }
    pub fn no_scope(&self) -> bool {
        self.has(Mod::NoScope)
    }
    pub fn muted(&self) -> bool {
        self.has(Mod::Muted)
    }
    pub fn freeze_frame(&self) -> bool {
        self.has(Mod::FreezeFrame)
    }
    pub fn approach_different(&self) -> bool {
        self.has(Mod::ApproachDifferent)
    }
    pub fn grow(&self) -> bool {
        self.has(Mod::Grow)
    }
    pub fn deflate(&self) -> bool {
        self.has(Mod::Deflate)
    }
    pub fn spin_in(&self) -> bool {
        self.has(Mod::SpinIn)
    }
    pub fn traceable(&self) -> bool {
        self.has(Mod::Traceable)
    }
    pub fn synesthesia(&self) -> bool {
        self.has(Mod::Synesthesia)
    }
    pub fn barrel_roll(&self) -> bool {
        self.has(Mod::BarrelRoll)
    }
    pub fn wiggle(&self) -> bool {
        self.has(Mod::Wiggle)
    }
    pub fn transform(&self) -> bool {
        self.has(Mod::Transform)
    }
    pub fn target_practice(&self) -> bool {
        self.has(Mod::TargetPractice)
    }
    pub fn random_positions(&self) -> bool {
        self.has(Mod::Random)
    }
    pub fn difficulty_adjust(&self) -> bool {
        self.has(Mod::DifficultyAdjust)
    }
}
