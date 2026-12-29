package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.LODSpriteInfo;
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
     * Whether depth-of-field fallbacks are disabled.
     */
    public final Boolean dofDisabled;
    /**
     * The active depth-of-field level.
     */
    public final Integer dofLevel;
    /**
     * Depth-of-field fallback textures.
     */
    public final List<DOFSpriteInfo> dofSprites;
    /**
     * Optional animation frame delay in milliseconds.
     */
    public final Double frameDelay;
    /**
     * Optional animation frame count.
     */
    public final Integer frames;
    /**
     * Whether level-of-detail fallbacks are disabled.
     */
    public final Boolean lodDisabled;
    /**
     * The active level-of-detail level.
     */
    public final Integer lodLevel;
    /**
     * Level-of-detail fallback textures.
     */
    public final List<LODSpriteInfo> lodSprites;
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
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.dofSprites = builder.dofSprites;
        this.frameDelay = builder.frameDelay;
        this.frames = builder.frames;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.lodSprites = builder.lodSprites;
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
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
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
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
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
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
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
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.dofSprites = null;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = null;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = null;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double frameDelay) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = frameDelay;
        this.frames = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double frameDelay, Integer frames) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double frameDelay, Integer frames, Boolean lodDisabled) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double frameDelay, Integer frames, Boolean lodDisabled, Integer lodLevel) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = null;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double frameDelay, Integer frames, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.loopType = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dSpriteCreateOptions` with positional values.
     */
    public Layer2dSpriteCreateOptions(String texturePath, OsbOrigin origin, String name, Boolean additive, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double frameDelay, Integer frames, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, OsbLoopType loopType) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.additive = additive;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.frameDelay = frameDelay;
        this.frames = frames;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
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
        private Boolean dofDisabled;
        private Integer dofLevel;
        private List<DOFSpriteInfo> dofSprites;
        private Double frameDelay;
        private Integer frames;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private List<LODSpriteInfo> lodSprites;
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
         * Whether depth-of-field fallbacks are disabled.
         */
        public Builder dofDisabled(Boolean value) {
            this.dofDisabled = value;
            return this;
        }

        /**
         * The active depth-of-field level.
         */
        public Builder dofLevel(Integer value) {
            this.dofLevel = value;
            return this;
        }

        /**
         * Depth-of-field fallback textures.
         */
        public Builder dofSprites(List<DOFSpriteInfo> value) {
            this.dofSprites = value;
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
         * Whether level-of-detail fallbacks are disabled.
         */
        public Builder lodDisabled(Boolean value) {
            this.lodDisabled = value;
            return this;
        }

        /**
         * The active level-of-detail level.
         */
        public Builder lodLevel(Integer value) {
            this.lodLevel = value;
            return this;
        }

        /**
         * Level-of-detail fallback textures.
         */
        public Builder lodSprites(List<LODSpriteInfo> value) {
            this.lodSprites = value;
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
