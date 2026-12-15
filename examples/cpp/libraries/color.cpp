// Color helper client: adjustments, mixing, gradients, spaces and channels.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        auto& color = client.color;
        const auto base = examples::rgb();
        const std::string channel =
            R"({"keys":[{"time":0,"value":[1,0,0,1]},{"time":100,"value":[0,0,1,1]}]})";
        const std::vector<osbtk::osb_client::ColorStopInput> stops = {
            {osbtk::sdk::Color4{0.0, 0.0, 0.0, 1.0}, 0.0},
            {osbtk::sdk::Color4{1.0, 1.0, 1.0, 1.0}, 1.0},
        };

        osbtk::osb_client::ColorOptions options;
        options.color = base;
        options.degrees = 120.0;
        examples::print_field("adjustHue", color.adjust_hue(options));

        // `op` collides with the flattened bridge operation key, matching the
        // TypeScript client; the working path is `color.call` (or `lighten`).
        const auto apply = examples::attempt("Color.apply", [&] {
            osbtk::osb_client::ColorOptions call;
            call.color = base;
            call.op = "lighten";
            call.amount = 0.2;
            return color.apply(call);
        });
        if (apply.ok) {
            examples::print_field("apply", apply.value);
        } else {
            examples::print_field("apply", apply.error);
        }

        const auto apply_channel = examples::attempt("Color.applyChannel", [&] {
            osbtk::osb_client::ColorOptions call;
            call.channel = channel;
            call.op = "lighten";
            call.amount = 0.2;
            return color.apply_channel(call);
        });
        if (apply_channel.ok) {
            examples::print_field("applyChannel", apply_channel.value);
        } else {
            examples::print_field("applyChannel", apply_channel.error);
        }

        osbtk::osb_client::HelperOptions helper;
        helper.name = "color.grayscale";
        helper.input_json = "{\"color\":" + osbtk::osb_client::json(base) + "}";
        examples::print_field("call", color.call(helper));

        options = {};
        options.color = base;
        examples::print_field("complement", color.complement(options));

        options = {};
        options.color = base;
        options.amount = 0.2;
        examples::print_field("darken", color.darken(options));
        examples::print_field("desaturate", color.desaturate(options));
        examples::print_field("fade", color.fade(options));
        examples::print_field("fadeIn", color.fade_in(options));
        examples::print_field("fadeOut", color.fade_out(options));

        options = {};
        options.value = "[1,0,0,1]";
        options.space = "rgb";
        examples::print_field("fromSpace", color.from_space(options));

        options = {};
        options.stops = stops;
        options.t = 0.5;
        options.space = "rgb";
        examples::print_field("gradient", color.gradient(options));

        options = {};
        options.stops = stops;
        options.count = 5;
        options.end = 100.0;
        examples::print_field("gradientChannel", color.gradient_channel(options));

        options = {};
        options.color = base;
        examples::print_field("grayscale", color.grayscale(options));
        examples::print_field("invert", color.invert(options));

        options = {};
        options.color = base;
        options.amount = 0.2;
        examples::print_field("lighten", color.lighten(options));

        options = {};
        options.color = base;
        options.other = osbtk::sdk::Color4{0.0, 0.0, 1.0, 1.0};
        options.weight = 0.5;
        examples::print_field("mix", color.mix(options));

        options = {};
        options.color = base;
        options.space = "rgb";
        options.delta = "[0.1,0,0,0]";
        examples::print_field("offset", color.offset(options));

        options = {};
        options.channel = channel;
        options.space = "rgb";
        options.delta = "[0.1,0,0,0]";
        examples::print_field("offsetChannel", color.offset_channel(options));

        options = {};
        options.color = base;
        options.amount = 0.2;
        examples::print_field("opacify", color.opacify(options));

        options = {};
        options.color = base;
        options.seed = 1;
        options.min = "[0,0,0,0]";
        options.max = "[1,1,1,1]";
        examples::print_field("randomize", color.randomize(options));

        options = {};
        options.channel = channel;
        options.seed = 1;
        options.min = "[0,0,0,0]";
        options.max = "[1,1,1,1]";
        examples::print_field("randomizeChannel", color.randomize_channel(options));

        options = {};
        options.color = base;
        options.degrees = 45.0;
        examples::print_field("rotateHue", color.rotate_hue(options));

        options = {};
        options.color = base;
        options.amount = 0.2;
        examples::print_field("saturate", color.saturate(options));

        options = {};
        options.color = base;
        options.space = "rgb";
        options.factor = "[1.1,1,1,1]";
        examples::print_field("scale", color.scale(options));

        options = {};
        options.channel = channel;
        options.space = "rgb";
        options.factor = "[1.1,1,1,1]";
        examples::print_field("scaleChannel", color.scale_channel(options));

        options = {};
        options.color = base;
        options.component = 0;
        options.value = "0.5";
        examples::print_field("setComponent", color.set_component(options));

        options = {};
        options.color = base;
        options.weight = 0.5;
        examples::print_field("shade", color.shade(options));
        examples::print_field("tint", color.tint(options));

        options = {};
        options.color = base;
        options.space = "hsl";
        examples::print_field("toSpace", color.to_space(options));

        options = {};
        options.color = base;
        options.amount = 0.2;
        examples::print_field("transparentize", color.transparentize(options));

        options = {};
        options.color = base;
        options.alpha = 0.5;
        examples::print_field("withAlpha", color.with_alpha(options));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
