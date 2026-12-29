package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Blur` Immersive Video effect.
 */
public final class CreateVRBlurOptions {
    /**
     * Blurriness [range 0..1000].
     */
    public final Double blurriness;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRBlurOptions(Builder builder) {
        this.blurriness = builder.blurriness;
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRBlurOptions` with positional values.
     */
    public CreateVRBlurOptions() {
        this.blurriness = null;
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRBlurOptions` with positional values.
     */
    public CreateVRBlurOptions(Long frameLayout) {
        this.blurriness = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRBlurOptions` with positional values.
     */
    public CreateVRBlurOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.blurriness = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRBlurOptions` with positional values.
     */
    public CreateVRBlurOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.blurriness = null;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRBlurOptions` with positional values.
     */
    public CreateVRBlurOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double blurriness) {
        this.blurriness = blurriness;
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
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
     * Builder for {@link CreateVRBlurOptions}.
     */
    public static final class Builder {
        private Double blurriness;
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Double verticalFieldOfView;

        /**
         * Blurriness [range 0..1000].
         */
        public Builder blurriness(Double value) {
            this.blurriness = value;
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
        public CreateVRBlurOptions build() {
            return new CreateVRBlurOptions(this);
        }
    }
}
