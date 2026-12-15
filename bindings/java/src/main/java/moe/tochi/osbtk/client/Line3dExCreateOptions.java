package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A `Line3d.createEx` request (extended line with separate start/end thickness).
 */
public final class Line3dExCreateOptions {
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

    private Line3dExCreateOptions(Builder builder) {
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
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link Line3dExCreateOptions}.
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
        public Line3dExCreateOptions build() {
            java.util.Objects.requireNonNull(texturePath, "texturePath");
            return new Line3dExCreateOptions(this);
        }
    }
}
