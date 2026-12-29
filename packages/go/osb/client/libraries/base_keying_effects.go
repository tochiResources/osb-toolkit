package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// keyingEffectsBase is the stateless generated base client for KeyingEffects.
type keyingEffectsBase struct{}

// api returns the generated KeyingEffects service bound to the shared stateless native bridge.
func (c keyingEffectsBase) api() *osb.KeyingEffectsService {
	return osb.StatelessAPI().KeyingEffectsAPI
}

// CreateAdvancedSpillSuppressor: Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Advanced Spill Suppressor` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateAdvancedSpillSuppressor(ctx context.Context, options osbClient.CreateAdvancedSpillSuppressorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateAdvancedSpillSuppressorRequest()
	if options.Method != nil {
		body.SetMethod(*options.Method)
	}
	if options.Suppression != nil {
		body.SetSuppression(*options.Suppression)
	}
	if options.UltraSettingsDesaturate != nil {
		body.SetUltraSettingsDesaturate(*options.UltraSettingsDesaturate)
	}
	if options.UltraSettingsKeyColor != nil {
		body.SetUltraSettingsKeyColor(*options.UltraSettingsKeyColor)
	}
	if options.UltraSettingsLumaCorrection != nil {
		body.SetUltraSettingsLumaCorrection(*options.UltraSettingsLumaCorrection)
	}
	if options.UltraSettingsSpillColorCorrection != nil {
		body.SetUltraSettingsSpillColorCorrection(*options.UltraSettingsSpillColorCorrection)
	}
	if options.UltraSettingsSpillRange != nil {
		body.SetUltraSettingsSpillRange(*options.UltraSettingsSpillRange)
	}
	if options.UltraSettingsTolerance != nil {
		body.SetUltraSettingsTolerance(*options.UltraSettingsTolerance)
	}
	return c.api().CreateAdvancedSpillSuppressor(ctx).CreateAdvancedSpillSuppressorRequest(*body).Execute()
}

// CreateColorDifferenceKey: Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Difference Key` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateColorDifferenceKey(ctx context.Context, options osbClient.CreateColorDifferenceKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorDifferenceKeyRequest()
	if options.BlackLevel != nil {
		body.SetBlackLevel(*options.BlackLevel)
	}
	if options.ColorMatchingAccuracy != nil {
		body.SetColorMatchingAccuracy(*options.ColorMatchingAccuracy)
	}
	if options.Gamma != nil {
		body.SetGamma(*options.Gamma)
	}
	if options.KeyColor != nil {
		body.SetKeyColor(*options.KeyColor)
	}
	if options.PartialAGamma != nil {
		body.SetPartialAGamma(*options.PartialAGamma)
	}
	if options.PartialAInBlack != nil {
		body.SetPartialAInBlack(*options.PartialAInBlack)
	}
	if options.PartialAInWhite != nil {
		body.SetPartialAInWhite(*options.PartialAInWhite)
	}
	if options.PartialAOutBlack != nil {
		body.SetPartialAOutBlack(*options.PartialAOutBlack)
	}
	if options.PartialAOutWhite != nil {
		body.SetPartialAOutWhite(*options.PartialAOutWhite)
	}
	if options.PartialBGamma != nil {
		body.SetPartialBGamma(*options.PartialBGamma)
	}
	if options.PartialBInBlack != nil {
		body.SetPartialBInBlack(*options.PartialBInBlack)
	}
	if options.PartialBInWhite != nil {
		body.SetPartialBInWhite(*options.PartialBInWhite)
	}
	if options.PartialBOutBlack != nil {
		body.SetPartialBOutBlack(*options.PartialBOutBlack)
	}
	if options.PartialBOutWhite != nil {
		body.SetPartialBOutWhite(*options.PartialBOutWhite)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	if options.WhiteLevel != nil {
		body.SetWhiteLevel(*options.WhiteLevel)
	}
	return c.api().CreateColorDifferenceKey(ctx).CreateColorDifferenceKeyRequest(*body).Execute()
}

// CreateColorRange: Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Color Range` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateColorRange(ctx context.Context, options osbClient.CreateColorRangeOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateColorRangeRequest()
	if options.ColorSpace != nil {
		body.SetColorSpace(*options.ColorSpace)
	}
	if options.Fuzziness != nil {
		body.SetFuzziness(*options.Fuzziness)
	}
	if options.MaxA != nil {
		body.SetMaxA(*options.MaxA)
	}
	if options.MaxB != nil {
		body.SetMaxB(*options.MaxB)
	}
	if options.MaxL != nil {
		body.SetMaxL(*options.MaxL)
	}
	if options.MinA != nil {
		body.SetMinA(*options.MinA)
	}
	if options.MinB != nil {
		body.SetMinB(*options.MinB)
	}
	if options.MinL != nil {
		body.SetMinL(*options.MinL)
	}
	return c.api().CreateColorRange(ctx).CreateColorRangeRequest(*body).Execute()
}

// CreateDifferenceMatte: Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Difference Matte` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateDifferenceMatte(ctx context.Context, options osbClient.CreateDifferenceMatteOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDifferenceMatteRequest()
	if options.BlurBeforeDifference != nil {
		body.SetBlurBeforeDifference(*options.BlurBeforeDifference)
	}
	if options.DifferenceLayer != nil {
		body.SetDifferenceLayer(*options.DifferenceLayer)
	}
	if options.IfLayerSizesDiffer != nil {
		body.SetIfLayerSizesDiffer(*options.IfLayerSizesDiffer)
	}
	if options.MatchingSoftness != nil {
		body.SetMatchingSoftness(*options.MatchingSoftness)
	}
	if options.MatchingTolerance != nil {
		body.SetMatchingTolerance(*options.MatchingTolerance)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateDifferenceMatte(ctx).CreateDifferenceMatteRequest(*body).Execute()
}

// CreateExtract: Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Extract` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateExtract(ctx context.Context, options osbClient.CreateExtractOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateExtractRequest()
	if options.BlackPoint != nil {
		body.SetBlackPoint(*options.BlackPoint)
	}
	if options.BlackSoftness != nil {
		body.SetBlackSoftness(*options.BlackSoftness)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Invert != nil {
		body.SetInvert(*options.Invert)
	}
	if options.WhitePoint != nil {
		body.SetWhitePoint(*options.WhitePoint)
	}
	if options.WhiteSoftness != nil {
		body.SetWhiteSoftness(*options.WhiteSoftness)
	}
	return c.api().CreateExtract(ctx).CreateExtractRequest(*body).Execute()
}

// CreateInnerOuterKey: Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Inner/Outer Key` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateInnerOuterKey(ctx context.Context, options osbClient.CreateInnerOuterKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateInnerOuterKeyRequest()
	if options.AdditionalBackgroundBackground1 != nil {
		body.SetAdditionalBackgroundBackground1(*options.AdditionalBackgroundBackground1)
	}
	if options.AdditionalBackgroundBackground10 != nil {
		body.SetAdditionalBackgroundBackground10(*options.AdditionalBackgroundBackground10)
	}
	if options.AdditionalBackgroundBackground2 != nil {
		body.SetAdditionalBackgroundBackground2(*options.AdditionalBackgroundBackground2)
	}
	if options.AdditionalBackgroundBackground3 != nil {
		body.SetAdditionalBackgroundBackground3(*options.AdditionalBackgroundBackground3)
	}
	if options.AdditionalBackgroundBackground4 != nil {
		body.SetAdditionalBackgroundBackground4(*options.AdditionalBackgroundBackground4)
	}
	if options.AdditionalBackgroundBackground5 != nil {
		body.SetAdditionalBackgroundBackground5(*options.AdditionalBackgroundBackground5)
	}
	if options.AdditionalBackgroundBackground6 != nil {
		body.SetAdditionalBackgroundBackground6(*options.AdditionalBackgroundBackground6)
	}
	if options.AdditionalBackgroundBackground7 != nil {
		body.SetAdditionalBackgroundBackground7(*options.AdditionalBackgroundBackground7)
	}
	if options.AdditionalBackgroundBackground8 != nil {
		body.SetAdditionalBackgroundBackground8(*options.AdditionalBackgroundBackground8)
	}
	if options.AdditionalBackgroundBackground9 != nil {
		body.SetAdditionalBackgroundBackground9(*options.AdditionalBackgroundBackground9)
	}
	if options.AdditionalForegroundForeground1 != nil {
		body.SetAdditionalForegroundForeground1(*options.AdditionalForegroundForeground1)
	}
	if options.AdditionalForegroundForeground10 != nil {
		body.SetAdditionalForegroundForeground10(*options.AdditionalForegroundForeground10)
	}
	if options.AdditionalForegroundForeground2 != nil {
		body.SetAdditionalForegroundForeground2(*options.AdditionalForegroundForeground2)
	}
	if options.AdditionalForegroundForeground3 != nil {
		body.SetAdditionalForegroundForeground3(*options.AdditionalForegroundForeground3)
	}
	if options.AdditionalForegroundForeground4 != nil {
		body.SetAdditionalForegroundForeground4(*options.AdditionalForegroundForeground4)
	}
	if options.AdditionalForegroundForeground5 != nil {
		body.SetAdditionalForegroundForeground5(*options.AdditionalForegroundForeground5)
	}
	if options.AdditionalForegroundForeground6 != nil {
		body.SetAdditionalForegroundForeground6(*options.AdditionalForegroundForeground6)
	}
	if options.AdditionalForegroundForeground7 != nil {
		body.SetAdditionalForegroundForeground7(*options.AdditionalForegroundForeground7)
	}
	if options.AdditionalForegroundForeground8 != nil {
		body.SetAdditionalForegroundForeground8(*options.AdditionalForegroundForeground8)
	}
	if options.AdditionalForegroundForeground9 != nil {
		body.SetAdditionalForegroundForeground9(*options.AdditionalForegroundForeground9)
	}
	if options.Background != nil {
		body.SetBackground(*options.Background)
	}
	if options.BlendWithOriginal != nil {
		body.SetBlendWithOriginal(*options.BlendWithOriginal)
	}
	if options.CleanupBackgroundCleanupBackground10BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground10BrushPressure(*options.CleanupBackgroundCleanupBackground10BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground10BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground10BrushRadius(*options.CleanupBackgroundCleanupBackground10BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground10Path != nil {
		body.SetCleanupBackgroundCleanupBackground10Path(*options.CleanupBackgroundCleanupBackground10Path)
	}
	if options.CleanupBackgroundCleanupBackground1BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground1BrushPressure(*options.CleanupBackgroundCleanupBackground1BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground1BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground1BrushRadius(*options.CleanupBackgroundCleanupBackground1BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground1Path != nil {
		body.SetCleanupBackgroundCleanupBackground1Path(*options.CleanupBackgroundCleanupBackground1Path)
	}
	if options.CleanupBackgroundCleanupBackground2BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground2BrushPressure(*options.CleanupBackgroundCleanupBackground2BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground2BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground2BrushRadius(*options.CleanupBackgroundCleanupBackground2BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground2Path != nil {
		body.SetCleanupBackgroundCleanupBackground2Path(*options.CleanupBackgroundCleanupBackground2Path)
	}
	if options.CleanupBackgroundCleanupBackground3BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground3BrushPressure(*options.CleanupBackgroundCleanupBackground3BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground3BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground3BrushRadius(*options.CleanupBackgroundCleanupBackground3BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground3Path != nil {
		body.SetCleanupBackgroundCleanupBackground3Path(*options.CleanupBackgroundCleanupBackground3Path)
	}
	if options.CleanupBackgroundCleanupBackground4BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground4BrushPressure(*options.CleanupBackgroundCleanupBackground4BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground4BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground4BrushRadius(*options.CleanupBackgroundCleanupBackground4BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground4Path != nil {
		body.SetCleanupBackgroundCleanupBackground4Path(*options.CleanupBackgroundCleanupBackground4Path)
	}
	if options.CleanupBackgroundCleanupBackground5BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground5BrushPressure(*options.CleanupBackgroundCleanupBackground5BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground5BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground5BrushRadius(*options.CleanupBackgroundCleanupBackground5BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground5Path != nil {
		body.SetCleanupBackgroundCleanupBackground5Path(*options.CleanupBackgroundCleanupBackground5Path)
	}
	if options.CleanupBackgroundCleanupBackground6BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground6BrushPressure(*options.CleanupBackgroundCleanupBackground6BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground6BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground6BrushRadius(*options.CleanupBackgroundCleanupBackground6BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground6Path != nil {
		body.SetCleanupBackgroundCleanupBackground6Path(*options.CleanupBackgroundCleanupBackground6Path)
	}
	if options.CleanupBackgroundCleanupBackground7BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground7BrushPressure(*options.CleanupBackgroundCleanupBackground7BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground7BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground7BrushRadius(*options.CleanupBackgroundCleanupBackground7BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground7Path != nil {
		body.SetCleanupBackgroundCleanupBackground7Path(*options.CleanupBackgroundCleanupBackground7Path)
	}
	if options.CleanupBackgroundCleanupBackground8BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground8BrushPressure(*options.CleanupBackgroundCleanupBackground8BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground8BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground8BrushRadius(*options.CleanupBackgroundCleanupBackground8BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground8Path != nil {
		body.SetCleanupBackgroundCleanupBackground8Path(*options.CleanupBackgroundCleanupBackground8Path)
	}
	if options.CleanupBackgroundCleanupBackground9BrushPressure != nil {
		body.SetCleanupBackgroundCleanupBackground9BrushPressure(*options.CleanupBackgroundCleanupBackground9BrushPressure)
	}
	if options.CleanupBackgroundCleanupBackground9BrushRadius != nil {
		body.SetCleanupBackgroundCleanupBackground9BrushRadius(*options.CleanupBackgroundCleanupBackground9BrushRadius)
	}
	if options.CleanupBackgroundCleanupBackground9Path != nil {
		body.SetCleanupBackgroundCleanupBackground9Path(*options.CleanupBackgroundCleanupBackground9Path)
	}
	if options.CleanupForegroundCleanupForeground10BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground10BrushPressure(*options.CleanupForegroundCleanupForeground10BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground10BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground10BrushRadius(*options.CleanupForegroundCleanupForeground10BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground10Path != nil {
		body.SetCleanupForegroundCleanupForeground10Path(*options.CleanupForegroundCleanupForeground10Path)
	}
	if options.CleanupForegroundCleanupForeground1BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground1BrushPressure(*options.CleanupForegroundCleanupForeground1BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground1BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground1BrushRadius(*options.CleanupForegroundCleanupForeground1BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground1Path != nil {
		body.SetCleanupForegroundCleanupForeground1Path(*options.CleanupForegroundCleanupForeground1Path)
	}
	if options.CleanupForegroundCleanupForeground2BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground2BrushPressure(*options.CleanupForegroundCleanupForeground2BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground2BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground2BrushRadius(*options.CleanupForegroundCleanupForeground2BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground2Path != nil {
		body.SetCleanupForegroundCleanupForeground2Path(*options.CleanupForegroundCleanupForeground2Path)
	}
	if options.CleanupForegroundCleanupForeground3BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground3BrushPressure(*options.CleanupForegroundCleanupForeground3BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground3BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground3BrushRadius(*options.CleanupForegroundCleanupForeground3BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground3Path != nil {
		body.SetCleanupForegroundCleanupForeground3Path(*options.CleanupForegroundCleanupForeground3Path)
	}
	if options.CleanupForegroundCleanupForeground4BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground4BrushPressure(*options.CleanupForegroundCleanupForeground4BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground4BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground4BrushRadius(*options.CleanupForegroundCleanupForeground4BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground4Path != nil {
		body.SetCleanupForegroundCleanupForeground4Path(*options.CleanupForegroundCleanupForeground4Path)
	}
	if options.CleanupForegroundCleanupForeground5BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground5BrushPressure(*options.CleanupForegroundCleanupForeground5BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground5BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground5BrushRadius(*options.CleanupForegroundCleanupForeground5BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground5Path != nil {
		body.SetCleanupForegroundCleanupForeground5Path(*options.CleanupForegroundCleanupForeground5Path)
	}
	if options.CleanupForegroundCleanupForeground6BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground6BrushPressure(*options.CleanupForegroundCleanupForeground6BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground6BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground6BrushRadius(*options.CleanupForegroundCleanupForeground6BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground6Path != nil {
		body.SetCleanupForegroundCleanupForeground6Path(*options.CleanupForegroundCleanupForeground6Path)
	}
	if options.CleanupForegroundCleanupForeground7BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground7BrushPressure(*options.CleanupForegroundCleanupForeground7BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground7BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground7BrushRadius(*options.CleanupForegroundCleanupForeground7BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground7Path != nil {
		body.SetCleanupForegroundCleanupForeground7Path(*options.CleanupForegroundCleanupForeground7Path)
	}
	if options.CleanupForegroundCleanupForeground8BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground8BrushPressure(*options.CleanupForegroundCleanupForeground8BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground8BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground8BrushRadius(*options.CleanupForegroundCleanupForeground8BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground8Path != nil {
		body.SetCleanupForegroundCleanupForeground8Path(*options.CleanupForegroundCleanupForeground8Path)
	}
	if options.CleanupForegroundCleanupForeground9BrushPressure != nil {
		body.SetCleanupForegroundCleanupForeground9BrushPressure(*options.CleanupForegroundCleanupForeground9BrushPressure)
	}
	if options.CleanupForegroundCleanupForeground9BrushRadius != nil {
		body.SetCleanupForegroundCleanupForeground9BrushRadius(*options.CleanupForegroundCleanupForeground9BrushRadius)
	}
	if options.CleanupForegroundCleanupForeground9Path != nil {
		body.SetCleanupForegroundCleanupForeground9Path(*options.CleanupForegroundCleanupForeground9Path)
	}
	if options.EdgeFeather != nil {
		body.SetEdgeFeather(*options.EdgeFeather)
	}
	if options.EdgeThin != nil {
		body.SetEdgeThin(*options.EdgeThin)
	}
	if options.EdgeThreshold != nil {
		body.SetEdgeThreshold(*options.EdgeThreshold)
	}
	if options.Foreground != nil {
		body.SetForeground(*options.Foreground)
	}
	if options.InvertExtraction != nil {
		body.SetInvertExtraction(*options.InvertExtraction)
	}
	if options.SingleMaskHighlightRadius != nil {
		body.SetSingleMaskHighlightRadius(*options.SingleMaskHighlightRadius)
	}
	return c.api().CreateInnerOuterKey(ctx).CreateInnerOuterKeyRequest(*body).Execute()
}

// CreateKeyCleaner: Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Key Cleaner` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateKeyCleaner(ctx context.Context, options osbClient.CreateKeyCleanerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateKeyCleanerRequest()
	if options.AdditionalEdgeRadius != nil {
		body.SetAdditionalEdgeRadius(*options.AdditionalEdgeRadius)
	}
	if options.AlphaContrast != nil {
		body.SetAlphaContrast(*options.AlphaContrast)
	}
	if options.ReduceChatter != nil {
		body.SetReduceChatter(*options.ReduceChatter)
	}
	if options.Strength != nil {
		body.SetStrength(*options.Strength)
	}
	return c.api().CreateKeyCleaner(ctx).CreateKeyCleanerRequest(*body).Execute()
}

// CreateLineRemoval: Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Line Removal` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateLineRemoval(ctx context.Context, options osbClient.CreateLineRemovalOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLineRemovalRequest()
	if options.FrameOffset != nil {
		body.SetFrameOffset(*options.FrameOffset)
	}
	if options.MirrorBlend != nil {
		body.SetMirrorBlend(*options.MirrorBlend)
	}
	if options.PointA != nil {
		body.SetPointA(*options.PointA)
	}
	if options.PointB != nil {
		body.SetPointB(*options.PointB)
	}
	if options.RemovalStyle != nil {
		body.SetRemovalStyle(*options.RemovalStyle)
	}
	if options.Slope != nil {
		body.SetSlope(*options.Slope)
	}
	if options.Thickness != nil {
		body.SetThickness(*options.Thickness)
	}
	return c.api().CreateLineRemoval(ctx).CreateLineRemovalRequest(*body).Execute()
}

// CreateLinearColorKey: Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Linear Color Key` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateLinearColorKey(ctx context.Context, options osbClient.CreateLinearColorKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateLinearColorKeyRequest()
	if options.KeyColor != nil {
		body.SetKeyColor(*options.KeyColor)
	}
	if options.KeyOperation != nil {
		body.SetKeyOperation(*options.KeyOperation)
	}
	if options.MatchColors != nil {
		body.SetMatchColors(*options.MatchColors)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateLinearColorKey(ctx).CreateLinearColorKeyRequest(*body).Execute()
}

// CreateScreenColorKey: Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Screen Color Key` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateScreenColorKey(ctx context.Context, options osbClient.CreateScreenColorKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateScreenColorKeyRequest()
	if options.AlphaBias != nil {
		body.SetAlphaBias(*options.AlphaBias)
	}
	if options.DespillBias != nil {
		body.SetDespillBias(*options.DespillBias)
	}
	if options.EdgeColourCorrectionEdgeBrightness != nil {
		body.SetEdgeColourCorrectionEdgeBrightness(*options.EdgeColourCorrectionEdgeBrightness)
	}
	if options.EdgeColourCorrectionEdgeColourBalanceHue != nil {
		body.SetEdgeColourCorrectionEdgeColourBalanceHue(*options.EdgeColourCorrectionEdgeColourBalanceHue)
	}
	if options.EdgeColourCorrectionEdgeColourBalanceSaturation != nil {
		body.SetEdgeColourCorrectionEdgeColourBalanceSaturation(*options.EdgeColourCorrectionEdgeColourBalanceSaturation)
	}
	if options.EdgeColourCorrectionEdgeColourSuppression != nil {
		body.SetEdgeColourCorrectionEdgeColourSuppression(*options.EdgeColourCorrectionEdgeColourSuppression)
	}
	if options.EdgeColourCorrectionEdgeContrast != nil {
		body.SetEdgeColourCorrectionEdgeContrast(*options.EdgeColourCorrectionEdgeContrast)
	}
	if options.EdgeColourCorrectionEdgeGrow != nil {
		body.SetEdgeColourCorrectionEdgeGrow(*options.EdgeColourCorrectionEdgeGrow)
	}
	if options.EdgeColourCorrectionEdgeHardness != nil {
		body.SetEdgeColourCorrectionEdgeHardness(*options.EdgeColourCorrectionEdgeHardness)
	}
	if options.EdgeColourCorrectionEdgeSaturation != nil {
		body.SetEdgeColourCorrectionEdgeSaturation(*options.EdgeColourCorrectionEdgeSaturation)
	}
	if options.EdgeColourCorrectionEdgeSoftness != nil {
		body.SetEdgeColourCorrectionEdgeSoftness(*options.EdgeColourCorrectionEdgeSoftness)
	}
	if options.EdgeColourCorrectionEdgeSuppressionAmount != nil {
		body.SetEdgeColourCorrectionEdgeSuppressionAmount(*options.EdgeColourCorrectionEdgeSuppressionAmount)
	}
	if options.EdgeColourCorrectionEdgeSuppressionBalance != nil {
		body.SetEdgeColourCorrectionEdgeSuppressionBalance(*options.EdgeColourCorrectionEdgeSuppressionBalance)
	}
	if options.EdgeColourCorrectionEnableEdgeColourCorrection != nil {
		body.SetEdgeColourCorrectionEnableEdgeColourCorrection(*options.EdgeColourCorrectionEnableEdgeColourCorrection)
	}
	if options.ForegroundColourCorrectionBrightness != nil {
		body.SetForegroundColourCorrectionBrightness(*options.ForegroundColourCorrectionBrightness)
	}
	if options.ForegroundColourCorrectionColourBalanceHue != nil {
		body.SetForegroundColourCorrectionColourBalanceHue(*options.ForegroundColourCorrectionColourBalanceHue)
	}
	if options.ForegroundColourCorrectionColourBalanceSaturation != nil {
		body.SetForegroundColourCorrectionColourBalanceSaturation(*options.ForegroundColourCorrectionColourBalanceSaturation)
	}
	if options.ForegroundColourCorrectionColourSuppression != nil {
		body.SetForegroundColourCorrectionColourSuppression(*options.ForegroundColourCorrectionColourSuppression)
	}
	if options.ForegroundColourCorrectionContrast != nil {
		body.SetForegroundColourCorrectionContrast(*options.ForegroundColourCorrectionContrast)
	}
	if options.ForegroundColourCorrectionEnableColourCorrection != nil {
		body.SetForegroundColourCorrectionEnableColourCorrection(*options.ForegroundColourCorrectionEnableColourCorrection)
	}
	if options.ForegroundColourCorrectionSaturation != nil {
		body.SetForegroundColourCorrectionSaturation(*options.ForegroundColourCorrectionSaturation)
	}
	if options.ForegroundColourCorrectionSuppressionAmount != nil {
		body.SetForegroundColourCorrectionSuppressionAmount(*options.ForegroundColourCorrectionSuppressionAmount)
	}
	if options.ForegroundColourCorrectionSuppressionBalance != nil {
		body.SetForegroundColourCorrectionSuppressionBalance(*options.ForegroundColourCorrectionSuppressionBalance)
	}
	if options.InsideMaskInsideMask != nil {
		body.SetInsideMaskInsideMask(*options.InsideMaskInsideMask)
	}
	if options.InsideMaskInsideMaskSoftness != nil {
		body.SetInsideMaskInsideMaskSoftness(*options.InsideMaskInsideMaskSoftness)
	}
	if options.InsideMaskInsideReplaceColour != nil {
		body.SetInsideMaskInsideReplaceColour(*options.InsideMaskInsideReplaceColour)
	}
	if options.InsideMaskInsideReplaceMethod != nil {
		body.SetInsideMaskInsideReplaceMethod(*options.InsideMaskInsideReplaceMethod)
	}
	if options.InsideMaskInvertInsideMask != nil {
		body.SetInsideMaskInvertInsideMask(*options.InsideMaskInvertInsideMask)
	}
	if options.InsideMaskSourceAlpha != nil {
		body.SetInsideMaskSourceAlpha(*options.InsideMaskSourceAlpha)
	}
	if options.LockBiasesTogether != nil {
		body.SetLockBiasesTogether(*options.LockBiasesTogether)
	}
	if options.OutsideMaskInvertOutsideMask != nil {
		body.SetOutsideMaskInvertOutsideMask(*options.OutsideMaskInvertOutsideMask)
	}
	if options.OutsideMaskOutsideMask != nil {
		body.SetOutsideMaskOutsideMask(*options.OutsideMaskOutsideMask)
	}
	if options.OutsideMaskOutsideMaskSoftness != nil {
		body.SetOutsideMaskOutsideMaskSoftness(*options.OutsideMaskOutsideMaskSoftness)
	}
	if options.ScreenBalance != nil {
		body.SetScreenBalance(*options.ScreenBalance)
	}
	if options.ScreenColour != nil {
		body.SetScreenColour(*options.ScreenColour)
	}
	if options.ScreenGain != nil {
		body.SetScreenGain(*options.ScreenGain)
	}
	if options.ScreenMatteClipBlack != nil {
		body.SetScreenMatteClipBlack(*options.ScreenMatteClipBlack)
	}
	if options.ScreenMatteClipRollback != nil {
		body.SetScreenMatteClipRollback(*options.ScreenMatteClipRollback)
	}
	if options.ScreenMatteClipWhite != nil {
		body.SetScreenMatteClipWhite(*options.ScreenMatteClipWhite)
	}
	if options.ScreenMatteReplaceColour != nil {
		body.SetScreenMatteReplaceColour(*options.ScreenMatteReplaceColour)
	}
	if options.ScreenMatteReplaceMethod != nil {
		body.SetScreenMatteReplaceMethod(*options.ScreenMatteReplaceMethod)
	}
	if options.ScreenMatteScreenDespotBlack != nil {
		body.SetScreenMatteScreenDespotBlack(*options.ScreenMatteScreenDespotBlack)
	}
	if options.ScreenMatteScreenDespotWhite != nil {
		body.SetScreenMatteScreenDespotWhite(*options.ScreenMatteScreenDespotWhite)
	}
	if options.ScreenMatteScreenShrinkGrow != nil {
		body.SetScreenMatteScreenShrinkGrow(*options.ScreenMatteScreenShrinkGrow)
	}
	if options.ScreenMatteScreenSoftness != nil {
		body.SetScreenMatteScreenSoftness(*options.ScreenMatteScreenSoftness)
	}
	if options.ScreenPreblur != nil {
		body.SetScreenPreblur(*options.ScreenPreblur)
	}
	if options.SourceCropsCropBottom != nil {
		body.SetSourceCropsCropBottom(*options.SourceCropsCropBottom)
	}
	if options.SourceCropsCropLeft != nil {
		body.SetSourceCropsCropLeft(*options.SourceCropsCropLeft)
	}
	if options.SourceCropsCropRight != nil {
		body.SetSourceCropsCropRight(*options.SourceCropsCropRight)
	}
	if options.SourceCropsCropTop != nil {
		body.SetSourceCropsCropTop(*options.SourceCropsCropTop)
	}
	if options.SourceCropsEdgeColour != nil {
		body.SetSourceCropsEdgeColour(*options.SourceCropsEdgeColour)
	}
	if options.SourceCropsEdgeColourAlpha != nil {
		body.SetSourceCropsEdgeColourAlpha(*options.SourceCropsEdgeColourAlpha)
	}
	if options.SourceCropsXMethod != nil {
		body.SetSourceCropsXMethod(*options.SourceCropsXMethod)
	}
	if options.SourceCropsYMethod != nil {
		body.SetSourceCropsYMethod(*options.SourceCropsYMethod)
	}
	if options.UnpremultiplyResult != nil {
		body.SetUnpremultiplyResult(*options.UnpremultiplyResult)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateScreenColorKey(ctx).CreateScreenColorKeyRequest(*body).Execute()
}

// CreateScreenKey: Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Screen Key` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateScreenKey(ctx context.Context, options osbClient.CreateScreenKeyOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateScreenKeyRequest()
	if options.ClipBlack != nil {
		body.SetClipBlack(*options.ClipBlack)
	}
	if options.ClipWhite != nil {
		body.SetClipWhite(*options.ClipWhite)
	}
	if options.Despill != nil {
		body.SetDespill(*options.Despill)
	}
	if options.EdgeColor != nil {
		body.SetEdgeColor(*options.EdgeColor)
	}
	if options.ScreenBalance != nil {
		body.SetScreenBalance(*options.ScreenBalance)
	}
	if options.ScreenColor != nil {
		body.SetScreenColor(*options.ScreenColor)
	}
	if options.ScreenGain != nil {
		body.SetScreenGain(*options.ScreenGain)
	}
	if options.ScreenPreblur != nil {
		body.SetScreenPreblur(*options.ScreenPreblur)
	}
	if options.ScreenShrinkGrow != nil {
		body.SetScreenShrinkGrow(*options.ScreenShrinkGrow)
	}
	if options.ScreenSoftness != nil {
		body.SetScreenSoftness(*options.ScreenSoftness)
	}
	if options.View != nil {
		body.SetView(*options.View)
	}
	return c.api().CreateScreenKey(ctx).CreateScreenKeyRequest(*body).Execute()
}

// CreateUnmult: Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Unmult` Keying effect.
//
// returns: The configured effect model
func (c keyingEffectsBase) CreateUnmult(ctx context.Context, options osbClient.CreateUnmultOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateUnmultRequest()
	if options.BackgroundColor != nil {
		body.SetBackgroundColor(*options.BackgroundColor)
	}
	if options.BlackLevel != nil {
		body.SetBlackLevel(*options.BlackLevel)
	}
	if options.ClipHdrResults != nil {
		body.SetClipHdrResults(*options.ClipHdrResults)
	}
	if options.RemoveColorMatting != nil {
		body.SetRemoveColorMatting(*options.RemoveColorMatting)
	}
	if options.Softness != nil {
		body.SetSoftness(*options.Softness)
	}
	if options.WhiteLevel != nil {
		body.SetWhiteLevel(*options.WhiteLevel)
	}
	return c.api().CreateUnmult(ctx).CreateUnmultRequest(*body).Execute()
}
