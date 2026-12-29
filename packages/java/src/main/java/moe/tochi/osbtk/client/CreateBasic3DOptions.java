package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Basic 3D` Obsolete effect.
 */
public final class CreateBasic3DOptions {
    /**
     * Distance to Image [range -1000..30000].
     */
    public final Double distanceToImage;
    /**
     * Draw Preview Wireframe.
     */
    public final Boolean previewDrawPreviewWireframe;
    /**
     * Specular Highlight.
     */
    public final Boolean specularHighlight;
    /**
     * Swivel.
     */
    public final Double swivel;
    /**
     * Tilt.
     */
    public final Double tilt;

    private CreateBasic3DOptions(Builder builder) {
        this.distanceToImage = builder.distanceToImage;
        this.previewDrawPreviewWireframe = builder.previewDrawPreviewWireframe;
        this.specularHighlight = builder.specularHighlight;
        this.swivel = builder.swivel;
        this.tilt = builder.tilt;
    }

    /**
     * Creates options for `CreateBasic3DOptions` with positional values.
     */
    public CreateBasic3DOptions() {
        this.distanceToImage = null;
        this.previewDrawPreviewWireframe = null;
        this.specularHighlight = null;
        this.swivel = null;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateBasic3DOptions` with positional values.
     */
    public CreateBasic3DOptions(Double swivel) {
        this.distanceToImage = null;
        this.previewDrawPreviewWireframe = null;
        this.specularHighlight = null;
        this.swivel = swivel;
        this.tilt = null;
    }

    /**
     * Creates options for `CreateBasic3DOptions` with positional values.
     */
    public CreateBasic3DOptions(Double swivel, Double tilt) {
        this.distanceToImage = null;
        this.previewDrawPreviewWireframe = null;
        this.specularHighlight = null;
        this.swivel = swivel;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateBasic3DOptions` with positional values.
     */
    public CreateBasic3DOptions(Double swivel, Double tilt, Double distanceToImage) {
        this.distanceToImage = distanceToImage;
        this.previewDrawPreviewWireframe = null;
        this.specularHighlight = null;
        this.swivel = swivel;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateBasic3DOptions` with positional values.
     */
    public CreateBasic3DOptions(Double swivel, Double tilt, Double distanceToImage, Boolean specularHighlight) {
        this.distanceToImage = distanceToImage;
        this.previewDrawPreviewWireframe = null;
        this.specularHighlight = specularHighlight;
        this.swivel = swivel;
        this.tilt = tilt;
    }

    /**
     * Creates options for `CreateBasic3DOptions` with positional values.
     */
    public CreateBasic3DOptions(Double swivel, Double tilt, Double distanceToImage, Boolean specularHighlight, Boolean previewDrawPreviewWireframe) {
        this.distanceToImage = distanceToImage;
        this.previewDrawPreviewWireframe = previewDrawPreviewWireframe;
        this.specularHighlight = specularHighlight;
        this.swivel = swivel;
        this.tilt = tilt;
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
     * Builder for {@link CreateBasic3DOptions}.
     */
    public static final class Builder {
        private Double distanceToImage;
        private Boolean previewDrawPreviewWireframe;
        private Boolean specularHighlight;
        private Double swivel;
        private Double tilt;

        /**
         * Distance to Image [range -1000..30000].
         */
        public Builder distanceToImage(Double value) {
            this.distanceToImage = value;
            return this;
        }

        /**
         * Draw Preview Wireframe.
         */
        public Builder previewDrawPreviewWireframe(Boolean value) {
            this.previewDrawPreviewWireframe = value;
            return this;
        }

        /**
         * Specular Highlight.
         */
        public Builder specularHighlight(Boolean value) {
            this.specularHighlight = value;
            return this;
        }

        /**
         * Swivel.
         */
        public Builder swivel(Double value) {
            this.swivel = value;
            return this;
        }

        /**
         * Tilt.
         */
        public Builder tilt(Double value) {
            this.tilt = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBasic3DOptions build() {
            return new CreateBasic3DOptions(this);
        }
    }
}
