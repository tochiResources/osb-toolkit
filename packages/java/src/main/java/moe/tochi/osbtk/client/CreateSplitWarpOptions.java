package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Split Warp` Distort effect.
 */
public final class CreateSplitWarpOptions {
    /**
     * Point A.
     */
    public final Vector2 pointA;
    /**
     * Point B.
     */
    public final Vector2 pointB;
    /**
     * Split [range 0..1000].
     */
    public final Double split;

    private CreateSplitWarpOptions(Builder builder) {
        this.pointA = builder.pointA;
        this.pointB = builder.pointB;
        this.split = builder.split;
    }

    /**
     * Creates options for `CreateSplitWarpOptions` with positional values.
     */
    public CreateSplitWarpOptions() {
        this.pointA = null;
        this.pointB = null;
        this.split = null;
    }

    /**
     * Creates options for `CreateSplitWarpOptions` with positional values.
     */
    public CreateSplitWarpOptions(Vector2 pointA) {
        this.pointA = pointA;
        this.pointB = null;
        this.split = null;
    }

    /**
     * Creates options for `CreateSplitWarpOptions` with positional values.
     */
    public CreateSplitWarpOptions(Vector2 pointA, Vector2 pointB) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.split = null;
    }

    /**
     * Creates options for `CreateSplitWarpOptions` with positional values.
     */
    public CreateSplitWarpOptions(Vector2 pointA, Vector2 pointB, Double split) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.split = split;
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
     * Builder for {@link CreateSplitWarpOptions}.
     */
    public static final class Builder {
        private Vector2 pointA;
        private Vector2 pointB;
        private Double split;

        /**
         * Point A.
         */
        public Builder pointA(Vector2 value) {
            this.pointA = value;
            return this;
        }

        /**
         * Point B.
         */
        public Builder pointB(Vector2 value) {
            this.pointB = value;
            return this;
        }

        /**
         * Split [range 0..1000].
         */
        public Builder split(Double value) {
            this.split = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSplitWarpOptions build() {
            return new CreateSplitWarpOptions(this);
        }
    }
}
