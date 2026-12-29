// Color helper client: adjustments, mixing, gradients, spaces and channels.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);
        const auto base = examples::rgb();

        const osbtk::osb_client::Channel2d channel = {
            {osbtk::osb_client::ChannelKeyframe{std::nullopt, 0.0, {1.0, 0.0, 0.0, 1.0}},
             osbtk::osb_client::ChannelKeyframe{std::nullopt, 100.0, {0.0, 0.0, 1.0, 1.0}}}};

        const std::vector<osbtk::osb_client::ColorStop> stops = {
            {osbtk::sdk::Color4{0.0, 0.0, 0.0, 1.0}, 0.0},
            {osbtk::sdk::Color4{1.0, 1.0, 1.0, 1.0}, 1.0},
        };

        osbtk::osb_client::ColorAdjustHueOptions adjust;
        adjust.color = base;
        adjust.degrees = 120.0;

        // Hue: `adjustHue` and `rotateHue` turn the color around the color wheel by degrees.
        examples::print_field("adjustHue", osbtk::osb_client::Color::adjust_hue(adjust));

        // `op` collides with the flattened bridge operation key, matching the
        // TypeScript client; the working path is `osbtk::osb_client::Color::call` (or `lighten`).
        const auto apply = examples::attempt("Color.apply", [&] {
            osbtk::osb_client::ColorApplyOptions call;
            call.color = base;
            call.op = osbtk::sdk::ColorApplyOp::Lighten;
            call.amount = 0.2;
            return osbtk::osb_client::Color::apply(call);
        });

        if (apply.ok) {
            examples::print_field("apply", apply.value);
        } else {
            examples::print_field("apply", apply.error);
        }

        const auto apply_channel = examples::attempt("Color.applyChannel", [&] {
            osbtk::osb_client::ColorApplyChannelOptions call;
            call.channel = channel;
            call.op = osbtk::sdk::ColorApplyOp::Lighten;
            call.amount = 0.2;
            return osbtk::osb_client::Color::apply_channel(call);
        });

        if (apply_channel.ok) {
            examples::print_field("applyChannel", apply_channel.value);
        } else {
            examples::print_field("applyChannel", apply_channel.error);
        }

        osbtk::osb_client::HelperOptions helper;
        helper.name = "color.grayscale";
        helper.input_json = "{\"color\":" + osbtk::osb_client::json(base) + "}";
        examples::print_field("call", osbtk::osb_client::Color::call(helper));

        osbtk::osb_client::ColorComplementOptions complement;
        complement.color = base;

        // `complement`, `grayscale` and `invert` need only the color.
        examples::print_field("complement", osbtk::osb_client::Color::complement(complement));

        osbtk::osb_client::ColorDarkenOptions darken{0.2, base};

        // `lighten`, `darken`, `saturate` and `desaturate` move one HSL component by an amount from
        // 0 to 1.
        examples::print_field("darken", osbtk::osb_client::Color::darken(darken));
        osbtk::osb_client::ColorDesaturateOptions desaturate{0.2, base};
        examples::print_field("desaturate", osbtk::osb_client::Color::desaturate(desaturate));
        osbtk::osb_client::ColorFadeOptions fade{0.2, base};
        examples::print_field("fade", osbtk::osb_client::Color::fade(fade));
        osbtk::osb_client::ColorFadeInOptions fade_in{0.2, base};

        // Alpha: `fade` and `withAlpha` set it, `fadeIn`/`opacify` raise it and
        // `fadeOut`/`transparentize` lower it.
        examples::print_field("fadeIn", osbtk::osb_client::Color::fade_in(fade_in));
        osbtk::osb_client::ColorFadeOutOptions fade_out{0.2, base};
        examples::print_field("fadeOut", osbtk::osb_client::Color::fade_out(fade_out));

        osbtk::osb_client::ColorFromSpaceOptions from_space;
        from_space.value = osbtk::sdk::Vector4{1.0, 0.0, 0.0, 1.0};
        from_space.space = osbtk::sdk::ColorSpace::Rgb;

        // Color spaces: `toSpace` converts to HSL or another space and `fromSpace` back, the
        // components held in x, y, z and w.
        examples::print_field("fromSpace", osbtk::osb_client::Color::from_space(from_space));

        osbtk::osb_client::ColorGradientOptions gradient;
        gradient.stops = stops;
        gradient.t = 0.5;
        gradient.space = osbtk::sdk::ColorSpace::Rgb;

        // A gradient samples its color stops at a position from 0 to 1; `gradientChannel` bakes it
        // into keyframes over a time range.
        examples::print_field("gradient", osbtk::osb_client::Color::gradient(gradient));

        osbtk::osb_client::ColorGradientChannelOptions gradient_channel;
        gradient_channel.stops = stops;
        gradient_channel.count = 5;
        gradient_channel.end = 100.0;

        examples::print_field(
            "gradientChannel",
            osbtk::osb_client::Color::gradient_channel(gradient_channel)
        );

        osbtk::osb_client::ColorGrayscaleOptions grayscale;
        grayscale.color = base;
        examples::print_field("grayscale", osbtk::osb_client::Color::grayscale(grayscale));
        osbtk::osb_client::ColorInvertOptions invert;
        invert.color = base;
        examples::print_field("invert", osbtk::osb_client::Color::invert(invert));

        osbtk::osb_client::ColorLightenOptions lighten{0.2, base};
        examples::print_field("lighten", osbtk::osb_client::Color::lighten(lighten));

        osbtk::osb_client::ColorMixOptions mix;
        mix.color = base;
        mix.other = osbtk::sdk::Color4{0.0, 0.0, 1.0, 1.0};
        mix.weight = 0.5;

        // `mix` blends toward another color by a weight; `shade` and `tint` blend toward black and
        // white.
        examples::print_field("mix", osbtk::osb_client::Color::mix(mix));

        osbtk::osb_client::ColorOffsetOptions offset;
        offset.color = base;
        offset.space = osbtk::sdk::ColorSpace::Rgb;
        offset.delta = osbtk::sdk::Vector4{0.1, 0.0, 0.0, 0.0};

        // `offset` adds to and `scale` multiplies the components in the given space; the
        // `...Channel` forms change every keyframe of a color channel.
        examples::print_field("offset", osbtk::osb_client::Color::offset(offset));

        osbtk::osb_client::ColorOffsetChannelOptions offset_channel;
        offset_channel.channel = channel;
        offset_channel.space = osbtk::sdk::ColorSpace::Rgb;
        offset_channel.delta = osbtk::sdk::Vector4{0.1, 0.0, 0.0, 0.0};

        examples::print_field(
            "offsetChannel",
            osbtk::osb_client::Color::offset_channel(offset_channel)
        );

        osbtk::osb_client::ColorOpacifyOptions opacify{0.2, base};
        examples::print_field("opacify", osbtk::osb_client::Color::opacify(opacify));

        osbtk::osb_client::ColorRandomizeOptions randomize;
        randomize.color = base;
        randomize.seed = 1;
        randomize.min = osbtk::sdk::Vector4{0.0, 0.0, 0.0, 0.0};
        randomize.max = osbtk::sdk::Vector4{1.0, 1.0, 1.0, 1.0};

        // `randomize` picks each component between min and max from a seed, so the same seed gives
        // the same color.
        examples::print_field("randomize", osbtk::osb_client::Color::randomize(randomize));

        osbtk::osb_client::ColorRandomizeChannelOptions randomize_channel;
        randomize_channel.channel = channel;
        randomize_channel.seed = 1;
        randomize_channel.min = osbtk::sdk::Vector4{0.0, 0.0, 0.0, 0.0};
        randomize_channel.max = osbtk::sdk::Vector4{1.0, 1.0, 1.0, 1.0};

        examples::print_field(
            "randomizeChannel", osbtk::osb_client::Color::randomize_channel(randomize_channel));

        osbtk::osb_client::ColorRotateHueOptions rotate_hue;
        rotate_hue.color = base;
        rotate_hue.degrees = 45.0;
        examples::print_field("rotateHue", osbtk::osb_client::Color::rotate_hue(rotate_hue));

        osbtk::osb_client::ColorSaturateOptions saturate{0.2, base};
        examples::print_field("saturate", osbtk::osb_client::Color::saturate(saturate));

        osbtk::osb_client::ColorScaleOptions scale;
        scale.color = base;
        scale.space = osbtk::sdk::ColorSpace::Rgb;
        scale.factor = osbtk::sdk::Vector4{1.1, 1.0, 1.0, 1.0};
        examples::print_field("scale", osbtk::osb_client::Color::scale(scale));

        osbtk::osb_client::ColorScaleChannelOptions scale_channel;
        scale_channel.channel = channel;
        scale_channel.space = osbtk::sdk::ColorSpace::Rgb;
        scale_channel.factor = osbtk::sdk::Vector4{1.1, 1.0, 1.0, 1.0};

        examples::print_field(
            "scaleChannel",
            osbtk::osb_client::Color::scale_channel(scale_channel)
        );

        osbtk::osb_client::ColorSetComponentOptions set_component;
        set_component.color = base;
        set_component.component = 0;
        set_component.value = 0.5;

        // `setComponent` replaces one component by index (0 = red).
        examples::print_field(
            "setComponent",
            osbtk::osb_client::Color::set_component(set_component)
        );

        osbtk::osb_client::ColorShadeOptions shade;
        shade.color = base;
        shade.weight = 0.5;
        examples::print_field("shade", osbtk::osb_client::Color::shade(shade));
        osbtk::osb_client::ColorTintOptions tint;
        tint.color = base;
        tint.weight = 0.5;
        examples::print_field("tint", osbtk::osb_client::Color::tint(tint));

        osbtk::osb_client::ColorToSpaceOptions to_space;
        to_space.color = base;
        to_space.space = osbtk::sdk::ColorSpace::Hsl;
        examples::print_field("toSpace", osbtk::osb_client::Color::to_space(to_space));

        osbtk::osb_client::ColorTransparentizeOptions transparentize{0.2, base};

        examples::print_field(
            "transparentize",
            osbtk::osb_client::Color::transparentize(transparentize)
        );

        osbtk::osb_client::ColorWithAlphaOptions with_alpha;
        with_alpha.color = base;
        with_alpha.alpha = 0.5;
        examples::print_field("withAlpha", osbtk::osb_client::Color::with_alpha(with_alpha));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
