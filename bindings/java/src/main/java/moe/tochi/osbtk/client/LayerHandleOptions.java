package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;

/**
 * Create or resolve a layer by name.
 */
public final class LayerHandleOptions {
    /**
     * The layer name.
     */
    public final String name;
    /**
     * The standard osu! layer to assign when creating a custom layer. When
     * omitted, standard layer names keep their matching layer and custom
     * names default to `Foreground`.
     */
    public final OsbLayer osbLayer;

    private LayerHandleOptions(Builder builder) {
        this.name = builder.name;
        this.osbLayer = builder.osbLayer;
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
        private String name;
        private OsbLayer osbLayer;

        /**
         * The layer name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The standard osu! layer to assign when creating a custom layer. When
         * omitted, standard layer names keep their matching layer and custom
         * names default to `Foreground`.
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
            java.util.Objects.requireNonNull(name, "name");
            return new LayerHandleOptions(this);
        }
    }
}
