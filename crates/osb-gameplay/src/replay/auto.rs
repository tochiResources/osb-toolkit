//! osu! autoplay/autopilot replay generation, ported from
//! `osu.Game.Rulesets.Osu/Replays/OsuAutoGenerator`.

use osb_runtime::mapset::{Beatmap, HitObject, HitObjectKind};
use osb_runtime::math::Vec2;

use crate::hitobjects::approach_time;
use crate::types::mods::ActiveMods;
use crate::types::replay::{Replay, ReplayButtons, ReplayFrame};

const KEY_UP_DELAY: f64 = 50.0;
const SPINNER_CENTRE: Vec2 = Vec2::new(256.0, 192.0);
const SPIN_RADIUS: f64 = 50.0;

/// Generates a perfect automated replay for `beatmap`, optionally using
/// delayed cursor movements (the Autopilot behaviour) and rate mods.
pub fn generate_auto_replay(
    beatmap: &Beatmap,
    mods: &ActiveMods,
    delayed_movements: bool,
) -> Replay {
    if beatmap.hit_objects.is_empty() {
        return Replay::default();
    }
    let rate = mods.rate();
    let mut generator = Generator {
        beatmap,
        rate,
        delayed: delayed_movements,
        frames: Vec::new(),
        button_index: 0,
        od: beatmap.overall_difficulty,
        ar: beatmap.approach_rate,
    };
    generator.run();
    Replay::from_frames(generator.frames)
}

struct Generator<'a> {
    beatmap: &'a Beatmap,
    rate: f64,
    delayed: bool,
    frames: Vec<ReplayFrame>,
    button_index: usize,
    od: f64,
    ar: f64,
}

impl Generator<'_> {
    fn preempt(&self) -> f64 {
        approach_time(self.ar)
    }

    fn run(&mut self) {
        let objects = self.beatmap.hit_objects.clone();
        let first = &objects[0];
        self.add_frame(ReplayFrame {
            time: first.start_time - 1500.0,
            position: Vec2::new(256.0, 500.0),
            buttons: ReplayButtons::NONE,
        });
        for (index, object) in objects.iter().enumerate() {
            if self.delayed && index > 0 {
                self.add_delayed_movements(object, &objects[index - 1]);
            }
            self.add_hit_object(object);
        }
    }

    fn frame_delay(&self) -> f64 {
        (1000.0 / 60.0) * self.rate
    }

    fn time_delta(&self, start: f64, end: f64) -> f64 {
        (end - start) / self.rate
    }

    fn reaction_time(&self) -> f64 {
        100.0 * self.rate
    }

    fn windows(&self) -> Windows {
        let range =
            |min: f64, mid: f64, max: f64| Beatmap::difficulty_range(self.od, min, mid, max);
        Windows {
            ok: range(140.0, 100.0, 60.0),
            meh: range(200.0, 150.0, 100.0),
            miss: 400.0,
        }
    }

    fn stacked_position(object: &HitObject) -> Vec2 {
        object.position + object.stack_offset
    }

    fn stacked_end_position(object: &HitObject) -> Vec2 {
        object.position_at_time(object.end_time) + object.stack_offset
    }

    fn add_frame(&mut self, frame: ReplayFrame) {
        let index = self
            .frames
            .partition_point(|existing| existing.time <= frame.time);
        self.frames.insert(index, frame);
    }

    fn last_frame(&self) -> Option<ReplayFrame> {
        self.frames.last().copied()
    }

    fn add_delayed_movements(&mut self, object: &HitObject, previous: &HitObject) {
        let windows = self.windows();
        let end_time = previous.end_time;
        let start_time = object.start_time;
        let previous_spinner = matches!(previous.kind, HitObjectKind::Spinner);
        let is_spinner = matches!(object.kind, HitObjectKind::Spinner);
        let target_previous = Self::stacked_end_position(previous);
        let target_current = Self::stacked_position(object);
        let add_hold = |frames: &mut Vec<ReplayFrame>, time: f64| {
            let index = frames.partition_point(|frame| frame.time <= time);
            frames.insert(
                index,
                ReplayFrame {
                    time,
                    position: target_previous,
                    buttons: ReplayButtons::NONE,
                },
            );
        };
        let add_target = |frames: &mut Vec<ReplayFrame>, time: f64| {
            let index = frames.partition_point(|frame| frame.time <= time);
            frames.insert(
                index,
                ReplayFrame {
                    time,
                    position: target_current,
                    buttons: ReplayButtons::NONE,
                },
            );
        };
        let close = start_time - end_time < 1000.0;
        if start_time - windows.miss > end_time + windows.meh + 50.0 {
            if !previous_spinner && close {
                add_hold(&mut self.frames, end_time + windows.meh);
            }
            if !is_spinner {
                add_target(&mut self.frames, start_time - windows.miss);
            }
        } else if start_time - windows.meh > end_time + windows.meh + 50.0 {
            if !previous_spinner && close {
                add_hold(&mut self.frames, end_time + windows.meh);
            }
            if !is_spinner {
                add_target(&mut self.frames, start_time - windows.meh);
            }
        } else if start_time - windows.ok > end_time + windows.ok + 50.0 {
            if !previous_spinner && close {
                add_hold(&mut self.frames, end_time + windows.ok);
            }
            if !is_spinner {
                add_target(&mut self.frames, start_time - windows.ok);
            }
        }
    }

    fn add_hit_object(&mut self, object: &HitObject) {
        let mut start_position = Self::stacked_position(object);
        let mut easing = if self.delayed {
            OsbEasing::InOutCubic
        } else {
            OsbEasing::Out
        };
        let mut spinner_direction = -1.0;
        if matches!(object.kind, HitObjectKind::Spinner) {
            if spins_required(object, self.od) == 0 {
                return;
            }
            let previous = self
                .last_frame()
                .map(|frame| frame.position)
                .unwrap_or(start_position);
            let (position, direction) = spinner_start(previous);
            start_position = position;
            spinner_direction = direction;
            if (SPINNER_CENTRE - previous).length() > SPIN_RADIUS {
                easing = OsbEasing::In;
            }
        }
        if !self.frames.is_empty() {
            self.move_to(object, start_position, easing);
        }
        self.add_click_frames(object, start_position, spinner_direction);
    }

    fn move_to(&mut self, object: &HitObject, target: Vec2, easing: OsbEasing) {
        let Some(last) = self.last_frame() else {
            return;
        };
        let start = object.start_time;
        let preempt = self.preempt();
        let reaction = self.reaction_time();
        let wait_time = start - (preempt - reaction).max(0.0);
        let mut has_waited = false;
        let mut last_time = last.time;
        let mut last_position = last.position;
        if wait_time > last_time {
            self.add_frame(ReplayFrame {
                time: wait_time,
                position: last_position,
                buttons: last.buttons,
            });
            last_time = wait_time;
            has_waited = true;
        }
        let time_difference = self.time_delta(last_time, start);
        if time_difference > 0.0 {
            if !has_waited && self.frames.len() >= 2 && !last.buttons.any_click() {
                let last_last = self.frames[self.frames.len() - 2];
                if last.time > last_last.time {
                    let fraction =
                        ((last_time - last_last.time) / (start - last_last.time)).clamp(0.0, 1.0);
                    last_position = last_last.position.lerp(target, ease(easing, fraction));
                    if let Some(frame) = self.frames.last_mut() {
                        frame.position = last_position;
                    }
                }
            }
            let delay = self.frame_delay();
            if delay > 0.0 {
                let mut time = last_time + delay;
                let mut guard = 0usize;
                while time < start && guard < 100_000 {
                    let fraction = ((time - last_time) / (start - last_time)).clamp(0.0, 1.0);
                    let position = last_position.lerp(target, ease(easing, fraction));
                    self.add_frame(ReplayFrame {
                        time,
                        position,
                        buttons: last.buttons,
                    });
                    time += delay;
                    guard += 1;
                }
            }
        }
        if time_difference > 0.0 && time_difference < 266.0 {
            self.button_index += 1;
        } else {
            self.button_index = 0;
        }
    }

    fn add_click_frames(
        &mut self,
        object: &HitObject,
        start_position: Vec2,
        spinner_direction: f64,
    ) {
        let left = self.button_index.is_multiple_of(2);
        let action = if left {
            ReplayButtons::LEFT1
        } else {
            ReplayButtons::RIGHT1
        };
        let start = object.start_time;
        let end_time = object.end_time
            + KEY_UP_DELAY
            + if matches!(object.kind, HitObjectKind::Spinner) {
                1.0
            } else {
                0.0
            };
        self.add_frame(ReplayFrame {
            time: start,
            position: start_position,
            buttons: action,
        });
        let mut end_position = Self::stacked_end_position(object);
        match &object.kind {
            HitObjectKind::Spinner => {
                let difference = start_position - SPINNER_CENTRE;
                let radius = difference.length();
                let mut angle = if radius == 0.0 {
                    0.0
                } else {
                    difference.y.atan2(difference.x)
                };
                let mut previous = start;
                let delay = self.frame_delay();
                let mut next = start + delay;
                let mut guard = 0usize;
                let end = object.end_time;
                while next < end && guard < 100_000 {
                    let delta = self.time_delta(previous, next) * spinner_direction;
                    angle += delta / 20.0;
                    let position = SPINNER_CENTRE
                        + Vec2::new(angle.cos() * SPIN_RADIUS, angle.sin() * SPIN_RADIUS);
                    self.add_frame(ReplayFrame {
                        time: next,
                        position,
                        buttons: action,
                    });
                    previous = next;
                    next += delay;
                    guard += 1;
                }
                let delta = self.time_delta(previous, end) * spinner_direction;
                angle += delta / 20.0;
                end_position = SPINNER_CENTRE
                    + Vec2::new(angle.cos() * SPIN_RADIUS, angle.sin() * SPIN_RADIUS);
                self.add_frame(ReplayFrame {
                    time: end,
                    position: end_position,
                    buttons: action,
                });
            }
            HitObjectKind::Slider(_) => {
                let duration = (object.end_time - start).max(0.0);
                let delay = self.frame_delay();
                let mut j = delay;
                let mut guard = 0usize;
                while j < duration && guard < 100_000 {
                    let position = object.position_at_time(start + j) + object.stack_offset;
                    self.add_frame(ReplayFrame {
                        time: start + j,
                        position,
                        buttons: action,
                    });
                    j += delay;
                    guard += 1;
                }
                self.add_frame(ReplayFrame {
                    time: object.end_time,
                    position: entity_end_position(object),
                    buttons: action,
                });
            }
            _ => {}
        }
        let should_key_up = self
            .frames
            .last()
            .is_none_or(|frame| frame.time <= end_time);
        if should_key_up {
            self.add_frame(ReplayFrame {
                time: end_time,
                position: end_position,
                buttons: ReplayButtons::NONE,
            });
        } else {
            // Release the button after any overlapping objects finish.
            let last_time = self
                .frames
                .last()
                .map(|frame| frame.time)
                .unwrap_or(end_time)
                .max(end_time);
            self.add_frame(ReplayFrame {
                time: last_time + 0.001,
                position: end_position,
                buttons: ReplayButtons::NONE,
            });
        }
    }
}

fn entity_end_position(object: &HitObject) -> Vec2 {
    Generator::stacked_end_position(object)
}

struct Windows {
    ok: f64,
    meh: f64,
    miss: f64,
}

fn spins_required(spinner: &HitObject, od: f64) -> i32 {
    let seconds = ((spinner.end_time - spinner.start_time) / 1000.0).max(0.0);
    let minimum_rotations_per_second = 0.6 * Beatmap::difficulty_range(od, 3.0, 5.0, 7.5);
    (seconds * minimum_rotations_per_second) as i32
}

fn spinner_start(previous: Vec2) -> (Vec2, f64) {
    let offset = SPINNER_CENTRE - previous;
    let distance = offset.length();
    if distance > SPIN_RADIUS {
        let tangent = (distance * distance - SPIN_RADIUS * SPIN_RADIUS)
            .max(0.0)
            .sqrt();
        let angle = (SPIN_RADIUS / distance).clamp(-1.0, 1.0).asin();
        let mut direction = -1.0;
        let rotated = Vec2::new(
            offset.x * angle.cos() - offset.y * angle.sin(),
            offset.x * angle.sin() + offset.y * angle.cos(),
        );
        let rotated = rotated.normalized();
        let start = previous + rotated * tangent;
        if angle <= 0.0 {
            direction = 1.0;
        }
        (start, direction)
    } else if distance > 0.0 {
        (SPINNER_CENTRE - offset * (SPIN_RADIUS / distance), 1.0)
    } else {
        (SPINNER_CENTRE + Vec2::new(0.0, -SPIN_RADIUS), 1.0)
    }
}

#[derive(Clone, Copy)]
enum OsbEasing {
    Out,
    In,
    InOutCubic,
}

fn ease(easing: OsbEasing, t: f64) -> f64 {
    let t = t.clamp(0.0, 1.0);
    match easing {
        OsbEasing::Out => 1.0 - (1.0 - t) * (1.0 - t),
        OsbEasing::In => t * t,
        OsbEasing::InOutCubic => {
            if t < 0.5 {
                4.0 * t * t * t
            } else {
                1.0 - (-2.0 * t + 2.0).powi(3) / 2.0
            }
        }
    }
}
