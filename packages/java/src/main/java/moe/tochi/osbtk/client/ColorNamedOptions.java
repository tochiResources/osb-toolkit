package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ColorName;
import java.util.List;
import java.util.Map;

/**
 * Return a named color from the OpenTK palette.
 */
public final class ColorNamedOptions {
    /**
     * The palette color name.
     */
    public final ColorName name;

    private ColorNamedOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `ColorNamedOptions` with positional values.
     */
    public ColorNamedOptions(ColorName name) {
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
     * Builder for {@link ColorNamedOptions}.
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
        public ColorNamedOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new ColorNamedOptions(this);
        }
    }
}
