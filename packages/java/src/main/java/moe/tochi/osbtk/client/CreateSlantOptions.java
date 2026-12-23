package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Slant` Distort effect.
 */
public final class CreateSlantOptions {
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Floor.
     */
    public final Vector2 floor;
    /**
     * Height [range -1000..1000].
     */
    public final Double height;
    /**
     * Set Color.
     */
    public final Boolean setColor;
    /**
     * Slant [range -1000..1000].
     */
    public final Double slant;
    /**
     * Stretching.
     */
    public final Boolean stretching;

    private CreateSlantOptions(Builder builder) {
        this.color = builder.color;
        this.floor = builder.floor;
        this.height = builder.height;
        this.setColor = builder.setColor;
        this.slant = builder.slant;
        this.stretching = builder.stretching;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions() {
        this.color = null;
        this.floor = null;
        this.height = null;
        this.setColor = null;
        this.slant = null;
        this.stretching = null;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions(Double slant) {
        this.color = null;
        this.floor = null;
        this.height = null;
        this.setColor = null;
        this.slant = slant;
        this.stretching = null;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions(Double slant, Boolean stretching) {
        this.color = null;
        this.floor = null;
        this.height = null;
        this.setColor = null;
        this.slant = slant;
        this.stretching = stretching;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions(Double slant, Boolean stretching, Double height) {
        this.color = null;
        this.floor = null;
        this.height = height;
        this.setColor = null;
        this.slant = slant;
        this.stretching = stretching;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions(Double slant, Boolean stretching, Double height, Vector2 floor) {
        this.color = null;
        this.floor = floor;
        this.height = height;
        this.setColor = null;
        this.slant = slant;
        this.stretching = stretching;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions(Double slant, Boolean stretching, Double height, Vector2 floor, Boolean setColor) {
        this.color = null;
        this.floor = floor;
        this.height = height;
        this.setColor = setColor;
        this.slant = slant;
        this.stretching = stretching;
    }

    /**
     * Creates options for `CreateSlantOptions` with positional values.
     */
    public CreateSlantOptions(Double slant, Boolean stretching, Double height, Vector2 floor, Boolean setColor, Color4 color) {
        this.color = color;
        this.floor = floor;
        this.height = height;
        this.setColor = setColor;
        this.slant = slant;
        this.stretching = stretching;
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
     * Builder for {@link CreateSlantOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Vector2 floor;
        private Double height;
        private Boolean setColor;
        private Double slant;
        private Boolean stretching;

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Floor.
         */
        public Builder floor(Vector2 value) {
            this.floor = value;
            return this;
        }

        /**
         * Height [range -1000..1000].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Set Color.
         */
        public Builder setColor(Boolean value) {
            this.setColor = value;
            return this;
        }

        /**
         * Slant [range -1000..1000].
         */
        public Builder slant(Double value) {
            this.slant = value;
            return this;
        }

        /**
         * Stretching.
         */
        public Builder stretching(Boolean value) {
            this.stretching = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSlantOptions build() {
            return new CreateSlantOptions(this);
        }
    }
}
