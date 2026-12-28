// Angelic Layer storyboard pipeline entry point. Every effect seeds the
// deterministic RNG explicitly, so all SDKs can reproduce the same structure.
//
// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by
// [tochiii](https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the Rust SDK.
//
// The scoped `create_storyboard` runtime loads the showcase beatmap from the
// repository fixtures, authors each 2D/3D effect, bakes the keyframed 3D worlds
// and merges every result into one storyboard.

mod abstract3d;
mod beatmap;
mod effects;
mod particles3d;

use osb_sdk::models::{OsbLayer, Storyboard, StoryboardLayer};

use osb_sdk::osb_client::{
    create_storyboard_with, GeneratorContextOptions, PathOptions, WorldCreateOptions,
};

use self::abstract3d::add_abstract_3d;
use self::beatmap::mapset_directory;
use self::effects::hitobject_follow::add_hitobject_follow;
use self::effects::hitobject_highlight::add_hitobject_highlight;
use self::effects::lyrics::add_lyrics;
use self::effects::main::add_main;
use self::effects::particles::add_particle_effect;
use self::effects::particles::{feather_a, feather_b, particle_bottom, particle_top, slow_options};
use self::effects::phyllotaxis::add_phyllotaxis;
use self::effects::pulses::add_pulses;
use self::effects::trademark::add_trademark;
use self::particles3d::add_particles_3d;

const WIDTH: f64 = 854.0;
const HEIGHT: f64 = 480.0;

/// Builds the full Angelic Layer storyboard through the SDK runtime.
pub fn build_angelic_layer() -> Result<Storyboard, osb_sdk::Error> {
    create_storyboard_with((WIDTH, HEIGHT), |generator| {
        // Keep runtime-rendered lyric textures out of the fixture mapset:
        // beatmap data loads from the fixture while generated assets resolve
        // under the temporary output directory.
        let temp_dir = std::env::temp_dir().join("osbtk-rust-angelic-layer");

        osb_sdk::io::create_dir_all(&temp_dir)
            .map_err(|error| osb_sdk::Error::Bridge(error.to_string()))?;

        generator.configure_context(GeneratorContextOptions {
            name: Some("AngelicLayer".to_string()),
            width: Some(WIDTH),
            height: Some(HEIGHT),
            mapset_path: Some(temp_dir.to_string_lossy().to_string()),
            random_seed: Some(0),
            ..Default::default()
        })?;

        generator.load_mapset(PathOptions::new(mapset_directory()))?;
        let hit_objects = generator.hit_objects()?.hit_objects;
        let world = generator.create_world(WorldCreateOptions::default())?;

        // ## Live 2D layers

        add_main(generator)?;
        add_trademark(generator)?;
        add_pulses(generator)?;
        add_lyrics(generator)?;

        // ## 3D particle field

        let particles_3d = add_particles_3d(generator, &world)?;

        // ## Particle presets

        let bottom = particle_bottom();
        add_particle_effect(generator, Some(0), 204522.0, 262704.0, &bottom)?;
        let top = particle_top();
        add_particle_effect(generator, Some(10), 204522.0, 262704.0, &top)?;
        generator.seed(10)?;
        let slow = slow_options();
        add_particle_effect(generator, None, 44522.0, 51795.0, &slow)?;
        add_particle_effect(generator, None, 291795.0, 306340.0, &slow)?;
        let feathers_a = feather_a();
        add_particle_effect(generator, Some(0), 204522.0, 233613.0, &feathers_a)?;
        let feathers_b = feather_b();
        add_particle_effect(generator, Some(0), 204522.0, 233613.0, &feathers_b)?;

        // ## Remaining 2D effects

        add_phyllotaxis(generator)?;
        let abstract_3d = add_abstract_3d(generator, &world)?;
        add_hitobject_follow(generator, &hit_objects)?;
        add_hitobject_highlight(generator, &hit_objects)?;

        // Merge the live storyboard with the baked 3D scenes in osu! layer order.
        let live = generator.storyboard()?;

        let order = [
            OsbLayer::Background,
            OsbLayer::Fail,
            OsbLayer::Pass,
            OsbLayer::Foreground,
            OsbLayer::Overlay,
        ];

        let mut layers: Vec<StoryboardLayer> = order
            .iter()
            .enumerate()
            .map(|(index, &osb_layer)| StoryboardLayer {
                effects: None,
                identifier: osb_layer.to_string(),
                index: index as i32,
                osb_layer,
                reverse_depth: false,
                samples: Vec::new(),
                sprites: Vec::new(),
            })
            .collect();

        for part in [live, particles_3d, abstract_3d] {
            for layer in part.layers {
                let target_index = order
                    .iter()
                    .position(|&candidate| candidate == layer.osb_layer)
                    .expect("known osb layer");

                layers[target_index].sprites.extend(layer.sprites);
                layers[target_index].samples.extend(layer.samples);

                if let Some(effects) = layer.effects {
                    layers[target_index]
                        .effects
                        .get_or_insert_with(Vec::new)
                        .extend(effects);
                }
            }
        }

        Ok(Storyboard { layers })
    })
}
