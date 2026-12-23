package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bezier Warp` Distort effect.
 */
public final class CreateBezierWarpOptions {
    /**
     * Bottom Left Tangent.
     */
    public final Vector2 bottomLeftTangent;
    /**
     * Bottom Right Tangent.
     */
    public final Vector2 bottomRightTangent;
    /**
     * Bottom Right Vertex.
     */
    public final Vector2 bottomRightVertex;
    /**
     * Left Bottom Tangent.
     */
    public final Vector2 leftBottomTangent;
    /**
     * Left Bottom Vertex.
     */
    public final Vector2 leftBottomVertex;
    /**
     * Left Top Tangent.
     */
    public final Vector2 leftTopTangent;
    /**
     * Quality [range 1..10].
     */
    public final Double quality;
    /**
     * Right Bottom Tangent.
     */
    public final Vector2 rightBottomTangent;
    /**
     * Right Top Tangent.
     */
    public final Vector2 rightTopTangent;
    /**
     * Right Top Vertex.
     */
    public final Vector2 rightTopVertex;
    /**
     * Top Left Tangent.
     */
    public final Vector2 topLeftTangent;
    /**
     * Top Left Vertex.
     */
    public final Vector2 topLeftVertex;
    /**
     * Top Right Tangent.
     */
    public final Vector2 topRightTangent;

    private CreateBezierWarpOptions(Builder builder) {
        this.bottomLeftTangent = builder.bottomLeftTangent;
        this.bottomRightTangent = builder.bottomRightTangent;
        this.bottomRightVertex = builder.bottomRightVertex;
        this.leftBottomTangent = builder.leftBottomTangent;
        this.leftBottomVertex = builder.leftBottomVertex;
        this.leftTopTangent = builder.leftTopTangent;
        this.quality = builder.quality;
        this.rightBottomTangent = builder.rightBottomTangent;
        this.rightTopTangent = builder.rightTopTangent;
        this.rightTopVertex = builder.rightTopVertex;
        this.topLeftTangent = builder.topLeftTangent;
        this.topLeftVertex = builder.topLeftVertex;
        this.topRightTangent = builder.topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions() {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = null;
        this.rightTopTangent = null;
        this.rightTopVertex = null;
        this.topLeftTangent = null;
        this.topLeftVertex = null;
        this.topRightTangent = null;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = null;
        this.rightTopTangent = null;
        this.rightTopVertex = null;
        this.topLeftTangent = null;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = null;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = null;
        this.rightTopTangent = null;
        this.rightTopVertex = null;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = null;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = null;
        this.rightTopTangent = null;
        this.rightTopVertex = null;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = null;
        this.rightTopTangent = null;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = null;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = null;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = null;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent) {
        this.bottomLeftTangent = null;
        this.bottomRightTangent = bottomRightTangent;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent, Vector2 bottomLeftTangent) {
        this.bottomLeftTangent = bottomLeftTangent;
        this.bottomRightTangent = bottomRightTangent;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = null;
        this.leftBottomVertex = null;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent, Vector2 bottomLeftTangent, Vector2 leftBottomVertex) {
        this.bottomLeftTangent = bottomLeftTangent;
        this.bottomRightTangent = bottomRightTangent;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = null;
        this.leftBottomVertex = leftBottomVertex;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent, Vector2 bottomLeftTangent, Vector2 leftBottomVertex, Vector2 leftBottomTangent) {
        this.bottomLeftTangent = bottomLeftTangent;
        this.bottomRightTangent = bottomRightTangent;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = leftBottomTangent;
        this.leftBottomVertex = leftBottomVertex;
        this.leftTopTangent = null;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent, Vector2 bottomLeftTangent, Vector2 leftBottomVertex, Vector2 leftBottomTangent, Vector2 leftTopTangent) {
        this.bottomLeftTangent = bottomLeftTangent;
        this.bottomRightTangent = bottomRightTangent;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = leftBottomTangent;
        this.leftBottomVertex = leftBottomVertex;
        this.leftTopTangent = leftTopTangent;
        this.quality = null;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
    }

    /**
     * Creates options for `CreateBezierWarpOptions` with positional values.
     */
    public CreateBezierWarpOptions(Vector2 topLeftVertex, Vector2 topLeftTangent, Vector2 topRightTangent, Vector2 rightTopVertex, Vector2 rightTopTangent, Vector2 rightBottomTangent, Vector2 bottomRightVertex, Vector2 bottomRightTangent, Vector2 bottomLeftTangent, Vector2 leftBottomVertex, Vector2 leftBottomTangent, Vector2 leftTopTangent, Double quality) {
        this.bottomLeftTangent = bottomLeftTangent;
        this.bottomRightTangent = bottomRightTangent;
        this.bottomRightVertex = bottomRightVertex;
        this.leftBottomTangent = leftBottomTangent;
        this.leftBottomVertex = leftBottomVertex;
        this.leftTopTangent = leftTopTangent;
        this.quality = quality;
        this.rightBottomTangent = rightBottomTangent;
        this.rightTopTangent = rightTopTangent;
        this.rightTopVertex = rightTopVertex;
        this.topLeftTangent = topLeftTangent;
        this.topLeftVertex = topLeftVertex;
        this.topRightTangent = topRightTangent;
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
     * Builder for {@link CreateBezierWarpOptions}.
     */
    public static final class Builder {
        private Vector2 bottomLeftTangent;
        private Vector2 bottomRightTangent;
        private Vector2 bottomRightVertex;
        private Vector2 leftBottomTangent;
        private Vector2 leftBottomVertex;
        private Vector2 leftTopTangent;
        private Double quality;
        private Vector2 rightBottomTangent;
        private Vector2 rightTopTangent;
        private Vector2 rightTopVertex;
        private Vector2 topLeftTangent;
        private Vector2 topLeftVertex;
        private Vector2 topRightTangent;

        /**
         * Bottom Left Tangent.
         */
        public Builder bottomLeftTangent(Vector2 value) {
            this.bottomLeftTangent = value;
            return this;
        }

        /**
         * Bottom Right Tangent.
         */
        public Builder bottomRightTangent(Vector2 value) {
            this.bottomRightTangent = value;
            return this;
        }

        /**
         * Bottom Right Vertex.
         */
        public Builder bottomRightVertex(Vector2 value) {
            this.bottomRightVertex = value;
            return this;
        }

        /**
         * Left Bottom Tangent.
         */
        public Builder leftBottomTangent(Vector2 value) {
            this.leftBottomTangent = value;
            return this;
        }

        /**
         * Left Bottom Vertex.
         */
        public Builder leftBottomVertex(Vector2 value) {
            this.leftBottomVertex = value;
            return this;
        }

        /**
         * Left Top Tangent.
         */
        public Builder leftTopTangent(Vector2 value) {
            this.leftTopTangent = value;
            return this;
        }

        /**
         * Quality [range 1..10].
         */
        public Builder quality(Double value) {
            this.quality = value;
            return this;
        }

        /**
         * Right Bottom Tangent.
         */
        public Builder rightBottomTangent(Vector2 value) {
            this.rightBottomTangent = value;
            return this;
        }

        /**
         * Right Top Tangent.
         */
        public Builder rightTopTangent(Vector2 value) {
            this.rightTopTangent = value;
            return this;
        }

        /**
         * Right Top Vertex.
         */
        public Builder rightTopVertex(Vector2 value) {
            this.rightTopVertex = value;
            return this;
        }

        /**
         * Top Left Tangent.
         */
        public Builder topLeftTangent(Vector2 value) {
            this.topLeftTangent = value;
            return this;
        }

        /**
         * Top Left Vertex.
         */
        public Builder topLeftVertex(Vector2 value) {
            this.topLeftVertex = value;
            return this;
        }

        /**
         * Top Right Tangent.
         */
        public Builder topRightTangent(Vector2 value) {
            this.topRightTangent = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBezierWarpOptions build() {
            return new CreateBezierWarpOptions(this);
        }
    }
}
