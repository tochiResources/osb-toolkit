package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Brightness & Contrast` Color Correction effect.
 */
public final class CreateBrightnessContrastOptions {
    /**
     * Brightness [range -150..150].
     */
    public final Double brightness;
    /**
     * Contrast [range -100..100].
     */
    public final Double contrast;
    /**
     * Use Legacy.
     */
    public final Boolean useLegacy;

    private CreateBrightnessContrastOptions(Builder builder) {
        this.brightness = builder.brightness;
        this.contrast = builder.contrast;
        this.useLegacy = builder.useLegacy;
    }

    /**
     * Creates options for `CreateBrightnessContrastOptions` with positional values.
     */
    public CreateBrightnessContrastOptions() {
        this.brightness = null;
        this.contrast = null;
        this.useLegacy = null;
    }

    /**
     * Creates options for `CreateBrightnessContrastOptions` with positional values.
     */
    public CreateBrightnessContrastOptions(Double brightness) {
        this.brightness = brightness;
        this.contrast = null;
        this.useLegacy = null;
    }

    /**
     * Creates options for `CreateBrightnessContrastOptions` with positional values.
     */
    public CreateBrightnessContrastOptions(Double brightness, Double contrast) {
        this.brightness = brightness;
        this.contrast = contrast;
        this.useLegacy = null;
    }

    /**
     * Creates options for `CreateBrightnessContrastOptions` with positional values.
     */
    public CreateBrightnessContrastOptions(Double brightness, Double contrast, Boolean useLegacy) {
        this.brightness = brightness;
        this.contrast = contrast;
        this.useLegacy = useLegacy;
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
     * Builder for {@link CreateBrightnessContrastOptions}.
     */
    public static final class Builder {
        private Double brightness;
        private Double contrast;
        private Boolean useLegacy;

        /**
         * Brightness [range -150..150].
         */
        public Builder brightness(Double value) {
            this.brightness = value;
            return this;
        }

        /**
         * Contrast [range -100..100].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Use Legacy.
         */
        public Builder useLegacy(Boolean value) {
            this.useLegacy = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBrightnessContrastOptions build() {
            return new CreateBrightnessContrastOptions(this);
        }
    }
}
