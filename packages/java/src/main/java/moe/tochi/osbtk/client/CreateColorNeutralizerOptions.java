package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Neutralizer` Color Correction effect.
 */
public final class CreateColorNeutralizerOptions {
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blendWOriginal;
    /**
     * Brights [range -100..100].
     */
    public final Double brights;
    /**
     * Contrast [range -100..100].
     */
    public final Double contrast;
    /**
     * Darks [range -100..100].
     */
    public final Double darks;
    /**
     * Highlights Balance.
     */
    public final Color4 highlightsBalance;
    /**
     * Highlights Unbalance.
     */
    public final Color4 highlightsUnbalance;
    /**
     * Midtones Balance.
     */
    public final Color4 midtonesBalance;
    /**
     * Midtones Unbalance.
     */
    public final Color4 midtonesUnbalance;
    /**
     * Pinning [range 0..100].
     */
    public final Double pinning;
    /**
     * Shadows Balance.
     */
    public final Color4 shadowsBalance;
    /**
     * Shadows Unbalance.
     */
    public final Color4 shadowsUnbalance;
    /**
     * View (0: Final Output, 1: Correction).
     */
    public final Long view;

    private CreateColorNeutralizerOptions(Builder builder) {
        this.blendWOriginal = builder.blendWOriginal;
        this.brights = builder.brights;
        this.contrast = builder.contrast;
        this.darks = builder.darks;
        this.highlightsBalance = builder.highlightsBalance;
        this.highlightsUnbalance = builder.highlightsUnbalance;
        this.midtonesBalance = builder.midtonesBalance;
        this.midtonesUnbalance = builder.midtonesUnbalance;
        this.pinning = builder.pinning;
        this.shadowsBalance = builder.shadowsBalance;
        this.shadowsUnbalance = builder.shadowsUnbalance;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions() {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = null;
        this.highlightsUnbalance = null;
        this.midtonesBalance = null;
        this.midtonesUnbalance = null;
        this.pinning = null;
        this.shadowsBalance = null;
        this.shadowsUnbalance = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = null;
        this.highlightsUnbalance = null;
        this.midtonesBalance = null;
        this.midtonesUnbalance = null;
        this.pinning = null;
        this.shadowsBalance = null;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = null;
        this.highlightsUnbalance = null;
        this.midtonesBalance = null;
        this.midtonesUnbalance = null;
        this.pinning = null;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = null;
        this.highlightsUnbalance = null;
        this.midtonesBalance = null;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = null;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = null;
        this.highlightsUnbalance = null;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = null;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = null;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = null;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = null;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning) {
        this.blendWOriginal = null;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = pinning;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning, Double blendWOriginal) {
        this.blendWOriginal = blendWOriginal;
        this.brights = null;
        this.contrast = null;
        this.darks = null;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = pinning;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning, Double blendWOriginal, Double darks) {
        this.blendWOriginal = blendWOriginal;
        this.brights = null;
        this.contrast = null;
        this.darks = darks;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = pinning;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning, Double blendWOriginal, Double darks, Double brights) {
        this.blendWOriginal = blendWOriginal;
        this.brights = brights;
        this.contrast = null;
        this.darks = darks;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = pinning;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning, Double blendWOriginal, Double darks, Double brights, Double contrast) {
        this.blendWOriginal = blendWOriginal;
        this.brights = brights;
        this.contrast = contrast;
        this.darks = darks;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = pinning;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
        this.view = null;
    }

    /**
     * Creates options for `CreateColorNeutralizerOptions` with positional values.
     */
    public CreateColorNeutralizerOptions(Color4 shadowsUnbalance, Color4 shadowsBalance, Color4 midtonesUnbalance, Color4 midtonesBalance, Color4 highlightsUnbalance, Color4 highlightsBalance, Double pinning, Double blendWOriginal, Double darks, Double brights, Double contrast, Long view) {
        this.blendWOriginal = blendWOriginal;
        this.brights = brights;
        this.contrast = contrast;
        this.darks = darks;
        this.highlightsBalance = highlightsBalance;
        this.highlightsUnbalance = highlightsUnbalance;
        this.midtonesBalance = midtonesBalance;
        this.midtonesUnbalance = midtonesUnbalance;
        this.pinning = pinning;
        this.shadowsBalance = shadowsBalance;
        this.shadowsUnbalance = shadowsUnbalance;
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
     * Builder for {@link CreateColorNeutralizerOptions}.
     */
    public static final class Builder {
        private Double blendWOriginal;
        private Double brights;
        private Double contrast;
        private Double darks;
        private Color4 highlightsBalance;
        private Color4 highlightsUnbalance;
        private Color4 midtonesBalance;
        private Color4 midtonesUnbalance;
        private Double pinning;
        private Color4 shadowsBalance;
        private Color4 shadowsUnbalance;
        private Long view;

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blendWOriginal(Double value) {
            this.blendWOriginal = value;
            return this;
        }

        /**
         * Brights [range -100..100].
         */
        public Builder brights(Double value) {
            this.brights = value;
            return this;
        }

        /**
         * Contrast [range -100..100].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Darks [range -100..100].
         */
        public Builder darks(Double value) {
            this.darks = value;
            return this;
        }

        /**
         * Highlights Balance.
         */
        public Builder highlightsBalance(Color4 value) {
            this.highlightsBalance = value;
            return this;
        }

        /**
         * Highlights Unbalance.
         */
        public Builder highlightsUnbalance(Color4 value) {
            this.highlightsUnbalance = value;
            return this;
        }

        /**
         * Midtones Balance.
         */
        public Builder midtonesBalance(Color4 value) {
            this.midtonesBalance = value;
            return this;
        }

        /**
         * Midtones Unbalance.
         */
        public Builder midtonesUnbalance(Color4 value) {
            this.midtonesUnbalance = value;
            return this;
        }

        /**
         * Pinning [range 0..100].
         */
        public Builder pinning(Double value) {
            this.pinning = value;
            return this;
        }

        /**
         * Shadows Balance.
         */
        public Builder shadowsBalance(Color4 value) {
            this.shadowsBalance = value;
            return this;
        }

        /**
         * Shadows Unbalance.
         */
        public Builder shadowsUnbalance(Color4 value) {
            this.shadowsUnbalance = value;
            return this;
        }

        /**
         * View (0: Final Output, 1: Correction).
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
        public CreateColorNeutralizerOptions build() {
            return new CreateColorNeutralizerOptions(this);
        }
    }
}
