package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Mask;
import moe.tochi.osbtk.model.MaskOptions;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `Mask.layer`.
 */
public final class MaskLayerOptions {
    /**
     * The identifier of the layer whose sprites are masked.
     */
    public final String layer;
    /**
     * The mask.
     */
    public final Mask mask;
    /**
     * The masking options.
     */
    public final MaskOptions options;
    /**
     * The storyboard.
     */
    public final Storyboard storyboard;

    private MaskLayerOptions(Builder builder) {
        this.layer = builder.layer;
        this.mask = builder.mask;
        this.options = builder.options;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `MaskLayerOptions` with positional values.
     */
    public MaskLayerOptions(Storyboard storyboard, String layer, Mask mask) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        java.util.Objects.requireNonNull(layer, "layer");
        java.util.Objects.requireNonNull(mask, "mask");
        this.layer = layer;
        this.mask = mask;
        this.options = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `MaskLayerOptions` with positional values.
     */
    public MaskLayerOptions(Storyboard storyboard, String layer, Mask mask, MaskOptions options) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        java.util.Objects.requireNonNull(layer, "layer");
        java.util.Objects.requireNonNull(mask, "mask");
        this.layer = layer;
        this.mask = mask;
        this.options = options;
        this.storyboard = storyboard;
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
     * Builder for {@link MaskLayerOptions}.
     */
    public static final class Builder {
        private String layer;
        private Mask mask;
        private MaskOptions options;
        private Storyboard storyboard;

        /**
         * The identifier of the layer whose sprites are masked.
         */
        public Builder layer(String value) {
            this.layer = value;
            return this;
        }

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
         * The storyboard.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MaskLayerOptions build() {
            java.util.Objects.requireNonNull(layer, "layer");
            java.util.Objects.requireNonNull(mask, "mask");
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new MaskLayerOptions(this);
        }
    }
}
