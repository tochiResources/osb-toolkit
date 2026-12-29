package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Texturize` Stylize effect.
 */
public final class CreateTexturizeOptions {
    /**
     * Light Direction.
     */
    public final Double lightDirection;
    /**
     * Texture Contrast [range 0..2].
     */
    public final Double textureContrast;
    /**
     * Texture Layer.
     */
    public final Integer textureLayer;
    /**
     * Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).
     */
    public final Long texturePlacement;

    private CreateTexturizeOptions(Builder builder) {
        this.lightDirection = builder.lightDirection;
        this.textureContrast = builder.textureContrast;
        this.textureLayer = builder.textureLayer;
        this.texturePlacement = builder.texturePlacement;
    }

    /**
     * Creates options for `CreateTexturizeOptions` with positional values.
     */
    public CreateTexturizeOptions() {
        this.lightDirection = null;
        this.textureContrast = null;
        this.textureLayer = null;
        this.texturePlacement = null;
    }

    /**
     * Creates options for `CreateTexturizeOptions` with positional values.
     */
    public CreateTexturizeOptions(Integer textureLayer) {
        this.lightDirection = null;
        this.textureContrast = null;
        this.textureLayer = textureLayer;
        this.texturePlacement = null;
    }

    /**
     * Creates options for `CreateTexturizeOptions` with positional values.
     */
    public CreateTexturizeOptions(Integer textureLayer, Double lightDirection) {
        this.lightDirection = lightDirection;
        this.textureContrast = null;
        this.textureLayer = textureLayer;
        this.texturePlacement = null;
    }

    /**
     * Creates options for `CreateTexturizeOptions` with positional values.
     */
    public CreateTexturizeOptions(Integer textureLayer, Double lightDirection, Double textureContrast) {
        this.lightDirection = lightDirection;
        this.textureContrast = textureContrast;
        this.textureLayer = textureLayer;
        this.texturePlacement = null;
    }

    /**
     * Creates options for `CreateTexturizeOptions` with positional values.
     */
    public CreateTexturizeOptions(Integer textureLayer, Double lightDirection, Double textureContrast, Long texturePlacement) {
        this.lightDirection = lightDirection;
        this.textureContrast = textureContrast;
        this.textureLayer = textureLayer;
        this.texturePlacement = texturePlacement;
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
     * Builder for {@link CreateTexturizeOptions}.
     */
    public static final class Builder {
        private Double lightDirection;
        private Double textureContrast;
        private Integer textureLayer;
        private Long texturePlacement;

        /**
         * Light Direction.
         */
        public Builder lightDirection(Double value) {
            this.lightDirection = value;
            return this;
        }

        /**
         * Texture Contrast [range 0..2].
         */
        public Builder textureContrast(Double value) {
            this.textureContrast = value;
            return this;
        }

        /**
         * Texture Layer.
         */
        public Builder textureLayer(Integer value) {
            this.textureLayer = value;
            return this;
        }

        /**
         * Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).
         */
        public Builder texturePlacement(Long value) {
            this.texturePlacement = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTexturizeOptions build() {
            return new CreateTexturizeOptions(this);
        }
    }
}
