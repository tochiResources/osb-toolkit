package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Scale Wipe` Transition effect.
 */
public final class CreateScaleWipeOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Stretch [range 0..1000].
     */
    public final Double stretch;

    private CreateScaleWipeOptions(Builder builder) {
        this.center = builder.center;
        this.direction = builder.direction;
        this.stretch = builder.stretch;
    }

    /**
     * Creates options for `CreateScaleWipeOptions` with positional values.
     */
    public CreateScaleWipeOptions() {
        this.center = null;
        this.direction = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateScaleWipeOptions` with positional values.
     */
    public CreateScaleWipeOptions(Double stretch) {
        this.center = null;
        this.direction = null;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateScaleWipeOptions` with positional values.
     */
    public CreateScaleWipeOptions(Double stretch, Vector2 center) {
        this.center = center;
        this.direction = null;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateScaleWipeOptions` with positional values.
     */
    public CreateScaleWipeOptions(Double stretch, Vector2 center, Double direction) {
        this.center = center;
        this.direction = direction;
        this.stretch = stretch;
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
     * Builder for {@link CreateScaleWipeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double direction;
        private Double stretch;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Stretch [range 0..1000].
         */
        public Builder stretch(Double value) {
            this.stretch = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateScaleWipeOptions build() {
            return new CreateScaleWipeOptions(this);
        }
    }
}
