package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Create an extended 3D line (edge/cap sprites) on a layer.
 */
public final class Layer3dLineExCreateOptions {
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * Cap overlap distance.
     */
    public final Double capOverlap;
    /**
     * Optional cap texture path.
     */
    public final String capSprite;
    /**
     * Minimum visible edge height.
     */
    public final Double edgeOverlap;
    /**
     * Optional edge texture path.
     */
    public final String edgeSprite;
    /**
     * Whether the end cap is enabled.
     */
    public final Boolean enableEndCap;
    /**
     * Whether the start cap is enabled.
     */
    public final Boolean enableStartCap;
    /**
     * Initial end thickness multiplier.
     */
    public final Double endThickness;
    /**
     * Whether caps rotate with the line direction.
     */
    public final Boolean orientedCaps;
    /**
     * The line anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * Initial start thickness multiplier.
     */
    public final Double startThickness;
    /**
     * The body texture path.
     */
    public final String texturePath;

    private Layer3dLineExCreateOptions(Builder builder) {
        this.bitmapSize = builder.bitmapSize;
        this.capOverlap = builder.capOverlap;
        this.capSprite = builder.capSprite;
        this.edgeOverlap = builder.edgeOverlap;
        this.edgeSprite = builder.edgeSprite;
        this.enableEndCap = builder.enableEndCap;
        this.enableStartCap = builder.enableStartCap;
        this.endThickness = builder.endThickness;
        this.orientedCaps = builder.orientedCaps;
        this.origin = builder.origin;
        this.startThickness = builder.startThickness;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = null;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = null;
        this.edgeOverlap = null;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = null;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = capSprite;
        this.edgeOverlap = null;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = null;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = capSprite;
        this.edgeOverlap = null;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = null;
        this.capSprite = capSprite;
        this.edgeOverlap = null;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = null;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap, Double edgeOverlap) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap, Double edgeOverlap, Boolean enableEndCap) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = null;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap, Double edgeOverlap, Boolean enableEndCap, Boolean enableStartCap) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.endThickness = null;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap, Double edgeOverlap, Boolean enableEndCap, Boolean enableStartCap, Double endThickness) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.endThickness = endThickness;
        this.orientedCaps = null;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap, Double edgeOverlap, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.endThickness = endThickness;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.startThickness = null;
        this.texturePath = texturePath;
    }

    /**
     * Creates options for `Layer3dLineExCreateOptions` with positional values.
     */
    public Layer3dLineExCreateOptions(String texturePath, String edgeSprite, String capSprite, Integer origin, List<Double> bitmapSize, Double capOverlap, Double edgeOverlap, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps, Double startThickness) {
        java.util.Objects.requireNonNull(texturePath, "texturePath");
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.endThickness = endThickness;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.startThickness = startThickness;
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
     * Builder for {@link Layer3dLineExCreateOptions}.
     */
    public static final class Builder {
        private List<Double> bitmapSize;
        private Double capOverlap;
        private String capSprite;
        private Double edgeOverlap;
        private String edgeSprite;
        private Boolean enableEndCap;
        private Boolean enableStartCap;
        private Double endThickness;
        private Boolean orientedCaps;
        private Integer origin;
        private Double startThickness;
        private String texturePath;

        /**
         * The texture size used for scale conversion.
         */
        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        /**
         * Cap overlap distance.
         */
        public Builder capOverlap(Double value) {
            this.capOverlap = value;
            return this;
        }

        /**
         * Optional cap texture path.
         */
        public Builder capSprite(String value) {
            this.capSprite = value;
            return this;
        }

        /**
         * Minimum visible edge height.
         */
        public Builder edgeOverlap(Double value) {
            this.edgeOverlap = value;
            return this;
        }

        /**
         * Optional edge texture path.
         */
        public Builder edgeSprite(String value) {
            this.edgeSprite = value;
            return this;
        }

        /**
         * Whether the end cap is enabled.
         */
        public Builder enableEndCap(Boolean value) {
            this.enableEndCap = value;
            return this;
        }

        /**
         * Whether the start cap is enabled.
         */
        public Builder enableStartCap(Boolean value) {
            this.enableStartCap = value;
            return this;
        }

        /**
         * Initial end thickness multiplier.
         */
        public Builder endThickness(Double value) {
            this.endThickness = value;
            return this;
        }

        /**
         * Whether caps rotate with the line direction.
         */
        public Builder orientedCaps(Boolean value) {
            this.orientedCaps = value;
            return this;
        }

        /**
         * The line anchor origin id (`0..8`).
         */
        public Builder origin(Integer value) {
            this.origin = value;
            return this;
        }

        /**
         * Initial start thickness multiplier.
         */
        public Builder startThickness(Double value) {
            this.startThickness = value;
            return this;
        }

        /**
         * The body texture path.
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
        public Layer3dLineExCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Layer3dLineExCreateOptions(this);
        }
    }
}
