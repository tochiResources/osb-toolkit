package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Line Sweep` Transition effect.
 */
public final class CreateLineSweepOptions {
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Flip Direction.
     */
    public final Boolean flipDirection;
    /**
     * Slant [range -500..500].
     */
    public final Double slant;
    /**
     * Thickness [range 1..500].
     */
    public final Double thickness;

    private CreateLineSweepOptions(Builder builder) {
        this.completion = builder.completion;
        this.direction = builder.direction;
        this.flipDirection = builder.flipDirection;
        this.slant = builder.slant;
        this.thickness = builder.thickness;
    }

    /**
     * Creates options for `CreateLineSweepOptions` with positional values.
     */
    public CreateLineSweepOptions() {
        this.completion = null;
        this.direction = null;
        this.flipDirection = null;
        this.slant = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineSweepOptions` with positional values.
     */
    public CreateLineSweepOptions(Double completion) {
        this.completion = completion;
        this.direction = null;
        this.flipDirection = null;
        this.slant = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineSweepOptions` with positional values.
     */
    public CreateLineSweepOptions(Double completion, Double direction) {
        this.completion = completion;
        this.direction = direction;
        this.flipDirection = null;
        this.slant = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineSweepOptions` with positional values.
     */
    public CreateLineSweepOptions(Double completion, Double direction, Double thickness) {
        this.completion = completion;
        this.direction = direction;
        this.flipDirection = null;
        this.slant = null;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateLineSweepOptions` with positional values.
     */
    public CreateLineSweepOptions(Double completion, Double direction, Double thickness, Double slant) {
        this.completion = completion;
        this.direction = direction;
        this.flipDirection = null;
        this.slant = slant;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateLineSweepOptions` with positional values.
     */
    public CreateLineSweepOptions(Double completion, Double direction, Double thickness, Double slant, Boolean flipDirection) {
        this.completion = completion;
        this.direction = direction;
        this.flipDirection = flipDirection;
        this.slant = slant;
        this.thickness = thickness;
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
     * Builder for {@link CreateLineSweepOptions}.
     */
    public static final class Builder {
        private Double completion;
        private Double direction;
        private Boolean flipDirection;
        private Double slant;
        private Double thickness;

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
         * Flip Direction.
         */
        public Builder flipDirection(Boolean value) {
            this.flipDirection = value;
            return this;
        }

        /**
         * Slant [range -500..500].
         */
        public Builder slant(Double value) {
            this.slant = value;
            return this;
        }

        /**
         * Thickness [range 1..500].
         */
        public Builder thickness(Double value) {
            this.thickness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLineSweepOptions build() {
            return new CreateLineSweepOptions(this);
        }
    }
}
