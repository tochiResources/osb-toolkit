// Layer listings, depth/index controls, flush/discard and nested groups.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto foreground = sb.get_layer("Foreground");

                osbtk::osb_client::CreateSpriteOptions sprite_options;
                sprite_options.path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
                sprite_options.position = osbtk::sdk::Vector2{320.0, 240.0};

                // Layers hold sprites, animations and samples.
                auto sprite = foreground.create_sprite(sprite_options);
                const osbtk::sdk::Json sprite_info = sprite.info();

                osbtk::osb_client::CreateAnimationOptions animation_options;
                animation_options.path = "sb/frame.png";
                animation_options.frames = 4;
                animation_options.frame_delay = 50.0;
                animation_options.loop_type = osbtk::sdk::OsbLoopType::LoopForever;
                animation_options.origin = osbtk::sdk::OsbOrigin::Centre;
                animation_options.position = osbtk::sdk::Vector2{100.0, 100.0};
                auto animation = foreground.create_animation(animation_options);
                osbtk::osb_client::CommandOptions fade;
                fade.kind = osbtk::sdk::CommandRequestKind::Fade;
                fade.start_time = 0.0;
                fade.end_time = 1000.0;
                fade.easing = osbtk::sdk::OsbEasing::None;
                fade.start = osbtk::sdk::CommandValue::from_scalar(0.0);
                fade.end = osbtk::sdk::CommandValue::from_scalar(1.0);
                animation.command(fade);
                const osbtk::sdk::Json animation_info = animation.info();

                osbtk::osb_client::CreateSampleOptions sample_options;
                sample_options.path = "audio/hit.wav";
                sample_options.time = 500.0;
                sample_options.volume = 80.0;
                foreground.create_sample(sample_options);

                // List what the layer holds, then change its draw order among the other layers.
                const osbtk::sdk::Json sprites = foreground.sprites();
                const osbtk::sdk::Json samples = foreground.samples();
                const osbtk::sdk::Json indexes_before = foreground.indexes();
                foreground.move_to_top();
                foreground.move_to_bottom();
                osbtk::osb_client::GroupReverseDepthOptions reverse;
                reverse.value = true;
                foreground.reverse_depth(reverse);
                osbtk::osb_client::GroupChangePositionOptions position;
                position.osb_layer = osbtk::sdk::OsbLayer::Foreground;
                foreground.change_position(position);

                // one.
                auto group = foreground.create_group();
                osbtk::osb_client::GroupAddIndexOptions group_index;
                group_index.index = 2.0;
                group.add_index(group_index);
                const osbtk::sdk::Json group_indexes = group.indexes();

                // `flush` writes pending objects to the storyboard; `discardSprite` and `discard`
                // remove them instead.
                const int flushed = foreground.flush();

                osbtk::osb_client::CreateSpriteOptions discard_options;
                discard_options.path = "sb/extra.png";
                discard_options.origin = osbtk::sdk::OsbOrigin::Centre;
                auto discard_target = foreground.create_sprite(discard_options);
                const osbtk::sdk::Json discard_target_info = discard_target.info();

                const bool discarded_sprite =
                    foreground.discard_sprite(
                        static_cast<int>(discard_target_info.at("sprite").number())
                    );

                osbtk::osb_client::CreateSpriteOptions child_options;
                child_options.path = "sb/group.png";
                child_options.origin = osbtk::sdk::OsbOrigin::Centre;
                auto group_child = group.create_sprite(child_options);
                const osbtk::sdk::Json group_child_info = group_child.info();
                const int discarded_layer_count = group.discard();

                examples::print_field("spriteName", sprite_info.at("name").string());
                examples::print_field("animation", animation_info.at("texturePath").string());

                examples::print_field(
                    "sprites",
                    static_cast<int>(sprites.at("sprites").array().size())
                );

                examples::print_field(
                    "samples",
                    static_cast<int>(samples.at("samples").array().size())
                );

                examples::print_field("indexesBefore", indexes_before);
                examples::print_field("groupIndexes", group_indexes);
                examples::print_field("flushed", flushed);
                examples::print_field("discardedSprite", discarded_sprite);
                examples::print_field("groupChild", group_child_info.at("texturePath").string());
                examples::print_field("discardedLayerCount", discarded_layer_count);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
