package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Levels (Individual Controls)` Color Correction effect.
 */
public final class CreateLevelsIndividualControlsOptions {
    /**
     * Alpha Gamma [range 0..10].
     */
    public final Double alphaAlphaGamma;
    /**
     * Alpha Input Black [range -10000..10000].
     */
    public final Double alphaAlphaInBlack;
    /**
     * Alpha Input White [range -10000..10000].
     */
    public final Double alphaAlphaInWhite;
    /**
     * Alpha Output Black [range -10000..10000].
     */
    public final Double alphaAlphaOutBlack;
    /**
     * Alpha Output White [range -10000..10000].
     */
    public final Double alphaAlphaOutWhite;
    /**
     * Blue Gamma [range 0..10].
     */
    public final Double blueBlueGamma;
    /**
     * Blue Input Black [range -10000..10000].
     */
    public final Double blueBlueInBlack;
    /**
     * Blue Input White [range -10000..10000].
     */
    public final Double blueBlueInWhite;
    /**
     * Blue Output Black [range -10000..10000].
     */
    public final Double blueBlueOutBlack;
    /**
     * Blue Output White [range -10000..10000].
     */
    public final Double blueBlueOutWhite;
    /**
     * Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long clipToOutputBlack;
    /**
     * Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long clipToOutputWhite;
    /**
     * Green Gamma [range 0..10].
     */
    public final Double greenGreenGamma;
    /**
     * Green Input Black [range -10000..10000].
     */
    public final Double greenGreenInBlack;
    /**
     * Green Input White [range -10000..10000].
     */
    public final Double greenGreenInWhite;
    /**
     * Green Output Black [range -10000..10000].
     */
    public final Double greenGreenOutBlack;
    /**
     * Green Output White [range -10000..10000].
     */
    public final Double greenGreenOutWhite;
    /**
     * Red Gamma [range 0..10].
     */
    public final Double redRedGamma;
    /**
     * Red Input Black [range -10000..10000].
     */
    public final Double redRedInBlack;
    /**
     * Red Input White [range -10000..10000].
     */
    public final Double redRedInWhite;
    /**
     * Red Output Black [range -10000..10000].
     */
    public final Double redRedOutBlack;
    /**
     * Red Output White [range -10000..10000].
     */
    public final Double redRedOutWhite;
    /**
     * Gamma [range 0..10].
     */
    public final Double rgbRgbGamma;
    /**
     * Input Black [range -10000..10000].
     */
    public final Double rgbRgbInBlack;
    /**
     * Input White [range -10000..10000].
     */
    public final Double rgbRgbInWhite;
    /**
     * Output Black [range -10000..10000].
     */
    public final Double rgbRgbOutBlack;
    /**
     * Output White [range -10000..10000].
     */
    public final Double rgbRgbOutWhite;

    private CreateLevelsIndividualControlsOptions(Builder builder) {
        this.alphaAlphaGamma = builder.alphaAlphaGamma;
        this.alphaAlphaInBlack = builder.alphaAlphaInBlack;
        this.alphaAlphaInWhite = builder.alphaAlphaInWhite;
        this.alphaAlphaOutBlack = builder.alphaAlphaOutBlack;
        this.alphaAlphaOutWhite = builder.alphaAlphaOutWhite;
        this.blueBlueGamma = builder.blueBlueGamma;
        this.blueBlueInBlack = builder.blueBlueInBlack;
        this.blueBlueInWhite = builder.blueBlueInWhite;
        this.blueBlueOutBlack = builder.blueBlueOutBlack;
        this.blueBlueOutWhite = builder.blueBlueOutWhite;
        this.clipToOutputBlack = builder.clipToOutputBlack;
        this.clipToOutputWhite = builder.clipToOutputWhite;
        this.greenGreenGamma = builder.greenGreenGamma;
        this.greenGreenInBlack = builder.greenGreenInBlack;
        this.greenGreenInWhite = builder.greenGreenInWhite;
        this.greenGreenOutBlack = builder.greenGreenOutBlack;
        this.greenGreenOutWhite = builder.greenGreenOutWhite;
        this.redRedGamma = builder.redRedGamma;
        this.redRedInBlack = builder.redRedInBlack;
        this.redRedInWhite = builder.redRedInWhite;
        this.redRedOutBlack = builder.redRedOutBlack;
        this.redRedOutWhite = builder.redRedOutWhite;
        this.rgbRgbGamma = builder.rgbRgbGamma;
        this.rgbRgbInBlack = builder.rgbRgbInBlack;
        this.rgbRgbInWhite = builder.rgbRgbInWhite;
        this.rgbRgbOutBlack = builder.rgbRgbOutBlack;
        this.rgbRgbOutWhite = builder.rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions() {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = null;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = null;
        this.rgbRgbInBlack = null;
        this.rgbRgbInWhite = null;
        this.rgbRgbOutBlack = null;
        this.rgbRgbOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = null;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = null;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = null;
        this.rgbRgbOutBlack = null;
        this.rgbRgbOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = null;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = null;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = null;
        this.rgbRgbOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = null;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = null;
        this.rgbRgbOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = null;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = null;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = null;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = null;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = null;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = null;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = null;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = null;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = null;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = null;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = null;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = null;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = null;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = null;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = null;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = null;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = null;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite) {
        this.alphaAlphaGamma = null;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = alphaAlphaInWhite;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite, Double alphaAlphaGamma) {
        this.alphaAlphaGamma = alphaAlphaGamma;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = alphaAlphaInWhite;
        this.alphaAlphaOutBlack = null;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite, Double alphaAlphaGamma, Double alphaAlphaOutBlack) {
        this.alphaAlphaGamma = alphaAlphaGamma;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = alphaAlphaInWhite;
        this.alphaAlphaOutBlack = alphaAlphaOutBlack;
        this.alphaAlphaOutWhite = null;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite, Double alphaAlphaGamma, Double alphaAlphaOutBlack, Double alphaAlphaOutWhite) {
        this.alphaAlphaGamma = alphaAlphaGamma;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = alphaAlphaInWhite;
        this.alphaAlphaOutBlack = alphaAlphaOutBlack;
        this.alphaAlphaOutWhite = alphaAlphaOutWhite;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite, Double alphaAlphaGamma, Double alphaAlphaOutBlack, Double alphaAlphaOutWhite, Long clipToOutputBlack) {
        this.alphaAlphaGamma = alphaAlphaGamma;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = alphaAlphaInWhite;
        this.alphaAlphaOutBlack = alphaAlphaOutBlack;
        this.alphaAlphaOutWhite = alphaAlphaOutWhite;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = null;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
    }

    /**
     * Creates options for `CreateLevelsIndividualControlsOptions` with positional values.
     */
    public CreateLevelsIndividualControlsOptions(Double rgbRgbInBlack, Double rgbRgbInWhite, Double rgbRgbGamma, Double rgbRgbOutBlack, Double rgbRgbOutWhite, Double redRedInBlack, Double redRedInWhite, Double redRedGamma, Double redRedOutBlack, Double redRedOutWhite, Double greenGreenInBlack, Double greenGreenInWhite, Double greenGreenGamma, Double greenGreenOutBlack, Double greenGreenOutWhite, Double blueBlueInBlack, Double blueBlueInWhite, Double blueBlueGamma, Double blueBlueOutBlack, Double blueBlueOutWhite, Double alphaAlphaInBlack, Double alphaAlphaInWhite, Double alphaAlphaGamma, Double alphaAlphaOutBlack, Double alphaAlphaOutWhite, Long clipToOutputBlack, Long clipToOutputWhite) {
        this.alphaAlphaGamma = alphaAlphaGamma;
        this.alphaAlphaInBlack = alphaAlphaInBlack;
        this.alphaAlphaInWhite = alphaAlphaInWhite;
        this.alphaAlphaOutBlack = alphaAlphaOutBlack;
        this.alphaAlphaOutWhite = alphaAlphaOutWhite;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueInBlack = blueBlueInBlack;
        this.blueBlueInWhite = blueBlueInWhite;
        this.blueBlueOutBlack = blueBlueOutBlack;
        this.blueBlueOutWhite = blueBlueOutWhite;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenInBlack = greenGreenInBlack;
        this.greenGreenInWhite = greenGreenInWhite;
        this.greenGreenOutBlack = greenGreenOutBlack;
        this.greenGreenOutWhite = greenGreenOutWhite;
        this.redRedGamma = redRedGamma;
        this.redRedInBlack = redRedInBlack;
        this.redRedInWhite = redRedInWhite;
        this.redRedOutBlack = redRedOutBlack;
        this.redRedOutWhite = redRedOutWhite;
        this.rgbRgbGamma = rgbRgbGamma;
        this.rgbRgbInBlack = rgbRgbInBlack;
        this.rgbRgbInWhite = rgbRgbInWhite;
        this.rgbRgbOutBlack = rgbRgbOutBlack;
        this.rgbRgbOutWhite = rgbRgbOutWhite;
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
     * Builder for {@link CreateLevelsIndividualControlsOptions}.
     */
    public static final class Builder {
        private Double alphaAlphaGamma;
        private Double alphaAlphaInBlack;
        private Double alphaAlphaInWhite;
        private Double alphaAlphaOutBlack;
        private Double alphaAlphaOutWhite;
        private Double blueBlueGamma;
        private Double blueBlueInBlack;
        private Double blueBlueInWhite;
        private Double blueBlueOutBlack;
        private Double blueBlueOutWhite;
        private Long clipToOutputBlack;
        private Long clipToOutputWhite;
        private Double greenGreenGamma;
        private Double greenGreenInBlack;
        private Double greenGreenInWhite;
        private Double greenGreenOutBlack;
        private Double greenGreenOutWhite;
        private Double redRedGamma;
        private Double redRedInBlack;
        private Double redRedInWhite;
        private Double redRedOutBlack;
        private Double redRedOutWhite;
        private Double rgbRgbGamma;
        private Double rgbRgbInBlack;
        private Double rgbRgbInWhite;
        private Double rgbRgbOutBlack;
        private Double rgbRgbOutWhite;

        /**
         * Alpha Gamma [range 0..10].
         */
        public Builder alphaAlphaGamma(Double value) {
            this.alphaAlphaGamma = value;
            return this;
        }

        /**
         * Alpha Input Black [range -10000..10000].
         */
        public Builder alphaAlphaInBlack(Double value) {
            this.alphaAlphaInBlack = value;
            return this;
        }

        /**
         * Alpha Input White [range -10000..10000].
         */
        public Builder alphaAlphaInWhite(Double value) {
            this.alphaAlphaInWhite = value;
            return this;
        }

        /**
         * Alpha Output Black [range -10000..10000].
         */
        public Builder alphaAlphaOutBlack(Double value) {
            this.alphaAlphaOutBlack = value;
            return this;
        }

        /**
         * Alpha Output White [range -10000..10000].
         */
        public Builder alphaAlphaOutWhite(Double value) {
            this.alphaAlphaOutWhite = value;
            return this;
        }

        /**
         * Blue Gamma [range 0..10].
         */
        public Builder blueBlueGamma(Double value) {
            this.blueBlueGamma = value;
            return this;
        }

        /**
         * Blue Input Black [range -10000..10000].
         */
        public Builder blueBlueInBlack(Double value) {
            this.blueBlueInBlack = value;
            return this;
        }

        /**
         * Blue Input White [range -10000..10000].
         */
        public Builder blueBlueInWhite(Double value) {
            this.blueBlueInWhite = value;
            return this;
        }

        /**
         * Blue Output Black [range -10000..10000].
         */
        public Builder blueBlueOutBlack(Double value) {
            this.blueBlueOutBlack = value;
            return this;
        }

        /**
         * Blue Output White [range -10000..10000].
         */
        public Builder blueBlueOutWhite(Double value) {
            this.blueBlueOutWhite = value;
            return this;
        }

        /**
         * Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder clipToOutputBlack(Long value) {
            this.clipToOutputBlack = value;
            return this;
        }

        /**
         * Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder clipToOutputWhite(Long value) {
            this.clipToOutputWhite = value;
            return this;
        }

        /**
         * Green Gamma [range 0..10].
         */
        public Builder greenGreenGamma(Double value) {
            this.greenGreenGamma = value;
            return this;
        }

        /**
         * Green Input Black [range -10000..10000].
         */
        public Builder greenGreenInBlack(Double value) {
            this.greenGreenInBlack = value;
            return this;
        }

        /**
         * Green Input White [range -10000..10000].
         */
        public Builder greenGreenInWhite(Double value) {
            this.greenGreenInWhite = value;
            return this;
        }

        /**
         * Green Output Black [range -10000..10000].
         */
        public Builder greenGreenOutBlack(Double value) {
            this.greenGreenOutBlack = value;
            return this;
        }

        /**
         * Green Output White [range -10000..10000].
         */
        public Builder greenGreenOutWhite(Double value) {
            this.greenGreenOutWhite = value;
            return this;
        }

        /**
         * Red Gamma [range 0..10].
         */
        public Builder redRedGamma(Double value) {
            this.redRedGamma = value;
            return this;
        }

        /**
         * Red Input Black [range -10000..10000].
         */
        public Builder redRedInBlack(Double value) {
            this.redRedInBlack = value;
            return this;
        }

        /**
         * Red Input White [range -10000..10000].
         */
        public Builder redRedInWhite(Double value) {
            this.redRedInWhite = value;
            return this;
        }

        /**
         * Red Output Black [range -10000..10000].
         */
        public Builder redRedOutBlack(Double value) {
            this.redRedOutBlack = value;
            return this;
        }

        /**
         * Red Output White [range -10000..10000].
         */
        public Builder redRedOutWhite(Double value) {
            this.redRedOutWhite = value;
            return this;
        }

        /**
         * Gamma [range 0..10].
         */
        public Builder rgbRgbGamma(Double value) {
            this.rgbRgbGamma = value;
            return this;
        }

        /**
         * Input Black [range -10000..10000].
         */
        public Builder rgbRgbInBlack(Double value) {
            this.rgbRgbInBlack = value;
            return this;
        }

        /**
         * Input White [range -10000..10000].
         */
        public Builder rgbRgbInWhite(Double value) {
            this.rgbRgbInWhite = value;
            return this;
        }

        /**
         * Output Black [range -10000..10000].
         */
        public Builder rgbRgbOutBlack(Double value) {
            this.rgbRgbOutBlack = value;
            return this;
        }

        /**
         * Output White [range -10000..10000].
         */
        public Builder rgbRgbOutWhite(Double value) {
            this.rgbRgbOutWhite = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLevelsIndividualControlsOptions build() {
            return new CreateLevelsIndividualControlsOptions(this);
        }
    }
}
