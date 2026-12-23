package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `OCIO Look Transform` Color Correction effect.
 */
public final class CreateOCIOLookTransformOptions {
    /**
     * Configuration (0: Built-in (EffectCraft minimal)).
     */
    public final Long config;
    /**
     * Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     */
    public final Long destination;
    /**
     * Direction (0: Forward, 1: Inverse).
     */
    public final Long direction;
    /**
     * Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).
     */
    public final Long look;
    /**
     * Looks.
     */
    public final String looks;
    /**
     * Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
     */
    public final Long source;

    private CreateOCIOLookTransformOptions(Builder builder) {
        this.config = builder.config;
        this.destination = builder.destination;
        this.direction = builder.direction;
        this.look = builder.look;
        this.looks = builder.looks;
        this.source = builder.source;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions() {
        this.config = null;
        this.destination = null;
        this.direction = null;
        this.look = null;
        this.looks = null;
        this.source = null;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions(Long config) {
        this.config = config;
        this.destination = null;
        this.direction = null;
        this.look = null;
        this.looks = null;
        this.source = null;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions(Long config, Long source) {
        this.config = config;
        this.destination = null;
        this.direction = null;
        this.look = null;
        this.looks = null;
        this.source = source;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions(Long config, Long source, Long destination) {
        this.config = config;
        this.destination = destination;
        this.direction = null;
        this.look = null;
        this.looks = null;
        this.source = source;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions(Long config, Long source, Long destination, Long look) {
        this.config = config;
        this.destination = destination;
        this.direction = null;
        this.look = look;
        this.looks = null;
        this.source = source;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions(Long config, Long source, Long destination, Long look, String looks) {
        this.config = config;
        this.destination = destination;
        this.direction = null;
        this.look = look;
        this.looks = looks;
        this.source = source;
    }

    /**
     * Creates options for `CreateOCIOLookTransformOptions` with positional values.
     */
    public CreateOCIOLookTransformOptions(Long config, Long source, Long destination, Long look, String looks, Long direction) {
        this.config = config;
        this.destination = destination;
        this.direction = direction;
        this.look = look;
        this.looks = looks;
        this.source = source;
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
     * Builder for {@link CreateOCIOLookTransformOptions}.
     */
    public static final class Builder {
        private Long config;
        private Long destination;
        private Long direction;
        private Long look;
        private String looks;
        private Long source;

        /**
         * Configuration (0: Built-in (EffectCraft minimal)).
         */
        public Builder config(Long value) {
            this.config = value;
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
         * Direction (0: Forward, 1: Inverse).
         */
        public Builder direction(Long value) {
            this.direction = value;
            return this;
        }

        /**
         * Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).
         */
        public Builder look(Long value) {
            this.look = value;
            return this;
        }

        /**
         * Looks.
         */
        public Builder looks(String value) {
            this.looks = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOCIOLookTransformOptions build() {
            return new CreateOCIOLookTransformOptions(this);
        }
    }
}
