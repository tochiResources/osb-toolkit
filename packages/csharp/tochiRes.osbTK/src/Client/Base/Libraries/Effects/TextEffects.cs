#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `TextEffects` base client.
/// </summary>
public abstract class TextEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `TextEffects` API client bound to the stateless native bridge.</summary>
    protected static TextEffectsAPI Api =>
        new TextEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="formatType">Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).</param>
    /// <param name="formatRandomValues">Random Values.</param>
    /// <param name="formatValue">Value/Offset/Random Max [range -30000..30000].</param>
    /// <param name="formatDecimalPlaces">Decimal Places [range 0..10].</param>
    /// <param name="formatCurrentTimeDate">Current Time/Date.</param>
    /// <param name="fillAndStrokePosition">Position.</param>
    /// <param name="fillAndStrokeDisplayOptions">Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).</param>
    /// <param name="fillAndStrokeFillColor">Fill Color.</param>
    /// <param name="fillAndStrokeStrokeColor">Stroke Color.</param>
    /// <param name="fillAndStrokeStrokeWidth">Stroke Width [range 0..50].</param>
    /// <param name="size">Size [range 0..512].</param>
    /// <param name="tracking">Tracking [range -100..100].</param>
    /// <param name="proportionalSpacing">Proportional Spacing.</param>
    /// <param name="compositeOnOriginal">Composite On Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNumbers(int? formatType, bool? formatRandomValues, double? formatValue, double? formatDecimalPlaces, bool? formatCurrentTimeDate, Model.Vector2 fillAndStrokePosition, int? fillAndStrokeDisplayOptions, Model.Color4 fillAndStrokeFillColor, Model.Color4 fillAndStrokeStrokeColor, double? fillAndStrokeStrokeWidth, double? size, double? tracking, bool? proportionalSpacing, bool? compositeOnOriginal) =>
        CreateNumbers(new CreateNumbersOptions { FormatType = formatType, FormatRandomValues = formatRandomValues, FormatValue = formatValue, FormatDecimalPlaces = formatDecimalPlaces, FormatCurrentTimeDate = formatCurrentTimeDate, FillAndStrokePosition = fillAndStrokePosition, FillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions, FillAndStrokeFillColor = fillAndStrokeFillColor, FillAndStrokeStrokeColor = fillAndStrokeStrokeColor, FillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth, Size = size, Tracking = tracking, ProportionalSpacing = proportionalSpacing, CompositeOnOriginal = compositeOnOriginal });

    /// <summary>
    /// Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Numbers` Text effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateNumbers(CreateNumbersOptions options) => Api.CreateNumbers(new Model.CreateNumbersRequest(compositeOnOriginal: options.CompositeOnOriginal, fillAndStrokeDisplayOptions: options.FillAndStrokeDisplayOptions, fillAndStrokeFillColor: options.FillAndStrokeFillColor, fillAndStrokePosition: options.FillAndStrokePosition, fillAndStrokeStrokeColor: options.FillAndStrokeStrokeColor, fillAndStrokeStrokeWidth: options.FillAndStrokeStrokeWidth, formatCurrentTimeDate: options.FormatCurrentTimeDate, formatDecimalPlaces: options.FormatDecimalPlaces, formatRandomValues: options.FormatRandomValues, formatType: options.FormatType, formatValue: options.FormatValue, proportionalSpacing: options.ProportionalSpacing, size: options.Size, tracking: options.Tracking));

    /// <summary>
    /// Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="displayFormat">Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).</param>
    /// <param name="timeSource">Time Source (0: Layer Source, 1: Composition, 2: Custom).</param>
    /// <param name="timeUnits">Time Units [range 1..120].</param>
    /// <param name="dropFrame">Drop Frame.</param>
    /// <param name="startingFrame">Starting Frame [range -1000000..1000000].</param>
    /// <param name="textPosition">Text Position.</param>
    /// <param name="textSize">Text Size [range 0..512].</param>
    /// <param name="textColor">Text Color.</param>
    /// <param name="showBox">Show Box.</param>
    /// <param name="boxColor">Box Color.</param>
    /// <param name="opacity">Opacity [range 0..100].</param>
    /// <param name="renderOnOriginal">Composite on Original.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimecode(int? displayFormat, int? timeSource, double? timeUnits, bool? dropFrame, double? startingFrame, Model.Vector2 textPosition, double? textSize, Model.Color4 textColor, bool? showBox, Model.Color4 boxColor, double? opacity, bool? renderOnOriginal) =>
        CreateTimecode(new CreateTimecodeOptions { DisplayFormat = displayFormat, TimeSource = timeSource, TimeUnits = timeUnits, DropFrame = dropFrame, StartingFrame = startingFrame, TextPosition = textPosition, TextSize = textSize, TextColor = textColor, ShowBox = showBox, BoxColor = boxColor, Opacity = opacity, RenderOnOriginal = renderOnOriginal });

    /// <summary>
    /// Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Timecode` Text effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateTimecode(CreateTimecodeOptions options) => Api.CreateTimecode(new Model.CreateTimecodeRequest(boxColor: options.BoxColor, displayFormat: options.DisplayFormat, dropFrame: options.DropFrame, opacity: options.Opacity, renderOnOriginal: options.RenderOnOriginal, showBox: options.ShowBox, startingFrame: options.StartingFrame, textColor: options.TextColor, textPosition: options.TextPosition, textSize: options.TextSize, timeSource: options.TimeSource, timeUnits: options.TimeUnits));
}
