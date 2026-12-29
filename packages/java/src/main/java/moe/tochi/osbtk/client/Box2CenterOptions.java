package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import java.util.List;
import java.util.Map;

/**
 * Return the center point of a 2D bounding box.
 */
public final class Box2CenterOptions {
    /**
     * The input box.
     */
    public final Box2 value;

    private Box2CenterOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Box2CenterOptions` with positional values.
     */
    public Box2CenterOptions(Box2 value) {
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
     * Builder for {@link Box2CenterOptions}.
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
        public Box2CenterOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Box2CenterOptions(this);
        }
    }
}
