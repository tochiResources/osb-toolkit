package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Set a 2D line's static configuration and geometry.
 */
public final class Line2dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    public final List<ActiveSpan> activeSpans;
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * The command split threshold for `.osb` export.
     */
    public final Double commandSplitThreshold;
    /**
     * Whether depth-of-field processing is disabled.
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
     * The effects applied to this object and its descendants.
     */
    public final List<Effect> effects;
    /**
     * The line end channel.
     */
    public final Channel2d end;
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The osu! layer assignment.
     */
    public final OsbLayer layer;
    /**
     * Whether level-of-detail processing is disabled.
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
     * A label for debugging.
     */
    public final String name;
    /**
     * The sprite anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The line start channel.
     */
    public final Channel2d start;
    /**
     * The sprite texture path.
     */
    public final String texturePath;
    /**
     * The line thickness channel.
     */
    public final Channel2d thickness;

    private Line2dConfigureOptions(Builder builder) {
        this.activeSpans = builder.activeSpans;
        this.bitmapSize = builder.bitmapSize;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.dofSprites = builder.dofSprites;
        this.effects = builder.effects;
        this.end = builder.end;
        this.exclude = builder.exclude;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.lodSprites = builder.lodSprites;
        this.name = builder.name;
        this.origin = builder.origin;
        this.start = builder.start;
        this.texturePath = builder.texturePath;
        this.thickness = builder.thickness;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions() {
        this.activeSpans = null;
        this.bitmapSize = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.bitmapSize = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = null;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = null;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = null;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = null;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.origin = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OsbOrigin origin) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.origin = origin;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OsbOrigin origin, Channel2d start) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.origin = origin;
        this.start = start;
        this.texturePath = null;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OsbOrigin origin, Channel2d start, String texturePath) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.origin = origin;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = null;
    }

    /**
     * Creates options for `Line2dConfigureOptions` with positional values.
     */
    public Line2dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Channel2d end, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OsbOrigin origin, Channel2d start, String texturePath, Channel2d thickness) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.end = end;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.origin = origin;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = thickness;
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
     * Builder for {@link Line2dConfigureOptions}.
     */
    public static final class Builder {
        private List<ActiveSpan> activeSpans;
        private List<Double> bitmapSize;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private List<DOFSpriteInfo> dofSprites;
        private List<Effect> effects;
        private Channel2d end;
        private Boolean exclude;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private List<LODSpriteInfo> lodSprites;
        private String name;
        private OsbOrigin origin;
        private Channel2d start;
        private String texturePath;
        private Channel2d thickness;

        /**
         * The in/out point pairs the object is active in, replacing the current
         * ones (an empty list clears them): its sprites start and end exactly at
         * each resolved span, one sprite per span, like an After Effects layer.
         * Children inherit them.
         */
        public Builder activeSpans(List<ActiveSpan> value) {
            this.activeSpans = value;
            return this;
        }

        /**
         * The texture size used for scale conversion.
         */
        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        /**
         * The command split threshold for `.osb` export.
         */
        public Builder commandSplitThreshold(Double value) {
            this.commandSplitThreshold = value;
            return this;
        }

        /**
         * Whether depth-of-field processing is disabled.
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
         * The effects applied to this object and its descendants.
         */
        public Builder effects(List<Effect> value) {
            this.effects = value;
            return this;
        }

        /**
         * The line end channel.
         */
        public Builder end(Channel2d value) {
            this.end = value;
            return this;
        }

        /**
         * Whether the object is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The osu! layer assignment.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        /**
         * Whether level-of-detail processing is disabled.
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
         * A label for debugging.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The sprite anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The line start channel.
         */
        public Builder start(Channel2d value) {
            this.start = value;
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
         * The line thickness channel.
         */
        public Builder thickness(Channel2d value) {
            this.thickness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Line2dConfigureOptions build() {
            return new Line2dConfigureOptions(this);
        }
    }
}
