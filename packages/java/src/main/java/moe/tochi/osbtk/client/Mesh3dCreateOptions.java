package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Create a 3D mesh node with optional name, texture, origin and bitmap size.
 */
public final class Mesh3dCreateOptions {
    /**
     * A label for debugging.
     */
    public final String name;

    private Mesh3dCreateOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `Mesh3dCreateOptions` with positional values.
     */
    public Mesh3dCreateOptions() {
        this.name = null;
    }

    /**
     * Creates options for `Mesh3dCreateOptions` with positional values.
     */
    public Mesh3dCreateOptions(String name) {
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
     * Builder for {@link Mesh3dCreateOptions}.
     */
    public static final class Builder {
        private String name;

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
        public Mesh3dCreateOptions build() {
            return new Mesh3dCreateOptions(this);
        }
    }
}
