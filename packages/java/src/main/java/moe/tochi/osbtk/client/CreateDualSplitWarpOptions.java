package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Dual Split Warp` Distort effect.
 */
public final class CreateDualSplitWarpOptions {
    /**
     * Point A.
     */
    public final Vector2 pointA;
    /**
     * Point B.
     */
    public final Vector2 pointB;
    /**
     * Split 1 [range 0..1000].
     */
    public final Double split1;
    /**
     * Split 2 [range 0..1000].
     */
    public final Double split2;

    private CreateDualSplitWarpOptions(Builder builder) {
        this.pointA = builder.pointA;
        this.pointB = builder.pointB;
        this.split1 = builder.split1;
        this.split2 = builder.split2;
    }

    /**
     * Creates options for `CreateDualSplitWarpOptions` with positional values.
     */
    public CreateDualSplitWarpOptions() {
        this.pointA = null;
        this.pointB = null;
        this.split1 = null;
        this.split2 = null;
    }

    /**
     * Creates options for `CreateDualSplitWarpOptions` with positional values.
     */
    public CreateDualSplitWarpOptions(Vector2 pointA) {
        this.pointA = pointA;
        this.pointB = null;
        this.split1 = null;
        this.split2 = null;
    }

    /**
     * Creates options for `CreateDualSplitWarpOptions` with positional values.
     */
    public CreateDualSplitWarpOptions(Vector2 pointA, Vector2 pointB) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.split1 = null;
        this.split2 = null;
    }

    /**
     * Creates options for `CreateDualSplitWarpOptions` with positional values.
     */
    public CreateDualSplitWarpOptions(Vector2 pointA, Vector2 pointB, Double split1) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.split1 = split1;
        this.split2 = null;
    }

    /**
     * Creates options for `CreateDualSplitWarpOptions` with positional values.
     */
    public CreateDualSplitWarpOptions(Vector2 pointA, Vector2 pointB, Double split1, Double split2) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.split1 = split1;
        this.split2 = split2;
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
     * Builder for {@link CreateDualSplitWarpOptions}.
     */
    public static final class Builder {
        private Vector2 pointA;
        private Vector2 pointB;
        private Double split1;
        private Double split2;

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
         * Split 1 [range 0..1000].
         */
        public Builder split1(Double value) {
            this.split1 = value;
            return this;
        }

        /**
         * Split 2 [range 0..1000].
         */
        public Builder split2(Double value) {
            this.split2 = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDualSplitWarpOptions build() {
            return new CreateDualSplitWarpOptions(this);
        }
    }
}
