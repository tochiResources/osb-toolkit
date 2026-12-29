"""Color helper client: adjustments, mixing, gradients, spaces and channels.

Run from the repository root:
    python examples/python/libraries/color.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import RGB, STATELESS, attempt

from osbtk.api import ColorAPI
from osbtk.client import Color

from osbtk.client.options import (
    ColorAdjustHueOptions,
    ColorApplyChannelOptions,
    ColorApplyOptions,
    ColorComplementOptions,
    ColorDarkenOptions,
    ColorDesaturateOptions,
    ColorFadeInOptions,
    ColorFadeOptions,
    ColorFadeOutOptions,
    ColorFromSpaceOptions,
    ColorGradientChannelOptions,
    ColorGradientOptions,
    ColorGrayscaleOptions,
    ColorInvertOptions,
    ColorLightenOptions,
    ColorMixOptions,
    ColorOffsetChannelOptions,
    ColorOffsetOptions,
    ColorOpacifyOptions,
    ColorRandomizeChannelOptions,
    ColorRandomizeOptions,
    ColorRotateHueOptions,
    ColorSaturateOptions,
    ColorScaleChannelOptions,
    ColorScaleOptions,
    ColorSetComponentOptions,
    ColorShadeOptions,
    ColorTintOptions,
    ColorToSpaceOptions,
    ColorTransparentizeOptions,
    ColorWithAlphaOptions,
    HelperOptions,
)

from osbtk.models import Color4, ColorApplyOp, ColorSpace, ColorStop, Vector4


def main() -> None:
    color_client = Color
    color = Color4(**RGB)

    channel = {
        "keys": [
            {"time": 0, "value": [1, 0, 0, 1]},
            {"time": 100, "value": [0, 0, 1, 1]},
        ]
    }

    stops = [
        ColorStop(offset=0, color=Color4(r=0, g=0, b=0, a=1)),
        ColorStop(offset=1, color=Color4(r=1, g=1, b=1, a=1)),
    ]

    # Hue: `adjustHue` and `rotateHue` turn the color around the color wheel by degrees.
    results = {
        "adjustHue": color_client.adjust_hue(ColorAdjustHueOptions(color=color, degrees=120)),
        # The typed Color.apply request `op` field collides with the flattened bridge
        # operation key, so these two calls report unavailable; the equivalent
        # working path is `client.helpers.lighten(...)`.
        "apply": attempt(
            "Color.apply",
            lambda: color_client.apply(
                ColorApplyOptions(color=color, op=ColorApplyOp.LIGHTEN, amount=0.2)
            ),
        ),
        "applyChannel": attempt(
            "Color.applyChannel",
            lambda: color_client.apply_channel(
                ColorApplyChannelOptions(channel=channel, op=ColorApplyOp.LIGHTEN, amount=0.2)
            ),
        ),
        "call": color_client.call(HelperOptions(name="color.grayscale", input={"color": RGB})),

        # `complement`, `grayscale` and `invert` need only the color.
        "complement": color_client.complement(ColorComplementOptions(color=color)),

        # `lighten`, `darken`, `saturate` and `desaturate` move one HSL component by an amount from
        # 0 to 1.
        "darken": color_client.darken(ColorDarkenOptions(color=color, amount=0.2)),
        "desaturate": color_client.desaturate(ColorDesaturateOptions(color=color, amount=0.2)),
        "fade": color_client.fade(ColorFadeOptions(color=color, alpha=0.2)),

        # Alpha: `fade` and `withAlpha` set it, `fadeIn`/`opacify` raise it and
        # `fadeOut`/`transparentize` lower it.
        "fadeIn": color_client.fade_in(ColorFadeInOptions(color=color, amount=0.2)),
        "fadeOut": color_client.fade_out(ColorFadeOutOptions(color=color, amount=0.2)),

        # Color spaces: `toSpace` converts to HSL or another space and `fromSpace` back, the
        # components held in x, y, z and w.
        "fromSpace": color_client.from_space(
            ColorFromSpaceOptions(value=Vector4(w=1, x=1, y=0, z=0), space=ColorSpace.RGB)
        ),

        # A gradient samples its color stops at a position from 0 to 1; `gradientChannel` bakes it
        # into keyframes over a time range.
        "gradient": color_client.gradient(
            ColorGradientOptions(stops=stops, t=0.5, space=ColorSpace.RGB)
        ),
        "gradientChannel": color_client.gradient_channel(
            ColorGradientChannelOptions(stops=stops, count=5, start=0, end=100)
        ),
        "grayscale": color_client.grayscale(ColorGrayscaleOptions(color=color)),
        "invert": color_client.invert(ColorInvertOptions(color=color)),
        "lighten": color_client.lighten(ColorLightenOptions(color=color, amount=0.2)),

        # `mix` blends toward another color by a weight; `shade` and `tint` blend toward black and
        # white.
        "mix": color_client.mix(
            ColorMixOptions(
                color=color,
                other=Color4(r=0, g=0, b=1, a=1),
                weight=0.5,
            )
        ),

        # `offset` adds to and `scale` multiplies the components in the given space; the
        # `...Channel` forms change every keyframe of a color channel.
        "offset": color_client.offset(
            ColorOffsetOptions(
                color=color, space=ColorSpace.RGB, delta=Vector4(w=0, x=0.1, y=0, z=0)
            )
        ),
        "offsetChannel": color_client.offset_channel(
            ColorOffsetChannelOptions(
                channel=channel, space=ColorSpace.RGB, delta=Vector4(w=0, x=0.1, y=0, z=0)
            )
        ),
        "opacify": color_client.opacify(ColorOpacifyOptions(color=color, amount=0.2)),

        # `randomize` picks each component between min and max from a seed, so the same seed gives
        # the same color.
        "randomize": color_client.randomize(
            ColorRandomizeOptions(
                color=color,
                seed=1,
                min=Vector4(w=0, x=0, y=0, z=0),
                max=Vector4(w=1, x=1, y=1, z=1),
            )
        ),
        "randomizeChannel": color_client.randomize_channel(
            ColorRandomizeChannelOptions(
                channel=channel,
                seed=1,
                min=Vector4(w=0, x=0, y=0, z=0),
                max=Vector4(w=1, x=1, y=1, z=1),
            )
        ),
        "rotateHue": color_client.rotate_hue(ColorRotateHueOptions(color=color, degrees=45)),
        "saturate": color_client.saturate(ColorSaturateOptions(color=color, amount=0.2)),
        "scale": color_client.scale(
            ColorScaleOptions(
                color=color, space=ColorSpace.RGB, factor=Vector4(w=1, x=1.1, y=1, z=1)
            )
        ),
        "scaleChannel": color_client.scale_channel(
            ColorScaleChannelOptions(
                channel=channel, space=ColorSpace.RGB, factor=Vector4(w=1, x=1.1, y=1, z=1)
            )
        ),

        # `setComponent` replaces one component by index (0 = red).
        "setComponent": color_client.set_component(
            ColorSetComponentOptions(color=color, component=0, value=0.5)
        ),
        "shade": color_client.shade(ColorShadeOptions(color=color, weight=0.5)),
        "tint": color_client.tint(ColorTintOptions(color=color, weight=0.5)),
        "toSpace": color_client.to_space(ColorToSpaceOptions(color=color, space=ColorSpace.HSL)),
        "transparentize": color_client.transparentize(
            ColorTransparentizeOptions(color=color, amount=0.2)
        ),
        "withAlpha": color_client.with_alpha(ColorWithAlphaOptions(color=color, alpha=0.5)),
    }

    print(results)


if __name__ == "__main__":
    main()
