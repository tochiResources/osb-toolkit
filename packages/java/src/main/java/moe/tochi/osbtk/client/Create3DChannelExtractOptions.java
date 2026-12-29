package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `3D Channel Extract` 3D Channel effect.
 */
public final class Create3DChannelExtractOptions {
    /**
     * Anti-alias.
     */
    public final Boolean antialias;
    /**
     * Black Point [range -1000000..1000000].
     */
    public final Double blackPoint;
    /**
     * 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
     */
    public final Long channel;
    /**
     * Clamp Output.
     */
    public final Boolean clampOutput;
    /**
     * Invert Depth Map.
     */
    public final Boolean invertDepthMap;
    /**
     * White Point [range -1000000..1000000].
     */
    public final Double whitePoint;

    private Create3DChannelExtractOptions(Builder builder) {
        this.antialias = builder.antialias;
        this.blackPoint = builder.blackPoint;
        this.channel = builder.channel;
        this.clampOutput = builder.clampOutput;
        this.invertDepthMap = builder.invertDepthMap;
        this.whitePoint = builder.whitePoint;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions() {
        this.antialias = null;
        this.blackPoint = null;
        this.channel = null;
        this.clampOutput = null;
        this.invertDepthMap = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions(Long channel) {
        this.antialias = null;
        this.blackPoint = null;
        this.channel = channel;
        this.clampOutput = null;
        this.invertDepthMap = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions(Long channel, Double blackPoint) {
        this.antialias = null;
        this.blackPoint = blackPoint;
        this.channel = channel;
        this.clampOutput = null;
        this.invertDepthMap = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions(Long channel, Double blackPoint, Double whitePoint) {
        this.antialias = null;
        this.blackPoint = blackPoint;
        this.channel = channel;
        this.clampOutput = null;
        this.invertDepthMap = null;
        this.whitePoint = whitePoint;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions(Long channel, Double blackPoint, Double whitePoint, Boolean clampOutput) {
        this.antialias = null;
        this.blackPoint = blackPoint;
        this.channel = channel;
        this.clampOutput = clampOutput;
        this.invertDepthMap = null;
        this.whitePoint = whitePoint;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions(Long channel, Double blackPoint, Double whitePoint, Boolean clampOutput, Boolean invertDepthMap) {
        this.antialias = null;
        this.blackPoint = blackPoint;
        this.channel = channel;
        this.clampOutput = clampOutput;
        this.invertDepthMap = invertDepthMap;
        this.whitePoint = whitePoint;
    }

    /**
     * Creates options for `Create3DChannelExtractOptions` with positional values.
     */
    public Create3DChannelExtractOptions(Long channel, Double blackPoint, Double whitePoint, Boolean clampOutput, Boolean invertDepthMap, Boolean antialias) {
        this.antialias = antialias;
        this.blackPoint = blackPoint;
        this.channel = channel;
        this.clampOutput = clampOutput;
        this.invertDepthMap = invertDepthMap;
        this.whitePoint = whitePoint;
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
     * Builder for {@link Create3DChannelExtractOptions}.
     */
    public static final class Builder {
        private Boolean antialias;
        private Double blackPoint;
        private Long channel;
        private Boolean clampOutput;
        private Boolean invertDepthMap;
        private Double whitePoint;

        /**
         * Anti-alias.
         */
        public Builder antialias(Boolean value) {
            this.antialias = value;
            return this;
        }

        /**
         * Black Point [range -1000000..1000000].
         */
        public Builder blackPoint(Double value) {
            this.blackPoint = value;
            return this;
        }

        /**
         * 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
         */
        public Builder channel(Long value) {
            this.channel = value;
            return this;
        }

        /**
         * Clamp Output.
         */
        public Builder clampOutput(Boolean value) {
            this.clampOutput = value;
            return this;
        }

        /**
         * Invert Depth Map.
         */
        public Builder invertDepthMap(Boolean value) {
            this.invertDepthMap = value;
            return this;
        }

        /**
         * White Point [range -1000000..1000000].
         */
        public Builder whitePoint(Double value) {
            this.whitePoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Create3DChannelExtractOptions build() {
            return new Create3DChannelExtractOptions(this);
        }
    }
}
