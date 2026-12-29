//! Pure command-list utilities over the 2D storyboard model.
//!
//! These are the canonical, state-free transforms an effect author reaches for
//! when a command list needs selecting, retiming, reversing, merging, splitting,
//! randomizing, aligning or quantizing. Commands live in per-channel lists in
//! the runtime, so a "command set" is a list of `(CommandType, Command)` pairs -
//! the kind travels with the command. The helpers take `&[KindedCommand]` and
//! return new lists (or mutate in place for the timing ops), so they compose and
//! are shared by the wire bridge and every SDK facade.

use crate::animations::keyframes::{Channel, FlattenMode};
use crate::animations::timeline::Timeline;
use crate::animations::{KeyframedValue, OsbEasing};
use crate::context::Rng;
use crate::math::{Color4, Vec2};

use super::{Command, CommandType, CommandValue, ParameterTypeValue};

/// A command together with the channel it belongs to.
pub type KindedCommand = (CommandType, Command);

#[cfg(test)]
mod tests;

mod commands;
pub use commands::*;
mod channel;
pub use channel::*;
