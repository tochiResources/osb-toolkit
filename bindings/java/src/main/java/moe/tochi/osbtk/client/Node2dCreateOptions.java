package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;

/**
 * A `Node2d.create` request.
 */
public final class Node2dCreateOptions {
    /**
     * The osu! layer this node writes to.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private OsbLayer layer;
        private String name;

        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Node2dCreateOptions build() {
            return new Node2dCreateOptions(this);
        }
    }
}
