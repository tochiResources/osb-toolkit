package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Box2;
import java.util.List;
import java.util.Map;

/**
 * Return the center point of a 2D bounding box.
 */
public final class MathBoxCenterOptions {
    /**
     * The input box.
     */
    public final Box2 value;

    private MathBoxCenterOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathBoxCenterOptions` with positional values.
     */
    public MathBoxCenterOptions(Box2 value) {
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
     * Builder for {@link MathBoxCenterOptions}.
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
        public MathBoxCenterOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathBoxCenterOptions(this);
        }
    }
}
