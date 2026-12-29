package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Dual Lens Warp` Distort effect.
 */
public final class CreateDualLensWarpOptions {
    /**
     * Amount 1 [range -400..100].
     */
    public final Double amount1;
    /**
     * Amount 2 [range -400..100].
     */
    public final Double amount2;
    /**
     * Antialiasing (0: Low, 1: Medium, 2: High).
     */
    public final Long antialiasing;
    /**
     * Falloff [range 0.01..10].
     */
    public final Double falloff;
    /**
     * Finer Controls.
     */
    public final Boolean finerControls;
    /**
     * Knot 1.
     */
    public final Vector2 knot1;
    /**
     * Knot 2.
     */
    public final Vector2 knot2;
    /**
     * Tile Edges.
     */
    public final Boolean tileEdges;

    private CreateDualLensWarpOptions(Builder builder) {
        this.amount1 = builder.amount1;
        this.amount2 = builder.amount2;
        this.antialiasing = builder.antialiasing;
        this.falloff = builder.falloff;
        this.finerControls = builder.finerControls;
        this.knot1 = builder.knot1;
        this.knot2 = builder.knot2;
        this.tileEdges = builder.tileEdges;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions() {
        this.amount1 = null;
        this.amount2 = null;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = null;
        this.knot1 = null;
        this.knot2 = null;
        this.tileEdges = null;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls) {
        this.amount1 = null;
        this.amount2 = null;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = null;
        this.knot2 = null;
        this.tileEdges = null;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1) {
        this.amount1 = null;
        this.amount2 = null;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = null;
        this.tileEdges = null;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1, Double amount1) {
        this.amount1 = amount1;
        this.amount2 = null;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = null;
        this.tileEdges = null;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1, Double amount1, Vector2 knot2) {
        this.amount1 = amount1;
        this.amount2 = null;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = knot2;
        this.tileEdges = null;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1, Double amount1, Vector2 knot2, Double amount2) {
        this.amount1 = amount1;
        this.amount2 = amount2;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = knot2;
        this.tileEdges = null;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1, Double amount1, Vector2 knot2, Double amount2, Boolean tileEdges) {
        this.amount1 = amount1;
        this.amount2 = amount2;
        this.antialiasing = null;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = knot2;
        this.tileEdges = tileEdges;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1, Double amount1, Vector2 knot2, Double amount2, Boolean tileEdges, Long antialiasing) {
        this.amount1 = amount1;
        this.amount2 = amount2;
        this.antialiasing = antialiasing;
        this.falloff = null;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = knot2;
        this.tileEdges = tileEdges;
    }

    /**
     * Creates options for `CreateDualLensWarpOptions` with positional values.
     */
    public CreateDualLensWarpOptions(Boolean finerControls, Vector2 knot1, Double amount1, Vector2 knot2, Double amount2, Boolean tileEdges, Long antialiasing, Double falloff) {
        this.amount1 = amount1;
        this.amount2 = amount2;
        this.antialiasing = antialiasing;
        this.falloff = falloff;
        this.finerControls = finerControls;
        this.knot1 = knot1;
        this.knot2 = knot2;
        this.tileEdges = tileEdges;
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
     * Builder for {@link CreateDualLensWarpOptions}.
     */
    public static final class Builder {
        private Double amount1;
        private Double amount2;
        private Long antialiasing;
        private Double falloff;
        private Boolean finerControls;
        private Vector2 knot1;
        private Vector2 knot2;
        private Boolean tileEdges;

        /**
         * Amount 1 [range -400..100].
         */
        public Builder amount1(Double value) {
            this.amount1 = value;
            return this;
        }

        /**
         * Amount 2 [range -400..100].
         */
        public Builder amount2(Double value) {
            this.amount2 = value;
            return this;
        }

        /**
         * Antialiasing (0: Low, 1: Medium, 2: High).
         */
        public Builder antialiasing(Long value) {
            this.antialiasing = value;
            return this;
        }

        /**
         * Falloff [range 0.01..10].
         */
        public Builder falloff(Double value) {
            this.falloff = value;
            return this;
        }

        /**
         * Finer Controls.
         */
        public Builder finerControls(Boolean value) {
            this.finerControls = value;
            return this;
        }

        /**
         * Knot 1.
         */
        public Builder knot1(Vector2 value) {
            this.knot1 = value;
            return this;
        }

        /**
         * Knot 2.
         */
        public Builder knot2(Vector2 value) {
            this.knot2 = value;
            return this;
        }

        /**
         * Tile Edges.
         */
        public Builder tileEdges(Boolean value) {
            this.tileEdges = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDualLensWarpOptions build() {
            return new CreateDualLensWarpOptions(this);
        }
    }
}
