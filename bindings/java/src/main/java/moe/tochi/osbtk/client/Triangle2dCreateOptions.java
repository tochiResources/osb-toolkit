package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;

/**
 * A `Triangle2d.create` request.
 */
public final class Triangle2dCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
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
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Double> bitmapSize;
        private OsbOrigin origin;
        private String texturePath;

        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        public Triangle2dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Triangle2dCreateOptions(this);
        }
    }
}
