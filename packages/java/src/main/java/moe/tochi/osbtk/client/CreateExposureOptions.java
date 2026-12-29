package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Exposure` Color Correction effect.
 */
public final class CreateExposureOptions {
    /**
     * Exposure [range -100..100].
     */
    public final Double blueBlueExposure;
    /**
     * Gamma Correction [range 0.1..10].
     */
    public final Double blueBlueGamma;
    /**
     * Offset [range -2..2].
     */
    public final Double blueBlueOffset;
    /**
     * Bypass Linear Light Conversion.
     */
    public final Boolean bypassLinearLight;
    /**
     * Channels (0: Master, 1: Individual Channels).
     */
    public final Long channels;
    /**
     * Exposure [range -100..100].
     */
    public final Double greenGreenExposure;
    /**
     * Gamma Correction [range 0.1..10].
     */
    public final Double greenGreenGamma;
    /**
     * Offset [range -2..2].
     */
    public final Double greenGreenOffset;
    /**
     * Exposure [range -100..100].
     */
    public final Double masterExposure;
    /**
     * Gamma Correction [range 0.1..10].
     */
    public final Double masterGamma;
    /**
     * Offset [range -2..2].
     */
    public final Double masterOffset;
    /**
     * Exposure [range -100..100].
     */
    public final Double redRedExposure;
    /**
     * Gamma Correction [range 0.1..10].
     */
    public final Double redRedGamma;
    /**
     * Offset [range -2..2].
     */
    public final Double redRedOffset;

    private CreateExposureOptions(Builder builder) {
        this.blueBlueExposure = builder.blueBlueExposure;
        this.blueBlueGamma = builder.blueBlueGamma;
        this.blueBlueOffset = builder.blueBlueOffset;
        this.bypassLinearLight = builder.bypassLinearLight;
        this.channels = builder.channels;
        this.greenGreenExposure = builder.greenGreenExposure;
        this.greenGreenGamma = builder.greenGreenGamma;
        this.greenGreenOffset = builder.greenGreenOffset;
        this.masterExposure = builder.masterExposure;
        this.masterGamma = builder.masterGamma;
        this.masterOffset = builder.masterOffset;
        this.redRedExposure = builder.redRedExposure;
        this.redRedGamma = builder.redRedGamma;
        this.redRedOffset = builder.redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions() {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = null;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = null;
        this.masterGamma = null;
        this.masterOffset = null;
        this.redRedExposure = null;
        this.redRedGamma = null;
        this.redRedOffset = null;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = null;
        this.masterGamma = null;
        this.masterOffset = null;
        this.redRedExposure = null;
        this.redRedGamma = null;
        this.redRedOffset = null;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = null;
        this.masterOffset = null;
        this.redRedExposure = null;
        this.redRedGamma = null;
        this.redRedOffset = null;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = null;
        this.masterOffset = masterOffset;
        this.redRedExposure = null;
        this.redRedGamma = null;
        this.redRedOffset = null;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = null;
        this.redRedGamma = null;
        this.redRedOffset = null;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = null;
        this.redRedOffset = null;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = null;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = null;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = null;
        this.greenGreenOffset = null;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = null;
        this.greenGreenOffset = greenGreenOffset;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset, Double greenGreenGamma) {
        this.blueBlueExposure = null;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenOffset = greenGreenOffset;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset, Double greenGreenGamma, Double blueBlueExposure) {
        this.blueBlueExposure = blueBlueExposure;
        this.blueBlueGamma = null;
        this.blueBlueOffset = null;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenOffset = greenGreenOffset;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset, Double greenGreenGamma, Double blueBlueExposure, Double blueBlueOffset) {
        this.blueBlueExposure = blueBlueExposure;
        this.blueBlueGamma = null;
        this.blueBlueOffset = blueBlueOffset;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenOffset = greenGreenOffset;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset, Double greenGreenGamma, Double blueBlueExposure, Double blueBlueOffset, Double blueBlueGamma) {
        this.blueBlueExposure = blueBlueExposure;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueOffset = blueBlueOffset;
        this.bypassLinearLight = null;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenOffset = greenGreenOffset;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
    }

    /**
     * Creates options for `CreateExposureOptions` with positional values.
     */
    public CreateExposureOptions(Long channels, Double masterExposure, Double masterOffset, Double masterGamma, Double redRedExposure, Double redRedOffset, Double redRedGamma, Double greenGreenExposure, Double greenGreenOffset, Double greenGreenGamma, Double blueBlueExposure, Double blueBlueOffset, Double blueBlueGamma, Boolean bypassLinearLight) {
        this.blueBlueExposure = blueBlueExposure;
        this.blueBlueGamma = blueBlueGamma;
        this.blueBlueOffset = blueBlueOffset;
        this.bypassLinearLight = bypassLinearLight;
        this.channels = channels;
        this.greenGreenExposure = greenGreenExposure;
        this.greenGreenGamma = greenGreenGamma;
        this.greenGreenOffset = greenGreenOffset;
        this.masterExposure = masterExposure;
        this.masterGamma = masterGamma;
        this.masterOffset = masterOffset;
        this.redRedExposure = redRedExposure;
        this.redRedGamma = redRedGamma;
        this.redRedOffset = redRedOffset;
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
     * Builder for {@link CreateExposureOptions}.
     */
    public static final class Builder {
        private Double blueBlueExposure;
        private Double blueBlueGamma;
        private Double blueBlueOffset;
        private Boolean bypassLinearLight;
        private Long channels;
        private Double greenGreenExposure;
        private Double greenGreenGamma;
        private Double greenGreenOffset;
        private Double masterExposure;
        private Double masterGamma;
        private Double masterOffset;
        private Double redRedExposure;
        private Double redRedGamma;
        private Double redRedOffset;

        /**
         * Exposure [range -100..100].
         */
        public Builder blueBlueExposure(Double value) {
            this.blueBlueExposure = value;
            return this;
        }

        /**
         * Gamma Correction [range 0.1..10].
         */
        public Builder blueBlueGamma(Double value) {
            this.blueBlueGamma = value;
            return this;
        }

        /**
         * Offset [range -2..2].
         */
        public Builder blueBlueOffset(Double value) {
            this.blueBlueOffset = value;
            return this;
        }

        /**
         * Bypass Linear Light Conversion.
         */
        public Builder bypassLinearLight(Boolean value) {
            this.bypassLinearLight = value;
            return this;
        }

        /**
         * Channels (0: Master, 1: Individual Channels).
         */
        public Builder channels(Long value) {
            this.channels = value;
            return this;
        }

        /**
         * Exposure [range -100..100].
         */
        public Builder greenGreenExposure(Double value) {
            this.greenGreenExposure = value;
            return this;
        }

        /**
         * Gamma Correction [range 0.1..10].
         */
        public Builder greenGreenGamma(Double value) {
            this.greenGreenGamma = value;
            return this;
        }

        /**
         * Offset [range -2..2].
         */
        public Builder greenGreenOffset(Double value) {
            this.greenGreenOffset = value;
            return this;
        }

        /**
         * Exposure [range -100..100].
         */
        public Builder masterExposure(Double value) {
            this.masterExposure = value;
            return this;
        }

        /**
         * Gamma Correction [range 0.1..10].
         */
        public Builder masterGamma(Double value) {
            this.masterGamma = value;
            return this;
        }

        /**
         * Offset [range -2..2].
         */
        public Builder masterOffset(Double value) {
            this.masterOffset = value;
            return this;
        }

        /**
         * Exposure [range -100..100].
         */
        public Builder redRedExposure(Double value) {
            this.redRedExposure = value;
            return this;
        }

        /**
         * Gamma Correction [range 0.1..10].
         */
        public Builder redRedGamma(Double value) {
            this.redRedGamma = value;
            return this;
        }

        /**
         * Offset [range -2..2].
         */
        public Builder redRedOffset(Double value) {
            this.redRedOffset = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateExposureOptions build() {
            return new CreateExposureOptions(this);
        }
    }
}
