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
     * The line anchor origin.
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

        public Line2dCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Line2dCreateOptions(this);
        }
    }
}
