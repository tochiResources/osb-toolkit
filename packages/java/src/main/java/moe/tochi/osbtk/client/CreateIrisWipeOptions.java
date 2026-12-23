package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Iris Wipe` Transition effect.
 */
public final class CreateIrisWipeOptions {
    /**
     * Iris Center.
     */
    public final Vector2 center;
    /**
     * Feather [range 0..1000].
     */
    public final Double feather;
    /**
     * Inner Radius [range 0..32000].
     */
    public final Double innerRadius;
    /**
     * Outer Radius [range 0..32000].
     */
    public final Double outerRadius;
    /**
     * Iris Points [range 6..32].
     */
    public final Double points;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Use Inner Radius.
     */
    public final Boolean useInnerRadius;

    private CreateIrisWipeOptions(Builder builder) {
        this.center = builder.center;
        this.feather = builder.feather;
        this.innerRadius = builder.innerRadius;
        this.outerRadius = builder.outerRadius;
        this.points = builder.points;
        this.rotation = builder.rotation;
        this.useInnerRadius = builder.useInnerRadius;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions() {
        this.center = null;
        this.feather = null;
        this.innerRadius = null;
        this.outerRadius = null;
        this.points = null;
        this.rotation = null;
        this.useInnerRadius = null;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center) {
        this.center = center;
        this.feather = null;
        this.innerRadius = null;
        this.outerRadius = null;
        this.points = null;
        this.rotation = null;
        this.useInnerRadius = null;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center, Double points) {
        this.center = center;
        this.feather = null;
        this.innerRadius = null;
        this.outerRadius = null;
        this.points = points;
        this.rotation = null;
        this.useInnerRadius = null;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center, Double points, Double outerRadius) {
        this.center = center;
        this.feather = null;
        this.innerRadius = null;
        this.outerRadius = outerRadius;
        this.points = points;
        this.rotation = null;
        this.useInnerRadius = null;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center, Double points, Double outerRadius, Boolean useInnerRadius) {
        this.center = center;
        this.feather = null;
        this.innerRadius = null;
        this.outerRadius = outerRadius;
        this.points = points;
        this.rotation = null;
        this.useInnerRadius = useInnerRadius;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center, Double points, Double outerRadius, Boolean useInnerRadius, Double innerRadius) {
        this.center = center;
        this.feather = null;
        this.innerRadius = innerRadius;
        this.outerRadius = outerRadius;
        this.points = points;
        this.rotation = null;
        this.useInnerRadius = useInnerRadius;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center, Double points, Double outerRadius, Boolean useInnerRadius, Double innerRadius, Double rotation) {
        this.center = center;
        this.feather = null;
        this.innerRadius = innerRadius;
        this.outerRadius = outerRadius;
        this.points = points;
        this.rotation = rotation;
        this.useInnerRadius = useInnerRadius;
    }

    /**
     * Creates options for `CreateIrisWipeOptions` with positional values.
     */
    public CreateIrisWipeOptions(Vector2 center, Double points, Double outerRadius, Boolean useInnerRadius, Double innerRadius, Double rotation, Double feather) {
        this.center = center;
        this.feather = feather;
        this.innerRadius = innerRadius;
        this.outerRadius = outerRadius;
        this.points = points;
        this.rotation = rotation;
        this.useInnerRadius = useInnerRadius;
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
     * Builder for {@link CreateIrisWipeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double feather;
        private Double innerRadius;
        private Double outerRadius;
        private Double points;
        private Double rotation;
        private Boolean useInnerRadius;

        /**
         * Iris Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Feather [range 0..1000].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Inner Radius [range 0..32000].
         */
        public Builder innerRadius(Double value) {
            this.innerRadius = value;
            return this;
        }

        /**
         * Outer Radius [range 0..32000].
         */
        public Builder outerRadius(Double value) {
            this.outerRadius = value;
            return this;
        }

        /**
         * Iris Points [range 6..32].
         */
        public Builder points(Double value) {
            this.points = value;
            return this;
        }

        /**
         * Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * Use Inner Radius.
         */
        public Builder useInnerRadius(Boolean value) {
            this.useInnerRadius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateIrisWipeOptions build() {
            return new CreateIrisWipeOptions(this);
        }
    }
}
