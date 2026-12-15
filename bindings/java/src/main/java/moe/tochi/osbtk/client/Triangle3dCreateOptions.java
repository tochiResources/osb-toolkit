package moe.tochi.osbtk.client;

import java.util.List;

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
