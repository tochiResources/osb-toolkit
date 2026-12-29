package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;
import java.util.Map;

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
     * Creates options for `Node2dCreateOptions` with positional values.
     */
    public Node2dCreateOptions() {
        this.layer = null;
        this.name = null;
    }

    /**
     * Creates options for `Node2dCreateOptions` with positional values.
     */
    public Node2dCreateOptions(OsbLayer layer) {
        this.layer = layer;
        this.name = null;
    }

    /**
     * Creates options for `Node2dCreateOptions` with positional values.
     */
    public Node2dCreateOptions(OsbLayer layer, String name) {
        this.layer = layer;
        this.name = name;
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
