package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Minimax` Channel effect.
 */
public final class CreateMinimaxOptions {
    /**
     * Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).
     */
    public final Long channel;
    /**
     * Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).
     */
    public final Long direction;
    /**
     * Don't Shrink Edges.
     */
    public final Boolean dontShrinkEdges;
    /**
     * Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).
     */
    public final Long operation;
    /**
     * Radius [range 0..500].
     */
    public final Double radius;

    private CreateMinimaxOptions(Builder builder) {
        this.channel = builder.channel;
        this.direction = builder.direction;
        this.dontShrinkEdges = builder.dontShrinkEdges;
        this.operation = builder.operation;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `CreateMinimaxOptions` with positional values.
     */
    public CreateMinimaxOptions() {
        this.channel = null;
        this.direction = null;
        this.dontShrinkEdges = null;
        this.operation = null;
        this.radius = null;
    }

    /**
     * Creates options for `CreateMinimaxOptions` with positional values.
     */
    public CreateMinimaxOptions(Long operation) {
        this.channel = null;
        this.direction = null;
        this.dontShrinkEdges = null;
        this.operation = operation;
        this.radius = null;
    }

    /**
     * Creates options for `CreateMinimaxOptions` with positional values.
     */
    public CreateMinimaxOptions(Long operation, Double radius) {
        this.channel = null;
        this.direction = null;
        this.dontShrinkEdges = null;
        this.operation = operation;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateMinimaxOptions` with positional values.
     */
    public CreateMinimaxOptions(Long operation, Double radius, Long channel) {
        this.channel = channel;
        this.direction = null;
        this.dontShrinkEdges = null;
        this.operation = operation;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateMinimaxOptions` with positional values.
     */
    public CreateMinimaxOptions(Long operation, Double radius, Long channel, Long direction) {
        this.channel = channel;
        this.direction = direction;
        this.dontShrinkEdges = null;
        this.operation = operation;
        this.radius = radius;
    }

    /**
     * Creates options for `CreateMinimaxOptions` with positional values.
     */
    public CreateMinimaxOptions(Long operation, Double radius, Long channel, Long direction, Boolean dontShrinkEdges) {
        this.channel = channel;
        this.direction = direction;
        this.dontShrinkEdges = dontShrinkEdges;
        this.operation = operation;
        this.radius = radius;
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
     * Builder for {@link CreateMinimaxOptions}.
     */
    public static final class Builder {
        private Long channel;
        private Long direction;
        private Boolean dontShrinkEdges;
        private Long operation;
        private Double radius;

        /**
         * Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).
         */
        public Builder direction(Long value) {
            this.direction = value;
            return this;
        }

        /**
         * Don't Shrink Edges.
         */
        public Builder dontShrinkEdges(Boolean value) {
            this.dontShrinkEdges = value;
            return this;
        }

        /**
         * Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).
         */
        public Builder operation(Long value) {
            this.operation = value;
            return this;
        }

        /**
         * Radius [range 0..500].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMinimaxOptions build() {
            return new CreateMinimaxOptions(this);
        }
    }
}
