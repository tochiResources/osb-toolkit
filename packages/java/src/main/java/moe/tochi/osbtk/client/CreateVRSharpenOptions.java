package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Sharpen` Immersive Video effect.
 */
public final class CreateVRSharpenOptions {
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Sharpen Amount [range 0..100].
     */
    public final Double sharpenAmount;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRSharpenOptions(Builder builder) {
        this.frameLayout = builder.frameLayout;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.sharpenAmount = builder.sharpenAmount;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRSharpenOptions` with positional values.
     */
    public CreateVRSharpenOptions() {
        this.frameLayout = null;
        this.horizontalFieldOfView = null;
        this.sharpenAmount = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRSharpenOptions` with positional values.
     */
    public CreateVRSharpenOptions(Long frameLayout) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = null;
        this.sharpenAmount = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRSharpenOptions` with positional values.
     */
    public CreateVRSharpenOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.sharpenAmount = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRSharpenOptions` with positional values.
     */
    public CreateVRSharpenOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.sharpenAmount = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRSharpenOptions` with positional values.
     */
    public CreateVRSharpenOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Double sharpenAmount) {
        this.frameLayout = frameLayout;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.sharpenAmount = sharpenAmount;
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
     * Builder for {@link CreateVRSharpenOptions}.
     */
    public static final class Builder {
        private Long frameLayout;
        private Double horizontalFieldOfView;
        private Double sharpenAmount;
        private Double verticalFieldOfView;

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
         * Sharpen Amount [range 0..100].
         */
        public Builder sharpenAmount(Double value) {
            this.sharpenAmount = value;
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
        public CreateVRSharpenOptions build() {
            return new CreateVRSharpenOptions(this);
        }
    }
}
