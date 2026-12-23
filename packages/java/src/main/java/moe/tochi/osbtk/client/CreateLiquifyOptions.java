package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Liquify` Distort effect.
 */
public final class CreateLiquifyOptions {
    /**
     * Brush Pressure [range 1..100].
     */
    public final Double brushPressure;
    /**
     * Brush Size [range 1..600].
     */
    public final Double brushSize;
    /**
     * Distortion Display Quality (0: Draft, 1: Smooth).
     */
    public final Long distortionDisplayQuality;
    /**
     * Distortion Mesh Offset.
     */
    public final Vector2 distortionMeshOffset;
    /**
     * Distortion Percentage [range 0..200].
     */
    public final Double distortionPercentage;
    /**
     * Freeze Area Mask.
     */
    public final Double freezeAreaMask;
    /**
     * Mesh Color.
     */
    public final Color4 meshColor;
    /**
     * Mesh Size (0: Small, 1: Medium, 2: Large).
     */
    public final Long meshSize;
    /**
     * Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
     */
    public final Long reconstructionMode;
    /**
     * Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
     */
    public final Long tool;
    /**
     * Turbulent Jitter [range 1..100].
     */
    public final Double turbulentJitter;
    /**
     * View Freeze Area Mask.
     */
    public final Boolean viewFreezeAreaMask;
    /**
     * View Mesh.
     */
    public final Boolean viewMesh;

    private CreateLiquifyOptions(Builder builder) {
        this.brushPressure = builder.brushPressure;
        this.brushSize = builder.brushSize;
        this.distortionDisplayQuality = builder.distortionDisplayQuality;
        this.distortionMeshOffset = builder.distortionMeshOffset;
        this.distortionPercentage = builder.distortionPercentage;
        this.freezeAreaMask = builder.freezeAreaMask;
        this.meshColor = builder.meshColor;
        this.meshSize = builder.meshSize;
        this.reconstructionMode = builder.reconstructionMode;
        this.tool = builder.tool;
        this.turbulentJitter = builder.turbulentJitter;
        this.viewFreezeAreaMask = builder.viewFreezeAreaMask;
        this.viewMesh = builder.viewMesh;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions() {
        this.brushPressure = null;
        this.brushSize = null;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = null;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = null;
        this.tool = null;
        this.turbulentJitter = null;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool) {
        this.brushPressure = null;
        this.brushSize = null;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = null;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = null;
        this.tool = tool;
        this.turbulentJitter = null;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize) {
        this.brushPressure = null;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = null;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = null;
        this.tool = tool;
        this.turbulentJitter = null;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = null;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = null;
        this.tool = tool;
        this.turbulentJitter = null;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = null;
        this.tool = tool;
        this.turbulentJitter = null;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = null;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = null;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = null;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = null;
        this.meshSize = null;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = viewMesh;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh, Long meshSize) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = null;
        this.meshSize = meshSize;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = viewMesh;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh, Long meshSize, Color4 meshColor) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = null;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = meshColor;
        this.meshSize = meshSize;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = viewMesh;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh, Long meshSize, Color4 meshColor, Vector2 distortionMeshOffset) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = distortionMeshOffset;
        this.distortionPercentage = null;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = meshColor;
        this.meshSize = meshSize;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = viewMesh;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh, Long meshSize, Color4 meshColor, Vector2 distortionMeshOffset, Double distortionPercentage) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = null;
        this.distortionMeshOffset = distortionMeshOffset;
        this.distortionPercentage = distortionPercentage;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = meshColor;
        this.meshSize = meshSize;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = viewMesh;
    }

    /**
     * Creates options for `CreateLiquifyOptions` with positional values.
     */
    public CreateLiquifyOptions(Long tool, Double brushSize, Double brushPressure, Double freezeAreaMask, Double turbulentJitter, Long reconstructionMode, Boolean viewFreezeAreaMask, Boolean viewMesh, Long meshSize, Color4 meshColor, Vector2 distortionMeshOffset, Double distortionPercentage, Long distortionDisplayQuality) {
        this.brushPressure = brushPressure;
        this.brushSize = brushSize;
        this.distortionDisplayQuality = distortionDisplayQuality;
        this.distortionMeshOffset = distortionMeshOffset;
        this.distortionPercentage = distortionPercentage;
        this.freezeAreaMask = freezeAreaMask;
        this.meshColor = meshColor;
        this.meshSize = meshSize;
        this.reconstructionMode = reconstructionMode;
        this.tool = tool;
        this.turbulentJitter = turbulentJitter;
        this.viewFreezeAreaMask = viewFreezeAreaMask;
        this.viewMesh = viewMesh;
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
     * Builder for {@link CreateLiquifyOptions}.
     */
    public static final class Builder {
        private Double brushPressure;
        private Double brushSize;
        private Long distortionDisplayQuality;
        private Vector2 distortionMeshOffset;
        private Double distortionPercentage;
        private Double freezeAreaMask;
        private Color4 meshColor;
        private Long meshSize;
        private Long reconstructionMode;
        private Long tool;
        private Double turbulentJitter;
        private Boolean viewFreezeAreaMask;
        private Boolean viewMesh;

        /**
         * Brush Pressure [range 1..100].
         */
        public Builder brushPressure(Double value) {
            this.brushPressure = value;
            return this;
        }

        /**
         * Brush Size [range 1..600].
         */
        public Builder brushSize(Double value) {
            this.brushSize = value;
            return this;
        }

        /**
         * Distortion Display Quality (0: Draft, 1: Smooth).
         */
        public Builder distortionDisplayQuality(Long value) {
            this.distortionDisplayQuality = value;
            return this;
        }

        /**
         * Distortion Mesh Offset.
         */
        public Builder distortionMeshOffset(Vector2 value) {
            this.distortionMeshOffset = value;
            return this;
        }

        /**
         * Distortion Percentage [range 0..200].
         */
        public Builder distortionPercentage(Double value) {
            this.distortionPercentage = value;
            return this;
        }

        /**
         * Freeze Area Mask.
         */
        public Builder freezeAreaMask(Double value) {
            this.freezeAreaMask = value;
            return this;
        }

        /**
         * Mesh Color.
         */
        public Builder meshColor(Color4 value) {
            this.meshColor = value;
            return this;
        }

        /**
         * Mesh Size (0: Small, 1: Medium, 2: Large).
         */
        public Builder meshSize(Long value) {
            this.meshSize = value;
            return this;
        }

        /**
         * Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
         */
        public Builder reconstructionMode(Long value) {
            this.reconstructionMode = value;
            return this;
        }

        /**
         * Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
         */
        public Builder tool(Long value) {
            this.tool = value;
            return this;
        }

        /**
         * Turbulent Jitter [range 1..100].
         */
        public Builder turbulentJitter(Double value) {
            this.turbulentJitter = value;
            return this;
        }

        /**
         * View Freeze Area Mask.
         */
        public Builder viewFreezeAreaMask(Boolean value) {
            this.viewFreezeAreaMask = value;
            return this;
        }

        /**
         * View Mesh.
         */
        public Builder viewMesh(Boolean value) {
            this.viewMesh = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLiquifyOptions build() {
            return new CreateLiquifyOptions(this);
        }
    }
}
