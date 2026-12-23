package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Offset` Distort effect.
 */
public final class CreateOffsetOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Shift Center To.
     */
    public final Vector2 shift;

    private CreateOffsetOptions(Builder builder) {
        this.blend = builder.blend;
        this.shift = builder.shift;
    }

    /**
     * Creates options for `CreateOffsetOptions` with positional values.
     */
    public CreateOffsetOptions() {
        this.blend = null;
        this.shift = null;
    }

    /**
     * Creates options for `CreateOffsetOptions` with positional values.
     */
    public CreateOffsetOptions(Vector2 shift) {
        this.blend = null;
        this.shift = shift;
    }

    /**
     * Creates options for `CreateOffsetOptions` with positional values.
     */
    public CreateOffsetOptions(Vector2 shift, Double blend) {
        this.blend = blend;
        this.shift = shift;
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
     * Builder for {@link CreateOffsetOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Vector2 shift;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Shift Center To.
         */
        public Builder shift(Vector2 value) {
            this.shift = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOffsetOptions build() {
            return new CreateOffsetOptions(this);
        }
    }
}
