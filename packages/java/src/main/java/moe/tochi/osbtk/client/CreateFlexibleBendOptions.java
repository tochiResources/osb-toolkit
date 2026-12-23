package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Flexible Bend` Distort effect.
 */
public final class CreateFlexibleBendOptions {
    /**
     * Adjust To Distance.
     */
    public final Boolean adjustToDistance;
    /**
     * Amount [range -200..200].
     */
    public final Double amount;
    /**
     * Base.
     */
    public final Vector2 base;
    /**
     * Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
     */
    public final Long style;
    /**
     * Top.
     */
    public final Vector2 top;

    private CreateFlexibleBendOptions(Builder builder) {
        this.adjustToDistance = builder.adjustToDistance;
        this.amount = builder.amount;
        this.base = builder.base;
        this.style = builder.style;
        this.top = builder.top;
    }

    /**
     * Creates options for `CreateFlexibleBendOptions` with positional values.
     */
    public CreateFlexibleBendOptions() {
        this.adjustToDistance = null;
        this.amount = null;
        this.base = null;
        this.style = null;
        this.top = null;
    }

    /**
     * Creates options for `CreateFlexibleBendOptions` with positional values.
     */
    public CreateFlexibleBendOptions(Double amount) {
        this.adjustToDistance = null;
        this.amount = amount;
        this.base = null;
        this.style = null;
        this.top = null;
    }

    /**
     * Creates options for `CreateFlexibleBendOptions` with positional values.
     */
    public CreateFlexibleBendOptions(Double amount, Long style) {
        this.adjustToDistance = null;
        this.amount = amount;
        this.base = null;
        this.style = style;
        this.top = null;
    }

    /**
     * Creates options for `CreateFlexibleBendOptions` with positional values.
     */
    public CreateFlexibleBendOptions(Double amount, Long style, Boolean adjustToDistance) {
        this.adjustToDistance = adjustToDistance;
        this.amount = amount;
        this.base = null;
        this.style = style;
        this.top = null;
    }

    /**
     * Creates options for `CreateFlexibleBendOptions` with positional values.
     */
    public CreateFlexibleBendOptions(Double amount, Long style, Boolean adjustToDistance, Vector2 top) {
        this.adjustToDistance = adjustToDistance;
        this.amount = amount;
        this.base = null;
        this.style = style;
        this.top = top;
    }

    /**
     * Creates options for `CreateFlexibleBendOptions` with positional values.
     */
    public CreateFlexibleBendOptions(Double amount, Long style, Boolean adjustToDistance, Vector2 top, Vector2 base) {
        this.adjustToDistance = adjustToDistance;
        this.amount = amount;
        this.base = base;
        this.style = style;
        this.top = top;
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
     * Builder for {@link CreateFlexibleBendOptions}.
     */
    public static final class Builder {
        private Boolean adjustToDistance;
        private Double amount;
        private Vector2 base;
        private Long style;
        private Vector2 top;

        /**
         * Adjust To Distance.
         */
        public Builder adjustToDistance(Boolean value) {
            this.adjustToDistance = value;
            return this;
        }

        /**
         * Amount [range -200..200].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Base.
         */
        public Builder base(Vector2 value) {
            this.base = value;
            return this;
        }

        /**
         * Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
         */
        public Builder style(Long value) {
            this.style = value;
            return this;
        }

        /**
         * Top.
         */
        public Builder top(Vector2 value) {
            this.top = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFlexibleBendOptions build() {
            return new CreateFlexibleBendOptions(this);
        }
    }
}
