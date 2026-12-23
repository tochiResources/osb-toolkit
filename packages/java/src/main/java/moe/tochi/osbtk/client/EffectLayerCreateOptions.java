package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;
import java.util.Map;

/**
 * Create an effect layer (or resolve an existing layer bound to the
 * effect-layer model).
 */
public final class EffectLayerCreateOptions {
    /**
     * The layer index to look up.
     */
    public final Integer index;
    /**
     * The layer name. When supplied without an index, the layer is created on
     * first use.
     */
    public final String name;
    /**
     * The standard osu! layer to assign when creating a custom layer.
     */
    public final OsbLayer osbLayer;

    private EffectLayerCreateOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
        this.osbLayer = builder.osbLayer;
    }

    /**
     * Creates options for `EffectLayerCreateOptions` with positional values.
     */
    public EffectLayerCreateOptions() {
        this.index = null;
        this.name = null;
        this.osbLayer = null;
    }

    /**
     * Creates options for `EffectLayerCreateOptions` with positional values.
     */
    public EffectLayerCreateOptions(Integer index) {
        this.index = index;
        this.name = null;
        this.osbLayer = null;
    }

    /**
     * Creates options for `EffectLayerCreateOptions` with positional values.
     */
    public EffectLayerCreateOptions(Integer index, String name) {
        this.index = index;
        this.name = name;
        this.osbLayer = null;
    }

    /**
     * Creates options for `EffectLayerCreateOptions` with positional values.
     */
    public EffectLayerCreateOptions(Integer index, String name, OsbLayer osbLayer) {
        this.index = index;
        this.name = name;
        this.osbLayer = osbLayer;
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
     * Builder for {@link EffectLayerCreateOptions}.
     */
    public static final class Builder {
        private Integer index;
        private String name;
        private OsbLayer osbLayer;

        /**
         * The layer index to look up.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * The layer name. When supplied without an index, the layer is created on
         * first use.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The standard osu! layer to assign when creating a custom layer.
         */
        public Builder osbLayer(OsbLayer value) {
            this.osbLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EffectLayerCreateOptions build() {
            return new EffectLayerCreateOptions(this);
        }
    }
}
