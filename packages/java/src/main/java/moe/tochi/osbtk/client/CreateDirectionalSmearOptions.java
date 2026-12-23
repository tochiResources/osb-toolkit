package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Directional Smear` Distort effect.
 */
public final class CreateDirectionalSmearOptions {
    /**
     * From.
     */
    public final Vector2 from;
    /**
     * Radius [range 0..4000].
     */
    public final Double radius;
    /**
     * Reach [range -100..100].
     */
    public final Double reach;
    /**
     * Tip Type (0: Rounded, 1: Flat).
     */
    public final Long tipType;
    /**
     * To.
     */
    public final Vector2 to;

    private CreateDirectionalSmearOptions(Builder builder) {
        this.from = builder.from;
        this.radius = builder.radius;
        this.reach = builder.reach;
        this.tipType = builder.tipType;
        this.to = builder.to;
    }

    /**
     * Creates options for `CreateDirectionalSmearOptions` with positional values.
     */
    public CreateDirectionalSmearOptions() {
        this.from = null;
        this.radius = null;
        this.reach = null;
        this.tipType = null;
        this.to = null;
    }

    /**
     * Creates options for `CreateDirectionalSmearOptions` with positional values.
     */
    public CreateDirectionalSmearOptions(Vector2 from) {
        this.from = from;
        this.radius = null;
        this.reach = null;
        this.tipType = null;
        this.to = null;
    }

    /**
     * Creates options for `CreateDirectionalSmearOptions` with positional values.
     */
    public CreateDirectionalSmearOptions(Vector2 from, Vector2 to) {
        this.from = from;
        this.radius = null;
        this.reach = null;
        this.tipType = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateDirectionalSmearOptions` with positional values.
     */
    public CreateDirectionalSmearOptions(Vector2 from, Vector2 to, Double reach) {
        this.from = from;
        this.radius = null;
        this.reach = reach;
        this.tipType = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateDirectionalSmearOptions` with positional values.
     */
    public CreateDirectionalSmearOptions(Vector2 from, Vector2 to, Double reach, Double radius) {
        this.from = from;
        this.radius = radius;
        this.reach = reach;
        this.tipType = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateDirectionalSmearOptions` with positional values.
     */
    public CreateDirectionalSmearOptions(Vector2 from, Vector2 to, Double reach, Double radius, Long tipType) {
        this.from = from;
        this.radius = radius;
        this.reach = reach;
        this.tipType = tipType;
        this.to = to;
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
     * Builder for {@link CreateDirectionalSmearOptions}.
     */
    public static final class Builder {
        private Vector2 from;
        private Double radius;
        private Double reach;
        private Long tipType;
        private Vector2 to;

        /**
         * From.
         */
        public Builder from(Vector2 value) {
            this.from = value;
            return this;
        }

        /**
         * Radius [range 0..4000].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Reach [range -100..100].
         */
        public Builder reach(Double value) {
            this.reach = value;
            return this;
        }

        /**
         * Tip Type (0: Rounded, 1: Flat).
         */
        public Builder tipType(Long value) {
            this.tipType = value;
            return this;
        }

        /**
         * To.
         */
        public Builder to(Vector2 value) {
            this.to = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDirectionalSmearOptions build() {
            return new CreateDirectionalSmearOptions(this);
        }
    }
}
