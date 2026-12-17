package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Build a color from an HSL vector `[h, s, l, a]`.
 */
public final class MathColorFromHslOptions {
    /**
     * The hue/saturation/lightness/alpha vector.
     */
    public final Vector4 hsl;

    private MathColorFromHslOptions(Builder builder) {
        this.hsl = builder.hsl;
    }

    /**
     * Creates options for `MathColorFromHslOptions` with positional values.
     */
    public MathColorFromHslOptions(Vector4 hsl) {
        java.util.Objects.requireNonNull(hsl, "hsl");
        this.hsl = hsl;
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
     * Builder for {@link MathColorFromHslOptions}.
     */
    public static final class Builder {
        private Vector4 hsl;

        /**
         * The hue/saturation/lightness/alpha vector.
         */
        public Builder hsl(Vector4 value) {
            this.hsl = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathColorFromHslOptions build() {
            java.util.Objects.requireNonNull(hsl, "hsl");
            return new MathColorFromHslOptions(this);
        }
    }
}
