//! The generated Rust SDK: models from the OpenAPI contract driven through the
//! native bridge, with the shared golden corpus for parity.

use osb_sdk::models::{Easing, HitObjectKind, OsbLayer, OsbOrigin, Vector2};
use osb_sdk::{Client, Runtime};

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
