package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Create a 2D mesh on a layer.
 */
public final class Layer2dMeshCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * A label for debugging.
     */
    public final String name;
    /**
     * The texture anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The default texture path.
     */
    public final String texturePath;

    private Layer2dMeshCreateOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Layer2dMeshCreateOptions` with positional values.
     */
    public Layer2dMeshCreateOptions() {
        this.bitmapSize = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Layer2dMeshCreateOptions` with positional values.
     */
    public Layer2dMeshCreateOptions(String texturePath) {
        this.bitmapSize = null;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dMeshCreateOptions` with positional values.
     */
    public Layer2dMeshCreateOptions(String texturePath, OsbOrigin origin) {
        this.bitmapSize = null;
        this.name = null;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dMeshCreateOptions` with positional values.
     */
    public Layer2dMeshCreateOptions(String texturePath, OsbOrigin origin, String name) {
        this.bitmapSize = null;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dMeshCreateOptions` with positional values.
     */
    public Layer2dMeshCreateOptions(String texturePath, OsbOrigin origin, String name, List<Double> bitmapSize) {
        this.bitmapSize = bitmapSize;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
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
     * Builder for {@link Layer2dMeshCreateOptions}.
     */
    public static final class Builder {
        private List<Double> bitmapSize;
        private String name;
        private OsbOrigin origin;
        private String texturePath;

        /**
         * The texture size used for scale conversion.
         */
        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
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
         * The texture anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The default texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Layer2dMeshCreateOptions build() {
            return new Layer2dMeshCreateOptions(this);
        }
    }
}
