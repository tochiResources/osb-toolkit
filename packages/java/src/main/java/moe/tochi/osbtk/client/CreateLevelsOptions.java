package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Levels` Color Correction effect.
 */
public final class CreateLevelsOptions {
    /**
     * Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long alphaClipToOutputBlack;
    /**
     * Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long alphaClipToOutputWhite;
    /**
     * Alpha Gamma [range 0.1..10].
     */
    public final Double alphaGamma;
    /**
     * Alpha Input Black [range -1..2].
     */
    public final Double alphaInBlack;
    /**
     * Alpha Input White [range -1..2].
     */
    public final Double alphaInWhite;
    /**
     * Alpha Output Black [range -1..2].
     */
    public final Double alphaOutBlack;
    /**
     * Alpha Output White [range -1..2].
     */
    public final Double alphaOutWhite;
    /**
     * Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long blueClipToOutputBlack;
    /**
     * Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long blueClipToOutputWhite;
    /**
     * Blue Gamma [range 0.1..10].
     */
    public final Double blueGamma;
    /**
     * Blue Input Black [range -1..2].
     */
    public final Double blueInBlack;
    /**
     * Blue Input White [range -1..2].
     */
    public final Double blueInWhite;
    /**
     * Blue Output Black [range -1..2].
     */
    public final Double blueOutBlack;
    /**
     * Blue Output White [range -1..2].
     */
    public final Double blueOutWhite;
    /**
     * Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).
     */
    public final Long channel;
    /**
     * Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long clipToOutputBlack;
    /**
     * Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long clipToOutputWhite;
    /**
     * Gamma [range 0.1..10].
     */
    public final Double gamma;
    /**
     * Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long greenClipToOutputBlack;
    /**
     * Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long greenClipToOutputWhite;
    /**
     * Green Gamma [range 0.1..10].
     */
    public final Double greenGamma;
    /**
     * Green Input Black [range -1..2].
     */
    public final Double greenInBlack;
    /**
     * Green Input White [range -1..2].
     */
    public final Double greenInWhite;
    /**
     * Green Output Black [range -1..2].
     */
    public final Double greenOutBlack;
    /**
     * Green Output White [range -1..2].
     */
    public final Double greenOutWhite;
    /**
     * Input Black [range -1..2].
     */
    public final Double inBlack;
    /**
     * Input White [range -1..2].
     */
    public final Double inWhite;
    /**
     * Output Black [range -1..2].
     */
    public final Double outBlack;
    /**
     * Output White [range -1..2].
     */
    public final Double outWhite;
    /**
     * Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long redClipToOutputBlack;
    /**
     * Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
     */
    public final Long redClipToOutputWhite;
    /**
     * Red Gamma [range 0.1..10].
     */
    public final Double redGamma;
    /**
     * Red Input Black [range -1..2].
     */
    public final Double redInBlack;
    /**
     * Red Input White [range -1..2].
     */
    public final Double redInWhite;
    /**
     * Red Output Black [range -1..2].
     */
    public final Double redOutBlack;
    /**
     * Red Output White [range -1..2].
     */
    public final Double redOutWhite;

    private CreateLevelsOptions(Builder builder) {
        this.alphaClipToOutputBlack = builder.alphaClipToOutputBlack;
        this.alphaClipToOutputWhite = builder.alphaClipToOutputWhite;
        this.alphaGamma = builder.alphaGamma;
        this.alphaInBlack = builder.alphaInBlack;
        this.alphaInWhite = builder.alphaInWhite;
        this.alphaOutBlack = builder.alphaOutBlack;
        this.alphaOutWhite = builder.alphaOutWhite;
        this.blueClipToOutputBlack = builder.blueClipToOutputBlack;
        this.blueClipToOutputWhite = builder.blueClipToOutputWhite;
        this.blueGamma = builder.blueGamma;
        this.blueInBlack = builder.blueInBlack;
        this.blueInWhite = builder.blueInWhite;
        this.blueOutBlack = builder.blueOutBlack;
        this.blueOutWhite = builder.blueOutWhite;
        this.channel = builder.channel;
        this.clipToOutputBlack = builder.clipToOutputBlack;
        this.clipToOutputWhite = builder.clipToOutputWhite;
        this.gamma = builder.gamma;
        this.greenClipToOutputBlack = builder.greenClipToOutputBlack;
        this.greenClipToOutputWhite = builder.greenClipToOutputWhite;
        this.greenGamma = builder.greenGamma;
        this.greenInBlack = builder.greenInBlack;
        this.greenInWhite = builder.greenInWhite;
        this.greenOutBlack = builder.greenOutBlack;
        this.greenOutWhite = builder.greenOutWhite;
        this.inBlack = builder.inBlack;
        this.inWhite = builder.inWhite;
        this.outBlack = builder.outBlack;
        this.outWhite = builder.outWhite;
        this.redClipToOutputBlack = builder.redClipToOutputBlack;
        this.redClipToOutputWhite = builder.redClipToOutputWhite;
        this.redGamma = builder.redGamma;
        this.redInBlack = builder.redInBlack;
        this.redInWhite = builder.redInWhite;
        this.redOutBlack = builder.redOutBlack;
        this.redOutWhite = builder.redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions() {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = null;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = null;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = null;
        this.inWhite = null;
        this.outBlack = null;
        this.outWhite = null;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = null;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = null;
        this.inWhite = null;
        this.outBlack = null;
        this.outWhite = null;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = null;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = null;
        this.outBlack = null;
        this.outWhite = null;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = null;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = null;
        this.outWhite = null;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = null;
        this.outWhite = null;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = null;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = null;
        this.clipToOutputWhite = null;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = null;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = null;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = redInBlack;
        this.redInWhite = null;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = null;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = null;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = null;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = null;
        this.redClipToOutputWhite = null;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = null;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = null;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = null;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = null;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = null;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = null;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = null;
        this.greenClipToOutputWhite = null;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = null;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = null;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = null;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = null;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = null;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = null;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = null;
        this.blueClipToOutputWhite = null;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = null;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = null;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = null;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = null;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = alphaInWhite;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite, Double alphaGamma) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = alphaGamma;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = alphaInWhite;
        this.alphaOutBlack = null;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite, Double alphaGamma, Double alphaOutBlack) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = alphaGamma;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = alphaInWhite;
        this.alphaOutBlack = alphaOutBlack;
        this.alphaOutWhite = null;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite, Double alphaGamma, Double alphaOutBlack, Double alphaOutWhite) {
        this.alphaClipToOutputBlack = null;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = alphaGamma;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = alphaInWhite;
        this.alphaOutBlack = alphaOutBlack;
        this.alphaOutWhite = alphaOutWhite;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite, Double alphaGamma, Double alphaOutBlack, Double alphaOutWhite, Long alphaClipToOutputBlack) {
        this.alphaClipToOutputBlack = alphaClipToOutputBlack;
        this.alphaClipToOutputWhite = null;
        this.alphaGamma = alphaGamma;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = alphaInWhite;
        this.alphaOutBlack = alphaOutBlack;
        this.alphaOutWhite = alphaOutWhite;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
    }

    /**
     * Creates options for `CreateLevelsOptions` with positional values.
     */
    public CreateLevelsOptions(Long channel, Double inBlack, Double inWhite, Double gamma, Double outBlack, Double outWhite, Long clipToOutputBlack, Long clipToOutputWhite, Double redInBlack, Double redInWhite, Double redGamma, Double redOutBlack, Double redOutWhite, Long redClipToOutputBlack, Long redClipToOutputWhite, Double greenInBlack, Double greenInWhite, Double greenGamma, Double greenOutBlack, Double greenOutWhite, Long greenClipToOutputBlack, Long greenClipToOutputWhite, Double blueInBlack, Double blueInWhite, Double blueGamma, Double blueOutBlack, Double blueOutWhite, Long blueClipToOutputBlack, Long blueClipToOutputWhite, Double alphaInBlack, Double alphaInWhite, Double alphaGamma, Double alphaOutBlack, Double alphaOutWhite, Long alphaClipToOutputBlack, Long alphaClipToOutputWhite) {
        this.alphaClipToOutputBlack = alphaClipToOutputBlack;
        this.alphaClipToOutputWhite = alphaClipToOutputWhite;
        this.alphaGamma = alphaGamma;
        this.alphaInBlack = alphaInBlack;
        this.alphaInWhite = alphaInWhite;
        this.alphaOutBlack = alphaOutBlack;
        this.alphaOutWhite = alphaOutWhite;
        this.blueClipToOutputBlack = blueClipToOutputBlack;
        this.blueClipToOutputWhite = blueClipToOutputWhite;
        this.blueGamma = blueGamma;
        this.blueInBlack = blueInBlack;
        this.blueInWhite = blueInWhite;
        this.blueOutBlack = blueOutBlack;
        this.blueOutWhite = blueOutWhite;
        this.channel = channel;
        this.clipToOutputBlack = clipToOutputBlack;
        this.clipToOutputWhite = clipToOutputWhite;
        this.gamma = gamma;
        this.greenClipToOutputBlack = greenClipToOutputBlack;
        this.greenClipToOutputWhite = greenClipToOutputWhite;
        this.greenGamma = greenGamma;
        this.greenInBlack = greenInBlack;
        this.greenInWhite = greenInWhite;
        this.greenOutBlack = greenOutBlack;
        this.greenOutWhite = greenOutWhite;
        this.inBlack = inBlack;
        this.inWhite = inWhite;
        this.outBlack = outBlack;
        this.outWhite = outWhite;
        this.redClipToOutputBlack = redClipToOutputBlack;
        this.redClipToOutputWhite = redClipToOutputWhite;
        this.redGamma = redGamma;
        this.redInBlack = redInBlack;
        this.redInWhite = redInWhite;
        this.redOutBlack = redOutBlack;
        this.redOutWhite = redOutWhite;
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
     * Builder for {@link CreateLevelsOptions}.
     */
    public static final class Builder {
        private Long alphaClipToOutputBlack;
        private Long alphaClipToOutputWhite;
        private Double alphaGamma;
        private Double alphaInBlack;
        private Double alphaInWhite;
        private Double alphaOutBlack;
        private Double alphaOutWhite;
        private Long blueClipToOutputBlack;
        private Long blueClipToOutputWhite;
        private Double blueGamma;
        private Double blueInBlack;
        private Double blueInWhite;
        private Double blueOutBlack;
        private Double blueOutWhite;
        private Long channel;
        private Long clipToOutputBlack;
        private Long clipToOutputWhite;
        private Double gamma;
        private Long greenClipToOutputBlack;
        private Long greenClipToOutputWhite;
        private Double greenGamma;
        private Double greenInBlack;
        private Double greenInWhite;
        private Double greenOutBlack;
        private Double greenOutWhite;
        private Double inBlack;
        private Double inWhite;
        private Double outBlack;
        private Double outWhite;
        private Long redClipToOutputBlack;
        private Long redClipToOutputWhite;
        private Double redGamma;
        private Double redInBlack;
        private Double redInWhite;
        private Double redOutBlack;
        private Double redOutWhite;

        /**
         * Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder alphaClipToOutputBlack(Long value) {
            this.alphaClipToOutputBlack = value;
            return this;
        }

        /**
         * Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder alphaClipToOutputWhite(Long value) {
            this.alphaClipToOutputWhite = value;
            return this;
        }

        /**
         * Alpha Gamma [range 0.1..10].
         */
        public Builder alphaGamma(Double value) {
            this.alphaGamma = value;
            return this;
        }

        /**
         * Alpha Input Black [range -1..2].
         */
        public Builder alphaInBlack(Double value) {
            this.alphaInBlack = value;
            return this;
        }

        /**
         * Alpha Input White [range -1..2].
         */
        public Builder alphaInWhite(Double value) {
            this.alphaInWhite = value;
            return this;
        }

        /**
         * Alpha Output Black [range -1..2].
         */
        public Builder alphaOutBlack(Double value) {
            this.alphaOutBlack = value;
            return this;
        }

        /**
         * Alpha Output White [range -1..2].
         */
        public Builder alphaOutWhite(Double value) {
            this.alphaOutWhite = value;
            return this;
        }

        /**
         * Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder blueClipToOutputBlack(Long value) {
            this.blueClipToOutputBlack = value;
            return this;
        }

        /**
         * Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder blueClipToOutputWhite(Long value) {
            this.blueClipToOutputWhite = value;
            return this;
        }

        /**
         * Blue Gamma [range 0.1..10].
         */
        public Builder blueGamma(Double value) {
            this.blueGamma = value;
            return this;
        }

        /**
         * Blue Input Black [range -1..2].
         */
        public Builder blueInBlack(Double value) {
            this.blueInBlack = value;
            return this;
        }

        /**
         * Blue Input White [range -1..2].
         */
        public Builder blueInWhite(Double value) {
            this.blueInWhite = value;
            return this;
        }

        /**
         * Blue Output Black [range -1..2].
         */
        public Builder blueOutBlack(Double value) {
            this.blueOutBlack = value;
            return this;
        }

        /**
         * Blue Output White [range -1..2].
         */
        public Builder blueOutWhite(Double value) {
            this.blueOutWhite = value;
            return this;
        }

        /**
         * Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).
         */
        public Builder channel(Long value) {
            this.channel = value;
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
         * Gamma [range 0.1..10].
         */
        public Builder gamma(Double value) {
            this.gamma = value;
            return this;
        }

        /**
         * Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder greenClipToOutputBlack(Long value) {
            this.greenClipToOutputBlack = value;
            return this;
        }

        /**
         * Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder greenClipToOutputWhite(Long value) {
            this.greenClipToOutputWhite = value;
            return this;
        }

        /**
         * Green Gamma [range 0.1..10].
         */
        public Builder greenGamma(Double value) {
            this.greenGamma = value;
            return this;
        }

        /**
         * Green Input Black [range -1..2].
         */
        public Builder greenInBlack(Double value) {
            this.greenInBlack = value;
            return this;
        }

        /**
         * Green Input White [range -1..2].
         */
        public Builder greenInWhite(Double value) {
            this.greenInWhite = value;
            return this;
        }

        /**
         * Green Output Black [range -1..2].
         */
        public Builder greenOutBlack(Double value) {
            this.greenOutBlack = value;
            return this;
        }

        /**
         * Green Output White [range -1..2].
         */
        public Builder greenOutWhite(Double value) {
            this.greenOutWhite = value;
            return this;
        }

        /**
         * Input Black [range -1..2].
         */
        public Builder inBlack(Double value) {
            this.inBlack = value;
            return this;
        }

        /**
         * Input White [range -1..2].
         */
        public Builder inWhite(Double value) {
            this.inWhite = value;
            return this;
        }

        /**
         * Output Black [range -1..2].
         */
        public Builder outBlack(Double value) {
            this.outBlack = value;
            return this;
        }

        /**
         * Output White [range -1..2].
         */
        public Builder outWhite(Double value) {
            this.outWhite = value;
            return this;
        }

        /**
         * Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder redClipToOutputBlack(Long value) {
            this.redClipToOutputBlack = value;
            return this;
        }

        /**
         * Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
         */
        public Builder redClipToOutputWhite(Long value) {
            this.redClipToOutputWhite = value;
            return this;
        }

        /**
         * Red Gamma [range 0.1..10].
         */
        public Builder redGamma(Double value) {
            this.redGamma = value;
            return this;
        }

        /**
         * Red Input Black [range -1..2].
         */
        public Builder redInBlack(Double value) {
            this.redInBlack = value;
            return this;
        }

        /**
         * Red Input White [range -1..2].
         */
        public Builder redInWhite(Double value) {
            this.redInWhite = value;
            return this;
        }

        /**
         * Red Output Black [range -1..2].
         */
        public Builder redOutBlack(Double value) {
            this.redOutBlack = value;
            return this;
        }

        /**
         * Red Output White [range -1..2].
         */
        public Builder redOutWhite(Double value) {
            this.redOutWhite = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLevelsOptions build() {
            return new CreateLevelsOptions(this);
        }
    }
}
