package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Hue/Saturation` Color Correction effect.
 */
public final class CreateHueSaturationOptions {
    /**
     * Blue End Falloff [range 0..180].
     */
    public final Double bluesEndFalloff;
    /**
     * Blue Hue.
     */
    public final Double bluesHue;
    /**
     * Blue Lightness [range -100..100].
     */
    public final Double bluesLightness;
    /**
     * Blue Range End [range -360..720].
     */
    public final Double bluesRangeEnd;
    /**
     * Blue Range Start [range -360..720].
     */
    public final Double bluesRangeStart;
    /**
     * Blue Saturation [range -100..100].
     */
    public final Double bluesSaturation;
    /**
     * Blue Start Falloff [range 0..180].
     */
    public final Double bluesStartFalloff;
    /**
     * Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).
     */
    public final Long channelControl;
    /**
     * Colorize.
     */
    public final Boolean colorize;
    /**
     * Colorize Hue.
     */
    public final Double colorizeHue;
    /**
     * Colorize Lightness [range -100..100].
     */
    public final Double colorizeLightness;
    /**
     * Colorize Saturation [range 0..100].
     */
    public final Double colorizeSaturation;
    /**
     * Cyan End Falloff [range 0..180].
     */
    public final Double cyansEndFalloff;
    /**
     * Cyan Hue.
     */
    public final Double cyansHue;
    /**
     * Cyan Lightness [range -100..100].
     */
    public final Double cyansLightness;
    /**
     * Cyan Range End [range -360..720].
     */
    public final Double cyansRangeEnd;
    /**
     * Cyan Range Start [range -360..720].
     */
    public final Double cyansRangeStart;
    /**
     * Cyan Saturation [range -100..100].
     */
    public final Double cyansSaturation;
    /**
     * Cyan Start Falloff [range 0..180].
     */
    public final Double cyansStartFalloff;
    /**
     * Green End Falloff [range 0..180].
     */
    public final Double greensEndFalloff;
    /**
     * Green Hue.
     */
    public final Double greensHue;
    /**
     * Green Lightness [range -100..100].
     */
    public final Double greensLightness;
    /**
     * Green Range End [range -360..720].
     */
    public final Double greensRangeEnd;
    /**
     * Green Range Start [range -360..720].
     */
    public final Double greensRangeStart;
    /**
     * Green Saturation [range -100..100].
     */
    public final Double greensSaturation;
    /**
     * Green Start Falloff [range 0..180].
     */
    public final Double greensStartFalloff;
    /**
     * Master Hue.
     */
    public final Double hue;
    /**
     * Master Lightness [range -100..100].
     */
    public final Double lightness;
    /**
     * Magenta End Falloff [range 0..180].
     */
    public final Double magentasEndFalloff;
    /**
     * Magenta Hue.
     */
    public final Double magentasHue;
    /**
     * Magenta Lightness [range -100..100].
     */
    public final Double magentasLightness;
    /**
     * Magenta Range End [range -360..720].
     */
    public final Double magentasRangeEnd;
    /**
     * Magenta Range Start [range -360..720].
     */
    public final Double magentasRangeStart;
    /**
     * Magenta Saturation [range -100..100].
     */
    public final Double magentasSaturation;
    /**
     * Magenta Start Falloff [range 0..180].
     */
    public final Double magentasStartFalloff;
    /**
     * Red End Falloff [range 0..180].
     */
    public final Double redsEndFalloff;
    /**
     * Red Hue.
     */
    public final Double redsHue;
    /**
     * Red Lightness [range -100..100].
     */
    public final Double redsLightness;
    /**
     * Red Range End [range -360..720].
     */
    public final Double redsRangeEnd;
    /**
     * Red Range Start [range -360..720].
     */
    public final Double redsRangeStart;
    /**
     * Red Saturation [range -100..100].
     */
    public final Double redsSaturation;
    /**
     * Red Start Falloff [range 0..180].
     */
    public final Double redsStartFalloff;
    /**
     * Master Saturation [range -100..100].
     */
    public final Double saturation;
    /**
     * Yellow End Falloff [range 0..180].
     */
    public final Double yellowsEndFalloff;
    /**
     * Yellow Hue.
     */
    public final Double yellowsHue;
    /**
     * Yellow Lightness [range -100..100].
     */
    public final Double yellowsLightness;
    /**
     * Yellow Range End [range -360..720].
     */
    public final Double yellowsRangeEnd;
    /**
     * Yellow Range Start [range -360..720].
     */
    public final Double yellowsRangeStart;
    /**
     * Yellow Saturation [range -100..100].
     */
    public final Double yellowsSaturation;
    /**
     * Yellow Start Falloff [range 0..180].
     */
    public final Double yellowsStartFalloff;

    private CreateHueSaturationOptions(Builder builder) {
        this.bluesEndFalloff = builder.bluesEndFalloff;
        this.bluesHue = builder.bluesHue;
        this.bluesLightness = builder.bluesLightness;
        this.bluesRangeEnd = builder.bluesRangeEnd;
        this.bluesRangeStart = builder.bluesRangeStart;
        this.bluesSaturation = builder.bluesSaturation;
        this.bluesStartFalloff = builder.bluesStartFalloff;
        this.channelControl = builder.channelControl;
        this.colorize = builder.colorize;
        this.colorizeHue = builder.colorizeHue;
        this.colorizeLightness = builder.colorizeLightness;
        this.colorizeSaturation = builder.colorizeSaturation;
        this.cyansEndFalloff = builder.cyansEndFalloff;
        this.cyansHue = builder.cyansHue;
        this.cyansLightness = builder.cyansLightness;
        this.cyansRangeEnd = builder.cyansRangeEnd;
        this.cyansRangeStart = builder.cyansRangeStart;
        this.cyansSaturation = builder.cyansSaturation;
        this.cyansStartFalloff = builder.cyansStartFalloff;
        this.greensEndFalloff = builder.greensEndFalloff;
        this.greensHue = builder.greensHue;
        this.greensLightness = builder.greensLightness;
        this.greensRangeEnd = builder.greensRangeEnd;
        this.greensRangeStart = builder.greensRangeStart;
        this.greensSaturation = builder.greensSaturation;
        this.greensStartFalloff = builder.greensStartFalloff;
        this.hue = builder.hue;
        this.lightness = builder.lightness;
        this.magentasEndFalloff = builder.magentasEndFalloff;
        this.magentasHue = builder.magentasHue;
        this.magentasLightness = builder.magentasLightness;
        this.magentasRangeEnd = builder.magentasRangeEnd;
        this.magentasRangeStart = builder.magentasRangeStart;
        this.magentasSaturation = builder.magentasSaturation;
        this.magentasStartFalloff = builder.magentasStartFalloff;
        this.redsEndFalloff = builder.redsEndFalloff;
        this.redsHue = builder.redsHue;
        this.redsLightness = builder.redsLightness;
        this.redsRangeEnd = builder.redsRangeEnd;
        this.redsRangeStart = builder.redsRangeStart;
        this.redsSaturation = builder.redsSaturation;
        this.redsStartFalloff = builder.redsStartFalloff;
        this.saturation = builder.saturation;
        this.yellowsEndFalloff = builder.yellowsEndFalloff;
        this.yellowsHue = builder.yellowsHue;
        this.yellowsLightness = builder.yellowsLightness;
        this.yellowsRangeEnd = builder.yellowsRangeEnd;
        this.yellowsRangeStart = builder.yellowsRangeStart;
        this.yellowsSaturation = builder.yellowsSaturation;
        this.yellowsStartFalloff = builder.yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions() {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = null;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = null;
        this.lightness = null;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = null;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = null;
        this.redsStartFalloff = null;
        this.saturation = null;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = null;
        this.lightness = null;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = null;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = null;
        this.redsStartFalloff = null;
        this.saturation = null;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = null;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = null;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = null;
        this.redsStartFalloff = null;
        this.saturation = null;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = null;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = null;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = null;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = null;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = null;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = redsHue;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = null;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = redsHue;
        this.redsLightness = null;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = null;
        this.redsRangeStart = null;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = null;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = null;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = null;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = null;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = null;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = null;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = null;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = null;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = null;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = null;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = null;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = greensHue;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = null;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = greensHue;
        this.greensLightness = null;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = null;
        this.greensRangeStart = null;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = null;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = null;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = null;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = null;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = cyansHue;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = null;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = cyansHue;
        this.cyansLightness = null;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = null;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = null;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = null;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = null;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = null;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue) {
        this.bluesEndFalloff = null;
        this.bluesHue = bluesHue;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = null;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation) {
        this.bluesEndFalloff = null;
        this.bluesHue = bluesHue;
        this.bluesLightness = null;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness) {
        this.bluesEndFalloff = null;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = null;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart) {
        this.bluesEndFalloff = null;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = null;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd) {
        this.bluesEndFalloff = null;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = null;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff) {
        this.bluesEndFalloff = null;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = null;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = magentasHue;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = null;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = magentasHue;
        this.magentasLightness = null;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = null;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = null;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = null;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = null;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = magentasStartFalloff;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff, Double magentasEndFalloff) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = null;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = magentasEndFalloff;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = magentasStartFalloff;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff, Double magentasEndFalloff, Boolean colorize) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = colorize;
        this.colorizeHue = null;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = magentasEndFalloff;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = magentasStartFalloff;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff, Double magentasEndFalloff, Boolean colorize, Double colorizeHue) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = colorize;
        this.colorizeHue = colorizeHue;
        this.colorizeLightness = null;
        this.colorizeSaturation = null;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = magentasEndFalloff;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = magentasStartFalloff;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff, Double magentasEndFalloff, Boolean colorize, Double colorizeHue, Double colorizeSaturation) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = colorize;
        this.colorizeHue = colorizeHue;
        this.colorizeLightness = null;
        this.colorizeSaturation = colorizeSaturation;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = magentasEndFalloff;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = magentasStartFalloff;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates options for `CreateHueSaturationOptions` with positional values.
     */
    public CreateHueSaturationOptions(Long channelControl, Double hue, Double saturation, Double lightness, Double redsHue, Double redsSaturation, Double redsLightness, Double redsRangeStart, Double redsRangeEnd, Double redsStartFalloff, Double redsEndFalloff, Double yellowsHue, Double yellowsSaturation, Double yellowsLightness, Double yellowsRangeStart, Double yellowsRangeEnd, Double yellowsStartFalloff, Double yellowsEndFalloff, Double greensHue, Double greensSaturation, Double greensLightness, Double greensRangeStart, Double greensRangeEnd, Double greensStartFalloff, Double greensEndFalloff, Double cyansHue, Double cyansSaturation, Double cyansLightness, Double cyansRangeStart, Double cyansRangeEnd, Double cyansStartFalloff, Double cyansEndFalloff, Double bluesHue, Double bluesSaturation, Double bluesLightness, Double bluesRangeStart, Double bluesRangeEnd, Double bluesStartFalloff, Double bluesEndFalloff, Double magentasHue, Double magentasSaturation, Double magentasLightness, Double magentasRangeStart, Double magentasRangeEnd, Double magentasStartFalloff, Double magentasEndFalloff, Boolean colorize, Double colorizeHue, Double colorizeSaturation, Double colorizeLightness) {
        this.bluesEndFalloff = bluesEndFalloff;
        this.bluesHue = bluesHue;
        this.bluesLightness = bluesLightness;
        this.bluesRangeEnd = bluesRangeEnd;
        this.bluesRangeStart = bluesRangeStart;
        this.bluesSaturation = bluesSaturation;
        this.bluesStartFalloff = bluesStartFalloff;
        this.channelControl = channelControl;
        this.colorize = colorize;
        this.colorizeHue = colorizeHue;
        this.colorizeLightness = colorizeLightness;
        this.colorizeSaturation = colorizeSaturation;
        this.cyansEndFalloff = cyansEndFalloff;
        this.cyansHue = cyansHue;
        this.cyansLightness = cyansLightness;
        this.cyansRangeEnd = cyansRangeEnd;
        this.cyansRangeStart = cyansRangeStart;
        this.cyansSaturation = cyansSaturation;
        this.cyansStartFalloff = cyansStartFalloff;
        this.greensEndFalloff = greensEndFalloff;
        this.greensHue = greensHue;
        this.greensLightness = greensLightness;
        this.greensRangeEnd = greensRangeEnd;
        this.greensRangeStart = greensRangeStart;
        this.greensSaturation = greensSaturation;
        this.greensStartFalloff = greensStartFalloff;
        this.hue = hue;
        this.lightness = lightness;
        this.magentasEndFalloff = magentasEndFalloff;
        this.magentasHue = magentasHue;
        this.magentasLightness = magentasLightness;
        this.magentasRangeEnd = magentasRangeEnd;
        this.magentasRangeStart = magentasRangeStart;
        this.magentasSaturation = magentasSaturation;
        this.magentasStartFalloff = magentasStartFalloff;
        this.redsEndFalloff = redsEndFalloff;
        this.redsHue = redsHue;
        this.redsLightness = redsLightness;
        this.redsRangeEnd = redsRangeEnd;
        this.redsRangeStart = redsRangeStart;
        this.redsSaturation = redsSaturation;
        this.redsStartFalloff = redsStartFalloff;
        this.saturation = saturation;
        this.yellowsEndFalloff = yellowsEndFalloff;
        this.yellowsHue = yellowsHue;
        this.yellowsLightness = yellowsLightness;
        this.yellowsRangeEnd = yellowsRangeEnd;
        this.yellowsRangeStart = yellowsRangeStart;
        this.yellowsSaturation = yellowsSaturation;
        this.yellowsStartFalloff = yellowsStartFalloff;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link CreateHueSaturationOptions}.
     */
    public static final class Builder {
        private Double bluesEndFalloff;
        private Double bluesHue;
        private Double bluesLightness;
        private Double bluesRangeEnd;
        private Double bluesRangeStart;
        private Double bluesSaturation;
        private Double bluesStartFalloff;
        private Long channelControl;
        private Boolean colorize;
        private Double colorizeHue;
        private Double colorizeLightness;
        private Double colorizeSaturation;
        private Double cyansEndFalloff;
        private Double cyansHue;
        private Double cyansLightness;
        private Double cyansRangeEnd;
        private Double cyansRangeStart;
        private Double cyansSaturation;
        private Double cyansStartFalloff;
        private Double greensEndFalloff;
        private Double greensHue;
        private Double greensLightness;
        private Double greensRangeEnd;
        private Double greensRangeStart;
        private Double greensSaturation;
        private Double greensStartFalloff;
        private Double hue;
        private Double lightness;
        private Double magentasEndFalloff;
        private Double magentasHue;
        private Double magentasLightness;
        private Double magentasRangeEnd;
        private Double magentasRangeStart;
        private Double magentasSaturation;
        private Double magentasStartFalloff;
        private Double redsEndFalloff;
        private Double redsHue;
        private Double redsLightness;
        private Double redsRangeEnd;
        private Double redsRangeStart;
        private Double redsSaturation;
        private Double redsStartFalloff;
        private Double saturation;
        private Double yellowsEndFalloff;
        private Double yellowsHue;
        private Double yellowsLightness;
        private Double yellowsRangeEnd;
        private Double yellowsRangeStart;
        private Double yellowsSaturation;
        private Double yellowsStartFalloff;

        /**
         * Blue End Falloff [range 0..180].
         */
        public Builder bluesEndFalloff(Double value) {
            this.bluesEndFalloff = value;
            return this;
        }

        /**
         * Blue Hue.
         */
        public Builder bluesHue(Double value) {
            this.bluesHue = value;
            return this;
        }

        /**
         * Blue Lightness [range -100..100].
         */
        public Builder bluesLightness(Double value) {
            this.bluesLightness = value;
            return this;
        }

        /**
         * Blue Range End [range -360..720].
         */
        public Builder bluesRangeEnd(Double value) {
            this.bluesRangeEnd = value;
            return this;
        }

        /**
         * Blue Range Start [range -360..720].
         */
        public Builder bluesRangeStart(Double value) {
            this.bluesRangeStart = value;
            return this;
        }

        /**
         * Blue Saturation [range -100..100].
         */
        public Builder bluesSaturation(Double value) {
            this.bluesSaturation = value;
            return this;
        }

        /**
         * Blue Start Falloff [range 0..180].
         */
        public Builder bluesStartFalloff(Double value) {
            this.bluesStartFalloff = value;
            return this;
        }

        /**
         * Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).
         */
        public Builder channelControl(Long value) {
            this.channelControl = value;
            return this;
        }

        /**
         * Colorize.
         */
        public Builder colorize(Boolean value) {
            this.colorize = value;
            return this;
        }

        /**
         * Colorize Hue.
         */
        public Builder colorizeHue(Double value) {
            this.colorizeHue = value;
            return this;
        }

        /**
         * Colorize Lightness [range -100..100].
         */
        public Builder colorizeLightness(Double value) {
            this.colorizeLightness = value;
            return this;
        }

        /**
         * Colorize Saturation [range 0..100].
         */
        public Builder colorizeSaturation(Double value) {
            this.colorizeSaturation = value;
            return this;
        }

        /**
         * Cyan End Falloff [range 0..180].
         */
        public Builder cyansEndFalloff(Double value) {
            this.cyansEndFalloff = value;
            return this;
        }

        /**
         * Cyan Hue.
         */
        public Builder cyansHue(Double value) {
            this.cyansHue = value;
            return this;
        }

        /**
         * Cyan Lightness [range -100..100].
         */
        public Builder cyansLightness(Double value) {
            this.cyansLightness = value;
            return this;
        }

        /**
         * Cyan Range End [range -360..720].
         */
        public Builder cyansRangeEnd(Double value) {
            this.cyansRangeEnd = value;
            return this;
        }

        /**
         * Cyan Range Start [range -360..720].
         */
        public Builder cyansRangeStart(Double value) {
            this.cyansRangeStart = value;
            return this;
        }

        /**
         * Cyan Saturation [range -100..100].
         */
        public Builder cyansSaturation(Double value) {
            this.cyansSaturation = value;
            return this;
        }

        /**
         * Cyan Start Falloff [range 0..180].
         */
        public Builder cyansStartFalloff(Double value) {
            this.cyansStartFalloff = value;
            return this;
        }

        /**
         * Green End Falloff [range 0..180].
         */
        public Builder greensEndFalloff(Double value) {
            this.greensEndFalloff = value;
            return this;
        }

        /**
         * Green Hue.
         */
        public Builder greensHue(Double value) {
            this.greensHue = value;
            return this;
        }

        /**
         * Green Lightness [range -100..100].
         */
        public Builder greensLightness(Double value) {
            this.greensLightness = value;
            return this;
        }

        /**
         * Green Range End [range -360..720].
         */
        public Builder greensRangeEnd(Double value) {
            this.greensRangeEnd = value;
            return this;
        }

        /**
         * Green Range Start [range -360..720].
         */
        public Builder greensRangeStart(Double value) {
            this.greensRangeStart = value;
            return this;
        }

        /**
         * Green Saturation [range -100..100].
         */
        public Builder greensSaturation(Double value) {
            this.greensSaturation = value;
            return this;
        }

        /**
         * Green Start Falloff [range 0..180].
         */
        public Builder greensStartFalloff(Double value) {
            this.greensStartFalloff = value;
            return this;
        }

        /**
         * Master Hue.
         */
        public Builder hue(Double value) {
            this.hue = value;
            return this;
        }

        /**
         * Master Lightness [range -100..100].
         */
        public Builder lightness(Double value) {
            this.lightness = value;
            return this;
        }

        /**
         * Magenta End Falloff [range 0..180].
         */
        public Builder magentasEndFalloff(Double value) {
            this.magentasEndFalloff = value;
            return this;
        }

        /**
         * Magenta Hue.
         */
        public Builder magentasHue(Double value) {
            this.magentasHue = value;
            return this;
        }

        /**
         * Magenta Lightness [range -100..100].
         */
        public Builder magentasLightness(Double value) {
            this.magentasLightness = value;
            return this;
        }

        /**
         * Magenta Range End [range -360..720].
         */
        public Builder magentasRangeEnd(Double value) {
            this.magentasRangeEnd = value;
            return this;
        }

        /**
         * Magenta Range Start [range -360..720].
         */
        public Builder magentasRangeStart(Double value) {
            this.magentasRangeStart = value;
            return this;
        }

        /**
         * Magenta Saturation [range -100..100].
         */
        public Builder magentasSaturation(Double value) {
            this.magentasSaturation = value;
            return this;
        }

        /**
         * Magenta Start Falloff [range 0..180].
         */
        public Builder magentasStartFalloff(Double value) {
            this.magentasStartFalloff = value;
            return this;
        }

        /**
         * Red End Falloff [range 0..180].
         */
        public Builder redsEndFalloff(Double value) {
            this.redsEndFalloff = value;
            return this;
        }

        /**
         * Red Hue.
         */
        public Builder redsHue(Double value) {
            this.redsHue = value;
            return this;
        }

        /**
         * Red Lightness [range -100..100].
         */
        public Builder redsLightness(Double value) {
            this.redsLightness = value;
            return this;
        }

        /**
         * Red Range End [range -360..720].
         */
        public Builder redsRangeEnd(Double value) {
            this.redsRangeEnd = value;
            return this;
        }

        /**
         * Red Range Start [range -360..720].
         */
        public Builder redsRangeStart(Double value) {
            this.redsRangeStart = value;
            return this;
        }

        /**
         * Red Saturation [range -100..100].
         */
        public Builder redsSaturation(Double value) {
            this.redsSaturation = value;
            return this;
        }

        /**
         * Red Start Falloff [range 0..180].
         */
        public Builder redsStartFalloff(Double value) {
            this.redsStartFalloff = value;
            return this;
        }

        /**
         * Master Saturation [range -100..100].
         */
        public Builder saturation(Double value) {
            this.saturation = value;
            return this;
        }

        /**
         * Yellow End Falloff [range 0..180].
         */
        public Builder yellowsEndFalloff(Double value) {
            this.yellowsEndFalloff = value;
            return this;
        }

        /**
         * Yellow Hue.
         */
        public Builder yellowsHue(Double value) {
            this.yellowsHue = value;
            return this;
        }

        /**
         * Yellow Lightness [range -100..100].
         */
        public Builder yellowsLightness(Double value) {
            this.yellowsLightness = value;
            return this;
        }

        /**
         * Yellow Range End [range -360..720].
         */
        public Builder yellowsRangeEnd(Double value) {
            this.yellowsRangeEnd = value;
            return this;
        }

        /**
         * Yellow Range Start [range -360..720].
         */
        public Builder yellowsRangeStart(Double value) {
            this.yellowsRangeStart = value;
            return this;
        }

        /**
         * Yellow Saturation [range -100..100].
         */
        public Builder yellowsSaturation(Double value) {
            this.yellowsSaturation = value;
            return this;
        }

        /**
         * Yellow Start Falloff [range 0..180].
         */
        public Builder yellowsStartFalloff(Double value) {
            this.yellowsStartFalloff = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateHueSaturationOptions build() {
            return new CreateHueSaturationOptions(this);
        }
    }
}
