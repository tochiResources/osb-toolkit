package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TextEffectsAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CreateNumbersRequest;
import moe.tochi.osbtk.model.CreateTimecodeRequest;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateNumbersOptions;
import moe.tochi.osbtk.client.CreateTimecodeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `TextEffects` base client.
 */
public abstract class TextEffects {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param formatType Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
     * @param formatRandomValues Random Values.
     * @param formatValue Value/Offset/Random Max [range -30000..30000].
     * @param formatDecimalPlaces Decimal Places [range 0..10].
     * @param formatCurrentTimeDate Current Time/Date.
     * @param fillAndStrokePosition Position.
     * @param fillAndStrokeDisplayOptions Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     * @param fillAndStrokeFillColor Fill Color.
     * @param fillAndStrokeStrokeColor Stroke Color.
     * @param fillAndStrokeStrokeWidth Stroke Width [range 0..50].
     * @param size Size [range 0..512].
     * @param tracking Tracking [range -100..100].
     * @param proportionalSpacing Proportional Spacing.
     * @param compositeOnOriginal Composite On Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNumbers(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking, Boolean proportionalSpacing, Boolean compositeOnOriginal) throws ApiException {
        return createNumbers(CreateNumbersOptions.builder().formatType(formatType).formatRandomValues(formatRandomValues).formatValue(formatValue).formatDecimalPlaces(formatDecimalPlaces).formatCurrentTimeDate(formatCurrentTimeDate).fillAndStrokePosition(fillAndStrokePosition).fillAndStrokeDisplayOptions(fillAndStrokeDisplayOptions).fillAndStrokeFillColor(fillAndStrokeFillColor).fillAndStrokeStrokeColor(fillAndStrokeStrokeColor).fillAndStrokeStrokeWidth(fillAndStrokeStrokeWidth).size(size).tracking(tracking).proportionalSpacing(proportionalSpacing).compositeOnOriginal(compositeOnOriginal).build());
    }

    /**
     * Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Numbers` Text effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createNumbers(CreateNumbersOptions options) throws ApiException {
        return new TextEffectsAPI(configuration()).createNumbers(new CreateNumbersRequest()
            .compositeOnOriginal(options.compositeOnOriginal)
            .fillAndStrokeDisplayOptions(options.fillAndStrokeDisplayOptions)
            .fillAndStrokeFillColor(options.fillAndStrokeFillColor)
            .fillAndStrokePosition(options.fillAndStrokePosition)
            .fillAndStrokeStrokeColor(options.fillAndStrokeStrokeColor)
            .fillAndStrokeStrokeWidth(options.fillAndStrokeStrokeWidth)
            .formatCurrentTimeDate(options.formatCurrentTimeDate)
            .formatDecimalPlaces(options.formatDecimalPlaces)
            .formatRandomValues(options.formatRandomValues)
            .formatType(options.formatType)
            .formatValue(options.formatValue)
            .proportionalSpacing(options.proportionalSpacing)
            .size(options.size)
            .tracking(options.tracking));
    }

    /**
     * Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param displayFormat Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
     * @param timeSource Time Source (0: Layer Source, 1: Composition, 2: Custom).
     * @param timeUnits Time Units [range 1..120].
     * @param dropFrame Drop Frame.
     * @param startingFrame Starting Frame [range -1000000..1000000].
     * @param textPosition Text Position.
     * @param textSize Text Size [range 0..512].
     * @param textColor Text Color.
     * @param showBox Show Box.
     * @param boxColor Box Color.
     * @param opacity Opacity [range 0..100].
     * @param renderOnOriginal Composite on Original.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimecode(Long displayFormat, Long timeSource, Double timeUnits, Boolean dropFrame, Double startingFrame, Vector2 textPosition, Double textSize, Color4 textColor, Boolean showBox, Color4 boxColor, Double opacity, Boolean renderOnOriginal) throws ApiException {
        return createTimecode(CreateTimecodeOptions.builder().displayFormat(displayFormat).timeSource(timeSource).timeUnits(timeUnits).dropFrame(dropFrame).startingFrame(startingFrame).textPosition(textPosition).textSize(textSize).textColor(textColor).showBox(showBox).boxColor(boxColor).opacity(opacity).renderOnOriginal(renderOnOriginal).build());
    }

    /**
     * Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
     *
     * @param options Request to create the `Timecode` Text effect.
     *
     * @return The configured effect model
     */
    public static moe.tochi.osbtk.model.Effect createTimecode(CreateTimecodeOptions options) throws ApiException {
        return new TextEffectsAPI(configuration()).createTimecode(new CreateTimecodeRequest()
            .boxColor(options.boxColor)
            .displayFormat(options.displayFormat)
            .dropFrame(options.dropFrame)
            .opacity(options.opacity)
            .renderOnOriginal(options.renderOnOriginal)
            .showBox(options.showBox)
            .startingFrame(options.startingFrame)
            .textColor(options.textColor)
            .textPosition(options.textPosition)
            .textSize(options.textSize)
            .timeSource(options.timeSource)
            .timeUnits(options.timeUnits));
    }
}
