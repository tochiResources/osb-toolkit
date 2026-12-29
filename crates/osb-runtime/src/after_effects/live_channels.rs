use super::*;

pub(crate) fn live_channels(rows: &[&AeKeyframeRow]) -> Vec<AeChannel> {
    let mut channels: Vec<AeChannel> = Vec::new();
    let mut order: Vec<(String, String, Vec<&AeKeyframeRow>)> = Vec::new();
    for row in rows {
        match order
            .iter_mut()
            .find(|(property, axis, _)| *property == row.property && *axis == row.axis)
        {
            Some((_, _, list)) => list.push(row),
            None => order.push((row.property.clone(), row.axis.clone(), vec![row])),
        }
    }
    for (property, axis, mut list) in order {
        list.sort_by_key(|row| row.key_index);
        let keyframes = list
            .into_iter()
            .map(|row| AeKeyframe {
                time: row.time_ms,
                value: row.value_num.unwrap_or(0.0),
                text: row.value_text.clone(),
                easing: row.easing,
                bezier: match (
                    row.ae_easing_x1,
                    row.ae_easing_y1,
                    row.ae_easing_x2,
                    row.ae_easing_y2,
                ) {
                    (Some(x1), Some(y1), Some(x2), Some(y2)) => {
                        Some(CubicBezierEasing::new(x1, y1, x2, y2))
                    }
                    _ => None,
                },
                hold: row.hold,
            })
            .collect();
        channels.push(AeChannel {
            property,
            axis,
            keyframes,
        });
    }
    channels
}
