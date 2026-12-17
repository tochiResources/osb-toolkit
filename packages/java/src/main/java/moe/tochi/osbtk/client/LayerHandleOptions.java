package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;
import java.util.Map;

/**
 * Resolve or create a layer by name or index.
 */
public final class LayerHandleOptions {
    /**
     * The layer index to look up, optionally constrained by `osbLayer`.
     */
    public final Integer index;
    /**
     * The layer name. When supplied without an index, the layer is created on
     * first use.
     */
    public final String name;
    /**
     * The standard osu! layer to assign when creating a custom layer, or to
     * constrain an index lookup to layers on that osu! layer. When omitted,
     * standard layer names keep their matching layer and custom names default
     * to `Foreground`.
     */
    public final OsbLayer osbLayer;

    private LayerHandleOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
        this.osbLayer = builder.osbLayer;
    }

    /**
     * Creates options for `LayerHandleOptions` with positional values.
     */
    public LayerHandleOptions() {
        this.index = null;
        this.name = null;
        this.osbLayer = null;
    }

    /**
     * Creates options for `LayerHandleOptions` with positional values.
     */
    public LayerHandleOptions(String name) {
        this.index = null;
        this.name = name;
        this.osbLayer = null;
    }

    /**
     * Creates options for `LayerHandleOptions` with positional values.
     */
    public LayerHandleOptions(String name, OsbLayer osbLayer) {
        this.index = null;
        this.name = name;
        this.osbLayer = osbLayer;
    }

    /**
     * Creates options for `LayerHandleOptions` with positional values.
     */
    public LayerHandleOptions(String name, OsbLayer osbLayer, Integer index) {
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
     * Builder for {@link LayerHandleOptions}.
     */
    public static final class Builder {
        private Integer index;
        private String name;
        private OsbLayer osbLayer;

        /**
         * The layer index to look up, optionally constrained by `osbLayer`.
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
         * The standard osu! layer to assign when creating a custom layer, or to
         * constrain an index lookup to layers on that osu! layer. When omitted,
         * standard layer names keep their matching layer and custom names default
         * to `Foreground`.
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
        public LayerHandleOptions build() {
            return new LayerHandleOptions(this);
        }
    }
}
