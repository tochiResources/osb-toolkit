package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Convert a color to its HSL vector `[h, s, l, a]`.
 */
public final class MathColorToHslOptions {
    /**
     * The input color.
     */
    public final Color4 color;

    private MathColorToHslOptions(Builder builder) {
        this.color = builder.color;
    }

    /**
     * Creates options for `MathColorToHslOptions` with positional values.
     */
    public MathColorToHslOptions(Color4 color) {
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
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
     * Builder for {@link MathColorToHslOptions}.
     */
    public static final class Builder {
        private Color4 color;

        /**
         * The input color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathColorToHslOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            return new MathColorToHslOptions(this);
        }
    }
}
