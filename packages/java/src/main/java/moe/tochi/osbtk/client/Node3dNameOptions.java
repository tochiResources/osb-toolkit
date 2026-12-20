package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 3D node name update request.
 */
public final class Node3dNameOptions {
    /**
     * The new display name.
     */
    public final String name;

    private Node3dNameOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `Node3dNameOptions` with positional values.
     */
    public Node3dNameOptions() {
        this.name = null;
    }

    /**
     * Creates options for `Node3dNameOptions` with positional values.
     */
    public Node3dNameOptions(String name) {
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
     * Builder for {@link Node3dNameOptions}.
     */
    public static final class Builder {
        private String name;

        /**
         * The new display name.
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
        public Node3dNameOptions build() {
            return new Node3dNameOptions(this);
        }
    }
}
