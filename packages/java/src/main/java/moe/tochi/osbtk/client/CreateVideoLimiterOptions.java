package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Video Limiter` Color Correction effect.
 */
public final class CreateVideoLimiterOptions {
    /**
     * Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).
     */
    public final Long clipLevel;
    /**
     * Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).
     */
    public final Long clipMethod;
    /**
     * Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).
     */
    public final Long compressionBeforeClipping;
    /**
     * Gamut Warning.
     */
    public final Boolean gamutWarning;
    /**
     * Gamut Warning Color.
     */
    public final Color4 gamutWarningColor;

    private CreateVideoLimiterOptions(Builder builder) {
        this.clipLevel = builder.clipLevel;
        this.clipMethod = builder.clipMethod;
        this.compressionBeforeClipping = builder.compressionBeforeClipping;
        this.gamutWarning = builder.gamutWarning;
        this.gamutWarningColor = builder.gamutWarningColor;
    }

    /**
     * Creates options for `CreateVideoLimiterOptions` with positional values.
     */
    public CreateVideoLimiterOptions() {
        this.clipLevel = null;
        this.clipMethod = null;
        this.compressionBeforeClipping = null;
        this.gamutWarning = null;
        this.gamutWarningColor = null;
    }

    /**
     * Creates options for `CreateVideoLimiterOptions` with positional values.
     */
    public CreateVideoLimiterOptions(Long clipLevel) {
        this.clipLevel = clipLevel;
        this.clipMethod = null;
        this.compressionBeforeClipping = null;
        this.gamutWarning = null;
        this.gamutWarningColor = null;
    }

    /**
     * Creates options for `CreateVideoLimiterOptions` with positional values.
     */
    public CreateVideoLimiterOptions(Long clipLevel, Long clipMethod) {
        this.clipLevel = clipLevel;
        this.clipMethod = clipMethod;
        this.compressionBeforeClipping = null;
        this.gamutWarning = null;
        this.gamutWarningColor = null;
    }

    /**
     * Creates options for `CreateVideoLimiterOptions` with positional values.
     */
    public CreateVideoLimiterOptions(Long clipLevel, Long clipMethod, Long compressionBeforeClipping) {
        this.clipLevel = clipLevel;
        this.clipMethod = clipMethod;
        this.compressionBeforeClipping = compressionBeforeClipping;
        this.gamutWarning = null;
        this.gamutWarningColor = null;
    }

    /**
     * Creates options for `CreateVideoLimiterOptions` with positional values.
     */
    public CreateVideoLimiterOptions(Long clipLevel, Long clipMethod, Long compressionBeforeClipping, Boolean gamutWarning) {
        this.clipLevel = clipLevel;
        this.clipMethod = clipMethod;
        this.compressionBeforeClipping = compressionBeforeClipping;
        this.gamutWarning = gamutWarning;
        this.gamutWarningColor = null;
    }

    /**
     * Creates options for `CreateVideoLimiterOptions` with positional values.
     */
    public CreateVideoLimiterOptions(Long clipLevel, Long clipMethod, Long compressionBeforeClipping, Boolean gamutWarning, Color4 gamutWarningColor) {
        this.clipLevel = clipLevel;
        this.clipMethod = clipMethod;
        this.compressionBeforeClipping = compressionBeforeClipping;
        this.gamutWarning = gamutWarning;
        this.gamutWarningColor = gamutWarningColor;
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
     * Builder for {@link CreateVideoLimiterOptions}.
     */
    public static final class Builder {
        private Long clipLevel;
        private Long clipMethod;
        private Long compressionBeforeClipping;
        private Boolean gamutWarning;
        private Color4 gamutWarningColor;

        /**
         * Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).
         */
        public Builder clipLevel(Long value) {
            this.clipLevel = value;
            return this;
        }

        /**
         * Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).
         */
        public Builder clipMethod(Long value) {
            this.clipMethod = value;
            return this;
        }

        /**
         * Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).
         */
        public Builder compressionBeforeClipping(Long value) {
            this.compressionBeforeClipping = value;
            return this;
        }

        /**
         * Gamut Warning.
         */
        public Builder gamutWarning(Boolean value) {
            this.gamutWarning = value;
            return this;
        }

        /**
         * Gamut Warning Color.
         */
        public Builder gamutWarningColor(Color4 value) {
            this.gamutWarningColor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVideoLimiterOptions build() {
            return new CreateVideoLimiterOptions(this);
        }
    }
}
