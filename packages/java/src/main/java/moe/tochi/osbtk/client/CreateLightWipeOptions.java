package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Light Wipe` Transition effect.
 */
public final class CreateLightWipeOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Color from Source.
     */
    public final Boolean colorFromSource;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Intensity [range 0..1000].
     */
    public final Double intensity;
    /**
     * Reverse Transition.
     */
    public final Boolean reverse;
    /**
     * Shape (0: Doors, 1: Round, 2: Square).
     */
    public final Long shape;

    private CreateLightWipeOptions(Builder builder) {
        this.center = builder.center;
        this.color = builder.color;
        this.colorFromSource = builder.colorFromSource;
        this.completion = builder.completion;
        this.direction = builder.direction;
        this.intensity = builder.intensity;
        this.reverse = builder.reverse;
        this.shape = builder.shape;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions() {
        this.center = null;
        this.color = null;
        this.colorFromSource = null;
        this.completion = null;
        this.direction = null;
        this.intensity = null;
        this.reverse = null;
        this.shape = null;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion) {
        this.center = null;
        this.color = null;
        this.colorFromSource = null;
        this.completion = completion;
        this.direction = null;
        this.intensity = null;
        this.reverse = null;
        this.shape = null;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center) {
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.completion = completion;
        this.direction = null;
        this.intensity = null;
        this.reverse = null;
        this.shape = null;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center, Double intensity) {
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.completion = completion;
        this.direction = null;
        this.intensity = intensity;
        this.reverse = null;
        this.shape = null;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center, Double intensity, Long shape) {
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.completion = completion;
        this.direction = null;
        this.intensity = intensity;
        this.reverse = null;
        this.shape = shape;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center, Double intensity, Long shape, Double direction) {
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.completion = completion;
        this.direction = direction;
        this.intensity = intensity;
        this.reverse = null;
        this.shape = shape;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center, Double intensity, Long shape, Double direction, Boolean colorFromSource) {
        this.center = center;
        this.color = null;
        this.colorFromSource = colorFromSource;
        this.completion = completion;
        this.direction = direction;
        this.intensity = intensity;
        this.reverse = null;
        this.shape = shape;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center, Double intensity, Long shape, Double direction, Boolean colorFromSource, Color4 color) {
        this.center = center;
        this.color = color;
        this.colorFromSource = colorFromSource;
        this.completion = completion;
        this.direction = direction;
        this.intensity = intensity;
        this.reverse = null;
        this.shape = shape;
    }

    /**
     * Creates options for `CreateLightWipeOptions` with positional values.
     */
    public CreateLightWipeOptions(Double completion, Vector2 center, Double intensity, Long shape, Double direction, Boolean colorFromSource, Color4 color, Boolean reverse) {
        this.center = center;
        this.color = color;
        this.colorFromSource = colorFromSource;
        this.completion = completion;
        this.direction = direction;
        this.intensity = intensity;
        this.reverse = reverse;
        this.shape = shape;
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
     * Builder for {@link CreateLightWipeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Color4 color;
        private Boolean colorFromSource;
        private Double completion;
        private Double direction;
        private Double intensity;
        private Boolean reverse;
        private Long shape;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Color from Source.
         */
        public Builder colorFromSource(Boolean value) {
            this.colorFromSource = value;
            return this;
        }

        /**
         * Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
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
         * Intensity [range 0..1000].
         */
        public Builder intensity(Double value) {
            this.intensity = value;
            return this;
        }

        /**
         * Reverse Transition.
         */
        public Builder reverse(Boolean value) {
            this.reverse = value;
            return this;
        }

        /**
         * Shape (0: Doors, 1: Round, 2: Square).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLightWipeOptions build() {
            return new CreateLightWipeOptions(this);
        }
    }
}
