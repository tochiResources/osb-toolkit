package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Create a 3D triangle node with optional texture, origin and bitmap size.
 */
public final class Triangle3dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * An optional triangle node name for generator lookups.
     */
    public final String name;
    /**
     * The triangle anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The triangle texture path.
     */
    public final String texturePath;

    private Triangle3dCreateOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Triangle3dCreateOptions` with positional values.
     */
    public Triangle3dCreateOptions(String texturePath) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = null;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Triangle3dCreateOptions` with positional values.
     */
    public Triangle3dCreateOptions(String texturePath, List<Double> bitmapSize) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Triangle3dCreateOptions` with positional values.
     */
    public Triangle3dCreateOptions(String texturePath, List<Double> bitmapSize, Integer origin) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.name = null;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Triangle3dCreateOptions` with positional values.
     */
    public Triangle3dCreateOptions(String texturePath, List<Double> bitmapSize, Integer origin, String name) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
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
     * Builder for {@link Triangle3dCreateOptions}.
     */
    public static final class Builder {
        private List<Double> bitmapSize;
        private String name;
        private Integer origin;
        private String texturePath;

        /**
         * The texture size used for scale conversion.
         */
        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        /**
         * An optional triangle node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The triangle anchor origin id (`0..8`).
         */
        public Builder origin(Integer value) {
            this.origin = value;
            return this;
        }

        /**
         * The triangle texture path.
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
        public Triangle3dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Triangle3dCreateOptions(this);
        }
    }
}
