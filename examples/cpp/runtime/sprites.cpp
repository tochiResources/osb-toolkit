// Sprite commands, loop/trigger groups, state queries and command editing.
#include "../helpers.hpp"

using osbtk::osb_client::CommandOptions;
using osbtk::osb_client::Sprite;
using osbtk::sdk::CommandRequestKind;
using osbtk::sdk::CommandValue;
using osbtk::sdk::CubicBezierEasing;
using osbtk::sdk::OsbEasing;
using osbtk::sdk::Vector2;

int main() {
    try {
        examples::Library lib(examples::find_library());

        osbtk::osb_client::create_storyboard(
            lib, osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto foreground = sb.get_layer("Foreground");
                osbtk::osb_client::CreateSpriteOptions sprite_options;
                sprite_options.path = "sb/dot.png";
                sprite_options.origin = osbtk::sdk::OsbOrigin::Centre;
                sprite_options.position = Vector2{320.0, 240.0};

                // Create a sprite on the Foreground layer, centred on the playfield.
                Sprite sprite = foreground.create_sprite(sprite_options);

                // `command` is the generic form: a command kind, easing, start/end times and typed
                // start/end values.
                sprite.command(CommandRequestKind::Move, OsbEasing::OutQuad, 0.0, 1000.0,
                               Vector2{0.0, 0.0}, Vector2{100.0, 0.0});

                sprite.command(CommandRequestKind::Fade, CubicBezierEasing{0.42, 0.0, 0.58, 1.0},
                               0.0, 1000.0, 0.0, 1.0);

                sprite.command(CommandRequestKind::Move, OsbEasing::OutQuad, 0.0, 1000.0,
                               Vector2{0.0, 0.0}, Vector2{200.0, 0.0});

                sprite.command(CommandRequestKind::MoveX, 0.0, 0.0, 10.0, 10.0);
                sprite.command(CommandRequestKind::MoveY, 0.0, 0.0, 20.0, 20.0);
                sprite.command(CommandRequestKind::Scale, 0.0, 0.0, 1.2, 1.2);

                sprite.command(CommandRequestKind::ScaleVec, 0.0, 1000.0, Vector2{1.0, 1.0},
                               Vector2{2.0, 2.0});

                sprite.command(CommandRequestKind::Rotate, 0.0, 0.0, 0.5, 0.5);
                sprite.command(CommandRequestKind::Fade, 0.0, 0.0, 1.0, 1.0);
                sprite.command(CommandRequestKind::Color, 0.0, osbtk::sdk::Color4::White);

                sprite.command(CommandRequestKind::ColorHsb, 0.0,
                               osbtk::sdk::Color4{1.0, 0.0, 0.0, 1.0});

                sprite.command(CommandRequestKind::Anchor, 0.0, 0.0, Vector2{10.0, 10.0},
                               Vector2{10.0, 10.0});

                sprite.command(CommandRequestKind::Additive, 0.0, 500.0, 1.0, 1.0);
                sprite.command(CommandRequestKind::FlipH, 0.0, 500.0, 1.0, 1.0);
                sprite.command(CommandRequestKind::FlipV, 0.0, 500.0, 1.0, 1.0);
                CommandOptions parameter_command;
                parameter_command.kind = CommandRequestKind::Parameter;
                parameter_command.parameter = "Additive";
                parameter_command.start_time = 0.0;
                parameter_command.end_time = 500.0;
                parameter_command.easing = OsbEasing::None;
                parameter_command.start = CommandValue::from_scalar(1.0);
                parameter_command.end = CommandValue::from_scalar(1.0);
                sprite.command(parameter_command);

                osbtk::osb_client::StartLoopGroupOptions loop;
                loop.start_time = 1000.0;
                loop.count = 2.0;

                // Loop and trigger groups: the commands added until `endGroup` belong to the group,
                // timed relative to its start.
                sprite.start_loop_group(loop);
                sprite.command(CommandRequestKind::Fade, 0.0, 0.0, 0.0, 1.0);
                sprite.end_group();

                osbtk::osb_client::StartTriggerGroupOptions trigger;
                trigger.name = "Passing";
                trigger.start_time = 1000.0;
                trigger.end_time = 2000.0;
                trigger.group = 1;
                sprite.start_trigger_group(trigger);
                sprite.command(CommandRequestKind::Fade, 0.0, 0.0, 0.0, 1.0);
                sprite.end_group();

                // Read the sprite back: its state at a time, metadata, commands, command statistics
                // and the time range they cover.
                const osbtk::sdk::SpriteState state =
                    sprite.state_at(osbtk::osb_client::SpriteTimeOptions{500.0});

                const osbtk::sdk::Json sprite_info = sprite.info();
                const osbtk::sdk::Json sprite_commands = sprite.commands();
                const osbtk::sdk::Json sprite_stats = sprite.command_stats();
                const osbtk::sdk::Json sprite_time_range = sprite.time_range();
                const bool active = sprite.is_active(osbtk::osb_client::SpriteTimeOptions{500.0});
                osbtk::osb_client::SpriteBoundsOptions bounds;
                bounds.size = Vector2{100.0, 100.0};
                bounds.time = 500.0;
                const bool in_bounds = sprite.in_screen_bounds(bounds);

                osbtk::osb_client::SpriteInitialStateOptions initial;
                initial.name = "Dot";
                initial.position = Vector2{320.0, 240.0};
                initial.exclude = false;

                // Edit the sprite itself: its initial state, name and export flag, then write it as
                // `.osb` text.
                const osbtk::sdk::Json initial_state = sprite.set_initial_state(initial);
                osbtk::osb_client::SpriteNameOptions name_options;
                name_options.name = "DotRenamed";
                sprite.set_name(name_options);
                osbtk::osb_client::SpriteExcludeOptions exclude;
                exclude.exclude = false;
                sprite.set_exclude(exclude);

                osbtk::osb_client::SpriteWriteOsbOptions write_options;
                osbtk::osb_client::ExportSettings settings;
                settings.number_precision = 3;
                write_options.export_settings = settings;
                const std::string osb_text = sprite.write_osb(write_options);

                osbtk::osb_client::SpriteClearCommandsOptions clear_commands;
                clear_commands.kind = "fade";
                clear_commands.clean_cut = true;
                clear_commands.from_time = 0.0;
                clear_commands.to_time = 500.0;

                // Remove the fade commands inside a time window (cutting the ones that cross it),
                // then every command.
                sprite.clear_commands(clear_commands);
                osbtk::osb_client::SpriteClearOptions clear_all;
                sprite.clear_all_commands(clear_all);

                const osbtk::sdk::SpriteState zero =
                    sprite.state_at(osbtk::osb_client::SpriteTimeOptions{0.0});

                sprite.command(CommandRequestKind::Anchor, 0.0, 0.0, zero.anchor, zero.anchor);

                examples::print_field("state", state.position);
                examples::print_field("info", sprite_info.at("name").string());

                examples::print_field(
                    "commands",
                    static_cast<int>(sprite_commands.at("commands").array().size()));

                examples::print_field("stats", sprite_stats.at("commandCount").number());
                examples::print_field("timeRange", sprite_time_range);
                examples::print_field("active", active);
                examples::print_field("inBounds", in_bounds);
                examples::print_field("initialState", initial_state.at("name").string());
                examples::print_field("writeOsbBytes", static_cast<int>(osb_text.size()));
                examples::print_field("anchor", zero.anchor);
                examples::print_field("positionAt", zero.position);
                examples::print_field("scaleAt", zero.scale);
                examples::print_field("rotateAt", zero.rotation);
                examples::print_field("opacityAt", zero.opacity);
                examples::print_field("colorAt", zero.color);
                examples::print_field("additiveAt", zero.additive);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
