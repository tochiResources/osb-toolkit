package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Hexagonal Tiles` Stylize effect.
 */
public final class CreateHexagonalTilesOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Lock Center Tile.
     */
    public final Boolean lockCenterTile;
    /**
     * Radius [range 1..4000].
     */
    public final Double radius;
    /**
     * Render (0: Normal, 1: Mirrored, 2: Rotated).
     */
    public final Long render;
    /**
     * Rotate.
     */
    public final Double rotate;
    /**
     * Smearing [range 0..100].
     */
    public final Double smearing;

    private CreateHexagonalTilesOptions(Builder builder) {
        this.center = builder.center;
        this.lockCenterTile = builder.lockCenterTile;
        this.radius = builder.radius;
        this.render = builder.render;
        this.rotate = builder.rotate;
        this.smearing = builder.smearing;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions() {
        this.center = null;
        this.lockCenterTile = null;
        this.radius = null;
        this.render = null;
        this.rotate = null;
        this.smearing = null;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions(Long render) {
        this.center = null;
        this.lockCenterTile = null;
        this.radius = null;
        this.render = render;
        this.rotate = null;
        this.smearing = null;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions(Long render, Double radius) {
        this.center = null;
        this.lockCenterTile = null;
        this.radius = radius;
        this.render = render;
        this.rotate = null;
        this.smearing = null;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions(Long render, Double radius, Vector2 center) {
        this.center = center;
        this.lockCenterTile = null;
        this.radius = radius;
        this.render = render;
        this.rotate = null;
        this.smearing = null;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions(Long render, Double radius, Vector2 center, Boolean lockCenterTile) {
        this.center = center;
        this.lockCenterTile = lockCenterTile;
        this.radius = radius;
        this.render = render;
        this.rotate = null;
        this.smearing = null;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions(Long render, Double radius, Vector2 center, Boolean lockCenterTile, Double rotate) {
        this.center = center;
        this.lockCenterTile = lockCenterTile;
        this.radius = radius;
        this.render = render;
        this.rotate = rotate;
        this.smearing = null;
    }

    /**
     * Creates options for `CreateHexagonalTilesOptions` with positional values.
     */
    public CreateHexagonalTilesOptions(Long render, Double radius, Vector2 center, Boolean lockCenterTile, Double rotate, Double smearing) {
        this.center = center;
        this.lockCenterTile = lockCenterTile;
        this.radius = radius;
        this.render = render;
        this.rotate = rotate;
        this.smearing = smearing;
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
     * Builder for {@link CreateHexagonalTilesOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Boolean lockCenterTile;
        private Double radius;
        private Long render;
        private Double rotate;
        private Double smearing;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Lock Center Tile.
         */
        public Builder lockCenterTile(Boolean value) {
            this.lockCenterTile = value;
            return this;
        }

        /**
         * Radius [range 1..4000].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Render (0: Normal, 1: Mirrored, 2: Rotated).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * Rotate.
         */
        public Builder rotate(Double value) {
            this.rotate = value;
            return this;
        }

        /**
         * Smearing [range 0..100].
         */
        public Builder smearing(Double value) {
            this.smearing = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateHexagonalTilesOptions build() {
            return new CreateHexagonalTilesOptions(this);
        }
    }
}
