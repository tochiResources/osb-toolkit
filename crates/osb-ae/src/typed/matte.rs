//! Track mattes.

use super::bytes::be_u32;
use super::project::Layer;

/// The matte mode (`ldta` byte 107).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum MatteMode {
    Alpha,
    AlphaInverted,
    Luma,
    LumaInverted,
    Other(u8),
}

impl MatteMode {
    pub fn from_code(code: u8) -> Option<Self> {
        Some(match code {
            0 => return None,
            1 => Self::Alpha,
            2 => Self::AlphaInverted,
            3 => Self::Luma,
            4 => Self::LumaInverted,
            other => Self::Other(other),
        })
    }
}

/// The track matte of a layer.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct TrackMatte {
    pub mode: MatteMode,
    /// The matte layer id when stored; `None` when 0 or absent.
    pub layer: Option<u32>,
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    pub fn track_matte(&self) -> Option<TrackMatte> {
        let ldta = self.chunk.child(b"ldta")?.bytes()?;
        let mode = MatteMode::from_code(*ldta.get(107)?)?;
        let layer = be_u32(ldta, 160).filter(|id| *id != 0);
        Some(TrackMatte { mode, layer })
    }
}
