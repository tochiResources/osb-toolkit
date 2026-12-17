package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Create a 2D mesh node with optional texture, origin and bitmap size.
 */
public final class Mesh2dCreateOptions {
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

    private Mesh2dCreateOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Mesh2dCreateOptions` with positional values.
     */
    public Mesh2dCreateOptions() {
        this.bitmapSize = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Mesh2dCreateOptions` with positional values.
     */
    public Mesh2dCreateOptions(List<Double> bitmapSize) {
        this.bitmapSize = bitmapSize;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Mesh2dCreateOptions` with positional values.
     */
    public Mesh2dCreateOptions(List<Double> bitmapSize, String name) {
        this.bitmapSize = bitmapSize;
        this.name = name;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Mesh2dCreateOptions` with positional values.
     */
    public Mesh2dCreateOptions(List<Double> bitmapSize, String name, OsbOrigin origin) {
        this.bitmapSize = bitmapSize;
        this.name = name;
        this.origin = origin;
        this.texturePath = null;
    }

    /**
     * Creates options for `Mesh2dCreateOptions` with positional values.
     */
    public Mesh2dCreateOptions(List<Double> bitmapSize, String name, OsbOrigin origin, String texturePath) {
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
     * Builder for {@link Mesh2dCreateOptions}.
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
        public Mesh2dCreateOptions build() {
            return new Mesh2dCreateOptions(this);
        }
    }
}
