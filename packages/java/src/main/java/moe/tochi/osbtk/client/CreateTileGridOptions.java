package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Tile Grid` Distort effect.
 */
public final class CreateTileGridOptions {
    /**
     * Cut Tiles.
     */
    public final Boolean cutTiles;
    /**
     * Horizontal Scale [range 1..1000].
     */
    public final Double horizontalScale;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Tile Size [range 0.5..100].
     */
    public final Double tileSize;
    /**
     * Vertical Scale [range 1..1000].
     */
    public final Double verticalScale;

    private CreateTileGridOptions(Builder builder) {
        this.cutTiles = builder.cutTiles;
        this.horizontalScale = builder.horizontalScale;
        this.rotation = builder.rotation;
        this.tileSize = builder.tileSize;
        this.verticalScale = builder.verticalScale;
    }

    /**
     * Creates options for `CreateTileGridOptions` with positional values.
     */
    public CreateTileGridOptions() {
        this.cutTiles = null;
        this.horizontalScale = null;
        this.rotation = null;
        this.tileSize = null;
        this.verticalScale = null;
    }

    /**
     * Creates options for `CreateTileGridOptions` with positional values.
     */
    public CreateTileGridOptions(Double horizontalScale) {
        this.cutTiles = null;
        this.horizontalScale = horizontalScale;
        this.rotation = null;
        this.tileSize = null;
        this.verticalScale = null;
    }

    /**
     * Creates options for `CreateTileGridOptions` with positional values.
     */
    public CreateTileGridOptions(Double horizontalScale, Double verticalScale) {
        this.cutTiles = null;
        this.horizontalScale = horizontalScale;
        this.rotation = null;
        this.tileSize = null;
        this.verticalScale = verticalScale;
    }

    /**
     * Creates options for `CreateTileGridOptions` with positional values.
     */
    public CreateTileGridOptions(Double horizontalScale, Double verticalScale, Double tileSize) {
        this.cutTiles = null;
        this.horizontalScale = horizontalScale;
        this.rotation = null;
        this.tileSize = tileSize;
        this.verticalScale = verticalScale;
    }

    /**
     * Creates options for `CreateTileGridOptions` with positional values.
     */
    public CreateTileGridOptions(Double horizontalScale, Double verticalScale, Double tileSize, Double rotation) {
        this.cutTiles = null;
        this.horizontalScale = horizontalScale;
        this.rotation = rotation;
        this.tileSize = tileSize;
        this.verticalScale = verticalScale;
    }

    /**
     * Creates options for `CreateTileGridOptions` with positional values.
     */
    public CreateTileGridOptions(Double horizontalScale, Double verticalScale, Double tileSize, Double rotation, Boolean cutTiles) {
        this.cutTiles = cutTiles;
        this.horizontalScale = horizontalScale;
        this.rotation = rotation;
        this.tileSize = tileSize;
        this.verticalScale = verticalScale;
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
     * Builder for {@link CreateTileGridOptions}.
     */
    public static final class Builder {
        private Boolean cutTiles;
        private Double horizontalScale;
        private Double rotation;
        private Double tileSize;
        private Double verticalScale;

        /**
         * Cut Tiles.
         */
        public Builder cutTiles(Boolean value) {
            this.cutTiles = value;
            return this;
        }

        /**
         * Horizontal Scale [range 1..1000].
         */
        public Builder horizontalScale(Double value) {
            this.horizontalScale = value;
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
         * Tile Size [range 0.5..100].
         */
        public Builder tileSize(Double value) {
            this.tileSize = value;
            return this;
        }

        /**
         * Vertical Scale [range 1..1000].
         */
        public Builder verticalScale(Double value) {
            this.verticalScale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTileGridOptions build() {
            return new CreateTileGridOptions(this);
        }
    }
}
