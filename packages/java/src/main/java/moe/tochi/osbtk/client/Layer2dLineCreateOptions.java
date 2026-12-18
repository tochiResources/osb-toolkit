package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Create a 2D line on a layer.
 */
public final class Layer2dLineCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * An optional line node name for generator lookups.
     */
    public final String name;
    /**
     * The line anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The line texture path.
     */
    public final String texturePath;

    private Layer2dLineCreateOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Layer2dLineCreateOptions` with positional values.
     */
    public Layer2dLineCreateOptions(String texturePath) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = null;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dLineCreateOptions` with positional values.
     */
    public Layer2dLineCreateOptions(String texturePath, List<Double> bitmapSize) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.name = null;
        this.origin = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dLineCreateOptions` with positional values.
     */
    public Layer2dLineCreateOptions(String texturePath, List<Double> bitmapSize, OsbOrigin origin) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.name = null;
        this.origin = origin;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer2dLineCreateOptions` with positional values.
     */
    public Layer2dLineCreateOptions(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) {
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
     * Builder for {@link Layer2dLineCreateOptions}.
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
         * An optional line node name for generator lookups.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The line anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The line texture path.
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
        public Layer2dLineCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Layer2dLineCreateOptions(this);
        }
    }
}
