//! Composition and layer headers, exact rationals and blend modes.

use super::bytes::{array, be_i32, be_u16, be_u32, cstr, text, until_nul};
use super::project::{Comp, Item, Layer, TimeBase};

/// An exact fraction.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct Rational {
    pub num: i64,
    pub den: i64,
}

impl Rational {
    pub fn new(num: i64, den: i64) -> Option<Self> {
        Rational { num, den }.reduced()
    }

    pub fn to_f64(&self) -> Option<f64> {
        (self.den != 0).then_some(self.num as f64 / self.den as f64)
    }

    pub fn reduced(&self) -> Option<Self> {
        if self.den == 0 {
            return None;
        }
        let mut a = i128::from(self.num).unsigned_abs();
        let mut b = i128::from(self.den).unsigned_abs();
        let (mut x, mut y) = (a, b);
        while y != 0 {
            (x, y) = (y, x % y);
        }
        if x == 0 {
            x = 1;
        }
        a /= x;
        b /= x;
        let negative = (self.num < 0) != (self.den < 0);
        let num = i64::try_from(a).ok()?;
        let den = i64::try_from(b).ok()?;
        Some(Rational {
            num: if negative { num.checked_neg()? } else { num },
            den,
        })
    }

    fn plus_scaled(&self, other: &Rational, factor: &Rational) -> Option<Rational> {
        if self.den == 0 || other.den == 0 || factor.den == 0 {
            return None;
        }
        let scaled_num = i128::from(other.num).checked_mul(i128::from(factor.num))?;
        let scaled_den = i128::from(other.den).checked_mul(i128::from(factor.den))?;
        let den = i128::from(self.den).checked_mul(scaled_den)?;
        let num = i128::from(self.num)
            .checked_mul(scaled_den)?
            .checked_add(scaled_num.checked_mul(i128::from(self.den))?)?;
        Rational {
            num: i64::try_from(num).ok()?,
            den: i64::try_from(den).ok()?,
        }
        .reduced()
    }
}

/// Render quality.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum Quality {
    Draft,
    Best,
    Other(u8),
}

/// Layer blending/transfer mode.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum BlendMode {
    Normal,
    Dissolve,
    Darken,
    Lighten,
    Multiply,
    ColorBurn,
    ClassicColorBurn,
    Add,
    Overlay,
    SoftLight,
    HardLight,
    Difference,
    ClassicDifference,
    Exclusion,
    Hue,
    Saturation,
    Color,
    Luminosity,
    Screen,
    LinearDodge,
    LinearBurn,
    LinearLight,
    VividLight,
    PinLight,
    HardMix,
    LighterColor,
    DarkerColor,
    Subtract,
    Divide,
    ColorDodge,
    ClassicColorDodge,
    StencilAlpha,
    StencilLuma,
    SilhouetteAlpha,
    SilhouetteLuma,
    LuminescentPremultiply,
    AlphaAdd,
    Other(u8),
}

impl BlendMode {
    pub fn from_code(code: u8) -> Self {
        match code {
            0 | 2 => Self::Normal,
            3 => Self::Dissolve,
            4 => Self::Add,
            5 => Self::Multiply,
            6 => Self::Screen,
            7 => Self::Overlay,
            8 => Self::SoftLight,
            9 => Self::HardLight,
            10 => Self::Darken,
            11 => Self::Lighten,
            12 => Self::ClassicDifference,
            13 => Self::Hue,
            14 => Self::Saturation,
            15 => Self::Color,
            16 => Self::Luminosity,
            17 => Self::StencilAlpha,
            18 => Self::StencilLuma,
            19 => Self::SilhouetteAlpha,
            20 => Self::SilhouetteLuma,
            21 => Self::LuminescentPremultiply,
            22 => Self::AlphaAdd,
            23 => Self::ClassicColorDodge,
            24 => Self::ClassicColorBurn,
            25 => Self::Exclusion,
            26 => Self::Difference,
            27 => Self::ColorDodge,
            28 => Self::ColorBurn,
            29 => Self::LinearDodge,
            30 => Self::LinearBurn,
            31 => Self::LinearLight,
            32 => Self::VividLight,
            33 => Self::PinLight,
            34 => Self::HardMix,
            35 => Self::LighterColor,
            36 => Self::DarkerColor,
            37 => Self::Subtract,
            38 => Self::Divide,
            other => Self::Other(other),
        }
    }

    pub fn code(&self) -> u8 {
        match self {
            Self::Normal => 2,
            Self::Dissolve => 3,
            Self::Add => 4,
            Self::Multiply => 5,
            Self::Screen => 6,
            Self::Overlay => 7,
            Self::SoftLight => 8,
            Self::HardLight => 9,
            Self::Darken => 10,
            Self::Lighten => 11,
            Self::ClassicDifference => 12,
            Self::Hue => 13,
            Self::Saturation => 14,
            Self::Color => 15,
            Self::Luminosity => 16,
            Self::StencilAlpha => 17,
            Self::StencilLuma => 18,
            Self::SilhouetteAlpha => 19,
            Self::SilhouetteLuma => 20,
            Self::LuminescentPremultiply => 21,
            Self::AlphaAdd => 22,
            Self::ClassicColorDodge => 23,
            Self::ClassicColorBurn => 24,
            Self::Exclusion => 25,
            Self::Difference => 26,
            Self::ColorDodge => 27,
            Self::ColorBurn => 28,
            Self::LinearDodge => 29,
            Self::LinearBurn => 30,
            Self::LinearLight => 31,
            Self::VividLight => 32,
            Self::PinLight => 33,
            Self::HardMix => 34,
            Self::LighterColor => 35,
            Self::DarkerColor => 36,
            Self::Subtract => 37,
            Self::Divide => 38,
            Self::Other(code) => *code,
        }
    }

    /// Canonical After Effects name.
    pub fn name(&self) -> &'static str {
        match self {
            Self::Normal => "Normal",
            Self::Dissolve => "Dissolve",
            Self::Add => "Add",
            Self::Multiply => "Multiply",
            Self::Screen => "Screen",
            Self::Overlay => "Overlay",
            Self::SoftLight => "SoftLight",
            Self::HardLight => "HardLight",
            Self::Darken => "Darken",
            Self::Lighten => "Lighten",
            Self::ClassicDifference => "ClassicDifference",
            Self::Hue => "Hue",
            Self::Saturation => "Saturation",
            Self::Color => "Color",
            Self::Luminosity => "Luminosity",
            Self::StencilAlpha => "StencilAlpha",
            Self::StencilLuma => "StencilLuma",
            Self::SilhouetteAlpha => "SilhouetteAlpha",
            Self::SilhouetteLuma => "SilhouetteLuma",
            Self::LuminescentPremultiply => "LuminescentPremultiply",
            Self::AlphaAdd => "AlphaAdd",
            Self::ClassicColorDodge => "ClassicColorDodge",
            Self::ClassicColorBurn => "ClassicColorBurn",
            Self::Exclusion => "Exclusion",
            Self::Difference => "Difference",
            Self::ColorDodge => "ColorDodge",
            Self::ColorBurn => "ColorBurn",
            Self::LinearDodge => "LinearDodge",
            Self::LinearBurn => "LinearBurn",
            Self::LinearLight => "LinearLight",
            Self::VividLight => "VividLight",
            Self::PinLight => "PinLight",
            Self::HardMix => "HardMix",
            Self::LighterColor => "LighterColor",
            Self::DarkerColor => "DarkerColor",
            Self::Subtract => "Subtract",
            Self::Divide => "Divide",
            Self::Other(_) => "Normal",
        }
    }
}

/// A light type.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum LightType {
    Parallel,
    Spot,
    Point,
    Ambient,
    Other(u32),
}

/// A layer type.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum LayerType {
    Av,
    Light,
    Camera,
    Text,
    Shape,
    Other(u32),
}

/// Decoded fields of an `ldta` layer header.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct LayerHeader {
    pub id: u32,
    pub quality: Quality,
    /// Stretch numerator (signed) and denominator.
    pub stretch: i32,
    pub stretch_den: u32,
    pub start: Rational,
    pub in_relative: Rational,
    pub out_relative: Rational,
    pub flag_bytes: [u8; 3],
    pub source_id: Option<u32>,
    pub label: u8,
    pub name_copy: String,
    pub blend_mode: BlendMode,
    pub layer_type: LayerType,
    pub parent_id: Option<u32>,
    pub light_type_code: u32,
}

impl LayerHeader {
    /// Decode an `ldta` body.
    pub fn parse(ldta: &[u8]) -> Option<Self> {
        let time = |at: usize| {
            Some(Rational {
                num: i64::from(be_i32(ldta, at)?),
                den: i64::from(be_u32(ldta, at.checked_add(4)?)?),
            })
        };
        let source = be_u32(ldta, 40)?;
        let parent = be_u32(ldta, 132)?;
        Some(LayerHeader {
            id: be_u32(ldta, 0)?,
            quality: match *ldta.get(5)? {
                1 => Quality::Draft,
                2 => Quality::Best,
                other => Quality::Other(other),
            },
            stretch: be_i32(ldta, 8)?,
            stretch_den: be_u32(ldta, 108)?,
            start: time(12)?,
            in_relative: time(20)?,
            out_relative: time(28)?,
            flag_bytes: array::<3>(ldta, 37)?,
            source_id: (source != 0 && source != u32::MAX).then_some(source),
            label: *ldta.get(61)?,
            name_copy: text(until_nul(ldta.get(64..96)?)),
            blend_mode: BlendMode::from_code(*ldta.get(99)?),
            layer_type: match be_u32(ldta, 128)? {
                0 => LayerType::Av,
                1 => LayerType::Light,
                2 => LayerType::Camera,
                3 => LayerType::Text,
                4 => LayerType::Shape,
                other => LayerType::Other(other),
            },
            parent_id: (parent != 0).then_some(parent),
            light_type_code: be_u32(ldta, 136)?,
        })
    }

    fn flag(&self, byte: usize, mask: u8) -> bool {
        self.flag_bytes.get(byte).is_some_and(|b| b & mask != 0)
    }

    pub fn is_guide(&self) -> bool {
        self.flag(0, 0x02)
    }

    pub fn is_adjustment(&self) -> bool {
        self.flag(1, 0x02)
    }

    pub fn is_three_d(&self) -> bool {
        self.flag(1, 0x04)
    }

    pub fn is_auto_oriented(&self) -> bool {
        self.flag(1, 0x40)
    }

    pub fn is_solo(&self) -> bool {
        self.flag(1, 0x08)
    }

    pub fn is_null_object(&self) -> bool {
        self.flag(1, 0x80)
    }

    pub fn is_video_enabled(&self) -> bool {
        self.flag(2, 0x01)
    }

    pub fn is_enabled(&self) -> bool {
        self.is_video_enabled()
    }

    pub fn is_audio_enabled(&self) -> bool {
        self.flag(2, 0x02)
    }

    pub fn is_effects_enabled(&self) -> bool {
        self.flag(2, 0x04)
    }

    pub fn is_motion_blur(&self) -> bool {
        self.flag(2, 0x08)
    }

    pub fn is_locked(&self) -> bool {
        self.flag(2, 0x20)
    }

    pub fn is_shy(&self) -> bool {
        self.flag(2, 0x40)
    }

    pub fn collapses_transformations(&self) -> bool {
        self.flag(2, 0x80)
    }

    pub fn light_type(&self) -> Option<LightType> {
        (self.layer_type == LayerType::Light).then_some(match self.light_type_code {
            0 => LightType::Parallel,
            1 => LightType::Spot,
            2 => LightType::Point,
            3 => LightType::Ambient,
            other => LightType::Other(other),
        })
    }

    pub fn stretch_ratio(&self) -> Option<Rational> {
        Rational::new(i64::from(self.stretch), i64::from(self.stretch_den))
    }

    pub fn in_point(&self) -> Option<Rational> {
        self.start
            .plus_scaled(&self.in_relative, &self.stretch_ratio()?)
    }

    pub fn out_point(&self) -> Option<Rational> {
        self.start
            .plus_scaled(&self.out_relative, &self.stretch_ratio()?)
    }
}

/// A composition renderer.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Renderer {
    pub match_name: String,
    pub display_name: String,
}

/// Decoded fields of a composition's `cdta` chunk.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct CompHeader {
    pub time_base: TimeBase,
    pub frame_rate_fixed: u32,
    pub duration_units: u32,
    pub work_area_start_units: u32,
    pub work_area_end_units: Option<u32>,
    pub background: [u8; 3],
    pub shutter_angle: u32,
    pub width: u16,
    pub height: u16,
    pub pixel_aspect: Rational,
    pub motion_blur: bool,
    pub shutter_phase: Option<i32>,
    pub display_start: Option<Rational>,
}

impl CompHeader {
    pub fn parse(cdta: &[u8]) -> Option<Self> {
        let work_end = be_u32(cdta, 36)?;
        let authentic = cdta.get(0..4) == Some(&[0, 1, 0, 1][..]);
        let time_base = if authentic {
            let time_scale = u32::from(be_u16(cdta, 5)?) * 256 + u32::from(*cdta.get(7)?);
            TimeBase {
                frame_duration: time_scale.max(1),
                timescale: be_u32(cdta, 8)?,
            }
        } else {
            TimeBase {
                frame_duration: be_u32(cdta, 4)?,
                timescale: be_u32(cdta, 8)?,
            }
        };
        let shutter_angle = if authentic {
            u32::from(be_u16(cdta, 174)?)
        } else {
            be_u32(cdta, 172)?
        };
        Some(CompHeader {
            time_base,
            frame_rate_fixed: be_u32(cdta, 156)?,
            duration_units: be_u32(cdta, 44)?,
            work_area_start_units: be_u32(cdta, 28)?,
            work_area_end_units: (work_end != u32::MAX).then_some(work_end),
            background: array::<3>(cdta, 52)?,
            shutter_angle,
            width: be_u16(cdta, 140)?,
            height: be_u16(cdta, 142)?,
            pixel_aspect: Rational {
                num: i64::from(be_u32(cdta, 144)?),
                den: i64::from(be_u32(cdta, 148)?),
            },
            motion_blur: cdta.get(139)? & 0x08 != 0,
            shutter_phase: be_i32(cdta, 180),
            display_start: be_u32(cdta, 164)
                .zip(be_u32(cdta, 168))
                .map(|(num, den)| Rational {
                    num: i64::from(num),
                    den: i64::from(den),
                }),
        })
    }

    pub fn frame_rate(&self) -> Option<f64> {
        self.time_base.frame_rate()
    }

    pub fn duration_seconds(&self) -> Option<f64> {
        self.time_base
            .seconds(i32::try_from(self.duration_units).ok()?)
    }
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    pub fn id(&self) -> Option<u32> {
        be_u32(self.chunk.child(b"ldta")?.bytes()?, 0)
    }

    pub fn header(&self) -> Option<LayerHeader> {
        LayerHeader::parse(self.chunk.child(b"ldta")?.bytes()?)
    }

    pub fn is_enabled(&self) -> Option<bool> {
        self.header().map(|header| header.is_video_enabled())
    }

    pub fn is_audio_enabled(&self) -> Option<bool> {
        self.header().map(|header| header.is_audio_enabled())
    }

    pub fn is_effects_enabled(&self) -> Option<bool> {
        self.header().map(|header| header.is_effects_enabled())
    }
}

impl<'f, 'a: 'f> Comp<'f, 'a> {
    pub fn header(&self) -> Option<CompHeader> {
        CompHeader::parse(self.item.child(b"cdta")?.bytes()?)
    }

    pub fn name(&self) -> Option<String> {
        super::project::utf8_child(self.item).filter(|name| !name.is_empty())
    }

    pub fn duration_scale(&self) -> Option<u32> {
        let cdta = self.item.child(b"cdta")?.bytes()?;
        be_u32(cdta, 48)
            .filter(|den| *den != 0)
            .or_else(|| be_u32(cdta, 8).filter(|den| *den != 0))
    }

    pub fn duration_ratio(&self) -> Option<Rational> {
        let cdta = self.item.child(b"cdta")?.bytes()?;
        Some(Rational {
            num: i64::from(be_u32(cdta, 44)?),
            den: i64::from(self.duration_scale()?),
        })
    }

    pub fn renderer(&self) -> Option<Renderer> {
        let prin = self.item.child_list(b"PRin")?.child(b"prin")?.bytes()?;
        Some(Renderer {
            match_name: cstr(prin, 4, 32)?,
            display_name: cstr(prin, 52, 32)?,
        })
    }
}

impl<'f, 'a: 'f> Item<'f, 'a> {
    pub fn id(&self) -> Option<u32> {
        be_u32(self.chunk.child(b"idta")?.bytes()?, 16)
    }

    pub fn label(&self) -> Option<u8> {
        self.chunk.child(b"idta")?.bytes()?.get(58).copied()
    }
}
