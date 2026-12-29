package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Linear Color Key` Keying effect.
 */
public final class CreateLinearColorKeyOptions {
    /**
     * Key Color.
     */
    public final Color4 keyColor;
    /**
     * Key Operation (0: Key Colors, 1: Keep Colors).
     */
    public final Long keyOperation;
    /**
     * Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
     */
    public final Long matchColors;
    /**
     * Matching Softness [range 0..100].
     */
    public final Double softness;
    /**
     * Matching Tolerance [range 0..100].
     */
    public final Double tolerance;
    /**
     * View (0: Final Output, 1: Source Only, 2: Matte Only).
     */
    public final Long view;

    private CreateLinearColorKeyOptions(Builder builder) {
        this.keyColor = builder.keyColor;
        this.keyOperation = builder.keyOperation;
        this.matchColors = builder.matchColors;
        this.softness = builder.softness;
        this.tolerance = builder.tolerance;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions() {
        this.keyColor = null;
        this.keyOperation = null;
        this.matchColors = null;
        this.softness = null;
        this.tolerance = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions(Long view) {
        this.keyColor = null;
        this.keyOperation = null;
        this.matchColors = null;
        this.softness = null;
        this.tolerance = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions(Long view, Color4 keyColor) {
        this.keyColor = keyColor;
        this.keyOperation = null;
        this.matchColors = null;
        this.softness = null;
        this.tolerance = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions(Long view, Color4 keyColor, Long matchColors) {
        this.keyColor = keyColor;
        this.keyOperation = null;
        this.matchColors = matchColors;
        this.softness = null;
        this.tolerance = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions(Long view, Color4 keyColor, Long matchColors, Double tolerance) {
        this.keyColor = keyColor;
        this.keyOperation = null;
        this.matchColors = matchColors;
        this.softness = null;
        this.tolerance = tolerance;
        this.view = view;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions(Long view, Color4 keyColor, Long matchColors, Double tolerance, Double softness) {
        this.keyColor = keyColor;
        this.keyOperation = null;
        this.matchColors = matchColors;
        this.softness = softness;
        this.tolerance = tolerance;
        this.view = view;
    }

    /**
     * Creates options for `CreateLinearColorKeyOptions` with positional values.
     */
    public CreateLinearColorKeyOptions(Long view, Color4 keyColor, Long matchColors, Double tolerance, Double softness, Long keyOperation) {
        this.keyColor = keyColor;
        this.keyOperation = keyOperation;
        this.matchColors = matchColors;
        this.softness = softness;
        this.tolerance = tolerance;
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
     * Builder for {@link CreateLinearColorKeyOptions}.
     */
    public static final class Builder {
        private Color4 keyColor;
        private Long keyOperation;
        private Long matchColors;
        private Double softness;
        private Double tolerance;
        private Long view;

        /**
         * Key Color.
         */
        public Builder keyColor(Color4 value) {
            this.keyColor = value;
            return this;
        }

        /**
         * Key Operation (0: Key Colors, 1: Keep Colors).
         */
        public Builder keyOperation(Long value) {
            this.keyOperation = value;
            return this;
        }

        /**
         * Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
         */
        public Builder matchColors(Long value) {
            this.matchColors = value;
            return this;
        }

        /**
         * Matching Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Matching Tolerance [range 0..100].
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * View (0: Final Output, 1: Source Only, 2: Matte Only).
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
        public CreateLinearColorKeyOptions build() {
            return new CreateLinearColorKeyOptions(this);
        }
    }
}
