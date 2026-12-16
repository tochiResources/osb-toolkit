package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;

/**
 * Create a 2D triangle node with optional texture, origin and bitmap size.
 */
public final class Triangle2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * An optional triangle node name for generator lookups.
     */
    public final String name;
    /**
     * The triangle anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The triangle texture path.
     */
    public final String texturePath;

    private Triangle2dCreateOptions(Builder builder) {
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
     * Builder for {@link Triangle2dCreateOptions}.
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
         * An optional triangle node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The triangle anchor origin.
         */
        public Builder origin(OsbOrigin value) {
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
        public Triangle2dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Triangle2dCreateOptions(this);
        }
    }
}
