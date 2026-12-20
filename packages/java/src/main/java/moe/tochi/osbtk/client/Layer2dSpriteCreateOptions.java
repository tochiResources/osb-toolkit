package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Create a 2D sprite or animation on a layer.
 */
public final class Layer2dSpriteCreateOptions {
    /**
     * Whether the sprite composites additively.
     */
    public final Boolean additive;
    /**
     * Optional animation frame delay in milliseconds.
     */
    public final Double frameDelay;
    /**
     * Optional animation frame count.
     */
    public final Integer frames;
    /**
     * Optional animation loop mode.
     */
    public final OsbLoopType loopType;
    /**
     * An optional sprite node name for generator lookups.
     */
    public final String name;
    /**
     * The 2D anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The sprite texture path.
     */
    public final String texturePath;

    private Layer2dSpriteCreateOptions(Builder builder) {
        this.additive = builder.additive;
        this.frameDelay = builder.frameDelay;
        this.frames = builder.frames;
        this.loopType = builder.loopType;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = null;
        this.frameDelay = null;
        this.frames = null;
        this.loopType = null;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = null;
        this.frameDelay = null;
        this.frames = null;
        this.loopType = null;
        this.name = null;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = null;
        this.frameDelay = null;
        this.frames = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.frameDelay = null;
        this.frames = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Double frameDelay) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.frameDelay = frameDelay;
        this.frames = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Double frameDelay, Integer frames) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.loopType = loopType;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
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
     * Builder for {@link Layer2dSpriteCreateOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private Double frameDelay;
        private Integer frames;
        private OsbLoopType loopType;
        private String name;
        private OsbOrigin origin;
        private String texturePath;

        /**
         * Whether the sprite composites additively.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * Optional animation frame delay in milliseconds.
         */
        public Builder frameDelay(Double value) {
            this.frameDelay = value;
            return this;
        }

        /**
         * Optional animation frame count.
         */
        public Builder frames(Integer value) {
            this.frames = value;
            return this;
        }

        /**
         * Optional animation loop mode.
         */
        public Builder loopType(OsbLoopType value) {
            this.loopType = value;
            return this;
        }

        /**
         * An optional sprite node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The 2D anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The sprite texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Layer2dSpriteCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Layer2dSpriteCreateOptions(this);
        }
    }
}
