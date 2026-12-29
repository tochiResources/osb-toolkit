//! Resolves a request's gameplay mods and generated auto replay.

use osb_api::media::{ReplayMode, StoryboardVideoRequest};
use osb_gameplay::replay::generate_auto_replay;
use osb_gameplay::types::mods::{ActiveMods, Mod};
use osb_gameplay::types::replay::Replay;
use osb_runtime::mapset::Beatmap;

/// Default mods when the request does not choose any: Cinema showcases the
/// storyboard (auto-plays and hides gameplay), like osu!'s Cinema mod.
pub(crate) fn resolve_mods(request: &StoryboardVideoRequest) -> Result<ActiveMods, String> {
    if let Some(tokens) = &request.mods {
        return ActiveMods::parse(tokens);
    }
    if explicit_replay(request) || request.replay_mode.is_some() {
        return Ok(ActiveMods::empty());
    }
    ActiveMods::from_mods(vec![Mod::Cinema])
}

pub(crate) fn explicit_replay(request: &StoryboardVideoRequest) -> bool {
    request
        .replay_path
        .as_deref()
        .is_some_and(|path| !path.trim().is_empty())
}

/// Generates an automated replay when no explicit replay is supplied and an
/// automation mod / replay mode asks for one.
pub(crate) fn generated_replay(
    request: &StoryboardVideoRequest,
    beatmap: Option<&Beatmap>,
    mods: &ActiveMods,
) -> Option<Replay> {
    if explicit_replay(request) || mods.cinema() {
        return None;
    }
    let mode = request.replay_mode.unwrap_or(ReplayMode::None);
    let wants = mode != ReplayMode::None || mods.autoplay() || mods.autopilot() || mods.relax();
    if !wants {
        return None;
    }
    let delayed = mode == ReplayMode::Autopilot || mods.autopilot();
    beatmap.map(|map| generate_auto_replay(map, mods, delayed))
}
