package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Camera Lens Blur` Blur & Sharpen effect.
 */
public final class CreateCameraLensBlurOptions {
    /**
     * Blur Focal Distance [range 0..255].
     */
    public final Double blurMapBlurFocalDistance;
    /**
     * Layer.
     */
    public final Integer blurMapBlurMapLayer;
    /**
     * Channel (0: Luminance, 1: Alpha, 2: Color).
     */
    public final Long blurMapChannel;
    /**
     * Invert Blur Map.
     */
    public final Boolean blurMapInvertBlurMap;
    /**
     * Placement (0: Center, 1: Stretch).
     */
    public final Long blurMapPlacement;
    /**
     * Blur Radius [range 0..500].
     */
    public final Double blurRadius;
    /**
     * Saturation [range 0..100].
     */
    public final Double highlightHighlightSaturation;
    /**
     * Gain [range 0..100].
     */
    public final Double highlightSpecularBrightness;
    /**
     * Threshold [range 0..255].
     */
    public final Double highlightSpecularThreshold;
    /**
     * Diffraction Fringe [range 0..500].
     */
    public final Double irisPropertiesDiffractionFringe;
    /**
     * Aspect Ratio [range 0.01..100].
     */
    public final Double irisPropertiesIrisAspectRatio;
    /**
     * Rotation.
     */
    public final Double irisPropertiesIrisRotation;
    /**
     * Roundness [range 0..100].
     */
    public final Double irisPropertiesIrisRoundness;
    /**
     * Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
     */
    public final Long irisPropertiesIrisShape;
    /**
     * Repeat Edge Pixels.
     */
    public final Boolean repeatEdge;
    /**
     * Use Linear Working Space.
     */
    public final Boolean useLinear;

    private CreateCameraLensBlurOptions(Builder builder) {
        this.blurMapBlurFocalDistance = builder.blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = builder.blurMapBlurMapLayer;
        this.blurMapChannel = builder.blurMapChannel;
        this.blurMapInvertBlurMap = builder.blurMapInvertBlurMap;
        this.blurMapPlacement = builder.blurMapPlacement;
        this.blurRadius = builder.blurRadius;
        this.highlightHighlightSaturation = builder.highlightHighlightSaturation;
        this.highlightSpecularBrightness = builder.highlightSpecularBrightness;
        this.highlightSpecularThreshold = builder.highlightSpecularThreshold;
        this.irisPropertiesDiffractionFringe = builder.irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = builder.irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = builder.irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = builder.irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = builder.irisPropertiesIrisShape;
        this.repeatEdge = builder.repeatEdge;
        this.useLinear = builder.useLinear;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions() {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = null;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = null;
        this.irisPropertiesIrisAspectRatio = null;
        this.irisPropertiesIrisRotation = null;
        this.irisPropertiesIrisRoundness = null;
        this.irisPropertiesIrisShape = null;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = null;
        this.irisPropertiesIrisAspectRatio = null;
        this.irisPropertiesIrisRotation = null;
        this.irisPropertiesIrisRoundness = null;
        this.irisPropertiesIrisShape = null;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = null;
        this.irisPropertiesIrisAspectRatio = null;
        this.irisPropertiesIrisRotation = null;
        this.irisPropertiesIrisRoundness = null;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = null;
        this.irisPropertiesIrisAspectRatio = null;
        this.irisPropertiesIrisRotation = null;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = null;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = null;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = null;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = null;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = null;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = null;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement) {
        this.blurMapBlurFocalDistance = null;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = null;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = blurMapInvertBlurMap;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = null;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap, Double highlightSpecularBrightness) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = blurMapInvertBlurMap;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = highlightSpecularBrightness;
        this.highlightSpecularThreshold = null;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap, Double highlightSpecularBrightness, Double highlightSpecularThreshold) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = blurMapInvertBlurMap;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = null;
        this.highlightSpecularBrightness = highlightSpecularBrightness;
        this.highlightSpecularThreshold = highlightSpecularThreshold;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap, Double highlightSpecularBrightness, Double highlightSpecularThreshold, Double highlightHighlightSaturation) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = blurMapInvertBlurMap;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = highlightHighlightSaturation;
        this.highlightSpecularBrightness = highlightSpecularBrightness;
        this.highlightSpecularThreshold = highlightSpecularThreshold;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = null;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap, Double highlightSpecularBrightness, Double highlightSpecularThreshold, Double highlightHighlightSaturation, Boolean repeatEdge) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = blurMapInvertBlurMap;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = highlightHighlightSaturation;
        this.highlightSpecularBrightness = highlightSpecularBrightness;
        this.highlightSpecularThreshold = highlightSpecularThreshold;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = repeatEdge;
        this.useLinear = null;
    }

    /**
     * Creates options for `CreateCameraLensBlurOptions` with positional values.
     */
    public CreateCameraLensBlurOptions(Double blurRadius, Long irisPropertiesIrisShape, Double irisPropertiesIrisRoundness, Double irisPropertiesIrisAspectRatio, Double irisPropertiesIrisRotation, Double irisPropertiesDiffractionFringe, Integer blurMapBlurMapLayer, Long blurMapChannel, Long blurMapPlacement, Double blurMapBlurFocalDistance, Boolean blurMapInvertBlurMap, Double highlightSpecularBrightness, Double highlightSpecularThreshold, Double highlightHighlightSaturation, Boolean repeatEdge, Boolean useLinear) {
        this.blurMapBlurFocalDistance = blurMapBlurFocalDistance;
        this.blurMapBlurMapLayer = blurMapBlurMapLayer;
        this.blurMapChannel = blurMapChannel;
        this.blurMapInvertBlurMap = blurMapInvertBlurMap;
        this.blurMapPlacement = blurMapPlacement;
        this.blurRadius = blurRadius;
        this.highlightHighlightSaturation = highlightHighlightSaturation;
        this.highlightSpecularBrightness = highlightSpecularBrightness;
        this.highlightSpecularThreshold = highlightSpecularThreshold;
        this.irisPropertiesDiffractionFringe = irisPropertiesDiffractionFringe;
        this.irisPropertiesIrisAspectRatio = irisPropertiesIrisAspectRatio;
        this.irisPropertiesIrisRotation = irisPropertiesIrisRotation;
        this.irisPropertiesIrisRoundness = irisPropertiesIrisRoundness;
        this.irisPropertiesIrisShape = irisPropertiesIrisShape;
        this.repeatEdge = repeatEdge;
        this.useLinear = useLinear;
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
     * Builder for {@link CreateCameraLensBlurOptions}.
     */
    public static final class Builder {
        private Double blurMapBlurFocalDistance;
        private Integer blurMapBlurMapLayer;
        private Long blurMapChannel;
        private Boolean blurMapInvertBlurMap;
        private Long blurMapPlacement;
        private Double blurRadius;
        private Double highlightHighlightSaturation;
        private Double highlightSpecularBrightness;
        private Double highlightSpecularThreshold;
        private Double irisPropertiesDiffractionFringe;
        private Double irisPropertiesIrisAspectRatio;
        private Double irisPropertiesIrisRotation;
        private Double irisPropertiesIrisRoundness;
        private Long irisPropertiesIrisShape;
        private Boolean repeatEdge;
        private Boolean useLinear;

        /**
         * Blur Focal Distance [range 0..255].
         */
        public Builder blurMapBlurFocalDistance(Double value) {
            this.blurMapBlurFocalDistance = value;
            return this;
        }

        /**
         * Layer.
         */
        public Builder blurMapBlurMapLayer(Integer value) {
            this.blurMapBlurMapLayer = value;
            return this;
        }

        /**
         * Channel (0: Luminance, 1: Alpha, 2: Color).
         */
        public Builder blurMapChannel(Long value) {
            this.blurMapChannel = value;
            return this;
        }

        /**
         * Invert Blur Map.
         */
        public Builder blurMapInvertBlurMap(Boolean value) {
            this.blurMapInvertBlurMap = value;
            return this;
        }

        /**
         * Placement (0: Center, 1: Stretch).
         */
        public Builder blurMapPlacement(Long value) {
            this.blurMapPlacement = value;
            return this;
        }

        /**
         * Blur Radius [range 0..500].
         */
        public Builder blurRadius(Double value) {
            this.blurRadius = value;
            return this;
        }

        /**
         * Saturation [range 0..100].
         */
        public Builder highlightHighlightSaturation(Double value) {
            this.highlightHighlightSaturation = value;
            return this;
        }

        /**
         * Gain [range 0..100].
         */
        public Builder highlightSpecularBrightness(Double value) {
            this.highlightSpecularBrightness = value;
            return this;
        }

        /**
         * Threshold [range 0..255].
         */
        public Builder highlightSpecularThreshold(Double value) {
            this.highlightSpecularThreshold = value;
            return this;
        }

        /**
         * Diffraction Fringe [range 0..500].
         */
        public Builder irisPropertiesDiffractionFringe(Double value) {
            this.irisPropertiesDiffractionFringe = value;
            return this;
        }

        /**
         * Aspect Ratio [range 0.01..100].
         */
        public Builder irisPropertiesIrisAspectRatio(Double value) {
            this.irisPropertiesIrisAspectRatio = value;
            return this;
        }

        /**
         * Rotation.
         */
        public Builder irisPropertiesIrisRotation(Double value) {
            this.irisPropertiesIrisRotation = value;
            return this;
        }

        /**
         * Roundness [range 0..100].
         */
        public Builder irisPropertiesIrisRoundness(Double value) {
            this.irisPropertiesIrisRoundness = value;
            return this;
        }

        /**
         * Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
         */
        public Builder irisPropertiesIrisShape(Long value) {
            this.irisPropertiesIrisShape = value;
            return this;
        }

        /**
         * Repeat Edge Pixels.
         */
        public Builder repeatEdge(Boolean value) {
            this.repeatEdge = value;
            return this;
        }

        /**
         * Use Linear Working Space.
         */
        public Builder useLinear(Boolean value) {
            this.useLinear = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCameraLensBlurOptions build() {
            return new CreateCameraLensBlurOptions(this);
        }
    }
}
