package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Radial Wipe` Transition effect.
 */
public final class CreateRadialWipeOptions {
    /**
     * Wipe Center.
     */
    public final Vector2 center;
    /**
     * Transition Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Feather [range 0..32000].
     */
    public final Double feather;
    /**
     * Start Angle.
     */
    public final Double startAngle;
    /**
     * Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).
     */
    public final Long wipe;

    private CreateRadialWipeOptions(Builder builder) {
        this.center = builder.center;
        this.completion = builder.completion;
        this.feather = builder.feather;
        this.startAngle = builder.startAngle;
        this.wipe = builder.wipe;
    }

    /**
     * Creates options for `CreateRadialWipeOptions` with positional values.
     */
    public CreateRadialWipeOptions() {
        this.center = null;
        this.completion = null;
        this.feather = null;
        this.startAngle = null;
        this.wipe = null;
    }

    /**
     * Creates options for `CreateRadialWipeOptions` with positional values.
     */
    public CreateRadialWipeOptions(Double completion) {
        this.center = null;
        this.completion = completion;
        this.feather = null;
        this.startAngle = null;
        this.wipe = null;
    }

    /**
     * Creates options for `CreateRadialWipeOptions` with positional values.
     */
    public CreateRadialWipeOptions(Double completion, Double startAngle) {
        this.center = null;
        this.completion = completion;
        this.feather = null;
        this.startAngle = startAngle;
        this.wipe = null;
    }

    /**
     * Creates options for `CreateRadialWipeOptions` with positional values.
     */
    public CreateRadialWipeOptions(Double completion, Double startAngle, Vector2 center) {
        this.center = center;
        this.completion = completion;
        this.feather = null;
        this.startAngle = startAngle;
        this.wipe = null;
    }

    /**
     * Creates options for `CreateRadialWipeOptions` with positional values.
     */
    public CreateRadialWipeOptions(Double completion, Double startAngle, Vector2 center, Long wipe) {
        this.center = center;
        this.completion = completion;
        this.feather = null;
        this.startAngle = startAngle;
        this.wipe = wipe;
    }

    /**
     * Creates options for `CreateRadialWipeOptions` with positional values.
     */
    public CreateRadialWipeOptions(Double completion, Double startAngle, Vector2 center, Long wipe, Double feather) {
        this.center = center;
        this.completion = completion;
        this.feather = feather;
        this.startAngle = startAngle;
        this.wipe = wipe;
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
     * Builder for {@link CreateRadialWipeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double completion;
        private Double feather;
        private Double startAngle;
        private Long wipe;

        /**
         * Wipe Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Transition Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Feather [range 0..32000].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Start Angle.
         */
        public Builder startAngle(Double value) {
            this.startAngle = value;
            return this;
        }

        /**
         * Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).
         */
        public Builder wipe(Long value) {
            this.wipe = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRadialWipeOptions build() {
            return new CreateRadialWipeOptions(this);
        }
    }
}
