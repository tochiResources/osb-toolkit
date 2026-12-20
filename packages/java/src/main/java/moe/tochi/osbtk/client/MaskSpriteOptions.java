package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Mask;
import moe.tochi.osbtk.model.MaskOptions;
import moe.tochi.osbtk.model.StoryboardSprite;
import java.util.List;
import java.util.Map;

/**
 * `Mask.sprite`.
 */
public final class MaskSpriteOptions {
    /**
     * The mask.
     */
    public final Mask mask;
    /**
     * The masking options.
     */
    public final MaskOptions options;
    /**
     * The sprite to mask.
     */
    public final StoryboardSprite sprite;

    private MaskSpriteOptions(Builder builder) {
        this.mask = builder.mask;
        this.options = builder.options;
        this.sprite = builder.sprite;
    }

    /**
     * Creates options for `MaskSpriteOptions` with positional values.
     */
    public MaskSpriteOptions(StoryboardSprite sprite, Mask mask) {
        java.util.Objects.requireNonNull(sprite, "sprite");
        java.util.Objects.requireNonNull(mask, "mask");
        this.mask = mask;
        this.options = null;
        this.sprite = sprite;
    }

    /**
     * Creates options for `MaskSpriteOptions` with positional values.
     */
    public MaskSpriteOptions(StoryboardSprite sprite, Mask mask, MaskOptions options) {
        java.util.Objects.requireNonNull(sprite, "sprite");
        java.util.Objects.requireNonNull(mask, "mask");
        this.mask = mask;
        this.options = options;
        this.sprite = sprite;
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
     * Builder for {@link MaskSpriteOptions}.
     */
    public static final class Builder {
        private Mask mask;
        private MaskOptions options;
        private StoryboardSprite sprite;

        /**
         * The mask.
         */
        public Builder mask(Mask value) {
            this.mask = value;
            return this;
        }

        /**
         * The masking options.
         */
        public Builder options(MaskOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The sprite to mask.
         */
        public Builder sprite(StoryboardSprite value) {
            this.sprite = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MaskSpriteOptions build() {
            java.util.Objects.requireNonNull(mask, "mask");
            java.util.Objects.requireNonNull(sprite, "sprite");
            return new MaskSpriteOptions(this);
        }
    }
}
