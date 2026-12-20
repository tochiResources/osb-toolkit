// Angelic Layer storyboard pipeline entry point. Every effect seeds the
// deterministic RNG explicitly, so all SDKs can reproduce the same structure.
//
// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by
// [tochiii](https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the Rust SDK.

mod abstract3d;
mod beatmap;
mod beatmap_effects;
mod commands;
mod core;
mod logo_effects;
mod main_effects;
mod particles;
mod particles3d;
mod scene3d;

use osb_sdk::models::{GeneratorContextInfo, HitObjectsResult, Storyboard};
use osb_sdk::osb_client::GeneratorOptions;
use osb_sdk::Generator;
use serde_json::json;

use self::abstract3d::author_abstract_3d;
use self::beatmap::{
    feather_a, feather_b, particle_bottom, particle_top, slow_options, synthetic_beatmap,
};
use self::beatmap_effects::author_beatmap_effects;
use self::core::{seed_rng, SdkResult, HEIGHT, WIDTH};
use self::logo_effects::{author_pulses, author_trademark};
use self::main_effects::author_main;
use self::particles::{author_particle_effect, author_phyllotaxis};
use self::particles3d::author_particles_3d;
use self::scene3d::combine_storyboards;

pub fn build_angelic_layer() -> SdkResult<Storyboard> {
    let mut generator = Generator::new(GeneratorOptions::with_size(WIDTH, HEIGHT));
    let _: GeneratorContextInfo = generator.sb().exec(json!({
        "op": "Generator.configureContext",
        "width": WIDTH,
        "height": HEIGHT,
        "randomSeed": 0,
    }))?;
    let _ = generator.sb().load_beatmap(&synthetic_beatmap())?;
    let hit_objects = generator
        .sb()
        .exec::<HitObjectsResult>(json!({ "op": "Generator.hitObjects" }))?
        .hit_objects;

    author_main(generator.sb())?;
    author_trademark(generator.sb())?;
    author_pulses(generator.sb())?;
    let particle_3d = author_particles_3d(generator.sb())?;
    let bottom = particle_bottom();
    author_particle_effect(generator.sb(), Some(0), 204522.0, 262704.0, &bottom)?;
    let top = particle_top();
    author_particle_effect(generator.sb(), Some(10), 204522.0, 262704.0, &top)?;
    seed_rng(10);
    let slow = slow_options();
    author_particle_effect(generator.sb(), None, 44522.0, 51795.0, &slow)?;
    author_particle_effect(generator.sb(), None, 291795.0, 306340.0, &slow)?;
    let feathers_a = feather_a();
    author_particle_effect(generator.sb(), Some(0), 204522.0, 233613.0, &feathers_a)?;
    let feathers_b = feather_b();
    author_particle_effect(generator.sb(), Some(0), 204522.0, 233613.0, &feathers_b)?;
    author_phyllotaxis(generator.sb())?;
    let abstract_storyboard = author_abstract_3d(generator.sb())?;
    author_beatmap_effects(generator.sb(), &hit_objects)?;

    let live = generator.storyboard()?;
    let mut parts = vec![live];
    parts.extend(particle_3d);
    parts.push(abstract_storyboard);
    Ok(combine_storyboards(parts))
}
