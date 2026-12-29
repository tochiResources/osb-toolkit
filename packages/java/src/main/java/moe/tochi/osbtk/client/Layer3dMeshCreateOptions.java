package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Create a 3D mesh on a layer.
 */
public final class Layer3dMeshCreateOptions {
    /**
     * A label for debugging.
     */
    public final String name;

    private Layer3dMeshCreateOptions(Builder builder) {
        this.name = builder.name;
    }

    /**
     * Creates options for `Layer3dMeshCreateOptions` with positional values.
     */
    public Layer3dMeshCreateOptions() {
        this.name = null;
    }

    /**
     * Creates options for `Layer3dMeshCreateOptions` with positional values.
     */
    public Layer3dMeshCreateOptions(String name) {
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
     * Builder for {@link Layer3dMeshCreateOptions}.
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
        public Layer3dMeshCreateOptions build() {
            return new Layer3dMeshCreateOptions(this);
        }
    }
}
