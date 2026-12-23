package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Set Channels` Channel effect.
 */
public final class CreateSetChannelsOptions {
    /**
     * Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     */
    public final Long setAlphaTo;
    /**
     * Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     */
    public final Long setBlueTo;
    /**
     * Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     */
    public final Long setGreenTo;
    /**
     * Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
     */
    public final Long setRedTo;
    /**
     * Source Layer 1.
     */
    public final Integer sourceLayer1;
    /**
     * Source Layer 2.
     */
    public final Integer sourceLayer2;
    /**
     * Source Layer 3.
     */
    public final Integer sourceLayer3;
    /**
     * Source Layer 4.
     */
    public final Integer sourceLayer4;
    /**
     * Stretch Layers to Fit.
     */
    public final Boolean stretchLayersToFit;

    private CreateSetChannelsOptions(Builder builder) {
        this.setAlphaTo = builder.setAlphaTo;
        this.setBlueTo = builder.setBlueTo;
        this.setGreenTo = builder.setGreenTo;
        this.setRedTo = builder.setRedTo;
        this.sourceLayer1 = builder.sourceLayer1;
        this.sourceLayer2 = builder.sourceLayer2;
        this.sourceLayer3 = builder.sourceLayer3;
        this.sourceLayer4 = builder.sourceLayer4;
        this.stretchLayersToFit = builder.stretchLayersToFit;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions() {
        this.setAlphaTo = null;
        this.setBlueTo = null;
        this.setGreenTo = null;
        this.setRedTo = null;
        this.sourceLayer1 = null;
        this.sourceLayer2 = null;
        this.sourceLayer3 = null;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1) {
        this.setAlphaTo = null;
        this.setBlueTo = null;
        this.setGreenTo = null;
        this.setRedTo = null;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = null;
        this.sourceLayer3 = null;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo) {
        this.setAlphaTo = null;
        this.setBlueTo = null;
        this.setGreenTo = null;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = null;
        this.sourceLayer3 = null;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2) {
        this.setAlphaTo = null;
        this.setBlueTo = null;
        this.setGreenTo = null;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = null;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo) {
        this.setAlphaTo = null;
        this.setBlueTo = null;
        this.setGreenTo = setGreenTo;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = null;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo, Integer sourceLayer3) {
        this.setAlphaTo = null;
        this.setBlueTo = null;
        this.setGreenTo = setGreenTo;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = sourceLayer3;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo, Integer sourceLayer3, Long setBlueTo) {
        this.setAlphaTo = null;
        this.setBlueTo = setBlueTo;
        this.setGreenTo = setGreenTo;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = sourceLayer3;
        this.sourceLayer4 = null;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo, Integer sourceLayer3, Long setBlueTo, Integer sourceLayer4) {
        this.setAlphaTo = null;
        this.setBlueTo = setBlueTo;
        this.setGreenTo = setGreenTo;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = sourceLayer3;
        this.sourceLayer4 = sourceLayer4;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo, Integer sourceLayer3, Long setBlueTo, Integer sourceLayer4, Long setAlphaTo) {
        this.setAlphaTo = setAlphaTo;
        this.setBlueTo = setBlueTo;
        this.setGreenTo = setGreenTo;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = sourceLayer3;
        this.sourceLayer4 = sourceLayer4;
        this.stretchLayersToFit = null;
    }

    /**
     * Creates options for `CreateSetChannelsOptions` with positional values.
     */
    public CreateSetChannelsOptions(Integer sourceLayer1, Long setRedTo, Integer sourceLayer2, Long setGreenTo, Integer sourceLayer3, Long setBlueTo, Integer sourceLayer4, Long setAlphaTo, Boolean stretchLayersToFit) {
        this.setAlphaTo = setAlphaTo;
        this.setBlueTo = setBlueTo;
        this.setGreenTo = setGreenTo;
        this.setRedTo = setRedTo;
        this.sourceLayer1 = sourceLayer1;
        this.sourceLayer2 = sourceLayer2;
        this.sourceLayer3 = sourceLayer3;
        this.sourceLayer4 = sourceLayer4;
        this.stretchLayersToFit = stretchLayersToFit;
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
     * Builder for {@link CreateSetChannelsOptions}.
     */
    public static final class Builder {
        private Long setAlphaTo;
        private Long setBlueTo;
        private Long setGreenTo;
        private Long setRedTo;
        private Integer sourceLayer1;
        private Integer sourceLayer2;
        private Integer sourceLayer3;
        private Integer sourceLayer4;
        private Boolean stretchLayersToFit;

        /**
         * Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
         */
        public Builder setAlphaTo(Long value) {
            this.setAlphaTo = value;
            return this;
        }

        /**
         * Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
         */
        public Builder setBlueTo(Long value) {
            this.setBlueTo = value;
            return this;
        }

        /**
         * Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
         */
        public Builder setGreenTo(Long value) {
            this.setGreenTo = value;
            return this;
        }

        /**
         * Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
         */
        public Builder setRedTo(Long value) {
            this.setRedTo = value;
            return this;
        }

        /**
         * Source Layer 1.
         */
        public Builder sourceLayer1(Integer value) {
            this.sourceLayer1 = value;
            return this;
        }

        /**
         * Source Layer 2.
         */
        public Builder sourceLayer2(Integer value) {
            this.sourceLayer2 = value;
            return this;
        }

        /**
         * Source Layer 3.
         */
        public Builder sourceLayer3(Integer value) {
            this.sourceLayer3 = value;
            return this;
        }

        /**
         * Source Layer 4.
         */
        public Builder sourceLayer4(Integer value) {
            this.sourceLayer4 = value;
            return this;
        }

        /**
         * Stretch Layers to Fit.
         */
        public Builder stretchLayersToFit(Boolean value) {
            this.stretchLayersToFit = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSetChannelsOptions build() {
            return new CreateSetChannelsOptions(this);
        }
    }
}
