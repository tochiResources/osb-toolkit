// Timeline helper client: composition, slicing, transforms and generic call.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example timeline

use osb_sdk::helpers::timeline::{
    add, all_clips, clip_count, duration, flush, group, merge, repeat, reverse, scale, shift,
    slice, stagger, time_range, Timeline, TimelineClip,
};

use osb_sdk::helpers::{call, Channel, ChannelKey};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let channel = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![0.0, 0.0],
            easing: None,
        },
        ChannelKey {
            time: 1000.0,
            value: vec![100.0, 50.0],
            easing: None,
        },
    ]);

    let timeline = Timeline {
        clips: vec![
            TimelineClip {
                start: 0.0,
                channel: Channel::new(vec![
                    ChannelKey {
                        time: 0.0,
                        value: vec![0.0],
                        easing: None,
                    },
                    ChannelKey {
                        time: 100.0,
                        value: vec![1.0],
                        easing: None,
                    },
                ]),
            },
            TimelineClip {
                start: 200.0,
                channel: channel.clone(),
            },
        ],

        children: Vec::new(),
    };

    // A timeline holds clips (channels placed at a start time) and child timelines. `add` places a
    // channel at 500 ms.
    let added = add(&timeline, channel.clone(), 500.0)?;

    // Queries: every clip (children included), the child and clip counts and the total duration.
    let clips = all_clips(&timeline)?;
    let child = group(&timeline, timeline.clone())?;
    let count = clip_count(&timeline)?;
    let total = duration(&timeline)?;
    let range = time_range(&timeline)?;

    // `flush` bakes the clips into a single timeline; `group` nests one as a child and `merge`
    // joins two.
    let flushed = flush(&timeline)?;
    let merged = merge(&timeline, &timeline)?;

    // Time edits on the whole tree: repeat, reverse, scale, shift, slice a window and stagger the
    // clips `step` ms apart.
    let repeated = repeat(&timeline, 2, false)?;
    let reversed = reverse(&timeline, 0.0, 1200.0)?;
    let scaled = scale(&timeline, 2.0, 0.0)?;
    let shifted = shift(&timeline, 100.0)?;
    let sliced = slice(&timeline, 0.0, 100.0)?;
    let staggered = stagger(&timeline, 100.0)?;
    let raw = call("timeline.durationOf", json!({ "timeline": timeline }))?;

    let summary = json!({
        "add": clip_count(&added)?,
        "allClips": clips.len(),
        "childCount": child.children.len(),
        "clipCount": count,
        "duration": total,
        "timeRange": range,
        "flush": clip_count(&flushed)?,
        "group": clip_count(&child)?,
        "merge": clip_count(&merged)?,
        "repeat": clip_count(&repeated)?,
        "reverse": clip_count(&reversed)?,
        "scale": clip_count(&scaled)?,
        "shift": clip_count(&shifted)?,
        "slice": clip_count(&sliced)?,
        "stagger": clip_count(&staggered)?,
        "call": raw,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
