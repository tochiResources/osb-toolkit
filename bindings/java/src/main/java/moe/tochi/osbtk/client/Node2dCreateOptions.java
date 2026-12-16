package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;

/**
 * Create an empty 2D group node with an optional name and layer.
 */
public final class Node2dCreateOptions {
    /**
     * The target layer: an osu! layer assignment or a storyboard layer handle.
     */
    public final OsbLayer layer;
    /**
     * A label for debugging.
     */
    public final String name;

    private Node2dCreateOptions(Builder builder) {
        this.layer = builder.layer;
        this.name = builder.name;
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
     * Builder for {@link Node2dCreateOptions}.
     */
    public static final class Builder {
        private OsbLayer layer;
        private String name;

        /**
         * The target layer: an osu! layer assignment or a storyboard layer handle.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public Node2dCreateOptions build() {
            return new Node2dCreateOptions(this);
        }
    }
}
