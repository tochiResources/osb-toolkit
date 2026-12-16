//! The generated Rust SDK: models from the OpenAPI contract driven through the
//! native bridge, with the shared golden corpus for parity.

use osb_sdk::models::{Easing, HitObjectKind, OsbLayer, OsbOrigin, Vector2};
use osb_sdk::{Client, Runtime};

#[test]
fn exposes_storyboard_field_and_playfield_conventions() {
    use osb_sdk::osb_client::{OsuPlayfield, StoryboardField};
    assert_eq!(StoryboardField::SIZE_COMPACT.x, 640.0);
    assert_eq!(StoryboardField::SIZE_COMPACT.y, 480.0);
    assert_eq!(StoryboardField::SIZE_WIDESCREEN.x, 854.0);
    assert_eq!(OsuPlayfield::SIZE.x, 512.0);
    assert_eq!(OsuPlayfield::SIZE.y, 384.0);
    assert_eq!(OsuPlayfield::STORYBOARD_SIZE.x, 640.0);
    assert_eq!(OsuPlayfield::STORYBOARD_WIDESCREEN_SIZE.x, 854.0);
    assert_eq!(OsuPlayfield::STORYBOARD_OFFSET.x, 64.0);
    assert_eq!(OsuPlayfield::STORYBOARD_OFFSET.y, 56.0);
    assert_eq!(OsuPlayfield::HITOBJECT_STACKING_OFFSET, 6.4);
    assert_eq!(OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS.min.x, -107.0);
    assert_eq!(OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS.max.x, 747.0);

    assert_eq!(osb_sdk::StoryboardField::SIZE_COMPACT.x, 640.0);
    assert_eq!(osb_sdk::OsuPlayfield::STORYBOARD_OFFSET.y, 56.0);

    let offset = OsuPlayfield::get_storyboard_offset().expect("storyboard offset operation");
    assert_eq!(offset.x, 64.0);
    assert_eq!(offset.y, 56.0);
    let stacking =
        OsuPlayfield::get_hitobject_stacking_offset().expect("stacking offset operation");
    assert_eq!(stacking, 6.4);
    let bounds = OsuPlayfield::get_storyboard_bounds().expect("storyboard bounds operation");
    assert_eq!(bounds.min.x, 0.0);
    assert_eq!(bounds.max.x, 640.0);
    let widescreen = StoryboardField::get_size_widescreen().expect("widescreen size operation");
    assert_eq!(widescreen.x, 854.0);
    assert_eq!(widescreen.y, 480.0);

    let client = osb_sdk::osb_client::Client::new();
    let _: &OsuPlayfield = &client.osu_playfield;
    let _: &StoryboardField = &client.storyboard_field;
}

const OSU: &str = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
[TimingPoints]\n0,500,4,2,1,100,1,0\n\
[HitObjects]\n256,192,1000,1,0\n";

#[path = "sdk/sdk_1.rs"]
mod sdk_1;
#[path = "sdk/sdk_2.rs"]
mod sdk_2;
#[path = "sdk/sdk_3.rs"]
mod sdk_3;
#[path = "sdk/sdk_4.rs"]
mod sdk_4;
