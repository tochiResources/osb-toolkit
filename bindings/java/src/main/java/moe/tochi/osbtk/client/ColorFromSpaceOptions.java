package moe.tochi.osbtk.client;

import java.util.List;

/**
 * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
 */
public final class ColorFromSpaceOptions {
    /**
     * The color space (default `rgb`).
     */
    public final String space;
    /**
     * The color components in the source space.
     */
    public final List<Double> value;

    private ColorFromSpaceOptions(Builder builder) {
        this.space = builder.space;
        this.value = builder.value;
    }

    /**
     * Creates options for `ColorFromSpaceOptions` with positional values.
     */
    public ColorFromSpaceOptions(List<Double> value) {
        java.util.Objects.requireNonNull(value, "value");
        this.space = null;
        this.value = value;
    }

    /**
     * Creates options for `ColorFromSpaceOptions` with positional values.
     */
    public ColorFromSpaceOptions(List<Double> value, String space) {
        java.util.Objects.requireNonNull(value, "value");
        this.space = space;
        this.value = value;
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
     * Builder for {@link ColorFromSpaceOptions}.
     */
    public static final class Builder {
        private String space;
        private List<Double> value;

        /**
         * The color space (default `rgb`).
         */
        public Builder space(String value) {
            this.space = value;
            return this;
        }

        /**
         * The color components in the source space.
         */
        public Builder value(List<Double> value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ColorFromSpaceOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new ColorFromSpaceOptions(this);
        }
    }
}
