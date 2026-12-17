package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import java.util.List;
import java.util.Map;

/**
 * Return the width and height of a 2D bounding box as a vector.
 */
public final class MathBoxSizeOptions {
    /**
     * The input box.
     */
    public final Box2 value;

    private MathBoxSizeOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathBoxSizeOptions` with positional values.
     */
    public MathBoxSizeOptions(Box2 value) {
        java.util.Objects.requireNonNull(value, "value");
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
     * Builder for {@link MathBoxSizeOptions}.
     */
    public static final class Builder {
        private Box2 value;

        /**
         * The input box.
         */
        public Builder value(Box2 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathBoxSizeOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathBoxSizeOptions(this);
        }
    }
}
