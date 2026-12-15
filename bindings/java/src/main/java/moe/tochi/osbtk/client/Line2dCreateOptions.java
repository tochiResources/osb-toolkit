package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;

/**
 * A `Line2d.create` request.
 */
public final class Line2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * The `origin` value.
     */
    public final OsbOrigin origin;
    /**
     * The line texture path.
     */
    public final String texturePath;

    private Line2dCreateOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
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
     * Builder for {@link Line2dCreateOptions}.
     */
    public static final class Builder {
        private List<Double> bitmapSize;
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
         * The `origin` value.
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
        public Line2dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Line2dCreateOptions(this);
        }
    }
}
