package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Shift Channels` Channel effect.
 */
public final class CreateShiftChannelsOptions {
    /**
     * Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     */
    public final Long takeAlphaFrom;
    /**
     * Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     */
    public final Long takeBlueFrom;
    /**
     * Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     */
    public final Long takeGreenFrom;
    /**
     * Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
     */
    public final Long takeRedFrom;

    private CreateShiftChannelsOptions(Builder builder) {
        this.takeAlphaFrom = builder.takeAlphaFrom;
        this.takeBlueFrom = builder.takeBlueFrom;
        this.takeGreenFrom = builder.takeGreenFrom;
        this.takeRedFrom = builder.takeRedFrom;
    }

    /**
     * Creates options for `CreateShiftChannelsOptions` with positional values.
     */
    public CreateShiftChannelsOptions() {
        this.takeAlphaFrom = null;
        this.takeBlueFrom = null;
        this.takeGreenFrom = null;
        this.takeRedFrom = null;
    }

    /**
     * Creates options for `CreateShiftChannelsOptions` with positional values.
     */
    public CreateShiftChannelsOptions(Long takeAlphaFrom) {
        this.takeAlphaFrom = takeAlphaFrom;
        this.takeBlueFrom = null;
        this.takeGreenFrom = null;
        this.takeRedFrom = null;
    }

    /**
     * Creates options for `CreateShiftChannelsOptions` with positional values.
     */
    public CreateShiftChannelsOptions(Long takeAlphaFrom, Long takeRedFrom) {
        this.takeAlphaFrom = takeAlphaFrom;
        this.takeBlueFrom = null;
        this.takeGreenFrom = null;
        this.takeRedFrom = takeRedFrom;
    }

    /**
     * Creates options for `CreateShiftChannelsOptions` with positional values.
     */
    public CreateShiftChannelsOptions(Long takeAlphaFrom, Long takeRedFrom, Long takeGreenFrom) {
        this.takeAlphaFrom = takeAlphaFrom;
        this.takeBlueFrom = null;
        this.takeGreenFrom = takeGreenFrom;
        this.takeRedFrom = takeRedFrom;
    }

    /**
     * Creates options for `CreateShiftChannelsOptions` with positional values.
     */
    public CreateShiftChannelsOptions(Long takeAlphaFrom, Long takeRedFrom, Long takeGreenFrom, Long takeBlueFrom) {
        this.takeAlphaFrom = takeAlphaFrom;
        this.takeBlueFrom = takeBlueFrom;
        this.takeGreenFrom = takeGreenFrom;
        this.takeRedFrom = takeRedFrom;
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
     * Builder for {@link CreateShiftChannelsOptions}.
     */
    public static final class Builder {
        private Long takeAlphaFrom;
        private Long takeBlueFrom;
        private Long takeGreenFrom;
        private Long takeRedFrom;

        /**
         * Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
         */
        public Builder takeAlphaFrom(Long value) {
            this.takeAlphaFrom = value;
            return this;
        }

        /**
         * Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
         */
        public Builder takeBlueFrom(Long value) {
            this.takeBlueFrom = value;
            return this;
        }

        /**
         * Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
         */
        public Builder takeGreenFrom(Long value) {
            this.takeGreenFrom = value;
            return this;
        }

        /**
         * Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
         */
        public Builder takeRedFrom(Long value) {
            this.takeRedFrom = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateShiftChannelsOptions build() {
            return new CreateShiftChannelsOptions(this);
        }
    }
}
