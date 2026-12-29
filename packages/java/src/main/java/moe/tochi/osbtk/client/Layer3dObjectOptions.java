package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up a 3D object created on a layer by index or name.
 */
public final class Layer3dObjectOptions {
    /**
     * The object index among the layer's objects of the requested kind.
     */
    public final Integer index;
    /**
     * The object name. Objects without a name never match.
     */
    public final String name;

    private Layer3dObjectOptions(Builder builder) {
        this.index = builder.index;
        this.name = builder.name;
    }

    /**
     * Creates options for `Layer3dObjectOptions` with positional values.
     */
    public Layer3dObjectOptions() {
        this.index = null;
        this.name = null;
    }

    /**
     * Creates options for `Layer3dObjectOptions` with positional values.
     */
    public Layer3dObjectOptions(Integer index) {
        this.index = index;
        this.name = null;
    }

    /**
     * Creates options for `Layer3dObjectOptions` with positional values.
     */
    public Layer3dObjectOptions(Integer index, String name) {
        this.index = index;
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
     * Builder for {@link Layer3dObjectOptions}.
     */
    public static final class Builder {
        private Integer index;
        private String name;

        /**
         * The object index among the layer's objects of the requested kind.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * The object name. Objects without a name never match.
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
        public Layer3dObjectOptions build() {
            return new Layer3dObjectOptions(this);
        }
    }
}
