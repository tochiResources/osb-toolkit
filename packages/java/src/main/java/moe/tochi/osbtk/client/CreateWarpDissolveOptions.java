package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Warp Dissolve` Transition effect.
 */
public final class CreateWarpDissolveOptions {
    /**
     * Blend Span [range 0..100].
     */
    public final Double blendSpan;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Layer to Reveal.
     */
    public final Integer layerToReveal;
    /**
     * Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).
     */
    public final Long reactor;
    /**
     * Reactor Layer.
     */
    public final Integer reactorLayer;
    /**
     * Smoothness [range 0..200].
     */
    public final Double smoothness;
    /**
     * Warp Amount [range -1000..1000].
     */
    public final Double warpAmount;
    /**
     * Warp Direction (0: Joint, 1: Opposing, 2: Twisting).
     */
    public final Long warpDirection;

    private CreateWarpDissolveOptions(Builder builder) {
        this.blendSpan = builder.blendSpan;
        this.completion = builder.completion;
        this.layerToReveal = builder.layerToReveal;
        this.reactor = builder.reactor;
        this.reactorLayer = builder.reactorLayer;
        this.smoothness = builder.smoothness;
        this.warpAmount = builder.warpAmount;
        this.warpDirection = builder.warpDirection;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions() {
        this.blendSpan = null;
        this.completion = null;
        this.layerToReveal = null;
        this.reactor = null;
        this.reactorLayer = null;
        this.smoothness = null;
        this.warpAmount = null;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = null;
        this.reactor = null;
        this.reactorLayer = null;
        this.smoothness = null;
        this.warpAmount = null;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = null;
        this.reactorLayer = null;
        this.smoothness = null;
        this.warpAmount = null;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal, Integer reactorLayer) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = null;
        this.reactorLayer = reactorLayer;
        this.smoothness = null;
        this.warpAmount = null;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal, Integer reactorLayer, Long reactor) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = reactor;
        this.reactorLayer = reactorLayer;
        this.smoothness = null;
        this.warpAmount = null;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal, Integer reactorLayer, Long reactor, Double smoothness) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = reactor;
        this.reactorLayer = reactorLayer;
        this.smoothness = smoothness;
        this.warpAmount = null;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal, Integer reactorLayer, Long reactor, Double smoothness, Double warpAmount) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = reactor;
        this.reactorLayer = reactorLayer;
        this.smoothness = smoothness;
        this.warpAmount = warpAmount;
        this.warpDirection = null;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal, Integer reactorLayer, Long reactor, Double smoothness, Double warpAmount, Long warpDirection) {
        this.blendSpan = null;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = reactor;
        this.reactorLayer = reactorLayer;
        this.smoothness = smoothness;
        this.warpAmount = warpAmount;
        this.warpDirection = warpDirection;
    }

    /**
     * Creates options for `CreateWarpDissolveOptions` with positional values.
     */
    public CreateWarpDissolveOptions(Double completion, Integer layerToReveal, Integer reactorLayer, Long reactor, Double smoothness, Double warpAmount, Long warpDirection, Double blendSpan) {
        this.blendSpan = blendSpan;
        this.completion = completion;
        this.layerToReveal = layerToReveal;
        this.reactor = reactor;
        this.reactorLayer = reactorLayer;
        this.smoothness = smoothness;
        this.warpAmount = warpAmount;
        this.warpDirection = warpDirection;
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
     * Builder for {@link CreateWarpDissolveOptions}.
     */
    public static final class Builder {
        private Double blendSpan;
        private Double completion;
        private Integer layerToReveal;
        private Long reactor;
        private Integer reactorLayer;
        private Double smoothness;
        private Double warpAmount;
        private Long warpDirection;

        /**
         * Blend Span [range 0..100].
         */
        public Builder blendSpan(Double value) {
            this.blendSpan = value;
            return this;
        }

        /**
         * Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Layer to Reveal.
         */
        public Builder layerToReveal(Integer value) {
            this.layerToReveal = value;
            return this;
        }

        /**
         * Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).
         */
        public Builder reactor(Long value) {
            this.reactor = value;
            return this;
        }

        /**
         * Reactor Layer.
         */
        public Builder reactorLayer(Integer value) {
            this.reactorLayer = value;
            return this;
        }

        /**
         * Smoothness [range 0..200].
         */
        public Builder smoothness(Double value) {
            this.smoothness = value;
            return this;
        }

        /**
         * Warp Amount [range -1000..1000].
         */
        public Builder warpAmount(Double value) {
            this.warpAmount = value;
            return this;
        }

        /**
         * Warp Direction (0: Joint, 1: Opposing, 2: Twisting).
         */
        public Builder warpDirection(Long value) {
            this.warpDirection = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWarpDissolveOptions build() {
            return new CreateWarpDissolveOptions(this);
        }
    }
}
