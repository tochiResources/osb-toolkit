package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `OCIO Color Space Transform` Color Correction effect.
 */
public final class CreateOCIOColorSpaceTransformOptions {
    /**
     * Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
     */
    public final Long config;
    /**
     * Config File (.ocio).
     */
    public final String configFile;
    /**
     * Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     */
    public final Long destination;
    /**
     * Destination (config name).
     */
    public final String destinationName;
    /**
     * Direction (0: Forward, 1: Inverse).
     */
    public final Long direction;
    /**
     * Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     */
    public final Long source;
    /**
     * Source (config name).
     */
    public final String sourceName;

    private CreateOCIOColorSpaceTransformOptions(Builder builder) {
        this.config = builder.config;
        this.configFile = builder.configFile;
        this.destination = builder.destination;
        this.destinationName = builder.destinationName;
        this.direction = builder.direction;
        this.source = builder.source;
        this.sourceName = builder.sourceName;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions() {
        this.config = null;
        this.configFile = null;
        this.destination = null;
        this.destinationName = null;
        this.direction = null;
        this.source = null;
        this.sourceName = null;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config) {
        this.config = config;
        this.configFile = null;
        this.destination = null;
        this.destinationName = null;
        this.direction = null;
        this.source = null;
        this.sourceName = null;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config, String configFile) {
        this.config = config;
        this.configFile = configFile;
        this.destination = null;
        this.destinationName = null;
        this.direction = null;
        this.source = null;
        this.sourceName = null;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config, String configFile, Long source) {
        this.config = config;
        this.configFile = configFile;
        this.destination = null;
        this.destinationName = null;
        this.direction = null;
        this.source = source;
        this.sourceName = null;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config, String configFile, Long source, String sourceName) {
        this.config = config;
        this.configFile = configFile;
        this.destination = null;
        this.destinationName = null;
        this.direction = null;
        this.source = source;
        this.sourceName = sourceName;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config, String configFile, Long source, String sourceName, Long destination) {
        this.config = config;
        this.configFile = configFile;
        this.destination = destination;
        this.destinationName = null;
        this.direction = null;
        this.source = source;
        this.sourceName = sourceName;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config, String configFile, Long source, String sourceName, Long destination, String destinationName) {
        this.config = config;
        this.configFile = configFile;
        this.destination = destination;
        this.destinationName = destinationName;
        this.direction = null;
        this.source = source;
        this.sourceName = sourceName;
    }

    /**
     * Creates options for `CreateOCIOColorSpaceTransformOptions` with positional values.
     */
    public CreateOCIOColorSpaceTransformOptions(Long config, String configFile, Long source, String sourceName, Long destination, String destinationName, Long direction) {
        this.config = config;
        this.configFile = configFile;
        this.destination = destination;
        this.destinationName = destinationName;
        this.direction = direction;
        this.source = source;
        this.sourceName = sourceName;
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
     * Builder for {@link CreateOCIOColorSpaceTransformOptions}.
     */
    public static final class Builder {
        private Long config;
        private String configFile;
        private Long destination;
        private String destinationName;
        private Long direction;
        private Long source;
        private String sourceName;

        /**
         * Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
         */
        public Builder config(Long value) {
            this.config = value;
            return this;
        }

        /**
         * Config File (.ocio).
         */
        public Builder configFile(String value) {
            this.configFile = value;
            return this;
        }

        /**
         * Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
         */
        public Builder destination(Long value) {
            this.destination = value;
            return this;
        }

        /**
         * Destination (config name).
         */
        public Builder destinationName(String value) {
            this.destinationName = value;
            return this;
        }

        /**
         * Direction (0: Forward, 1: Inverse).
         */
        public Builder direction(Long value) {
            this.direction = value;
            return this;
        }

        /**
         * Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
         */
        public Builder source(Long value) {
            this.source = value;
            return this;
        }

        /**
         * Source (config name).
         */
        public Builder sourceName(String value) {
            this.sourceName = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOCIOColorSpaceTransformOptions build() {
            return new CreateOCIOColorSpaceTransformOptions(this);
        }
    }
}
