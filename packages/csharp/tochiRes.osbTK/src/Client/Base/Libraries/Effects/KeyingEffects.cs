#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `KeyingEffects` base client.
/// </summary>
public abstract class KeyingEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `KeyingEffects` API client bound to the stateless native bridge.</summary>
    protected static KeyingEffectsAPI Api =>
        new KeyingEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="method">Method (0: Standard, 1: Ultra).</param>
    /// <param name="suppression">Suppression [range 0..200].</param>
    /// <param name="ultraSettingsKeyColor">Key Color.</param>
    /// <param name="ultraSettingsTolerance">Tolerance [range 0..100].</param>
    /// <param name="ultraSettingsDesaturate">Desaturate [range 0..100].</param>
    /// <param name="ultraSettingsSpillRange">Spill Range [range 0..100].</param>
    /// <param name="ultraSettingsSpillColorCorrection">Spill Color Correction [range 0..100].</param>
    /// <param name="ultraSettingsLumaCorrection">Luma Correction [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAdvancedSpillSuppressor(int? method, double? suppression, Model.Color4 ultraSettingsKeyColor, double? ultraSettingsTolerance, double? ultraSettingsDesaturate, double? ultraSettingsSpillRange, double? ultraSettingsSpillColorCorrection, double? ultraSettingsLumaCorrection) =>
        CreateAdvancedSpillSuppressor(new CreateAdvancedSpillSuppressorOptions { Method = method, Suppression = suppression, UltraSettingsKeyColor = ultraSettingsKeyColor, UltraSettingsTolerance = ultraSettingsTolerance, UltraSettingsDesaturate = ultraSettingsDesaturate, UltraSettingsSpillRange = ultraSettingsSpillRange, UltraSettingsSpillColorCorrection = ultraSettingsSpillColorCorrection, UltraSettingsLumaCorrection = ultraSettingsLumaCorrection });

    /// <summary>
    /// Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Advanced Spill Suppressor` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateAdvancedSpillSuppressor(CreateAdvancedSpillSuppressorOptions options) => Api.CreateAdvancedSpillSuppressor(new Model.CreateAdvancedSpillSuppressorRequest(method: options.Method, suppression: options.Suppression, ultraSettingsDesaturate: options.UltraSettingsDesaturate, ultraSettingsKeyColor: options.UltraSettingsKeyColor, ultraSettingsLumaCorrection: options.UltraSettingsLumaCorrection, ultraSettingsSpillColorCorrection: options.UltraSettingsSpillColorCorrection, ultraSettingsSpillRange: options.UltraSettingsSpillRange, ultraSettingsTolerance: options.UltraSettingsTolerance));

    /// <summary>
    /// Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).</param>
    /// <param name="keyColor">Key Color.</param>
    /// <param name="colorMatchingAccuracy">Color Matching Accuracy (0: Faster, 1: More Accurate).</param>
    /// <param name="partialAInBlack">Partial A In Black [range 0..255].</param>
    /// <param name="partialAInWhite">Partial A In White [range 0..255].</param>
    /// <param name="partialAGamma">Partial A Gamma [range 0.01..10].</param>
    /// <param name="partialAOutBlack">Partial A Out Black [range 0..255].</param>
    /// <param name="partialAOutWhite">Partial A Out White [range 0..255].</param>
    /// <param name="partialBInBlack">Partial B In Black [range 0..255].</param>
    /// <param name="partialBInWhite">Partial B In White [range 0..255].</param>
    /// <param name="partialBGamma">Partial B Gamma [range 0.01..10].</param>
    /// <param name="partialBOutBlack">Partial B Out Black [range 0..255].</param>
    /// <param name="partialBOutWhite">Partial B Out White [range 0..255].</param>
    /// <param name="blackLevel">Matte In Black [range 0..255].</param>
    /// <param name="whiteLevel">Matte In White [range 0..255].</param>
    /// <param name="gamma">Matte Gamma [range 0.01..10].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorDifferenceKey(int? view, Model.Color4 keyColor, int? colorMatchingAccuracy, double? partialAInBlack, double? partialAInWhite, double? partialAGamma, double? partialAOutBlack, double? partialAOutWhite, double? partialBInBlack, double? partialBInWhite, double? partialBGamma, double? partialBOutBlack, double? partialBOutWhite, double? blackLevel, double? whiteLevel, double? gamma) =>
        CreateColorDifferenceKey(new CreateColorDifferenceKeyOptions { View = view, KeyColor = keyColor, ColorMatchingAccuracy = colorMatchingAccuracy, PartialAInBlack = partialAInBlack, PartialAInWhite = partialAInWhite, PartialAGamma = partialAGamma, PartialAOutBlack = partialAOutBlack, PartialAOutWhite = partialAOutWhite, PartialBInBlack = partialBInBlack, PartialBInWhite = partialBInWhite, PartialBGamma = partialBGamma, PartialBOutBlack = partialBOutBlack, PartialBOutWhite = partialBOutWhite, BlackLevel = blackLevel, WhiteLevel = whiteLevel, Gamma = gamma });

    /// <summary>
    /// Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Difference Key` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorDifferenceKey(CreateColorDifferenceKeyOptions options) => Api.CreateColorDifferenceKey(new Model.CreateColorDifferenceKeyRequest(blackLevel: options.BlackLevel, colorMatchingAccuracy: options.ColorMatchingAccuracy, gamma: options.Gamma, keyColor: options.KeyColor, partialAGamma: options.PartialAGamma, partialAInBlack: options.PartialAInBlack, partialAInWhite: options.PartialAInWhite, partialAOutBlack: options.PartialAOutBlack, partialAOutWhite: options.PartialAOutWhite, partialBGamma: options.PartialBGamma, partialBInBlack: options.PartialBInBlack, partialBInWhite: options.PartialBInWhite, partialBOutBlack: options.PartialBOutBlack, partialBOutWhite: options.PartialBOutWhite, view: options.View, whiteLevel: options.WhiteLevel));

    /// <summary>
    /// Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="fuzziness">Fuzziness [range 0..255].</param>
    /// <param name="colorSpace">Color Space (0: Lab, 1: YUV, 2: RGB).</param>
    /// <param name="minL">Min (L, Y, R) [range 0..255].</param>
    /// <param name="maxL">Max (L, Y, R) [range 0..255].</param>
    /// <param name="minA">Min (a, U, G) [range 0..255].</param>
    /// <param name="maxA">Max (a, U, G) [range 0..255].</param>
    /// <param name="minB">Min (b, V, B) [range 0..255].</param>
    /// <param name="maxB">Max (b, V, B) [range 0..255].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorRange(double? fuzziness, int? colorSpace, double? minL, double? maxL, double? minA, double? maxA, double? minB, double? maxB) =>
        CreateColorRange(new CreateColorRangeOptions { Fuzziness = fuzziness, ColorSpace = colorSpace, MinL = minL, MaxL = maxL, MinA = minA, MaxA = maxA, MinB = minB, MaxB = maxB });

    /// <summary>
    /// Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Color Range` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateColorRange(CreateColorRangeOptions options) => Api.CreateColorRange(new Model.CreateColorRangeRequest(colorSpace: options.ColorSpace, fuzziness: options.Fuzziness, maxA: options.MaxA, maxB: options.MaxB, maxL: options.MaxL, minA: options.MinA, minB: options.MinB, minL: options.MinL));

    /// <summary>
    /// Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Final Output, 1: Source Only, 2: Matte Only).</param>
    /// <param name="differenceLayer">Difference Layer.</param>
    /// <param name="ifLayerSizesDiffer">If Layer Sizes Differ (0: Center, 1: Stretch to Fit).</param>
    /// <param name="matchingTolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="matchingSoftness">Matching Softness [range 0..100].</param>
    /// <param name="blurBeforeDifference">Blur Before Difference [range 0..1000].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDifferenceMatte(int? view, int? differenceLayer, int? ifLayerSizesDiffer, double? matchingTolerance, double? matchingSoftness, double? blurBeforeDifference) =>
        CreateDifferenceMatte(new CreateDifferenceMatteOptions { View = view, DifferenceLayer = differenceLayer, IfLayerSizesDiffer = ifLayerSizesDiffer, MatchingTolerance = matchingTolerance, MatchingSoftness = matchingSoftness, BlurBeforeDifference = blurBeforeDifference });

    /// <summary>
    /// Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Difference Matte` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateDifferenceMatte(CreateDifferenceMatteOptions options) => Api.CreateDifferenceMatte(new Model.CreateDifferenceMatteRequest(blurBeforeDifference: options.BlurBeforeDifference, differenceLayer: options.DifferenceLayer, ifLayerSizesDiffer: options.IfLayerSizesDiffer, matchingSoftness: options.MatchingSoftness, matchingTolerance: options.MatchingTolerance, view: options.View));

    /// <summary>
    /// Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="channel">Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).</param>
    /// <param name="blackPoint">Black Point [range 0..255].</param>
    /// <param name="whitePoint">White Point [range 0..255].</param>
    /// <param name="blackSoftness">Black Softness [range 0..255].</param>
    /// <param name="whiteSoftness">White Softness [range 0..255].</param>
    /// <param name="invert">Invert.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateExtract(int? channel, double? blackPoint, double? whitePoint, double? blackSoftness, double? whiteSoftness, bool? invert) =>
        CreateExtract(new CreateExtractOptions { Channel = channel, BlackPoint = blackPoint, WhitePoint = whitePoint, BlackSoftness = blackSoftness, WhiteSoftness = whiteSoftness, Invert = invert });

    /// <summary>
    /// Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Extract` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateExtract(CreateExtractOptions options) => Api.CreateExtract(new Model.CreateExtractRequest(blackPoint: options.BlackPoint, blackSoftness: options.BlackSoftness, channel: options.Channel, invert: options.Invert, whitePoint: options.WhitePoint, whiteSoftness: options.WhiteSoftness));

    /// <summary>
    /// Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="foreground">Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground1">Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground2">Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground3">Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground4">Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground5">Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground6">Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground7">Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground8">Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground9">Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalForegroundForeground10">Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="background">Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground1">Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground2">Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground3">Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground4">Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground5">Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground6">Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground7">Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground8">Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground9">Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="additionalBackgroundBackground10">Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground1Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground1BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground1BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground2Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground2BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground2BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground3Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground3BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground3BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground4Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground4BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground4BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground5Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground5BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground5BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground6Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground6BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground6BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground7Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground7BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground7BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground8Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground8BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground8BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground9Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground9BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground9BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupForegroundCleanupForeground10Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupForegroundCleanupForeground10BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupForegroundCleanupForeground10BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground1Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground1BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground1BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground2Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground2BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground2BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground3Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground3BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground3BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground4Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground4BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground4BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground5Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground5BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground5BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground6Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground6BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground6BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground7Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground7BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground7BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground8Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground8BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground8BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground9Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground9BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground9BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="cleanupBackgroundCleanupBackground10Path">Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="cleanupBackgroundCleanupBackground10BrushRadius">Brush Radius [range 0..1000].</param>
    /// <param name="cleanupBackgroundCleanupBackground10BrushPressure">Brush Pressure [range 0..100].</param>
    /// <param name="singleMaskHighlightRadius">Single Mask Highlight Radius [range 0..100].</param>
    /// <param name="edgeThin">Edge Thin [range -10..10].</param>
    /// <param name="edgeFeather">Edge Feather [range 0..100].</param>
    /// <param name="edgeThreshold">Edge Threshold [range 0..100].</param>
    /// <param name="invertExtraction">Invert Extraction.</param>
    /// <param name="blendWithOriginal">Blend with Original [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateInnerOuterKey(int? foreground, int? additionalForegroundForeground1, int? additionalForegroundForeground2, int? additionalForegroundForeground3, int? additionalForegroundForeground4, int? additionalForegroundForeground5, int? additionalForegroundForeground6, int? additionalForegroundForeground7, int? additionalForegroundForeground8, int? additionalForegroundForeground9, int? additionalForegroundForeground10, int? background, int? additionalBackgroundBackground1, int? additionalBackgroundBackground2, int? additionalBackgroundBackground3, int? additionalBackgroundBackground4, int? additionalBackgroundBackground5, int? additionalBackgroundBackground6, int? additionalBackgroundBackground7, int? additionalBackgroundBackground8, int? additionalBackgroundBackground9, int? additionalBackgroundBackground10, int? cleanupForegroundCleanupForeground1Path, double? cleanupForegroundCleanupForeground1BrushRadius, double? cleanupForegroundCleanupForeground1BrushPressure, int? cleanupForegroundCleanupForeground2Path, double? cleanupForegroundCleanupForeground2BrushRadius, double? cleanupForegroundCleanupForeground2BrushPressure, int? cleanupForegroundCleanupForeground3Path, double? cleanupForegroundCleanupForeground3BrushRadius, double? cleanupForegroundCleanupForeground3BrushPressure, int? cleanupForegroundCleanupForeground4Path, double? cleanupForegroundCleanupForeground4BrushRadius, double? cleanupForegroundCleanupForeground4BrushPressure, int? cleanupForegroundCleanupForeground5Path, double? cleanupForegroundCleanupForeground5BrushRadius, double? cleanupForegroundCleanupForeground5BrushPressure, int? cleanupForegroundCleanupForeground6Path, double? cleanupForegroundCleanupForeground6BrushRadius, double? cleanupForegroundCleanupForeground6BrushPressure, int? cleanupForegroundCleanupForeground7Path, double? cleanupForegroundCleanupForeground7BrushRadius, double? cleanupForegroundCleanupForeground7BrushPressure, int? cleanupForegroundCleanupForeground8Path, double? cleanupForegroundCleanupForeground8BrushRadius, double? cleanupForegroundCleanupForeground8BrushPressure, int? cleanupForegroundCleanupForeground9Path, double? cleanupForegroundCleanupForeground9BrushRadius, double? cleanupForegroundCleanupForeground9BrushPressure, int? cleanupForegroundCleanupForeground10Path, double? cleanupForegroundCleanupForeground10BrushRadius, double? cleanupForegroundCleanupForeground10BrushPressure, int? cleanupBackgroundCleanupBackground1Path, double? cleanupBackgroundCleanupBackground1BrushRadius, double? cleanupBackgroundCleanupBackground1BrushPressure, int? cleanupBackgroundCleanupBackground2Path, double? cleanupBackgroundCleanupBackground2BrushRadius, double? cleanupBackgroundCleanupBackground2BrushPressure, int? cleanupBackgroundCleanupBackground3Path, double? cleanupBackgroundCleanupBackground3BrushRadius, double? cleanupBackgroundCleanupBackground3BrushPressure, int? cleanupBackgroundCleanupBackground4Path, double? cleanupBackgroundCleanupBackground4BrushRadius, double? cleanupBackgroundCleanupBackground4BrushPressure, int? cleanupBackgroundCleanupBackground5Path, double? cleanupBackgroundCleanupBackground5BrushRadius, double? cleanupBackgroundCleanupBackground5BrushPressure, int? cleanupBackgroundCleanupBackground6Path, double? cleanupBackgroundCleanupBackground6BrushRadius, double? cleanupBackgroundCleanupBackground6BrushPressure, int? cleanupBackgroundCleanupBackground7Path, double? cleanupBackgroundCleanupBackground7BrushRadius, double? cleanupBackgroundCleanupBackground7BrushPressure, int? cleanupBackgroundCleanupBackground8Path, double? cleanupBackgroundCleanupBackground8BrushRadius, double? cleanupBackgroundCleanupBackground8BrushPressure, int? cleanupBackgroundCleanupBackground9Path, double? cleanupBackgroundCleanupBackground9BrushRadius, double? cleanupBackgroundCleanupBackground9BrushPressure, int? cleanupBackgroundCleanupBackground10Path, double? cleanupBackgroundCleanupBackground10BrushRadius, double? cleanupBackgroundCleanupBackground10BrushPressure, double? singleMaskHighlightRadius, double? edgeThin, double? edgeFeather, double? edgeThreshold, bool? invertExtraction, double? blendWithOriginal) =>
        CreateInnerOuterKey(new CreateInnerOuterKeyOptions { Foreground = foreground, AdditionalForegroundForeground1 = additionalForegroundForeground1, AdditionalForegroundForeground2 = additionalForegroundForeground2, AdditionalForegroundForeground3 = additionalForegroundForeground3, AdditionalForegroundForeground4 = additionalForegroundForeground4, AdditionalForegroundForeground5 = additionalForegroundForeground5, AdditionalForegroundForeground6 = additionalForegroundForeground6, AdditionalForegroundForeground7 = additionalForegroundForeground7, AdditionalForegroundForeground8 = additionalForegroundForeground8, AdditionalForegroundForeground9 = additionalForegroundForeground9, AdditionalForegroundForeground10 = additionalForegroundForeground10, Background = background, AdditionalBackgroundBackground1 = additionalBackgroundBackground1, AdditionalBackgroundBackground2 = additionalBackgroundBackground2, AdditionalBackgroundBackground3 = additionalBackgroundBackground3, AdditionalBackgroundBackground4 = additionalBackgroundBackground4, AdditionalBackgroundBackground5 = additionalBackgroundBackground5, AdditionalBackgroundBackground6 = additionalBackgroundBackground6, AdditionalBackgroundBackground7 = additionalBackgroundBackground7, AdditionalBackgroundBackground8 = additionalBackgroundBackground8, AdditionalBackgroundBackground9 = additionalBackgroundBackground9, AdditionalBackgroundBackground10 = additionalBackgroundBackground10, CleanupForegroundCleanupForeground1Path = cleanupForegroundCleanupForeground1Path, CleanupForegroundCleanupForeground1BrushRadius = cleanupForegroundCleanupForeground1BrushRadius, CleanupForegroundCleanupForeground1BrushPressure = cleanupForegroundCleanupForeground1BrushPressure, CleanupForegroundCleanupForeground2Path = cleanupForegroundCleanupForeground2Path, CleanupForegroundCleanupForeground2BrushRadius = cleanupForegroundCleanupForeground2BrushRadius, CleanupForegroundCleanupForeground2BrushPressure = cleanupForegroundCleanupForeground2BrushPressure, CleanupForegroundCleanupForeground3Path = cleanupForegroundCleanupForeground3Path, CleanupForegroundCleanupForeground3BrushRadius = cleanupForegroundCleanupForeground3BrushRadius, CleanupForegroundCleanupForeground3BrushPressure = cleanupForegroundCleanupForeground3BrushPressure, CleanupForegroundCleanupForeground4Path = cleanupForegroundCleanupForeground4Path, CleanupForegroundCleanupForeground4BrushRadius = cleanupForegroundCleanupForeground4BrushRadius, CleanupForegroundCleanupForeground4BrushPressure = cleanupForegroundCleanupForeground4BrushPressure, CleanupForegroundCleanupForeground5Path = cleanupForegroundCleanupForeground5Path, CleanupForegroundCleanupForeground5BrushRadius = cleanupForegroundCleanupForeground5BrushRadius, CleanupForegroundCleanupForeground5BrushPressure = cleanupForegroundCleanupForeground5BrushPressure, CleanupForegroundCleanupForeground6Path = cleanupForegroundCleanupForeground6Path, CleanupForegroundCleanupForeground6BrushRadius = cleanupForegroundCleanupForeground6BrushRadius, CleanupForegroundCleanupForeground6BrushPressure = cleanupForegroundCleanupForeground6BrushPressure, CleanupForegroundCleanupForeground7Path = cleanupForegroundCleanupForeground7Path, CleanupForegroundCleanupForeground7BrushRadius = cleanupForegroundCleanupForeground7BrushRadius, CleanupForegroundCleanupForeground7BrushPressure = cleanupForegroundCleanupForeground7BrushPressure, CleanupForegroundCleanupForeground8Path = cleanupForegroundCleanupForeground8Path, CleanupForegroundCleanupForeground8BrushRadius = cleanupForegroundCleanupForeground8BrushRadius, CleanupForegroundCleanupForeground8BrushPressure = cleanupForegroundCleanupForeground8BrushPressure, CleanupForegroundCleanupForeground9Path = cleanupForegroundCleanupForeground9Path, CleanupForegroundCleanupForeground9BrushRadius = cleanupForegroundCleanupForeground9BrushRadius, CleanupForegroundCleanupForeground9BrushPressure = cleanupForegroundCleanupForeground9BrushPressure, CleanupForegroundCleanupForeground10Path = cleanupForegroundCleanupForeground10Path, CleanupForegroundCleanupForeground10BrushRadius = cleanupForegroundCleanupForeground10BrushRadius, CleanupForegroundCleanupForeground10BrushPressure = cleanupForegroundCleanupForeground10BrushPressure, CleanupBackgroundCleanupBackground1Path = cleanupBackgroundCleanupBackground1Path, CleanupBackgroundCleanupBackground1BrushRadius = cleanupBackgroundCleanupBackground1BrushRadius, CleanupBackgroundCleanupBackground1BrushPressure = cleanupBackgroundCleanupBackground1BrushPressure, CleanupBackgroundCleanupBackground2Path = cleanupBackgroundCleanupBackground2Path, CleanupBackgroundCleanupBackground2BrushRadius = cleanupBackgroundCleanupBackground2BrushRadius, CleanupBackgroundCleanupBackground2BrushPressure = cleanupBackgroundCleanupBackground2BrushPressure, CleanupBackgroundCleanupBackground3Path = cleanupBackgroundCleanupBackground3Path, CleanupBackgroundCleanupBackground3BrushRadius = cleanupBackgroundCleanupBackground3BrushRadius, CleanupBackgroundCleanupBackground3BrushPressure = cleanupBackgroundCleanupBackground3BrushPressure, CleanupBackgroundCleanupBackground4Path = cleanupBackgroundCleanupBackground4Path, CleanupBackgroundCleanupBackground4BrushRadius = cleanupBackgroundCleanupBackground4BrushRadius, CleanupBackgroundCleanupBackground4BrushPressure = cleanupBackgroundCleanupBackground4BrushPressure, CleanupBackgroundCleanupBackground5Path = cleanupBackgroundCleanupBackground5Path, CleanupBackgroundCleanupBackground5BrushRadius = cleanupBackgroundCleanupBackground5BrushRadius, CleanupBackgroundCleanupBackground5BrushPressure = cleanupBackgroundCleanupBackground5BrushPressure, CleanupBackgroundCleanupBackground6Path = cleanupBackgroundCleanupBackground6Path, CleanupBackgroundCleanupBackground6BrushRadius = cleanupBackgroundCleanupBackground6BrushRadius, CleanupBackgroundCleanupBackground6BrushPressure = cleanupBackgroundCleanupBackground6BrushPressure, CleanupBackgroundCleanupBackground7Path = cleanupBackgroundCleanupBackground7Path, CleanupBackgroundCleanupBackground7BrushRadius = cleanupBackgroundCleanupBackground7BrushRadius, CleanupBackgroundCleanupBackground7BrushPressure = cleanupBackgroundCleanupBackground7BrushPressure, CleanupBackgroundCleanupBackground8Path = cleanupBackgroundCleanupBackground8Path, CleanupBackgroundCleanupBackground8BrushRadius = cleanupBackgroundCleanupBackground8BrushRadius, CleanupBackgroundCleanupBackground8BrushPressure = cleanupBackgroundCleanupBackground8BrushPressure, CleanupBackgroundCleanupBackground9Path = cleanupBackgroundCleanupBackground9Path, CleanupBackgroundCleanupBackground9BrushRadius = cleanupBackgroundCleanupBackground9BrushRadius, CleanupBackgroundCleanupBackground9BrushPressure = cleanupBackgroundCleanupBackground9BrushPressure, CleanupBackgroundCleanupBackground10Path = cleanupBackgroundCleanupBackground10Path, CleanupBackgroundCleanupBackground10BrushRadius = cleanupBackgroundCleanupBackground10BrushRadius, CleanupBackgroundCleanupBackground10BrushPressure = cleanupBackgroundCleanupBackground10BrushPressure, SingleMaskHighlightRadius = singleMaskHighlightRadius, EdgeThin = edgeThin, EdgeFeather = edgeFeather, EdgeThreshold = edgeThreshold, InvertExtraction = invertExtraction, BlendWithOriginal = blendWithOriginal });

    /// <summary>
    /// Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Inner/Outer Key` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateInnerOuterKey(CreateInnerOuterKeyOptions options) => Api.CreateInnerOuterKey(new Model.CreateInnerOuterKeyRequest(additionalBackgroundBackground1: options.AdditionalBackgroundBackground1, additionalBackgroundBackground10: options.AdditionalBackgroundBackground10, additionalBackgroundBackground2: options.AdditionalBackgroundBackground2, additionalBackgroundBackground3: options.AdditionalBackgroundBackground3, additionalBackgroundBackground4: options.AdditionalBackgroundBackground4, additionalBackgroundBackground5: options.AdditionalBackgroundBackground5, additionalBackgroundBackground6: options.AdditionalBackgroundBackground6, additionalBackgroundBackground7: options.AdditionalBackgroundBackground7, additionalBackgroundBackground8: options.AdditionalBackgroundBackground8, additionalBackgroundBackground9: options.AdditionalBackgroundBackground9, additionalForegroundForeground1: options.AdditionalForegroundForeground1, additionalForegroundForeground10: options.AdditionalForegroundForeground10, additionalForegroundForeground2: options.AdditionalForegroundForeground2, additionalForegroundForeground3: options.AdditionalForegroundForeground3, additionalForegroundForeground4: options.AdditionalForegroundForeground4, additionalForegroundForeground5: options.AdditionalForegroundForeground5, additionalForegroundForeground6: options.AdditionalForegroundForeground6, additionalForegroundForeground7: options.AdditionalForegroundForeground7, additionalForegroundForeground8: options.AdditionalForegroundForeground8, additionalForegroundForeground9: options.AdditionalForegroundForeground9, background: options.Background, blendWithOriginal: options.BlendWithOriginal, cleanupBackgroundCleanupBackground10BrushPressure: options.CleanupBackgroundCleanupBackground10BrushPressure, cleanupBackgroundCleanupBackground10BrushRadius: options.CleanupBackgroundCleanupBackground10BrushRadius, cleanupBackgroundCleanupBackground10Path: options.CleanupBackgroundCleanupBackground10Path, cleanupBackgroundCleanupBackground1BrushPressure: options.CleanupBackgroundCleanupBackground1BrushPressure, cleanupBackgroundCleanupBackground1BrushRadius: options.CleanupBackgroundCleanupBackground1BrushRadius, cleanupBackgroundCleanupBackground1Path: options.CleanupBackgroundCleanupBackground1Path, cleanupBackgroundCleanupBackground2BrushPressure: options.CleanupBackgroundCleanupBackground2BrushPressure, cleanupBackgroundCleanupBackground2BrushRadius: options.CleanupBackgroundCleanupBackground2BrushRadius, cleanupBackgroundCleanupBackground2Path: options.CleanupBackgroundCleanupBackground2Path, cleanupBackgroundCleanupBackground3BrushPressure: options.CleanupBackgroundCleanupBackground3BrushPressure, cleanupBackgroundCleanupBackground3BrushRadius: options.CleanupBackgroundCleanupBackground3BrushRadius, cleanupBackgroundCleanupBackground3Path: options.CleanupBackgroundCleanupBackground3Path, cleanupBackgroundCleanupBackground4BrushPressure: options.CleanupBackgroundCleanupBackground4BrushPressure, cleanupBackgroundCleanupBackground4BrushRadius: options.CleanupBackgroundCleanupBackground4BrushRadius, cleanupBackgroundCleanupBackground4Path: options.CleanupBackgroundCleanupBackground4Path, cleanupBackgroundCleanupBackground5BrushPressure: options.CleanupBackgroundCleanupBackground5BrushPressure, cleanupBackgroundCleanupBackground5BrushRadius: options.CleanupBackgroundCleanupBackground5BrushRadius, cleanupBackgroundCleanupBackground5Path: options.CleanupBackgroundCleanupBackground5Path, cleanupBackgroundCleanupBackground6BrushPressure: options.CleanupBackgroundCleanupBackground6BrushPressure, cleanupBackgroundCleanupBackground6BrushRadius: options.CleanupBackgroundCleanupBackground6BrushRadius, cleanupBackgroundCleanupBackground6Path: options.CleanupBackgroundCleanupBackground6Path, cleanupBackgroundCleanupBackground7BrushPressure: options.CleanupBackgroundCleanupBackground7BrushPressure, cleanupBackgroundCleanupBackground7BrushRadius: options.CleanupBackgroundCleanupBackground7BrushRadius, cleanupBackgroundCleanupBackground7Path: options.CleanupBackgroundCleanupBackground7Path, cleanupBackgroundCleanupBackground8BrushPressure: options.CleanupBackgroundCleanupBackground8BrushPressure, cleanupBackgroundCleanupBackground8BrushRadius: options.CleanupBackgroundCleanupBackground8BrushRadius, cleanupBackgroundCleanupBackground8Path: options.CleanupBackgroundCleanupBackground8Path, cleanupBackgroundCleanupBackground9BrushPressure: options.CleanupBackgroundCleanupBackground9BrushPressure, cleanupBackgroundCleanupBackground9BrushRadius: options.CleanupBackgroundCleanupBackground9BrushRadius, cleanupBackgroundCleanupBackground9Path: options.CleanupBackgroundCleanupBackground9Path, cleanupForegroundCleanupForeground10BrushPressure: options.CleanupForegroundCleanupForeground10BrushPressure, cleanupForegroundCleanupForeground10BrushRadius: options.CleanupForegroundCleanupForeground10BrushRadius, cleanupForegroundCleanupForeground10Path: options.CleanupForegroundCleanupForeground10Path, cleanupForegroundCleanupForeground1BrushPressure: options.CleanupForegroundCleanupForeground1BrushPressure, cleanupForegroundCleanupForeground1BrushRadius: options.CleanupForegroundCleanupForeground1BrushRadius, cleanupForegroundCleanupForeground1Path: options.CleanupForegroundCleanupForeground1Path, cleanupForegroundCleanupForeground2BrushPressure: options.CleanupForegroundCleanupForeground2BrushPressure, cleanupForegroundCleanupForeground2BrushRadius: options.CleanupForegroundCleanupForeground2BrushRadius, cleanupForegroundCleanupForeground2Path: options.CleanupForegroundCleanupForeground2Path, cleanupForegroundCleanupForeground3BrushPressure: options.CleanupForegroundCleanupForeground3BrushPressure, cleanupForegroundCleanupForeground3BrushRadius: options.CleanupForegroundCleanupForeground3BrushRadius, cleanupForegroundCleanupForeground3Path: options.CleanupForegroundCleanupForeground3Path, cleanupForegroundCleanupForeground4BrushPressure: options.CleanupForegroundCleanupForeground4BrushPressure, cleanupForegroundCleanupForeground4BrushRadius: options.CleanupForegroundCleanupForeground4BrushRadius, cleanupForegroundCleanupForeground4Path: options.CleanupForegroundCleanupForeground4Path, cleanupForegroundCleanupForeground5BrushPressure: options.CleanupForegroundCleanupForeground5BrushPressure, cleanupForegroundCleanupForeground5BrushRadius: options.CleanupForegroundCleanupForeground5BrushRadius, cleanupForegroundCleanupForeground5Path: options.CleanupForegroundCleanupForeground5Path, cleanupForegroundCleanupForeground6BrushPressure: options.CleanupForegroundCleanupForeground6BrushPressure, cleanupForegroundCleanupForeground6BrushRadius: options.CleanupForegroundCleanupForeground6BrushRadius, cleanupForegroundCleanupForeground6Path: options.CleanupForegroundCleanupForeground6Path, cleanupForegroundCleanupForeground7BrushPressure: options.CleanupForegroundCleanupForeground7BrushPressure, cleanupForegroundCleanupForeground7BrushRadius: options.CleanupForegroundCleanupForeground7BrushRadius, cleanupForegroundCleanupForeground7Path: options.CleanupForegroundCleanupForeground7Path, cleanupForegroundCleanupForeground8BrushPressure: options.CleanupForegroundCleanupForeground8BrushPressure, cleanupForegroundCleanupForeground8BrushRadius: options.CleanupForegroundCleanupForeground8BrushRadius, cleanupForegroundCleanupForeground8Path: options.CleanupForegroundCleanupForeground8Path, cleanupForegroundCleanupForeground9BrushPressure: options.CleanupForegroundCleanupForeground9BrushPressure, cleanupForegroundCleanupForeground9BrushRadius: options.CleanupForegroundCleanupForeground9BrushRadius, cleanupForegroundCleanupForeground9Path: options.CleanupForegroundCleanupForeground9Path, edgeFeather: options.EdgeFeather, edgeThin: options.EdgeThin, edgeThreshold: options.EdgeThreshold, foreground: options.Foreground, invertExtraction: options.InvertExtraction, singleMaskHighlightRadius: options.SingleMaskHighlightRadius));

    /// <summary>
    /// Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="additionalEdgeRadius">Additional Edge Radius [range 0..100].</param>
    /// <param name="reduceChatter">Reduce Chatter.</param>
    /// <param name="alphaContrast">Alpha Contrast [range 100..500].</param>
    /// <param name="strength">Strength [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateKeyCleaner(double? additionalEdgeRadius, bool? reduceChatter, double? alphaContrast, double? strength) =>
        CreateKeyCleaner(new CreateKeyCleanerOptions { AdditionalEdgeRadius = additionalEdgeRadius, ReduceChatter = reduceChatter, AlphaContrast = alphaContrast, Strength = strength });

    /// <summary>
    /// Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Key Cleaner` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateKeyCleaner(CreateKeyCleanerOptions options) => Api.CreateKeyCleaner(new Model.CreateKeyCleanerRequest(additionalEdgeRadius: options.AdditionalEdgeRadius, alphaContrast: options.AlphaContrast, reduceChatter: options.ReduceChatter, strength: options.Strength));

    /// <summary>
    /// Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="pointA">Point A.</param>
    /// <param name="pointB">Point B.</param>
    /// <param name="removalStyle">Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).</param>
    /// <param name="thickness">Thickness [range 0..100].</param>
    /// <param name="slope">Slope [range 0..100].</param>
    /// <param name="mirrorBlend">Mirror Blend [range 0..100].</param>
    /// <param name="frameOffset">Frame Offset [range -100..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLineRemoval(Model.Vector2 pointA, Model.Vector2 pointB, int? removalStyle, double? thickness, double? slope, double? mirrorBlend, double? frameOffset) =>
        CreateLineRemoval(new CreateLineRemovalOptions { PointA = pointA, PointB = pointB, RemovalStyle = removalStyle, Thickness = thickness, Slope = slope, MirrorBlend = mirrorBlend, FrameOffset = frameOffset });

    /// <summary>
    /// Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Line Removal` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLineRemoval(CreateLineRemovalOptions options) => Api.CreateLineRemoval(new Model.CreateLineRemovalRequest(frameOffset: options.FrameOffset, mirrorBlend: options.MirrorBlend, pointA: options.PointA, pointB: options.PointB, removalStyle: options.RemovalStyle, slope: options.Slope, thickness: options.Thickness));

    /// <summary>
    /// Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Final Output, 1: Source Only, 2: Matte Only).</param>
    /// <param name="keyColor">Key Color.</param>
    /// <param name="matchColors">Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).</param>
    /// <param name="tolerance">Matching Tolerance [range 0..100].</param>
    /// <param name="softness">Matching Softness [range 0..100].</param>
    /// <param name="keyOperation">Key Operation (0: Key Colors, 1: Keep Colors).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLinearColorKey(int? view, Model.Color4 keyColor, int? matchColors, double? tolerance, double? softness, int? keyOperation) =>
        CreateLinearColorKey(new CreateLinearColorKeyOptions { View = view, KeyColor = keyColor, MatchColors = matchColors, Tolerance = tolerance, Softness = softness, KeyOperation = keyOperation });

    /// <summary>
    /// Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Linear Color Key` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateLinearColorKey(CreateLinearColorKeyOptions options) => Api.CreateLinearColorKey(new Model.CreateLinearColorKeyRequest(keyColor: options.KeyColor, keyOperation: options.KeyOperation, matchColors: options.MatchColors, softness: options.Softness, tolerance: options.Tolerance, view: options.View));

    /// <summary>
    /// Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).</param>
    /// <param name="unpremultiplyResult">Unpremultiply Result.</param>
    /// <param name="screenColour">Screen Colour.</param>
    /// <param name="screenGain">Screen Gain [range 0..200].</param>
    /// <param name="screenBalance">Screen Balance [range 0..100].</param>
    /// <param name="despillBias">Despill Bias.</param>
    /// <param name="alphaBias">Alpha Bias.</param>
    /// <param name="lockBiasesTogether">Lock Biases Together.</param>
    /// <param name="screenPreblur">Screen Pre-blur [range 0..100].</param>
    /// <param name="screenMatteClipBlack">Clip Black [range 0..100].</param>
    /// <param name="screenMatteClipWhite">Clip White [range 0..100].</param>
    /// <param name="screenMatteClipRollback">Clip Rollback [range 0..100].</param>
    /// <param name="screenMatteScreenShrinkGrow">Screen Shrink/Grow [range -100..100].</param>
    /// <param name="screenMatteScreenSoftness">Screen Softness [range 0..100].</param>
    /// <param name="screenMatteScreenDespotBlack">Screen Despot Black [range 0..100].</param>
    /// <param name="screenMatteScreenDespotWhite">Screen Despot White [range 0..100].</param>
    /// <param name="screenMatteReplaceMethod">Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).</param>
    /// <param name="screenMatteReplaceColour">Replace Colour.</param>
    /// <param name="insideMaskInsideMask">Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="insideMaskInsideMaskSoftness">Inside Mask Softness [range 0..100].</param>
    /// <param name="insideMaskInvertInsideMask">Invert.</param>
    /// <param name="insideMaskInsideReplaceMethod">Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).</param>
    /// <param name="insideMaskInsideReplaceColour">Replace Colour.</param>
    /// <param name="insideMaskSourceAlpha">Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).</param>
    /// <param name="outsideMaskOutsideMask">Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).</param>
    /// <param name="outsideMaskOutsideMaskSoftness">Outside Mask Softness [range 0..100].</param>
    /// <param name="outsideMaskInvertOutsideMask">Invert.</param>
    /// <param name="foregroundColourCorrectionEnableColourCorrection">Enable Colour Correction.</param>
    /// <param name="foregroundColourCorrectionSaturation">Saturation [range 0..400].</param>
    /// <param name="foregroundColourCorrectionContrast">Contrast [range -100..100].</param>
    /// <param name="foregroundColourCorrectionBrightness">Brightness [range -100..100].</param>
    /// <param name="foregroundColourCorrectionColourSuppression">Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).</param>
    /// <param name="foregroundColourCorrectionSuppressionBalance">Suppression Balance [range 0..100].</param>
    /// <param name="foregroundColourCorrectionSuppressionAmount">Suppression Amount [range 0..100].</param>
    /// <param name="foregroundColourCorrectionColourBalanceHue">Colour Balance Hue.</param>
    /// <param name="foregroundColourCorrectionColourBalanceSaturation">Colour Balance Saturation [range 0..100].</param>
    /// <param name="edgeColourCorrectionEnableEdgeColourCorrection">Enable Edge Colour Correction.</param>
    /// <param name="edgeColourCorrectionEdgeHardness">Edge Hardness [range 0..100].</param>
    /// <param name="edgeColourCorrectionEdgeSoftness">Edge Softness [range 0..100].</param>
    /// <param name="edgeColourCorrectionEdgeGrow">Edge Grow [range 0..100].</param>
    /// <param name="edgeColourCorrectionEdgeSaturation">Saturation [range 0..400].</param>
    /// <param name="edgeColourCorrectionEdgeContrast">Contrast [range -100..100].</param>
    /// <param name="edgeColourCorrectionEdgeBrightness">Brightness [range -100..100].</param>
    /// <param name="edgeColourCorrectionEdgeColourSuppression">Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).</param>
    /// <param name="edgeColourCorrectionEdgeSuppressionBalance">Suppression Balance [range 0..100].</param>
    /// <param name="edgeColourCorrectionEdgeSuppressionAmount">Suppression Amount [range 0..100].</param>
    /// <param name="edgeColourCorrectionEdgeColourBalanceHue">Colour Balance Hue.</param>
    /// <param name="edgeColourCorrectionEdgeColourBalanceSaturation">Colour Balance Saturation [range 0..100].</param>
    /// <param name="sourceCropsXMethod">X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).</param>
    /// <param name="sourceCropsYMethod">Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).</param>
    /// <param name="sourceCropsEdgeColour">Edge Colour.</param>
    /// <param name="sourceCropsEdgeColourAlpha">Edge Colour Alpha [range 0..100].</param>
    /// <param name="sourceCropsCropLeft">Left [range 0..100].</param>
    /// <param name="sourceCropsCropRight">Right [range 0..100].</param>
    /// <param name="sourceCropsCropTop">Top [range 0..100].</param>
    /// <param name="sourceCropsCropBottom">Bottom [range 0..100].</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScreenColorKey(int? view, bool? unpremultiplyResult, Model.Color4 screenColour, double? screenGain, double? screenBalance, Model.Color4 despillBias, Model.Color4 alphaBias, bool? lockBiasesTogether, double? screenPreblur, double? screenMatteClipBlack, double? screenMatteClipWhite, double? screenMatteClipRollback, double? screenMatteScreenShrinkGrow, double? screenMatteScreenSoftness, double? screenMatteScreenDespotBlack, double? screenMatteScreenDespotWhite, int? screenMatteReplaceMethod, Model.Color4 screenMatteReplaceColour, int? insideMaskInsideMask, double? insideMaskInsideMaskSoftness, bool? insideMaskInvertInsideMask, int? insideMaskInsideReplaceMethod, Model.Color4 insideMaskInsideReplaceColour, int? insideMaskSourceAlpha, int? outsideMaskOutsideMask, double? outsideMaskOutsideMaskSoftness, bool? outsideMaskInvertOutsideMask, bool? foregroundColourCorrectionEnableColourCorrection, double? foregroundColourCorrectionSaturation, double? foregroundColourCorrectionContrast, double? foregroundColourCorrectionBrightness, int? foregroundColourCorrectionColourSuppression, double? foregroundColourCorrectionSuppressionBalance, double? foregroundColourCorrectionSuppressionAmount, double? foregroundColourCorrectionColourBalanceHue, double? foregroundColourCorrectionColourBalanceSaturation, bool? edgeColourCorrectionEnableEdgeColourCorrection, double? edgeColourCorrectionEdgeHardness, double? edgeColourCorrectionEdgeSoftness, double? edgeColourCorrectionEdgeGrow, double? edgeColourCorrectionEdgeSaturation, double? edgeColourCorrectionEdgeContrast, double? edgeColourCorrectionEdgeBrightness, int? edgeColourCorrectionEdgeColourSuppression, double? edgeColourCorrectionEdgeSuppressionBalance, double? edgeColourCorrectionEdgeSuppressionAmount, double? edgeColourCorrectionEdgeColourBalanceHue, double? edgeColourCorrectionEdgeColourBalanceSaturation, int? sourceCropsXMethod, int? sourceCropsYMethod, Model.Color4 sourceCropsEdgeColour, double? sourceCropsEdgeColourAlpha, double? sourceCropsCropLeft, double? sourceCropsCropRight, double? sourceCropsCropTop, double? sourceCropsCropBottom) =>
        CreateScreenColorKey(new CreateScreenColorKeyOptions { View = view, UnpremultiplyResult = unpremultiplyResult, ScreenColour = screenColour, ScreenGain = screenGain, ScreenBalance = screenBalance, DespillBias = despillBias, AlphaBias = alphaBias, LockBiasesTogether = lockBiasesTogether, ScreenPreblur = screenPreblur, ScreenMatteClipBlack = screenMatteClipBlack, ScreenMatteClipWhite = screenMatteClipWhite, ScreenMatteClipRollback = screenMatteClipRollback, ScreenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow, ScreenMatteScreenSoftness = screenMatteScreenSoftness, ScreenMatteScreenDespotBlack = screenMatteScreenDespotBlack, ScreenMatteScreenDespotWhite = screenMatteScreenDespotWhite, ScreenMatteReplaceMethod = screenMatteReplaceMethod, ScreenMatteReplaceColour = screenMatteReplaceColour, InsideMaskInsideMask = insideMaskInsideMask, InsideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness, InsideMaskInvertInsideMask = insideMaskInvertInsideMask, InsideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod, InsideMaskInsideReplaceColour = insideMaskInsideReplaceColour, InsideMaskSourceAlpha = insideMaskSourceAlpha, OutsideMaskOutsideMask = outsideMaskOutsideMask, OutsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness, OutsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask, ForegroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection, ForegroundColourCorrectionSaturation = foregroundColourCorrectionSaturation, ForegroundColourCorrectionContrast = foregroundColourCorrectionContrast, ForegroundColourCorrectionBrightness = foregroundColourCorrectionBrightness, ForegroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression, ForegroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance, ForegroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount, ForegroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue, ForegroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation, EdgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection, EdgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness, EdgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness, EdgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow, EdgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation, EdgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast, EdgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness, EdgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression, EdgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance, EdgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount, EdgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue, EdgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation, SourceCropsXMethod = sourceCropsXMethod, SourceCropsYMethod = sourceCropsYMethod, SourceCropsEdgeColour = sourceCropsEdgeColour, SourceCropsEdgeColourAlpha = sourceCropsEdgeColourAlpha, SourceCropsCropLeft = sourceCropsCropLeft, SourceCropsCropRight = sourceCropsCropRight, SourceCropsCropTop = sourceCropsCropTop, SourceCropsCropBottom = sourceCropsCropBottom });

    /// <summary>
    /// Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Screen Color Key` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScreenColorKey(CreateScreenColorKeyOptions options) => Api.CreateScreenColorKey(new Model.CreateScreenColorKeyRequest(alphaBias: options.AlphaBias, despillBias: options.DespillBias, edgeColourCorrectionEdgeBrightness: options.EdgeColourCorrectionEdgeBrightness, edgeColourCorrectionEdgeColourBalanceHue: options.EdgeColourCorrectionEdgeColourBalanceHue, edgeColourCorrectionEdgeColourBalanceSaturation: options.EdgeColourCorrectionEdgeColourBalanceSaturation, edgeColourCorrectionEdgeColourSuppression: options.EdgeColourCorrectionEdgeColourSuppression, edgeColourCorrectionEdgeContrast: options.EdgeColourCorrectionEdgeContrast, edgeColourCorrectionEdgeGrow: options.EdgeColourCorrectionEdgeGrow, edgeColourCorrectionEdgeHardness: options.EdgeColourCorrectionEdgeHardness, edgeColourCorrectionEdgeSaturation: options.EdgeColourCorrectionEdgeSaturation, edgeColourCorrectionEdgeSoftness: options.EdgeColourCorrectionEdgeSoftness, edgeColourCorrectionEdgeSuppressionAmount: options.EdgeColourCorrectionEdgeSuppressionAmount, edgeColourCorrectionEdgeSuppressionBalance: options.EdgeColourCorrectionEdgeSuppressionBalance, edgeColourCorrectionEnableEdgeColourCorrection: options.EdgeColourCorrectionEnableEdgeColourCorrection, foregroundColourCorrectionBrightness: options.ForegroundColourCorrectionBrightness, foregroundColourCorrectionColourBalanceHue: options.ForegroundColourCorrectionColourBalanceHue, foregroundColourCorrectionColourBalanceSaturation: options.ForegroundColourCorrectionColourBalanceSaturation, foregroundColourCorrectionColourSuppression: options.ForegroundColourCorrectionColourSuppression, foregroundColourCorrectionContrast: options.ForegroundColourCorrectionContrast, foregroundColourCorrectionEnableColourCorrection: options.ForegroundColourCorrectionEnableColourCorrection, foregroundColourCorrectionSaturation: options.ForegroundColourCorrectionSaturation, foregroundColourCorrectionSuppressionAmount: options.ForegroundColourCorrectionSuppressionAmount, foregroundColourCorrectionSuppressionBalance: options.ForegroundColourCorrectionSuppressionBalance, insideMaskInsideMask: options.InsideMaskInsideMask, insideMaskInsideMaskSoftness: options.InsideMaskInsideMaskSoftness, insideMaskInsideReplaceColour: options.InsideMaskInsideReplaceColour, insideMaskInsideReplaceMethod: options.InsideMaskInsideReplaceMethod, insideMaskInvertInsideMask: options.InsideMaskInvertInsideMask, insideMaskSourceAlpha: options.InsideMaskSourceAlpha, lockBiasesTogether: options.LockBiasesTogether, outsideMaskInvertOutsideMask: options.OutsideMaskInvertOutsideMask, outsideMaskOutsideMask: options.OutsideMaskOutsideMask, outsideMaskOutsideMaskSoftness: options.OutsideMaskOutsideMaskSoftness, screenBalance: options.ScreenBalance, screenColour: options.ScreenColour, screenGain: options.ScreenGain, screenMatteClipBlack: options.ScreenMatteClipBlack, screenMatteClipRollback: options.ScreenMatteClipRollback, screenMatteClipWhite: options.ScreenMatteClipWhite, screenMatteReplaceColour: options.ScreenMatteReplaceColour, screenMatteReplaceMethod: options.ScreenMatteReplaceMethod, screenMatteScreenDespotBlack: options.ScreenMatteScreenDespotBlack, screenMatteScreenDespotWhite: options.ScreenMatteScreenDespotWhite, screenMatteScreenShrinkGrow: options.ScreenMatteScreenShrinkGrow, screenMatteScreenSoftness: options.ScreenMatteScreenSoftness, screenPreblur: options.ScreenPreblur, sourceCropsCropBottom: options.SourceCropsCropBottom, sourceCropsCropLeft: options.SourceCropsCropLeft, sourceCropsCropRight: options.SourceCropsCropRight, sourceCropsCropTop: options.SourceCropsCropTop, sourceCropsEdgeColour: options.SourceCropsEdgeColour, sourceCropsEdgeColourAlpha: options.SourceCropsEdgeColourAlpha, sourceCropsXMethod: options.SourceCropsXMethod, sourceCropsYMethod: options.SourceCropsYMethod, unpremultiplyResult: options.UnpremultiplyResult, view: options.View));

    /// <summary>
    /// Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="view">View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).</param>
    /// <param name="screenColor">Screen Colour.</param>
    /// <param name="screenGain">Screen Gain [range 0..200].</param>
    /// <param name="screenBalance">Screen Balance [range 0..100].</param>
    /// <param name="despill">Despill [range 0..100].</param>
    /// <param name="clipBlack">Clip Black [range 0..100].</param>
    /// <param name="clipWhite">Clip White [range 0..100].</param>
    /// <param name="screenPreblur">Screen Pre-blur [range 0..100].</param>
    /// <param name="screenShrinkGrow">Screen Shrink/Grow [range -50..50].</param>
    /// <param name="screenSoftness">Screen Softness [range 0..100].</param>
    /// <param name="edgeColor">Edge Colour (0: Screen Subtract, 1: Source).</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScreenKey(int? view, Model.Color4 screenColor, double? screenGain, double? screenBalance, double? despill, double? clipBlack, double? clipWhite, double? screenPreblur, double? screenShrinkGrow, double? screenSoftness, int? edgeColor) =>
        CreateScreenKey(new CreateScreenKeyOptions { View = view, ScreenColor = screenColor, ScreenGain = screenGain, ScreenBalance = screenBalance, Despill = despill, ClipBlack = clipBlack, ClipWhite = clipWhite, ScreenPreblur = screenPreblur, ScreenShrinkGrow = screenShrinkGrow, ScreenSoftness = screenSoftness, EdgeColor = edgeColor });

    /// <summary>
    /// Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Screen Key` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateScreenKey(CreateScreenKeyOptions options) => Api.CreateScreenKey(new Model.CreateScreenKeyRequest(clipBlack: options.ClipBlack, clipWhite: options.ClipWhite, despill: options.Despill, edgeColor: options.EdgeColor, screenBalance: options.ScreenBalance, screenColor: options.ScreenColor, screenGain: options.ScreenGain, screenPreblur: options.ScreenPreblur, screenShrinkGrow: options.ScreenShrinkGrow, screenSoftness: options.ScreenSoftness, view: options.View));

    /// <summary>
    /// Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="backgroundColor">Background Color (0: Black, 1: White).</param>
    /// <param name="blackLevel">Black Level [range 0..100].</param>
    /// <param name="whiteLevel">White Level [range 0..100].</param>
    /// <param name="softness">Softness [range 0..100].</param>
    /// <param name="removeColorMatting">Remove Color Matting.</param>
    /// <param name="clipHdrResults">Clip HDR Results.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateUnmult(int? backgroundColor, double? blackLevel, double? whiteLevel, double? softness, bool? removeColorMatting, bool? clipHdrResults) =>
        CreateUnmult(new CreateUnmultOptions { BackgroundColor = backgroundColor, BlackLevel = blackLevel, WhiteLevel = whiteLevel, Softness = softness, RemoveColorMatting = removeColorMatting, ClipHdrResults = clipHdrResults });

    /// <summary>
    /// Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Unmult` Keying effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreateUnmult(CreateUnmultOptions options) => Api.CreateUnmult(new Model.CreateUnmultRequest(backgroundColor: options.BackgroundColor, blackLevel: options.BlackLevel, clipHdrResults: options.ClipHdrResults, removeColorMatting: options.RemoveColorMatting, softness: options.Softness, whiteLevel: options.WhiteLevel));
}
