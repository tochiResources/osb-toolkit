package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Face Measurements` Utility effect.
 */
public final class CreateFaceMeasurementsOptions {
    /**
     * Head Orientation X [range -180..180].
     */
    public final Double headOrientationX;
    /**
     * Head Orientation Y [range -180..180].
     */
    public final Double headOrientationY;
    /**
     * Head Orientation Z [range -180..180].
     */
    public final Double headOrientationZ;
    /**
     * Head Position X [range -100000..100000].
     */
    public final Double headPositionX;
    /**
     * Head Position Y [range -100000..100000].
     */
    public final Double headPositionY;
    /**
     * Head Scale [range -100000..100000].
     */
    public final Double headScale;
    /**
     * Left Eyebrow Distance from Eye [range -100000..100000].
     */
    public final Double leftEyebrowRaise;
    /**
     * Left Eye Openness [range -100000..100000].
     */
    public final Double leftEyeOpenness;
    /**
     * Mouth Offset X [range -100000..100000].
     */
    public final Double mouthOffsetX;
    /**
     * Mouth Offset Y [range -100000..100000].
     */
    public final Double mouthOffsetY;
    /**
     * Mouth Openness [range -100000..100000].
     */
    public final Double mouthOpenness;
    /**
     * Mouth Width [range -100000..100000].
     */
    public final Double mouthWidth;
    /**
     * Right Eyebrow Distance from Eye [range -100000..100000].
     */
    public final Double rightEyebrowRaise;
    /**
     * Right Eye Openness [range -100000..100000].
     */
    public final Double rightEyeOpenness;

    private CreateFaceMeasurementsOptions(Builder builder) {
        this.headOrientationX = builder.headOrientationX;
        this.headOrientationY = builder.headOrientationY;
        this.headOrientationZ = builder.headOrientationZ;
        this.headPositionX = builder.headPositionX;
        this.headPositionY = builder.headPositionY;
        this.headScale = builder.headScale;
        this.leftEyebrowRaise = builder.leftEyebrowRaise;
        this.leftEyeOpenness = builder.leftEyeOpenness;
        this.mouthOffsetX = builder.mouthOffsetX;
        this.mouthOffsetY = builder.mouthOffsetY;
        this.mouthOpenness = builder.mouthOpenness;
        this.mouthWidth = builder.mouthWidth;
        this.rightEyebrowRaise = builder.rightEyebrowRaise;
        this.rightEyeOpenness = builder.rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions() {
        this.headOrientationX = null;
        this.headOrientationY = null;
        this.headOrientationZ = null;
        this.headPositionX = null;
        this.headPositionY = null;
        this.headScale = null;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX) {
        this.headOrientationX = null;
        this.headOrientationY = null;
        this.headOrientationZ = null;
        this.headPositionX = headPositionX;
        this.headPositionY = null;
        this.headScale = null;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY) {
        this.headOrientationX = null;
        this.headOrientationY = null;
        this.headOrientationZ = null;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = null;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale) {
        this.headOrientationX = null;
        this.headOrientationY = null;
        this.headOrientationZ = null;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = null;
        this.headOrientationZ = null;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = null;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = null;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = null;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = null;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = leftEyebrowRaise;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = null;
        this.rightEyeOpenness = rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise, Double rightEyebrowRaise) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = leftEyebrowRaise;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = null;
        this.mouthWidth = null;
        this.rightEyebrowRaise = rightEyebrowRaise;
        this.rightEyeOpenness = rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise, Double rightEyebrowRaise, Double mouthOpenness) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = leftEyebrowRaise;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = mouthOpenness;
        this.mouthWidth = null;
        this.rightEyebrowRaise = rightEyebrowRaise;
        this.rightEyeOpenness = rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise, Double rightEyebrowRaise, Double mouthOpenness, Double mouthWidth) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = leftEyebrowRaise;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = null;
        this.mouthOffsetY = null;
        this.mouthOpenness = mouthOpenness;
        this.mouthWidth = mouthWidth;
        this.rightEyebrowRaise = rightEyebrowRaise;
        this.rightEyeOpenness = rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise, Double rightEyebrowRaise, Double mouthOpenness, Double mouthWidth, Double mouthOffsetX) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = leftEyebrowRaise;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = mouthOffsetX;
        this.mouthOffsetY = null;
        this.mouthOpenness = mouthOpenness;
        this.mouthWidth = mouthWidth;
        this.rightEyebrowRaise = rightEyebrowRaise;
        this.rightEyeOpenness = rightEyeOpenness;
    }

    /**
     * Creates options for `CreateFaceMeasurementsOptions` with positional values.
     */
    public CreateFaceMeasurementsOptions(Double headPositionX, Double headPositionY, Double headScale, Double headOrientationX, Double headOrientationY, Double headOrientationZ, Double leftEyeOpenness, Double rightEyeOpenness, Double leftEyebrowRaise, Double rightEyebrowRaise, Double mouthOpenness, Double mouthWidth, Double mouthOffsetX, Double mouthOffsetY) {
        this.headOrientationX = headOrientationX;
        this.headOrientationY = headOrientationY;
        this.headOrientationZ = headOrientationZ;
        this.headPositionX = headPositionX;
        this.headPositionY = headPositionY;
        this.headScale = headScale;
        this.leftEyebrowRaise = leftEyebrowRaise;
        this.leftEyeOpenness = leftEyeOpenness;
        this.mouthOffsetX = mouthOffsetX;
        this.mouthOffsetY = mouthOffsetY;
        this.mouthOpenness = mouthOpenness;
        this.mouthWidth = mouthWidth;
        this.rightEyebrowRaise = rightEyebrowRaise;
        this.rightEyeOpenness = rightEyeOpenness;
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
     * Builder for {@link CreateFaceMeasurementsOptions}.
     */
    public static final class Builder {
        private Double headOrientationX;
        private Double headOrientationY;
        private Double headOrientationZ;
        private Double headPositionX;
        private Double headPositionY;
        private Double headScale;
        private Double leftEyebrowRaise;
        private Double leftEyeOpenness;
        private Double mouthOffsetX;
        private Double mouthOffsetY;
        private Double mouthOpenness;
        private Double mouthWidth;
        private Double rightEyebrowRaise;
        private Double rightEyeOpenness;

        /**
         * Head Orientation X [range -180..180].
         */
        public Builder headOrientationX(Double value) {
            this.headOrientationX = value;
            return this;
        }

        /**
         * Head Orientation Y [range -180..180].
         */
        public Builder headOrientationY(Double value) {
            this.headOrientationY = value;
            return this;
        }

        /**
         * Head Orientation Z [range -180..180].
         */
        public Builder headOrientationZ(Double value) {
            this.headOrientationZ = value;
            return this;
        }

        /**
         * Head Position X [range -100000..100000].
         */
        public Builder headPositionX(Double value) {
            this.headPositionX = value;
            return this;
        }

        /**
         * Head Position Y [range -100000..100000].
         */
        public Builder headPositionY(Double value) {
            this.headPositionY = value;
            return this;
        }

        /**
         * Head Scale [range -100000..100000].
         */
        public Builder headScale(Double value) {
            this.headScale = value;
            return this;
        }

        /**
         * Left Eyebrow Distance from Eye [range -100000..100000].
         */
        public Builder leftEyebrowRaise(Double value) {
            this.leftEyebrowRaise = value;
            return this;
        }

        /**
         * Left Eye Openness [range -100000..100000].
         */
        public Builder leftEyeOpenness(Double value) {
            this.leftEyeOpenness = value;
            return this;
        }

        /**
         * Mouth Offset X [range -100000..100000].
         */
        public Builder mouthOffsetX(Double value) {
            this.mouthOffsetX = value;
            return this;
        }

        /**
         * Mouth Offset Y [range -100000..100000].
         */
        public Builder mouthOffsetY(Double value) {
            this.mouthOffsetY = value;
            return this;
        }

        /**
         * Mouth Openness [range -100000..100000].
         */
        public Builder mouthOpenness(Double value) {
            this.mouthOpenness = value;
            return this;
        }

        /**
         * Mouth Width [range -100000..100000].
         */
        public Builder mouthWidth(Double value) {
            this.mouthWidth = value;
            return this;
        }

        /**
         * Right Eyebrow Distance from Eye [range -100000..100000].
         */
        public Builder rightEyebrowRaise(Double value) {
            this.rightEyebrowRaise = value;
            return this;
        }

        /**
         * Right Eye Openness [range -100000..100000].
         */
        public Builder rightEyeOpenness(Double value) {
            this.rightEyeOpenness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFaceMeasurementsOptions build() {
            return new CreateFaceMeasurementsOptions(this);
        }
    }
}
