package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR De-Noise` Immersive Video effect.
 */
public final class CreateVRDeNoiseOptions {
    /**
     * Detail [range 0..100].
     */
    public final Double detail;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Noise Level [range 0..100].
     */
    public final Double noiseLevel;
    /**
     * Noise Type (0: Random Valued, 1: Salt-and-Pepper).
     */
    public final Long noiseType;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRDeNoiseOptions(Builder builder) {
        this.detail = builder.detail;
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.noiseLevel = builder.noiseLevel;
        this.noiseType = builder.noiseType;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions() {
        this.detail = null;
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.noiseLevel = null;
        this.noiseType = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions(Long frameLayout) {
        this.detail = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.noiseLevel = null;
        this.noiseType = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.detail = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.noiseLevel = null;
        this.noiseType = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.detail = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.noiseLevel = null;
        this.noiseType = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long noiseType) {
        this.detail = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.noiseLevel = null;
        this.noiseType = noiseType;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long noiseType, Double noiseLevel) {
        this.detail = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.noiseLevel = noiseLevel;
        this.noiseType = noiseType;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRDeNoiseOptions` with positional values.
     */
    public CreateVRDeNoiseOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Long noiseType, Double noiseLevel, Double detail) {
        this.detail = detail;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.noiseLevel = noiseLevel;
        this.noiseType = noiseType;
        this.verticalFieldOfView = verticalFieldOfView;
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
     * Builder for {@link CreateVRDeNoiseOptions}.
     */
    public static final class Builder {
        private Double detail;
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Double noiseLevel;
        private Long noiseType;
        private Double verticalFieldOfView;

        /**
         * Detail [range 0..100].
         */
        public Builder detail(Double value) {
            this.detail = value;
            return this;
        }

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
            return this;
        }

        /**
         * Horizontal Field of View [range 1..360].
         */
        public Builder horizontalFieldOfView(Double value) {
            this.horizontalFieldOfView = value;
            return this;
        }

        /**
         * Noise Level [range 0..100].
         */
        public Builder noiseLevel(Double value) {
            this.noiseLevel = value;
            return this;
        }

        /**
         * Noise Type (0: Random Valued, 1: Salt-and-Pepper).
         */
        public Builder noiseType(Long value) {
            this.noiseType = value;
            return this;
        }

        /**
         * Vertical Field of View [range 1..180].
         */
        public Builder verticalFieldOfView(Double value) {
            this.verticalFieldOfView = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVRDeNoiseOptions build() {
            return new CreateVRDeNoiseOptions(this);
        }
    }
}
