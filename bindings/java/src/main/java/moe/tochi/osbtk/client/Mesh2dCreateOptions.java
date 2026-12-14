package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;

/**
 * A `Mesh2d.create` request.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Double> bitmapSize;
        private String name;
        private OsbOrigin origin;
        private String texturePath;

        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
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

        public Mesh2dCreateOptions build() {
            return new Mesh2dCreateOptions(this);
        }
    }
}
