package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Difference Key` Keying effect.
 */
public final class CreateColorDifferenceKeyOptions {
    /**
     * Matte In Black [range 0..255].
     */
    public final Double blackLevel;
    /**
     * Color Matching Accuracy (0: Faster, 1: More Accurate).
     */
    public final Long colorMatchingAccuracy;
    /**
     * Matte Gamma [range 0.01..10].
     */
    public final Double gamma;
    /**
     * Key Color.
     */
    public final Color4 keyColor;
    /**
     * Partial A Gamma [range 0.01..10].
     */
    public final Double partialAGamma;
    /**
     * Partial A In Black [range 0..255].
     */
    public final Double partialAInBlack;
    /**
     * Partial A In White [range 0..255].
     */
    public final Double partialAInWhite;
    /**
     * Partial A Out Black [range 0..255].
     */
    public final Double partialAOutBlack;
    /**
     * Partial A Out White [range 0..255].
     */
    public final Double partialAOutWhite;
    /**
     * Partial B Gamma [range 0.01..10].
     */
    public final Double partialBGamma;
    /**
     * Partial B In Black [range 0..255].
     */
    public final Double partialBInBlack;
    /**
     * Partial B In White [range 0..255].
     */
    public final Double partialBInWhite;
    /**
     * Partial B Out Black [range 0..255].
     */
    public final Double partialBOutBlack;
    /**
     * Partial B Out White [range 0..255].
     */
    public final Double partialBOutWhite;
    /**
     * View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).
     */
    public final Long view;
    /**
     * Matte In White [range 0..255].
     */
    public final Double whiteLevel;

    private CreateColorDifferenceKeyOptions(Builder builder) {
        this.blackLevel = builder.blackLevel;
        this.colorMatchingAccuracy = builder.colorMatchingAccuracy;
        this.gamma = builder.gamma;
        this.keyColor = builder.keyColor;
        this.partialAGamma = builder.partialAGamma;
        this.partialAInBlack = builder.partialAInBlack;
        this.partialAInWhite = builder.partialAInWhite;
        this.partialAOutBlack = builder.partialAOutBlack;
        this.partialAOutWhite = builder.partialAOutWhite;
        this.partialBGamma = builder.partialBGamma;
        this.partialBInBlack = builder.partialBInBlack;
        this.partialBInWhite = builder.partialBInWhite;
        this.partialBOutBlack = builder.partialBOutBlack;
        this.partialBOutWhite = builder.partialBOutWhite;
        this.view = builder.view;
        this.whiteLevel = builder.whiteLevel;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions() {
        this.blackLevel = null;
        this.colorMatchingAccuracy = null;
        this.gamma = null;
        this.keyColor = null;
        this.partialAGamma = null;
        this.partialAInBlack = null;
        this.partialAInWhite = null;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = null;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = null;
        this.gamma = null;
        this.keyColor = null;
        this.partialAGamma = null;
        this.partialAInBlack = null;
        this.partialAInWhite = null;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = null;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = null;
        this.partialAInBlack = null;
        this.partialAInWhite = null;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = null;
        this.partialAInBlack = null;
        this.partialAInWhite = null;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = null;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = null;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = null;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = null;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = null;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = null;
        this.partialBInBlack = null;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = null;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = null;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = null;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = partialBGamma;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = null;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma, Double partialBOutBlack) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = partialBGamma;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = partialBOutBlack;
        this.partialBOutWhite = null;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma, Double partialBOutBlack, Double partialBOutWhite) {
        this.blackLevel = null;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = partialBGamma;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = partialBOutBlack;
        this.partialBOutWhite = partialBOutWhite;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma, Double partialBOutBlack, Double partialBOutWhite, Double blackLevel) {
        this.blackLevel = blackLevel;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = partialBGamma;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = partialBOutBlack;
        this.partialBOutWhite = partialBOutWhite;
        this.view = view;
        this.whiteLevel = null;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma, Double partialBOutBlack, Double partialBOutWhite, Double blackLevel, Double whiteLevel) {
        this.blackLevel = blackLevel;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = null;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = partialBGamma;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = partialBOutBlack;
        this.partialBOutWhite = partialBOutWhite;
        this.view = view;
        this.whiteLevel = whiteLevel;
    }

    /**
     * Creates options for `CreateColorDifferenceKeyOptions` with positional values.
     */
    public CreateColorDifferenceKeyOptions(Long view, Color4 keyColor, Long colorMatchingAccuracy, Double partialAInBlack, Double partialAInWhite, Double partialAGamma, Double partialAOutBlack, Double partialAOutWhite, Double partialBInBlack, Double partialBInWhite, Double partialBGamma, Double partialBOutBlack, Double partialBOutWhite, Double blackLevel, Double whiteLevel, Double gamma) {
        this.blackLevel = blackLevel;
        this.colorMatchingAccuracy = colorMatchingAccuracy;
        this.gamma = gamma;
        this.keyColor = keyColor;
        this.partialAGamma = partialAGamma;
        this.partialAInBlack = partialAInBlack;
        this.partialAInWhite = partialAInWhite;
        this.partialAOutBlack = partialAOutBlack;
        this.partialAOutWhite = partialAOutWhite;
        this.partialBGamma = partialBGamma;
        this.partialBInBlack = partialBInBlack;
        this.partialBInWhite = partialBInWhite;
        this.partialBOutBlack = partialBOutBlack;
        this.partialBOutWhite = partialBOutWhite;
        this.view = view;
        this.whiteLevel = whiteLevel;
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
     * Builder for {@link CreateColorDifferenceKeyOptions}.
     */
    public static final class Builder {
        private Double blackLevel;
        private Long colorMatchingAccuracy;
        private Double gamma;
        private Color4 keyColor;
        private Double partialAGamma;
        private Double partialAInBlack;
        private Double partialAInWhite;
        private Double partialAOutBlack;
        private Double partialAOutWhite;
        private Double partialBGamma;
        private Double partialBInBlack;
        private Double partialBInWhite;
        private Double partialBOutBlack;
        private Double partialBOutWhite;
        private Long view;
        private Double whiteLevel;

        /**
         * Matte In Black [range 0..255].
         */
        public Builder blackLevel(Double value) {
            this.blackLevel = value;
            return this;
        }

        /**
         * Color Matching Accuracy (0: Faster, 1: More Accurate).
         */
        public Builder colorMatchingAccuracy(Long value) {
            this.colorMatchingAccuracy = value;
            return this;
        }

        /**
         * Matte Gamma [range 0.01..10].
         */
        public Builder gamma(Double value) {
            this.gamma = value;
            return this;
        }

        /**
         * Key Color.
         */
        public Builder keyColor(Color4 value) {
            this.keyColor = value;
            return this;
        }

        /**
         * Partial A Gamma [range 0.01..10].
         */
        public Builder partialAGamma(Double value) {
            this.partialAGamma = value;
            return this;
        }

        /**
         * Partial A In Black [range 0..255].
         */
        public Builder partialAInBlack(Double value) {
            this.partialAInBlack = value;
            return this;
        }

        /**
         * Partial A In White [range 0..255].
         */
        public Builder partialAInWhite(Double value) {
            this.partialAInWhite = value;
            return this;
        }

        /**
         * Partial A Out Black [range 0..255].
         */
        public Builder partialAOutBlack(Double value) {
            this.partialAOutBlack = value;
            return this;
        }

        /**
         * Partial A Out White [range 0..255].
         */
        public Builder partialAOutWhite(Double value) {
            this.partialAOutWhite = value;
            return this;
        }

        /**
         * Partial B Gamma [range 0.01..10].
         */
        public Builder partialBGamma(Double value) {
            this.partialBGamma = value;
            return this;
        }

        /**
         * Partial B In Black [range 0..255].
         */
        public Builder partialBInBlack(Double value) {
            this.partialBInBlack = value;
            return this;
        }

        /**
         * Partial B In White [range 0..255].
         */
        public Builder partialBInWhite(Double value) {
            this.partialBInWhite = value;
            return this;
        }

        /**
         * Partial B Out Black [range 0..255].
         */
        public Builder partialBOutBlack(Double value) {
            this.partialBOutBlack = value;
            return this;
        }

        /**
         * Partial B Out White [range 0..255].
         */
        public Builder partialBOutWhite(Double value) {
            this.partialBOutWhite = value;
            return this;
        }

        /**
         * View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Matte In White [range 0..255].
         */
        public Builder whiteLevel(Double value) {
            this.whiteLevel = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorDifferenceKeyOptions build() {
            return new CreateColorDifferenceKeyOptions(this);
        }
    }
}
