"""Color helper client: adjustments, mixing, gradients, spaces and channels.

Run from the repository root:
    python examples/python/libraries/color.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import RGB, STATELESS, attempt

from osbtk.api.color_api import ColorAPI
from osbtk.client import Color as ColorClient
from osbtk.client.options import ColorOptions, HelperOptions
from osbtk.models import Color4, ColorStopInput


def main() -> None:
    color_client = ColorClient(ColorAPI(STATELESS))
    color = Color4(**RGB)
    channel = {
        "keys": [
            {"time": 0, "value": [1, 0, 0, 1]},
            {"time": 100, "value": [0, 0, 1, 1]},
        ]
    }
    stops = [
        ColorStopInput(offset=0, color=Color4(r=0, g=0, b=0, a=1)),
        ColorStopInput(offset=1, color=Color4(r=1, g=1, b=1, a=1)),
    ]
    results = {
        "adjustHue": color_client.adjust_hue(
            ColorOptions(color=color, degrees=120)
        ),
        # The typed ColorRequest.op field collides with the flattened bridge
        # operation key, so these two calls report unavailable; the equivalent
        # working path is `osb.helpers.lighten(...)`.
        "apply": attempt(
            "Color.apply",
            lambda: color_client.apply(
                ColorOptions(color=color, op="lighten", amount=0.2)
            ),
        ),
        "applyChannel": attempt(
            "Color.applyChannel",
            lambda: color_client.apply_channel(
                ColorOptions(channel=channel, op="lighten", amount=0.2)
            ),
        ),
        "call": color_client.call(
            HelperOptions(name="color.grayscale", input={"color": RGB})
        ),
        "complement": color_client.complement(ColorOptions(color=color)),
        "darken": color_client.darken(ColorOptions(color=color, amount=0.2)),
        "desaturate": color_client.desaturate(
            ColorOptions(color=color, amount=0.2)
        ),
        "fade": color_client.fade(ColorOptions(color=color, amount=0.2)),
        "fadeIn": color_client.fade_in(ColorOptions(color=color, amount=0.2)),
        "fadeOut": color_client.fade_out(ColorOptions(color=color, amount=0.2)),
        "fromSpace": color_client.from_space(
            ColorOptions(value=[1, 0, 0, 1], space="rgb")
        ),
        "gradient": color_client.gradient(
            ColorOptions(stops=stops, t=0.5, space="rgb")
        ),
        "gradientChannel": color_client.gradient_channel(
            ColorOptions(stops=stops, count=5, start=0, end=100)
        ),
        "grayscale": color_client.grayscale(ColorOptions(color=color)),
        "invert": color_client.invert(ColorOptions(color=color)),
        "lighten": color_client.lighten(ColorOptions(color=color, amount=0.2)),
        "mix": color_client.mix(
            ColorOptions(
                color=color,
                other=Color4(r=0, g=0, b=1, a=1),
                weight=0.5,
            )
        ),
        "offset": color_client.offset(
            ColorOptions(color=color, space="rgb", delta=[0.1, 0, 0, 0])
        ),
        "offsetChannel": color_client.offset_channel(
            ColorOptions(channel=channel, space="rgb", delta=[0.1, 0, 0, 0])
        ),
        "opacify": color_client.opacify(ColorOptions(color=color, amount=0.2)),
        "randomize": color_client.randomize(
            ColorOptions(
                color=color,
                seed=1,
                min=[0, 0, 0, 0],
                max=[1, 1, 1, 1],
            )
        ),
        "randomizeChannel": color_client.randomize_channel(
            ColorOptions(
                channel=channel,
                seed=1,
                min=[0, 0, 0, 0],
                max=[1, 1, 1, 1],
            )
        ),
        "rotateHue": color_client.rotate_hue(
            ColorOptions(color=color, degrees=45)
        ),
        "saturate": color_client.saturate(ColorOptions(color=color, amount=0.2)),
        "scale": color_client.scale(
            ColorOptions(color=color, space="rgb", factor=[1.1, 1, 1, 1])
        ),
        "scaleChannel": color_client.scale_channel(
            ColorOptions(channel=channel, space="rgb", factor=[1.1, 1, 1, 1])
        ),
        "setComponent": color_client.set_component(
            ColorOptions(color=color, component=0, value=0.5)
        ),
        "shade": color_client.shade(ColorOptions(color=color, weight=0.5)),
        "tint": color_client.tint(ColorOptions(color=color, weight=0.5)),
        "toSpace": color_client.to_space(ColorOptions(color=color, space="hsl")),
        "transparentize": color_client.transparentize(
            ColorOptions(color=color, amount=0.2)
        ),
        "withAlpha": color_client.with_alpha(
            ColorOptions(color=color, alpha=0.5)
        ),
    }

    print(results)


if __name__ == "__main__":
    main()
