#[allow(unused_imports)]
use super::*;

// -- timeline dispatch ------------------------------------------------------

pub(super) fn parse_timeline(value: &Value) -> Result<Timeline, String> {
    let mut timeline = Timeline::new();
    if let Some(clips) = value.get("clips").and_then(Value::as_array) {
        for clip in clips {
            let start = clip.get("start").and_then(Value::as_f64).unwrap_or(0.0);
            let channel = clip.get("channel").unwrap_or(clip);
            timeline.add(parse_channel(channel)?, start);
        }
    }
    if let Some(children) = value.get("children").and_then(Value::as_array) {
        for child in children {
            timeline.add_child(parse_timeline(child)?);
        }
    }
    Ok(timeline)
}

pub(super) fn timeline_json(timeline: &Timeline) -> Value {
    let clips: Vec<Value> = timeline
        .clips
        .iter()
        .map(|clip: &TimelineClip| {
            json!({ "start": clip.start, "channel": channel_json(&clip.channel) })
        })
        .collect();
    let children: Vec<Value> = timeline.children.iter().map(timeline_json).collect();
    json!({ "clips": clips, "children": children })
}

pub(super) fn dispatch_timeline(name: &str, input: &Value) -> Result<Value, String> {
    let timeline = input
        .get("timeline")
        .map(parse_timeline)
        .transpose()?
        .unwrap_or_default();
    Ok(match name {
        "new" => timeline_json(&Timeline::new()),
        "duration" | "durationOf" => json!(timeline.duration()),
        "timeRange" | "timeRangeOf" => match timeline.time_range() {
            Some((start, end)) => json!({ "start": start, "end": end }),
            None => Value::Null,
        },
        "shift" | "shiftTimeline" => {
            let mut shifted = timeline;
            shifted.shift(number(input, "delta", 0.0));
            timeline_json(&shifted)
        }
        "scale" | "scaleTimeline" => {
            let mut scaled = timeline;
            scaled.scale(number(input, "factor", 1.0), number(input, "anchor", 0.0));
            timeline_json(&scaled)
        }
        "reverse" | "reverseTimeline" => {
            let end = number(input, "end", timeline.duration());
            let mut reversed = timeline;
            reversed.reverse(number(input, "start", 0.0), end);
            timeline_json(&reversed)
        }
        "repeat" | "repeatTimeline" => timeline_json(&timeline.repeat(
            usize_field(input, "count", 2),
            bool_field(input, "pingPong", false),
        )),
        "stagger" | "staggerTimeline" => {
            timeline_json(&timeline.stagger(number(input, "step", 0.0)))
        }
        "slice" | "sliceTimeline" => {
            let end = number(input, "end", timeline.duration());
            timeline_json(&timeline.slice(number(input, "start", 0.0), end))
        }
        "flush" | "flushTimeline" => timeline_json(&timeline.flush()),
        "merge" | "mergeTimelines" => {
            let other = input
                .get("other")
                .map(parse_timeline)
                .transpose()?
                .unwrap_or_default();
            timeline_json(&timeline.merge(&other))
        }
        "add" | "addToTimeline" => {
            let channel = input
                .get("channel")
                .ok_or_else(|| "add needs a `channel`".to_string())?;
            let mut added = timeline;
            added.add(parse_channel(channel)?, number(input, "start", 0.0));
            timeline_json(&added)
        }
        "group" | "addGroup" => {
            let mut grouped = timeline;
            let child = input
                .get("child")
                .map(parse_timeline)
                .transpose()?
                .unwrap_or_default();
            grouped.add_child(child);
            timeline_json(&grouped)
        }
        "allClips" | "flattenTimeline" => {
            let clips: Vec<Value> = timeline
                .all_clips()
                .iter()
                .map(|clip| json!({ "start": clip.start, "channel": channel_json(&clip.channel) }))
                .collect();
            Value::Array(clips)
        }
        "childCount" => json!(timeline.child_count()),
        "clipCount" => json!(timeline.clip_count()),
        other => return Err(format!("unknown timeline helper: {other}")),
    })
}
