package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Broadcast Colors` Color Correction effect.
 */
public final class CreateBroadcastColorsOptions {
    /**
     * How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
     */
    public final Long howToMakeSafe;
    /**
     * Broadcast Locale (0: NTSC, 1: PAL).
     */
    public final Long locale;
    /**
     * Maximum Signal Amplitude (IRE) [range 90..120].
     */
    public final Double maxSignal;

    private CreateBroadcastColorsOptions(Builder builder) {
        this.howToMakeSafe = builder.howToMakeSafe;
        this.locale = builder.locale;
        this.maxSignal = builder.maxSignal;
    }

    /**
     * Creates options for `CreateBroadcastColorsOptions` with positional values.
     */
    public CreateBroadcastColorsOptions() {
        this.howToMakeSafe = null;
        this.locale = null;
        this.maxSignal = null;
    }

    /**
     * Creates options for `CreateBroadcastColorsOptions` with positional values.
     */
    public CreateBroadcastColorsOptions(Long locale) {
        this.howToMakeSafe = null;
        this.locale = locale;
        this.maxSignal = null;
    }

    /**
     * Creates options for `CreateBroadcastColorsOptions` with positional values.
     */
    public CreateBroadcastColorsOptions(Long locale, Long howToMakeSafe) {
        this.howToMakeSafe = howToMakeSafe;
        this.locale = locale;
        this.maxSignal = null;
    }

    /**
     * Creates options for `CreateBroadcastColorsOptions` with positional values.
     */
    public CreateBroadcastColorsOptions(Long locale, Long howToMakeSafe, Double maxSignal) {
        this.howToMakeSafe = howToMakeSafe;
        this.locale = locale;
        this.maxSignal = maxSignal;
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
     * Builder for {@link CreateBroadcastColorsOptions}.
     */
    public static final class Builder {
        private Long howToMakeSafe;
        private Long locale;
        private Double maxSignal;

        /**
         * How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
         */
        public Builder howToMakeSafe(Long value) {
            this.howToMakeSafe = value;
            return this;
        }

        /**
         * Broadcast Locale (0: NTSC, 1: PAL).
         */
        public Builder locale(Long value) {
            this.locale = value;
            return this;
        }

        /**
         * Maximum Signal Amplitude (IRE) [range 90..120].
         */
        public Builder maxSignal(Double value) {
            this.maxSignal = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBroadcastColorsOptions build() {
            return new CreateBroadcastColorsOptions(this);
        }
    }
}
