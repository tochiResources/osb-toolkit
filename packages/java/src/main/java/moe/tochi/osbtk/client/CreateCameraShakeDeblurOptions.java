package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.
 */
public final class CreateCameraShakeDeblurOptions {
    /**
     * Blur Duration [range 1..10].
     */
    public final Double blurDuration;
    /**
     * Deblur Method (0: High Quality (slower), 1: Standard).
     */
    public final Long deblurMethod;
    /**
     * Patch Size [range 8..256].
     */
    public final Double patchSize;
    /**
     * Search Range [range 0..64].
     */
    public final Double searchRange;
    /**
     * Shake Sensitivity [range 0..100].
     */
    public final Double shakeSensitivity;
    /**
     * Show Blurry Frames.
     */
    public final Boolean showBlurryFrames;
    /**
     * Strength [range 100..200].
     */
    public final Double strength;
    /**
     * Threshold [range 0..500].
     */
    public final Double threshold;

    private CreateCameraShakeDeblurOptions(Builder builder) {
        this.blurDuration = builder.blurDuration;
        this.deblurMethod = builder.deblurMethod;
        this.patchSize = builder.patchSize;
        this.searchRange = builder.searchRange;
        this.shakeSensitivity = builder.shakeSensitivity;
        this.showBlurryFrames = builder.showBlurryFrames;
        this.strength = builder.strength;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions() {
        this.blurDuration = null;
        this.deblurMethod = null;
        this.patchSize = null;
        this.searchRange = null;
        this.shakeSensitivity = null;
        this.showBlurryFrames = null;
        this.strength = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration) {
        this.blurDuration = blurDuration;
        this.deblurMethod = null;
        this.patchSize = null;
        this.searchRange = null;
        this.shakeSensitivity = null;
        this.showBlurryFrames = null;
        this.strength = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = null;
        this.searchRange = null;
        this.shakeSensitivity = null;
        this.showBlurryFrames = null;
        this.strength = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod, Double strength) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = null;
        this.searchRange = null;
        this.shakeSensitivity = null;
        this.showBlurryFrames = null;
        this.strength = strength;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod, Double strength, Double shakeSensitivity) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = null;
        this.searchRange = null;
        this.shakeSensitivity = shakeSensitivity;
        this.showBlurryFrames = null;
        this.strength = strength;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod, Double strength, Double shakeSensitivity, Double searchRange) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = null;
        this.searchRange = searchRange;
        this.shakeSensitivity = shakeSensitivity;
        this.showBlurryFrames = null;
        this.strength = strength;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod, Double strength, Double shakeSensitivity, Double searchRange, Double patchSize) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = patchSize;
        this.searchRange = searchRange;
        this.shakeSensitivity = shakeSensitivity;
        this.showBlurryFrames = null;
        this.strength = strength;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod, Double strength, Double shakeSensitivity, Double searchRange, Double patchSize, Double threshold) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = patchSize;
        this.searchRange = searchRange;
        this.shakeSensitivity = shakeSensitivity;
        this.showBlurryFrames = null;
        this.strength = strength;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCameraShakeDeblurOptions` with positional values.
     */
    public CreateCameraShakeDeblurOptions(Double blurDuration, Long deblurMethod, Double strength, Double shakeSensitivity, Double searchRange, Double patchSize, Double threshold, Boolean showBlurryFrames) {
        this.blurDuration = blurDuration;
        this.deblurMethod = deblurMethod;
        this.patchSize = patchSize;
        this.searchRange = searchRange;
        this.shakeSensitivity = shakeSensitivity;
        this.showBlurryFrames = showBlurryFrames;
        this.strength = strength;
        this.threshold = threshold;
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
     * Builder for {@link CreateCameraShakeDeblurOptions}.
     */
    public static final class Builder {
        private Double blurDuration;
        private Long deblurMethod;
        private Double patchSize;
        private Double searchRange;
        private Double shakeSensitivity;
        private Boolean showBlurryFrames;
        private Double strength;
        private Double threshold;

        /**
         * Blur Duration [range 1..10].
         */
        public Builder blurDuration(Double value) {
            this.blurDuration = value;
            return this;
        }

        /**
         * Deblur Method (0: High Quality (slower), 1: Standard).
         */
        public Builder deblurMethod(Long value) {
            this.deblurMethod = value;
            return this;
        }

        /**
         * Patch Size [range 8..256].
         */
        public Builder patchSize(Double value) {
            this.patchSize = value;
            return this;
        }

        /**
         * Search Range [range 0..64].
         */
        public Builder searchRange(Double value) {
            this.searchRange = value;
            return this;
        }

        /**
         * Shake Sensitivity [range 0..100].
         */
        public Builder shakeSensitivity(Double value) {
            this.shakeSensitivity = value;
            return this;
        }

        /**
         * Show Blurry Frames.
         */
        public Builder showBlurryFrames(Boolean value) {
            this.showBlurryFrames = value;
            return this;
        }

        /**
         * Strength [range 100..200].
         */
        public Builder strength(Double value) {
            this.strength = value;
            return this;
        }

        /**
         * Threshold [range 0..500].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCameraShakeDeblurOptions build() {
            return new CreateCameraShakeDeblurOptions(this);
        }
    }
}
