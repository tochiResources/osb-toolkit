package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;
import java.util.Map;

/**
 * A `Node3d.create` request: an empty group node.
 */
public final class Node3dCreateOptions {
    /**
     * The target layer: an osu! layer assignment or a storyboard layer handle.
     */
    public final OsbLayer layer;
    /**
     * A label for debugging.
     */
    public final String name;

    private Node3dCreateOptions(Builder builder) {
        this.layer = builder.layer;
        this.name = builder.name;
    }

    /**
     * Creates options for `Node3dCreateOptions` with positional values.
     */
    public Node3dCreateOptions() {
        this.layer = null;
        this.name = null;
    }

    /**
     * Creates options for `Node3dCreateOptions` with positional values.
     */
    public Node3dCreateOptions(OsbLayer layer) {
        this.layer = layer;
        this.name = null;
    }

    /**
     * Creates options for `Node3dCreateOptions` with positional values.
     */
    public Node3dCreateOptions(OsbLayer layer, String name) {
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
     * Builder for {@link Node3dCreateOptions}.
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
        public Node3dCreateOptions build() {
            return new Node3dCreateOptions(this);
        }
    }
}
