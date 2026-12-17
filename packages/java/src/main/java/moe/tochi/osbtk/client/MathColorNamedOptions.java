package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ColorName;
import java.util.List;
import java.util.Map;

/**
 * Return a named color from the OpenTK palette.
 */
public final class MathColorNamedOptions {
    /**
     * The palette color name.
     */
    public final ColorName name;

    private MathColorNamedOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `MathColorNamedOptions` with positional values.
     */
    public MathColorNamedOptions(ColorName name) {
        java.util.Objects.requireNonNull(name, "name");
        this.name = name;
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
     * Builder for {@link MathColorNamedOptions}.
     */
    public static final class Builder {
        private ColorName name;

        /**
         * The palette color name.
         */
        public Builder name(ColorName value) {
            this.name = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathColorNamedOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new MathColorNamedOptions(this);
        }
    }
}
