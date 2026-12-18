// Sprite commands, loop/trigger groups, state queries and command editing.
#include "../shared/helpers.hpp"

using osbtk::osb_client::CommandOptions;
using osbtk::osb_client::Sprite;

namespace {

std::string point_json(osbtk::sdk::Vector2 point) {
    return "{\"x\":" + osbtk::sdk::detail::number(point.x) + ",\"y\":" +
           osbtk::sdk::detail::number(point.y) + "}";
}

std::string color_json(osbtk::sdk::Color4 color) {
    return "{\"r\":" + osbtk::sdk::detail::number(color.r) + ",\"g\":" +
           osbtk::sdk::detail::number(color.g) + ",\"b\":" +
           osbtk::sdk::detail::number(color.b) + ",\"a\":" +
           osbtk::sdk::detail::number(color.a) + "}";
}

void scalar_command(Sprite& sprite, osbtk::sdk::CommandRequestKind kind, double start, double end,
                    osbtk::sdk::OsbEasing easing, double from, double to) {
    CommandOptions command;
    command.kind = kind;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_scalar(from);
    command.end = osbtk::sdk::CommandValue::from_scalar(to);
    sprite.command(command);
}

void vector_command(Sprite& sprite, osbtk::sdk::CommandRequestKind kind, double start, double end,
                    osbtk::sdk::OsbEasing easing, osbtk::sdk::Vector2 from,
                    osbtk::sdk::Vector2 to) {
    CommandOptions command;
    command.kind = kind;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_vector2(from);
    command.end = osbtk::sdk::CommandValue::from_vector2(to);
    sprite.command(command);
}

void color_command(Sprite& sprite, osbtk::sdk::CommandRequestKind kind, double time,
                   osbtk::sdk::Color4 value) {
    CommandOptions command;
    command.kind = kind;
    command.start_time = time;
    command.end_time = time;
    command.easing = osbtk::sdk::OsbEasing::None;
    command.start = osbtk::sdk::CommandValue::from_color(value);
    command.end = osbtk::sdk::CommandValue::from_color(value);
    sprite.command(command);
}

void parameter_command(Sprite& sprite, osbtk::sdk::CommandRequestKind kind,
                       const std::string& parameter, double start, double end,
                       osbtk::sdk::OsbEasing easing) {
    CommandOptions command;
    command.kind = kind;
    command.parameter = parameter;
    command.start_time = start;
    command.end_time = end;
    command.easing = easing;
    command.start = osbtk::sdk::CommandValue::from_scalar(1.0);
    command.end = osbtk::sdk::CommandValue::from_scalar(1.0);
    sprite.command(command);
}

}  // namespace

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
                Sprite sprite = foreground.create_sprite(sprite_options);

                vector_command(sprite, osbtk::sdk::CommandRequestKind::Move, 0.0, 1000.0, osbtk::sdk::OsbEasing::OutQuad, {0.0, 0.0}, {100.0, 0.0});
                // Custom cubic-bezier fade via the raw runtime request.
                sb.native().exec(
                    "Sprite.command",
                    "{\"kind\":\"fade\",\"layer\":" + std::to_string(sprite.layer()) +
                        ",\"sprite\":" + std::to_string(sprite.sprite()) +
                        ",\"startTime\":0,\"endTime\":1000,\"easing\":\"None\",\"start\":0,"
                        "\"end\":1,\"cubicBezier\":[0.42,0,0.58,1]}");
                vector_command(sprite, osbtk::sdk::CommandRequestKind::Move, 0.0, 1000.0, osbtk::sdk::OsbEasing::OutQuad, {0.0, 0.0}, {200.0, 0.0});
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::MoveX, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 10.0, 10.0);
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::MoveY, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 20.0, 20.0);
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::Scale, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 1.2, 1.2);
                vector_command(sprite, osbtk::sdk::CommandRequestKind::ScaleVec, 0.0, 1000.0, osbtk::sdk::OsbEasing::None, {1.0, 1.0}, {2.0, 2.0});
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::Rotate, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 0.5, 0.5);
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::Fade, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 1.0, 1.0);
                color_command(sprite, osbtk::sdk::CommandRequestKind::Color, 0.0, osbtk::sdk::Color4{1.0, 1.0, 1.0, 1.0});
                color_command(sprite, osbtk::sdk::CommandRequestKind::ColorHsb, 0.0, osbtk::sdk::Color4{1.0, 0.0, 0.0, 1.0});
                vector_command(sprite, osbtk::sdk::CommandRequestKind::Anchor, 0.0, 0.0, osbtk::sdk::OsbEasing::None, {10.0, 10.0}, {10.0, 10.0});
                parameter_command(sprite, osbtk::sdk::CommandRequestKind::Additive, "Additive", 0.0, 500.0, osbtk::sdk::OsbEasing::None);
                parameter_command(sprite, osbtk::sdk::CommandRequestKind::FlipH, "FlipHorizontal", 0.0, 500.0, osbtk::sdk::OsbEasing::None);
                parameter_command(sprite, osbtk::sdk::CommandRequestKind::FlipV, "FlipVertical", 0.0, 500.0, osbtk::sdk::OsbEasing::None);
                parameter_command(sprite, osbtk::sdk::CommandRequestKind::Parameter, "Additive", 0.0, 500.0, osbtk::sdk::OsbEasing::None);

                osbtk::osb_client::StartLoopGroupOptions loop;
                loop.start_time = 1000.0;
                loop.count = 2.0;
                sprite.start_loop_group(loop);
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::Fade, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 0.0, 1.0);
                sprite.end_group();

                osbtk::osb_client::StartTriggerGroupOptions trigger;
                trigger.name = "Passing";
                trigger.start_time = 1000.0;
                trigger.end_time = 2000.0;
                trigger.group = 1;
                sprite.start_trigger_group(trigger);
                scalar_command(sprite, osbtk::sdk::CommandRequestKind::Fade, 0.0, 0.0, osbtk::sdk::OsbEasing::None, 0.0, 1.0);
                sprite.end_group();

                const osbtk::sdk::SpriteState state =
                    sprite.state_at(osbtk::osb_client::SpriteTimeOptions{500.0});
                const osbtk::sdk::Json sprite_info = sprite.info();
                const osbtk::sdk::Json sprite_commands = sprite.commands();
                const osbtk::sdk::Json sprite_stats = sprite.command_stats();
                const osbtk::sdk::Json sprite_time_range = sprite.time_range();
                const bool active = sprite.is_active(osbtk::osb_client::SpriteTimeOptions{500.0});
                osbtk::osb_client::SpriteBoundsOptions bounds;
                bounds.size = osbtk::sdk::Vector2{100.0, 100.0};
                bounds.time = 500.0;
                const bool in_bounds = sprite.in_screen_bounds(bounds);

                osbtk::osb_client::SpriteInitialStateOptions initial;
                initial.name = "Dot";
                initial.position = osbtk::sdk::Vector2{320.0, 240.0};
                initial.exclude = false;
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
                sprite.clear_commands(clear_commands);
                osbtk::osb_client::SpriteClearOptions clear_all;
                sprite.clear_all_commands(clear_all);

                const osbtk::sdk::SpriteState zero =
                    sprite.state_at(osbtk::osb_client::SpriteTimeOptions{0.0});
                const osbtk::sdk::Json zero_json = sb.native().exec(
                    "Sprite.stateAt", "{\"layer\":" + std::to_string(sprite.layer()) +
                                          ",\"sprite\":" + std::to_string(sprite.sprite()) +
                                          ",\"time\":0}");
                vector_command(sprite, osbtk::sdk::CommandRequestKind::Anchor, 0.0, 0.0, osbtk::sdk::OsbEasing::None, zero.anchor, zero.anchor);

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
                examples::print_field("colorAt", "{\"r\":" +
                                                     osbtk::sdk::detail::number(zero.color.r) +
                                                     ",\"g\":" +
                                                     osbtk::sdk::detail::number(zero.color.g) +
                                                     ",\"b\":" +
                                                     osbtk::sdk::detail::number(zero.color.b) +
                                                     ",\"a\":" +
                                                     osbtk::sdk::detail::number(zero.color.a) + "}");
                examples::print_field("additiveAt", zero.additive);
                examples::print_field("flipHAt", zero_json.at("flipH").boolean());
                examples::print_field("flipVAt", zero_json.at("flipV").boolean());
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
