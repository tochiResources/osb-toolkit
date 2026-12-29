use crate::math::Vec2;

use super::hitobject::{HitObject, HitObjectKind};

/// Applies osu!'s stack-height algorithm to the hit objects in place.
///
/// Version 6 and newer use the two-pass algorithm from
/// `OsuBeatmapProcessor.applyStacking`; older formats use `applyStackingOld`.
pub fn apply_stacking(
    objects: &mut [HitObject],
    stack_leniency: f64,
    approach_rate: f64,
    format_version: u32,
) {
    let preempt = preempt_ms(approach_rate);
    let stack_threshold = preempt * stack_leniency;
    for object in objects.iter_mut() {
        object.stack_height = 0;
    }
    if objects.is_empty() {
        return;
    }
    let snapshots: Vec<ObjectSnapshot> = objects
        .iter()
        .map(|object| ObjectSnapshot {
            start_time: object.start_time,
            end_time: object.end_time,
            position: object.position,
            end_position: object_end_position(object),
            is_spinner: matches!(object.kind, HitObjectKind::Spinner),
            is_slider: matches!(object.kind, HitObjectKind::Slider(_)),
        })
        .collect();
    if format_version >= 6 {
        apply_stacking_new(objects, &snapshots, stack_threshold);
    } else {
        apply_stacking_old(objects, &snapshots, stack_threshold);
    }
}

#[derive(Clone, Copy)]
struct ObjectSnapshot {
    start_time: f64,
    end_time: f64,
    position: Vec2,
    end_position: Vec2,
    is_spinner: bool,
    is_slider: bool,
}

fn apply_stacking_new(
    objects: &mut [HitObject],
    objects_info: &[ObjectSnapshot],
    stack_threshold: f64,
) {
    const STACK_DISTANCE: f64 = 3.0;
    let count = objects.len();
    let mut extended_end_index = count - 1;
    if count > 1 {
        for i in (0..count).rev() {
            let mut stack_base_index = i;
            for n in (stack_base_index + 1)..count {
                if objects_info[stack_base_index].is_spinner {
                    break;
                }
                if objects_info[n].is_spinner {
                    continue;
                }
                let end_time = objects_info[stack_base_index].end_time;
                if objects_info[n].start_time - end_time > stack_threshold {
                    break;
                }
                let distance = objects_info[stack_base_index]
                    .position
                    .distance(objects_info[n].position);
                let end_distance = objects_info[stack_base_index]
                    .end_position
                    .distance(objects_info[n].position);
                if distance < STACK_DISTANCE
                    || (objects_info[stack_base_index].is_slider && end_distance < STACK_DISTANCE)
                {
                    stack_base_index = n;
                    objects[n].stack_height = 0;
                }
            }
            if stack_base_index > extended_end_index {
                extended_end_index = stack_base_index;
                if extended_end_index == count - 1 {
                    break;
                }
            }
        }
    }

    let mut extended_start_index = 0usize;
    if extended_end_index == 0 {
        return;
    }
    for i in (1..=extended_end_index).rev() {
        if objects[i].stack_height != 0 || objects_info[i].is_spinner {
            continue;
        }
        let mut n = i;
        let mut current = i;
        if !objects_info[i].is_slider {
            while n > 0 {
                n -= 1;
                let object_n = n;
                if objects_info[object_n].is_spinner {
                    continue;
                }
                let end_time = objects_info[object_n].end_time;
                if objects_info[current].start_time - end_time > stack_threshold {
                    break;
                }
                if object_n < extended_start_index {
                    objects[object_n].stack_height = 0;
                    extended_start_index = object_n;
                }
                if objects_info[object_n].is_slider
                    && objects_info[object_n]
                        .end_position
                        .distance(objects_info[current].position)
                        < STACK_DISTANCE
                {
                    let offset = objects[current].stack_height - objects[object_n].stack_height + 1;
                    for j in (object_n + 1)..=i {
                        if objects_info[object_n]
                            .end_position
                            .distance(objects_info[j].position)
                            < STACK_DISTANCE
                        {
                            objects[j].stack_height -= offset;
                        }
                    }
                    break;
                }
                if objects_info[object_n]
                    .position
                    .distance(objects_info[current].position)
                    < STACK_DISTANCE
                {
                    objects[object_n].stack_height = objects[current].stack_height + 1;
                    current = object_n;
                }
            }
        } else {
            while n > 0 {
                n -= 1;
                let object_n = n;
                if objects_info[object_n].is_spinner {
                    continue;
                }
                if objects_info[current].start_time - objects_info[object_n].start_time
                    > stack_threshold
                {
                    break;
                }
                if objects_info[object_n]
                    .end_position
                    .distance(objects_info[current].position)
                    < STACK_DISTANCE
                {
                    objects[object_n].stack_height = objects[current].stack_height + 1;
                    current = object_n;
                }
            }
        }
    }
}

fn apply_stacking_old(
    objects: &mut [HitObject],
    objects_info: &[ObjectSnapshot],
    stack_threshold: f64,
) {
    const STACK_DISTANCE: f64 = 3.0;
    let count = objects.len();
    for i in 0..count {
        if objects[i].stack_height != 0 && !objects_info[i].is_slider {
            continue;
        }
        let mut start_time = objects_info[i].end_time;
        let mut slider_stack = 0i32;
        for j in (i + 1)..count {
            if objects_info[j].start_time - stack_threshold > start_time {
                break;
            }
            let position2 = if objects_info[i].is_slider {
                objects_info[i].end_position
            } else {
                objects_info[i].position
            };
            if objects_info[j].position.distance(objects_info[i].position) < STACK_DISTANCE {
                objects[i].stack_height += 1;
                start_time = objects_info[j].end_time;
            } else if objects_info[j].position.distance(position2) < STACK_DISTANCE {
                slider_stack += 1;
                objects[j].stack_height -= slider_stack;
                start_time = objects_info[j].end_time;
            }
        }
    }
}

fn object_end_position(object: &HitObject) -> Vec2 {
    match &object.kind {
        HitObjectKind::Slider(path) => object.position + path.position_at(1.0),
        _ => object.position,
    }
}

/// The visual stack offset in osu! pixels for a given stack height and circle size.
pub fn stack_offset(stack_height: i32, circle_size: f64) -> Vec2 {
    crate::common::OsuPlayfield::hitobject_stacking_offset(stack_height, circle_size)
}

fn preempt_ms(approach_rate: f64) -> f64 {
    if approach_rate > 5.0 {
        1200.0 - 150.0 * (approach_rate - 5.0)
    } else {
        1800.0 - 120.0 * approach_rate
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn overlapping_circles_stack() {
        let mut objects = vec![
            HitObject::new(0.0, 0.0, Vec2::new(100.0, 100.0), HitObjectKind::Circle),
            HitObject::new(10.0, 10.0, Vec2::new(100.0, 100.0), HitObjectKind::Circle),
        ];
        apply_stacking(&mut objects, 0.7, 5.0, 14);
        assert_eq!(objects[0].stack_height, 1);
        assert_eq!(objects[1].stack_height, 0);
    }

    #[test]
    fn circles_under_a_slider_tail_stack_negatively() {
        use crate::mapset::{CurveType, SliderPath};
        let path = SliderPath::new(
            vec![Vec2::ZERO, Vec2::new(100.0, 0.0)],
            CurveType::Linear,
            100.0,
        );
        let mut slider = HitObject::new(
            0.0,
            100.0,
            Vec2::new(100.0, 100.0),
            HitObjectKind::Slider(path),
        );
        slider.repeats = 1;
        let mut objects = vec![
            slider,
            HitObject::new(10.0, 10.0, Vec2::new(200.0, 100.0), HitObjectKind::Circle),
        ];
        apply_stacking(&mut objects, 0.7, 5.0, 14);
        assert_eq!(objects[1].stack_height, -1);
    }

    #[test]
    fn legacy_format_uses_old_stacking() {
        let mut objects = vec![
            HitObject::new(0.0, 0.0, Vec2::new(100.0, 100.0), HitObjectKind::Circle),
            HitObject::new(10.0, 10.0, Vec2::new(100.0, 100.0), HitObjectKind::Circle),
        ];
        apply_stacking(&mut objects, 0.7, 5.0, 5);
        assert_eq!(objects[0].stack_height, 1);
        assert_eq!(objects[1].stack_height, 0);
    }
}
