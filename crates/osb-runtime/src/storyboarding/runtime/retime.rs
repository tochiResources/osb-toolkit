//! Shifts a whole storyboard in time (for example to preserve negative
//! storyboard pre-roll before audio time zero).

use super::*;

impl Storyboard {
    /// Adds `delta` milliseconds to every command, loop/trigger group, group
    /// transform and sample time. Loop/trigger child commands stay relative to
    /// their group. Active spans with explicit points shift too.
    pub fn shift_time(&mut self, delta: f64) {
        if delta == 0.0 {
            return;
        }
        for layer in &mut self.layers {
            shift_spans(&mut layer.active_spans, delta);
            if let Some(transform) = layer.transform_mut() {
                shift_sprite(transform, delta);
            }
            for sprite in layer.sprites_mut() {
                shift_sprite(sprite, delta);
            }
            for sample in layer.samples_mut() {
                sample.time += delta;
                shift_spans(&mut sample.active_spans, delta);
            }
        }
    }
}

fn shift_spans(spans: &mut [crate::storyboarding::spans::ActiveSpan], delta: f64) {
    for span in spans {
        if let Some(point) = span.in_point.as_mut() {
            *point += delta;
        }
        if let Some(point) = span.out_point.as_mut() {
            *point += delta;
        }
    }
}

fn shift_sprite(sprite: &mut OsbSprite, delta: f64) {
    // Collect the top-level commands as the shared `KindedCommand` helper list,
    // shift them with `shift_commands`, then write them back.
    let mut kinded: Vec<crate::storyboarding::helpers::KindedCommand> = Vec::new();
    for (&kind, commands) in sprite.commands_mut().iter_mut() {
        for command in commands.iter() {
            kinded.push((kind, *command));
        }
        commands.clear();
    }
    crate::storyboarding::helpers::shift_commands(&mut kinded, delta);
    for (kind, command) in kinded {
        sprite.commands_mut().entry(kind).or_default().push(command);
    }
    for group in sprite.loops_mut() {
        group.start_time += delta;
        group.end_time += delta;
    }
    for group in sprite.triggers_mut() {
        group.start_time += delta;
        group.end_time += delta;
    }
    shift_spans(&mut sprite.active_spans, delta);
}
