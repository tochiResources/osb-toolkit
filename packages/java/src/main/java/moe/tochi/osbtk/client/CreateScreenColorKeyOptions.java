package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Screen Color Key` Keying effect.
 */
public final class CreateScreenColorKeyOptions {
    /**
     * Alpha Bias.
     */
    public final Color4 alphaBias;
    /**
     * Despill Bias.
     */
    public final Color4 despillBias;
    /**
     * Brightness [range -100..100].
     */
    public final Double edgeColourCorrectionEdgeBrightness;
    /**
     * Colour Balance Hue.
     */
    public final Double edgeColourCorrectionEdgeColourBalanceHue;
    /**
     * Colour Balance Saturation [range 0..100].
     */
    public final Double edgeColourCorrectionEdgeColourBalanceSaturation;
    /**
     * Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
     */
    public final Long edgeColourCorrectionEdgeColourSuppression;
    /**
     * Contrast [range -100..100].
     */
    public final Double edgeColourCorrectionEdgeContrast;
    /**
     * Edge Grow [range 0..100].
     */
    public final Double edgeColourCorrectionEdgeGrow;
    /**
     * Edge Hardness [range 0..100].
     */
    public final Double edgeColourCorrectionEdgeHardness;
    /**
     * Saturation [range 0..400].
     */
    public final Double edgeColourCorrectionEdgeSaturation;
    /**
     * Edge Softness [range 0..100].
     */
    public final Double edgeColourCorrectionEdgeSoftness;
    /**
     * Suppression Amount [range 0..100].
     */
    public final Double edgeColourCorrectionEdgeSuppressionAmount;
    /**
     * Suppression Balance [range 0..100].
     */
    public final Double edgeColourCorrectionEdgeSuppressionBalance;
    /**
     * Enable Edge Colour Correction.
     */
    public final Boolean edgeColourCorrectionEnableEdgeColourCorrection;
    /**
     * Brightness [range -100..100].
     */
    public final Double foregroundColourCorrectionBrightness;
    /**
     * Colour Balance Hue.
     */
    public final Double foregroundColourCorrectionColourBalanceHue;
    /**
     * Colour Balance Saturation [range 0..100].
     */
    public final Double foregroundColourCorrectionColourBalanceSaturation;
    /**
     * Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
     */
    public final Long foregroundColourCorrectionColourSuppression;
    /**
     * Contrast [range -100..100].
     */
    public final Double foregroundColourCorrectionContrast;
    /**
     * Enable Colour Correction.
     */
    public final Boolean foregroundColourCorrectionEnableColourCorrection;
    /**
     * Saturation [range 0..400].
     */
    public final Double foregroundColourCorrectionSaturation;
    /**
     * Suppression Amount [range 0..100].
     */
    public final Double foregroundColourCorrectionSuppressionAmount;
    /**
     * Suppression Balance [range 0..100].
     */
    public final Double foregroundColourCorrectionSuppressionBalance;
    /**
     * Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long insideMaskInsideMask;
    /**
     * Inside Mask Softness [range 0..100].
     */
    public final Double insideMaskInsideMaskSoftness;
    /**
     * Replace Colour.
     */
    public final Color4 insideMaskInsideReplaceColour;
    /**
     * Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
     */
    public final Long insideMaskInsideReplaceMethod;
    /**
     * Invert.
     */
    public final Boolean insideMaskInvertInsideMask;
    /**
     * Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).
     */
    public final Long insideMaskSourceAlpha;
    /**
     * Lock Biases Together.
     */
    public final Boolean lockBiasesTogether;
    /**
     * Invert.
     */
    public final Boolean outsideMaskInvertOutsideMask;
    /**
     * Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
     */
    public final Long outsideMaskOutsideMask;
    /**
     * Outside Mask Softness [range 0..100].
     */
    public final Double outsideMaskOutsideMaskSoftness;
    /**
     * Screen Balance [range 0..100].
     */
    public final Double screenBalance;
    /**
     * Screen Colour.
     */
    public final Color4 screenColour;
    /**
     * Screen Gain [range 0..200].
     */
    public final Double screenGain;
    /**
     * Clip Black [range 0..100].
     */
    public final Double screenMatteClipBlack;
    /**
     * Clip Rollback [range 0..100].
     */
    public final Double screenMatteClipRollback;
    /**
     * Clip White [range 0..100].
     */
    public final Double screenMatteClipWhite;
    /**
     * Replace Colour.
     */
    public final Color4 screenMatteReplaceColour;
    /**
     * Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
     */
    public final Long screenMatteReplaceMethod;
    /**
     * Screen Despot Black [range 0..100].
     */
    public final Double screenMatteScreenDespotBlack;
    /**
     * Screen Despot White [range 0..100].
     */
    public final Double screenMatteScreenDespotWhite;
    /**
     * Screen Shrink/Grow [range -100..100].
     */
    public final Double screenMatteScreenShrinkGrow;
    /**
     * Screen Softness [range 0..100].
     */
    public final Double screenMatteScreenSoftness;
    /**
     * Screen Pre-blur [range 0..100].
     */
    public final Double screenPreblur;
    /**
     * Bottom [range 0..100].
     */
    public final Double sourceCropsCropBottom;
    /**
     * Left [range 0..100].
     */
    public final Double sourceCropsCropLeft;
    /**
     * Right [range 0..100].
     */
    public final Double sourceCropsCropRight;
    /**
     * Top [range 0..100].
     */
    public final Double sourceCropsCropTop;
    /**
     * Edge Colour.
     */
    public final Color4 sourceCropsEdgeColour;
    /**
     * Edge Colour Alpha [range 0..100].
     */
    public final Double sourceCropsEdgeColourAlpha;
    /**
     * X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
     */
    public final Long sourceCropsXMethod;
    /**
     * Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
     */
    public final Long sourceCropsYMethod;
    /**
     * Unpremultiply Result.
     */
    public final Boolean unpremultiplyResult;
    /**
     * View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).
     */
    public final Long view;

    private CreateScreenColorKeyOptions(Builder builder) {
        this.alphaBias = builder.alphaBias;
        this.despillBias = builder.despillBias;
        this.edgeColourCorrectionEdgeBrightness = builder.edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = builder.edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = builder.edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = builder.edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = builder.edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = builder.edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = builder.edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = builder.edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = builder.edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = builder.edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = builder.edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = builder.edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = builder.foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = builder.foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = builder.foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = builder.foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = builder.foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = builder.foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = builder.foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = builder.foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = builder.foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = builder.insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = builder.insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = builder.insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = builder.insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = builder.insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = builder.insideMaskSourceAlpha;
        this.lockBiasesTogether = builder.lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = builder.outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = builder.outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = builder.outsideMaskOutsideMaskSoftness;
        this.screenBalance = builder.screenBalance;
        this.screenColour = builder.screenColour;
        this.screenGain = builder.screenGain;
        this.screenMatteClipBlack = builder.screenMatteClipBlack;
        this.screenMatteClipRollback = builder.screenMatteClipRollback;
        this.screenMatteClipWhite = builder.screenMatteClipWhite;
        this.screenMatteReplaceColour = builder.screenMatteReplaceColour;
        this.screenMatteReplaceMethod = builder.screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = builder.screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = builder.screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = builder.screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = builder.screenMatteScreenSoftness;
        this.screenPreblur = builder.screenPreblur;
        this.sourceCropsCropBottom = builder.sourceCropsCropBottom;
        this.sourceCropsCropLeft = builder.sourceCropsCropLeft;
        this.sourceCropsCropRight = builder.sourceCropsCropRight;
        this.sourceCropsCropTop = builder.sourceCropsCropTop;
        this.sourceCropsEdgeColour = builder.sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = builder.sourceCropsEdgeColourAlpha;
        this.sourceCropsXMethod = builder.sourceCropsXMethod;
        this.sourceCropsYMethod = builder.sourceCropsYMethod;
        this.unpremultiplyResult = builder.unpremultiplyResult;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions() {
        this.alphaBias = null;
        this.despillBias = null;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = null;
        this.screenColour = null;
        this.screenGain = null;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view) {
        this.alphaBias = null;
        this.despillBias = null;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = null;
        this.screenColour = null;
        this.screenGain = null;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult) {
        this.alphaBias = null;
        this.despillBias = null;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = null;
        this.screenColour = null;
        this.screenGain = null;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour) {
        this.alphaBias = null;
        this.despillBias = null;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = null;
        this.screenColour = screenColour;
        this.screenGain = null;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain) {
        this.alphaBias = null;
        this.despillBias = null;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = null;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance) {
        this.alphaBias = null;
        this.despillBias = null;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias) {
        this.alphaBias = null;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = null;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = null;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = null;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = null;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = null;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = null;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = null;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = null;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = null;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = null;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = null;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = null;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = null;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = null;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = null;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = null;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = null;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = null;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = null;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = null;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = null;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = null;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = null;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = null;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = null;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = null;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = null;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = null;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = null;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = null;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = null;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = null;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = null;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = null;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = null;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = null;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = null;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = null;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = null;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = null;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = null;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = null;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = null;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = null;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = null;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour, Double sourceCropsEdgeColourAlpha) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = null;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = sourceCropsEdgeColourAlpha;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour, Double sourceCropsEdgeColourAlpha, Double sourceCropsCropLeft) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = sourceCropsCropLeft;
        this.sourceCropsCropRight = null;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = sourceCropsEdgeColourAlpha;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour, Double sourceCropsEdgeColourAlpha, Double sourceCropsCropLeft, Double sourceCropsCropRight) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = sourceCropsCropLeft;
        this.sourceCropsCropRight = sourceCropsCropRight;
        this.sourceCropsCropTop = null;
        this.sourceCropsEdgeColour = sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = sourceCropsEdgeColourAlpha;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour, Double sourceCropsEdgeColourAlpha, Double sourceCropsCropLeft, Double sourceCropsCropRight, Double sourceCropsCropTop) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = null;
        this.sourceCropsCropLeft = sourceCropsCropLeft;
        this.sourceCropsCropRight = sourceCropsCropRight;
        this.sourceCropsCropTop = sourceCropsCropTop;
        this.sourceCropsEdgeColour = sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = sourceCropsEdgeColourAlpha;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenColorKeyOptions` with positional values.
     */
    public CreateScreenColorKeyOptions(Long view, Boolean unpremultiplyResult, Color4 screenColour, Double screenGain, Double screenBalance, Color4 despillBias, Color4 alphaBias, Boolean lockBiasesTogether, Double screenPreblur, Double screenMatteClipBlack, Double screenMatteClipWhite, Double screenMatteClipRollback, Double screenMatteScreenShrinkGrow, Double screenMatteScreenSoftness, Double screenMatteScreenDespotBlack, Double screenMatteScreenDespotWhite, Long screenMatteReplaceMethod, Color4 screenMatteReplaceColour, Long insideMaskInsideMask, Double insideMaskInsideMaskSoftness, Boolean insideMaskInvertInsideMask, Long insideMaskInsideReplaceMethod, Color4 insideMaskInsideReplaceColour, Long insideMaskSourceAlpha, Long outsideMaskOutsideMask, Double outsideMaskOutsideMaskSoftness, Boolean outsideMaskInvertOutsideMask, Boolean foregroundColourCorrectionEnableColourCorrection, Double foregroundColourCorrectionSaturation, Double foregroundColourCorrectionContrast, Double foregroundColourCorrectionBrightness, Long foregroundColourCorrectionColourSuppression, Double foregroundColourCorrectionSuppressionBalance, Double foregroundColourCorrectionSuppressionAmount, Double foregroundColourCorrectionColourBalanceHue, Double foregroundColourCorrectionColourBalanceSaturation, Boolean edgeColourCorrectionEnableEdgeColourCorrection, Double edgeColourCorrectionEdgeHardness, Double edgeColourCorrectionEdgeSoftness, Double edgeColourCorrectionEdgeGrow, Double edgeColourCorrectionEdgeSaturation, Double edgeColourCorrectionEdgeContrast, Double edgeColourCorrectionEdgeBrightness, Long edgeColourCorrectionEdgeColourSuppression, Double edgeColourCorrectionEdgeSuppressionBalance, Double edgeColourCorrectionEdgeSuppressionAmount, Double edgeColourCorrectionEdgeColourBalanceHue, Double edgeColourCorrectionEdgeColourBalanceSaturation, Long sourceCropsXMethod, Long sourceCropsYMethod, Color4 sourceCropsEdgeColour, Double sourceCropsEdgeColourAlpha, Double sourceCropsCropLeft, Double sourceCropsCropRight, Double sourceCropsCropTop, Double sourceCropsCropBottom) {
        this.alphaBias = alphaBias;
        this.despillBias = despillBias;
        this.edgeColourCorrectionEdgeBrightness = edgeColourCorrectionEdgeBrightness;
        this.edgeColourCorrectionEdgeColourBalanceHue = edgeColourCorrectionEdgeColourBalanceHue;
        this.edgeColourCorrectionEdgeColourBalanceSaturation = edgeColourCorrectionEdgeColourBalanceSaturation;
        this.edgeColourCorrectionEdgeColourSuppression = edgeColourCorrectionEdgeColourSuppression;
        this.edgeColourCorrectionEdgeContrast = edgeColourCorrectionEdgeContrast;
        this.edgeColourCorrectionEdgeGrow = edgeColourCorrectionEdgeGrow;
        this.edgeColourCorrectionEdgeHardness = edgeColourCorrectionEdgeHardness;
        this.edgeColourCorrectionEdgeSaturation = edgeColourCorrectionEdgeSaturation;
        this.edgeColourCorrectionEdgeSoftness = edgeColourCorrectionEdgeSoftness;
        this.edgeColourCorrectionEdgeSuppressionAmount = edgeColourCorrectionEdgeSuppressionAmount;
        this.edgeColourCorrectionEdgeSuppressionBalance = edgeColourCorrectionEdgeSuppressionBalance;
        this.edgeColourCorrectionEnableEdgeColourCorrection = edgeColourCorrectionEnableEdgeColourCorrection;
        this.foregroundColourCorrectionBrightness = foregroundColourCorrectionBrightness;
        this.foregroundColourCorrectionColourBalanceHue = foregroundColourCorrectionColourBalanceHue;
        this.foregroundColourCorrectionColourBalanceSaturation = foregroundColourCorrectionColourBalanceSaturation;
        this.foregroundColourCorrectionColourSuppression = foregroundColourCorrectionColourSuppression;
        this.foregroundColourCorrectionContrast = foregroundColourCorrectionContrast;
        this.foregroundColourCorrectionEnableColourCorrection = foregroundColourCorrectionEnableColourCorrection;
        this.foregroundColourCorrectionSaturation = foregroundColourCorrectionSaturation;
        this.foregroundColourCorrectionSuppressionAmount = foregroundColourCorrectionSuppressionAmount;
        this.foregroundColourCorrectionSuppressionBalance = foregroundColourCorrectionSuppressionBalance;
        this.insideMaskInsideMask = insideMaskInsideMask;
        this.insideMaskInsideMaskSoftness = insideMaskInsideMaskSoftness;
        this.insideMaskInsideReplaceColour = insideMaskInsideReplaceColour;
        this.insideMaskInsideReplaceMethod = insideMaskInsideReplaceMethod;
        this.insideMaskInvertInsideMask = insideMaskInvertInsideMask;
        this.insideMaskSourceAlpha = insideMaskSourceAlpha;
        this.lockBiasesTogether = lockBiasesTogether;
        this.outsideMaskInvertOutsideMask = outsideMaskInvertOutsideMask;
        this.outsideMaskOutsideMask = outsideMaskOutsideMask;
        this.outsideMaskOutsideMaskSoftness = outsideMaskOutsideMaskSoftness;
        this.screenBalance = screenBalance;
        this.screenColour = screenColour;
        this.screenGain = screenGain;
        this.screenMatteClipBlack = screenMatteClipBlack;
        this.screenMatteClipRollback = screenMatteClipRollback;
        this.screenMatteClipWhite = screenMatteClipWhite;
        this.screenMatteReplaceColour = screenMatteReplaceColour;
        this.screenMatteReplaceMethod = screenMatteReplaceMethod;
        this.screenMatteScreenDespotBlack = screenMatteScreenDespotBlack;
        this.screenMatteScreenDespotWhite = screenMatteScreenDespotWhite;
        this.screenMatteScreenShrinkGrow = screenMatteScreenShrinkGrow;
        this.screenMatteScreenSoftness = screenMatteScreenSoftness;
        this.screenPreblur = screenPreblur;
        this.sourceCropsCropBottom = sourceCropsCropBottom;
        this.sourceCropsCropLeft = sourceCropsCropLeft;
        this.sourceCropsCropRight = sourceCropsCropRight;
        this.sourceCropsCropTop = sourceCropsCropTop;
        this.sourceCropsEdgeColour = sourceCropsEdgeColour;
        this.sourceCropsEdgeColourAlpha = sourceCropsEdgeColourAlpha;
        this.sourceCropsXMethod = sourceCropsXMethod;
        this.sourceCropsYMethod = sourceCropsYMethod;
        this.unpremultiplyResult = unpremultiplyResult;
        this.view = view;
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
     * Builder for {@link CreateScreenColorKeyOptions}.
     */
    public static final class Builder {
        private Color4 alphaBias;
        private Color4 despillBias;
        private Double edgeColourCorrectionEdgeBrightness;
        private Double edgeColourCorrectionEdgeColourBalanceHue;
        private Double edgeColourCorrectionEdgeColourBalanceSaturation;
        private Long edgeColourCorrectionEdgeColourSuppression;
        private Double edgeColourCorrectionEdgeContrast;
        private Double edgeColourCorrectionEdgeGrow;
        private Double edgeColourCorrectionEdgeHardness;
        private Double edgeColourCorrectionEdgeSaturation;
        private Double edgeColourCorrectionEdgeSoftness;
        private Double edgeColourCorrectionEdgeSuppressionAmount;
        private Double edgeColourCorrectionEdgeSuppressionBalance;
        private Boolean edgeColourCorrectionEnableEdgeColourCorrection;
        private Double foregroundColourCorrectionBrightness;
        private Double foregroundColourCorrectionColourBalanceHue;
        private Double foregroundColourCorrectionColourBalanceSaturation;
        private Long foregroundColourCorrectionColourSuppression;
        private Double foregroundColourCorrectionContrast;
        private Boolean foregroundColourCorrectionEnableColourCorrection;
        private Double foregroundColourCorrectionSaturation;
        private Double foregroundColourCorrectionSuppressionAmount;
        private Double foregroundColourCorrectionSuppressionBalance;
        private Long insideMaskInsideMask;
        private Double insideMaskInsideMaskSoftness;
        private Color4 insideMaskInsideReplaceColour;
        private Long insideMaskInsideReplaceMethod;
        private Boolean insideMaskInvertInsideMask;
        private Long insideMaskSourceAlpha;
        private Boolean lockBiasesTogether;
        private Boolean outsideMaskInvertOutsideMask;
        private Long outsideMaskOutsideMask;
        private Double outsideMaskOutsideMaskSoftness;
        private Double screenBalance;
        private Color4 screenColour;
        private Double screenGain;
        private Double screenMatteClipBlack;
        private Double screenMatteClipRollback;
        private Double screenMatteClipWhite;
        private Color4 screenMatteReplaceColour;
        private Long screenMatteReplaceMethod;
        private Double screenMatteScreenDespotBlack;
        private Double screenMatteScreenDespotWhite;
        private Double screenMatteScreenShrinkGrow;
        private Double screenMatteScreenSoftness;
        private Double screenPreblur;
        private Double sourceCropsCropBottom;
        private Double sourceCropsCropLeft;
        private Double sourceCropsCropRight;
        private Double sourceCropsCropTop;
        private Color4 sourceCropsEdgeColour;
        private Double sourceCropsEdgeColourAlpha;
        private Long sourceCropsXMethod;
        private Long sourceCropsYMethod;
        private Boolean unpremultiplyResult;
        private Long view;

        /**
         * Alpha Bias.
         */
        public Builder alphaBias(Color4 value) {
            this.alphaBias = value;
            return this;
        }

        /**
         * Despill Bias.
         */
        public Builder despillBias(Color4 value) {
            this.despillBias = value;
            return this;
        }

        /**
         * Brightness [range -100..100].
         */
        public Builder edgeColourCorrectionEdgeBrightness(Double value) {
            this.edgeColourCorrectionEdgeBrightness = value;
            return this;
        }

        /**
         * Colour Balance Hue.
         */
        public Builder edgeColourCorrectionEdgeColourBalanceHue(Double value) {
            this.edgeColourCorrectionEdgeColourBalanceHue = value;
            return this;
        }

        /**
         * Colour Balance Saturation [range 0..100].
         */
        public Builder edgeColourCorrectionEdgeColourBalanceSaturation(Double value) {
            this.edgeColourCorrectionEdgeColourBalanceSaturation = value;
            return this;
        }

        /**
         * Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
         */
        public Builder edgeColourCorrectionEdgeColourSuppression(Long value) {
            this.edgeColourCorrectionEdgeColourSuppression = value;
            return this;
        }

        /**
         * Contrast [range -100..100].
         */
        public Builder edgeColourCorrectionEdgeContrast(Double value) {
            this.edgeColourCorrectionEdgeContrast = value;
            return this;
        }

        /**
         * Edge Grow [range 0..100].
         */
        public Builder edgeColourCorrectionEdgeGrow(Double value) {
            this.edgeColourCorrectionEdgeGrow = value;
            return this;
        }

        /**
         * Edge Hardness [range 0..100].
         */
        public Builder edgeColourCorrectionEdgeHardness(Double value) {
            this.edgeColourCorrectionEdgeHardness = value;
            return this;
        }

        /**
         * Saturation [range 0..400].
         */
        public Builder edgeColourCorrectionEdgeSaturation(Double value) {
            this.edgeColourCorrectionEdgeSaturation = value;
            return this;
        }

        /**
         * Edge Softness [range 0..100].
         */
        public Builder edgeColourCorrectionEdgeSoftness(Double value) {
            this.edgeColourCorrectionEdgeSoftness = value;
            return this;
        }

        /**
         * Suppression Amount [range 0..100].
         */
        public Builder edgeColourCorrectionEdgeSuppressionAmount(Double value) {
            this.edgeColourCorrectionEdgeSuppressionAmount = value;
            return this;
        }

        /**
         * Suppression Balance [range 0..100].
         */
        public Builder edgeColourCorrectionEdgeSuppressionBalance(Double value) {
            this.edgeColourCorrectionEdgeSuppressionBalance = value;
            return this;
        }

        /**
         * Enable Edge Colour Correction.
         */
        public Builder edgeColourCorrectionEnableEdgeColourCorrection(Boolean value) {
            this.edgeColourCorrectionEnableEdgeColourCorrection = value;
            return this;
        }

        /**
         * Brightness [range -100..100].
         */
        public Builder foregroundColourCorrectionBrightness(Double value) {
            this.foregroundColourCorrectionBrightness = value;
            return this;
        }

        /**
         * Colour Balance Hue.
         */
        public Builder foregroundColourCorrectionColourBalanceHue(Double value) {
            this.foregroundColourCorrectionColourBalanceHue = value;
            return this;
        }

        /**
         * Colour Balance Saturation [range 0..100].
         */
        public Builder foregroundColourCorrectionColourBalanceSaturation(Double value) {
            this.foregroundColourCorrectionColourBalanceSaturation = value;
            return this;
        }

        /**
         * Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
         */
        public Builder foregroundColourCorrectionColourSuppression(Long value) {
            this.foregroundColourCorrectionColourSuppression = value;
            return this;
        }

        /**
         * Contrast [range -100..100].
         */
        public Builder foregroundColourCorrectionContrast(Double value) {
            this.foregroundColourCorrectionContrast = value;
            return this;
        }

        /**
         * Enable Colour Correction.
         */
        public Builder foregroundColourCorrectionEnableColourCorrection(Boolean value) {
            this.foregroundColourCorrectionEnableColourCorrection = value;
            return this;
        }

        /**
         * Saturation [range 0..400].
         */
        public Builder foregroundColourCorrectionSaturation(Double value) {
            this.foregroundColourCorrectionSaturation = value;
            return this;
        }

        /**
         * Suppression Amount [range 0..100].
         */
        public Builder foregroundColourCorrectionSuppressionAmount(Double value) {
            this.foregroundColourCorrectionSuppressionAmount = value;
            return this;
        }

        /**
         * Suppression Balance [range 0..100].
         */
        public Builder foregroundColourCorrectionSuppressionBalance(Double value) {
            this.foregroundColourCorrectionSuppressionBalance = value;
            return this;
        }

        /**
         * Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder insideMaskInsideMask(Long value) {
            this.insideMaskInsideMask = value;
            return this;
        }

        /**
         * Inside Mask Softness [range 0..100].
         */
        public Builder insideMaskInsideMaskSoftness(Double value) {
            this.insideMaskInsideMaskSoftness = value;
            return this;
        }

        /**
         * Replace Colour.
         */
        public Builder insideMaskInsideReplaceColour(Color4 value) {
            this.insideMaskInsideReplaceColour = value;
            return this;
        }

        /**
         * Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
         */
        public Builder insideMaskInsideReplaceMethod(Long value) {
            this.insideMaskInsideReplaceMethod = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder insideMaskInvertInsideMask(Boolean value) {
            this.insideMaskInvertInsideMask = value;
            return this;
        }

        /**
         * Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).
         */
        public Builder insideMaskSourceAlpha(Long value) {
            this.insideMaskSourceAlpha = value;
            return this;
        }

        /**
         * Lock Biases Together.
         */
        public Builder lockBiasesTogether(Boolean value) {
            this.lockBiasesTogether = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder outsideMaskInvertOutsideMask(Boolean value) {
            this.outsideMaskInvertOutsideMask = value;
            return this;
        }

        /**
         * Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
         */
        public Builder outsideMaskOutsideMask(Long value) {
            this.outsideMaskOutsideMask = value;
            return this;
        }

        /**
         * Outside Mask Softness [range 0..100].
         */
        public Builder outsideMaskOutsideMaskSoftness(Double value) {
            this.outsideMaskOutsideMaskSoftness = value;
            return this;
        }

        /**
         * Screen Balance [range 0..100].
         */
        public Builder screenBalance(Double value) {
            this.screenBalance = value;
            return this;
        }

        /**
         * Screen Colour.
         */
        public Builder screenColour(Color4 value) {
            this.screenColour = value;
            return this;
        }

        /**
         * Screen Gain [range 0..200].
         */
        public Builder screenGain(Double value) {
            this.screenGain = value;
            return this;
        }

        /**
         * Clip Black [range 0..100].
         */
        public Builder screenMatteClipBlack(Double value) {
            this.screenMatteClipBlack = value;
            return this;
        }

        /**
         * Clip Rollback [range 0..100].
         */
        public Builder screenMatteClipRollback(Double value) {
            this.screenMatteClipRollback = value;
            return this;
        }

        /**
         * Clip White [range 0..100].
         */
        public Builder screenMatteClipWhite(Double value) {
            this.screenMatteClipWhite = value;
            return this;
        }

        /**
         * Replace Colour.
         */
        public Builder screenMatteReplaceColour(Color4 value) {
            this.screenMatteReplaceColour = value;
            return this;
        }

        /**
         * Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
         */
        public Builder screenMatteReplaceMethod(Long value) {
            this.screenMatteReplaceMethod = value;
            return this;
        }

        /**
         * Screen Despot Black [range 0..100].
         */
        public Builder screenMatteScreenDespotBlack(Double value) {
            this.screenMatteScreenDespotBlack = value;
            return this;
        }

        /**
         * Screen Despot White [range 0..100].
         */
        public Builder screenMatteScreenDespotWhite(Double value) {
            this.screenMatteScreenDespotWhite = value;
            return this;
        }

        /**
         * Screen Shrink/Grow [range -100..100].
         */
        public Builder screenMatteScreenShrinkGrow(Double value) {
            this.screenMatteScreenShrinkGrow = value;
            return this;
        }

        /**
         * Screen Softness [range 0..100].
         */
        public Builder screenMatteScreenSoftness(Double value) {
            this.screenMatteScreenSoftness = value;
            return this;
        }

        /**
         * Screen Pre-blur [range 0..100].
         */
        public Builder screenPreblur(Double value) {
            this.screenPreblur = value;
            return this;
        }

        /**
         * Bottom [range 0..100].
         */
        public Builder sourceCropsCropBottom(Double value) {
            this.sourceCropsCropBottom = value;
            return this;
        }

        /**
         * Left [range 0..100].
         */
        public Builder sourceCropsCropLeft(Double value) {
            this.sourceCropsCropLeft = value;
            return this;
        }

        /**
         * Right [range 0..100].
         */
        public Builder sourceCropsCropRight(Double value) {
            this.sourceCropsCropRight = value;
            return this;
        }

        /**
         * Top [range 0..100].
         */
        public Builder sourceCropsCropTop(Double value) {
            this.sourceCropsCropTop = value;
            return this;
        }

        /**
         * Edge Colour.
         */
        public Builder sourceCropsEdgeColour(Color4 value) {
            this.sourceCropsEdgeColour = value;
            return this;
        }

        /**
         * Edge Colour Alpha [range 0..100].
         */
        public Builder sourceCropsEdgeColourAlpha(Double value) {
            this.sourceCropsEdgeColourAlpha = value;
            return this;
        }

        /**
         * X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
         */
        public Builder sourceCropsXMethod(Long value) {
            this.sourceCropsXMethod = value;
            return this;
        }

        /**
         * Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
         */
        public Builder sourceCropsYMethod(Long value) {
            this.sourceCropsYMethod = value;
            return this;
        }

        /**
         * Unpremultiply Result.
         */
        public Builder unpremultiplyResult(Boolean value) {
            this.unpremultiplyResult = value;
            return this;
        }

        /**
         * View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateScreenColorKeyOptions build() {
            return new CreateScreenColorKeyOptions(this);
        }
    }
}
