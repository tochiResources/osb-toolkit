package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `OCIO CDL Transform` Color Correction effect.
 */
public final class CreateOCIOCDLTransformOptions {
    /**
     * CCC ID.
     */
    public final String cccId;
    /**
     * Direction (0: Forward, 1: Inverse).
     */
    public final Long direction;
    /**
     * File.
     */
    public final String file;
    /**
     * Offset Blue [range -100..100].
     */
    public final Double offsetBlue;
    /**
     * Offset Green [range -100..100].
     */
    public final Double offsetGreen;
    /**
     * Offset Red [range -100..100].
     */
    public final Double offsetRed;
    /**
     * Power Blue [range 0..100].
     */
    public final Double powerBlue;
    /**
     * Power Green [range 0..100].
     */
    public final Double powerGreen;
    /**
     * Power Red [range 0..100].
     */
    public final Double powerRed;
    /**
     * Saturation [range 0..100].
     */
    public final Double saturation;
    /**
     * Slope Blue [range 0..100].
     */
    public final Double slopeBlue;
    /**
     * Slope Green [range 0..100].
     */
    public final Double slopeGreen;
    /**
     * Slope Red [range 0..100].
     */
    public final Double slopeRed;
    /**
     * Style (0: ASC CDL v1.2, 1: No Clamp).
     */
    public final Long style;

    private CreateOCIOCDLTransformOptions(Builder builder) {
        this.cccId = builder.cccId;
        this.direction = builder.direction;
        this.file = builder.file;
        this.offsetBlue = builder.offsetBlue;
        this.offsetGreen = builder.offsetGreen;
        this.offsetRed = builder.offsetRed;
        this.powerBlue = builder.powerBlue;
        this.powerGreen = builder.powerGreen;
        this.powerRed = builder.powerRed;
        this.saturation = builder.saturation;
        this.slopeBlue = builder.slopeBlue;
        this.slopeGreen = builder.slopeGreen;
        this.slopeRed = builder.slopeRed;
        this.style = builder.style;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions() {
        this.cccId = null;
        this.direction = null;
        this.file = null;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = null;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = null;
        this.slopeGreen = null;
        this.slopeRed = null;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file) {
        this.cccId = null;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = null;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = null;
        this.slopeGreen = null;
        this.slopeRed = null;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = null;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = null;
        this.slopeGreen = null;
        this.slopeRed = null;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = null;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = null;
        this.slopeGreen = null;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = null;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = null;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = null;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = null;
        this.offsetRed = offsetRed;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = null;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = null;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = null;
        this.powerGreen = null;
        this.powerRed = powerRed;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed, Double powerGreen) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = null;
        this.powerGreen = powerGreen;
        this.powerRed = powerRed;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed, Double powerGreen, Double powerBlue) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = powerBlue;
        this.powerGreen = powerGreen;
        this.powerRed = powerRed;
        this.saturation = null;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed, Double powerGreen, Double powerBlue, Double saturation) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = powerBlue;
        this.powerGreen = powerGreen;
        this.powerRed = powerRed;
        this.saturation = saturation;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = null;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed, Double powerGreen, Double powerBlue, Double saturation, Long style) {
        this.cccId = cccId;
        this.direction = null;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = powerBlue;
        this.powerGreen = powerGreen;
        this.powerRed = powerRed;
        this.saturation = saturation;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = style;
    }

    /**
     * Creates options for `CreateOCIOCDLTransformOptions` with positional values.
     */
    public CreateOCIOCDLTransformOptions(String file, String cccId, Double slopeRed, Double slopeGreen, Double slopeBlue, Double offsetRed, Double offsetGreen, Double offsetBlue, Double powerRed, Double powerGreen, Double powerBlue, Double saturation, Long style, Long direction) {
        this.cccId = cccId;
        this.direction = direction;
        this.file = file;
        this.offsetBlue = offsetBlue;
        this.offsetGreen = offsetGreen;
        this.offsetRed = offsetRed;
        this.powerBlue = powerBlue;
        this.powerGreen = powerGreen;
        this.powerRed = powerRed;
        this.saturation = saturation;
        this.slopeBlue = slopeBlue;
        this.slopeGreen = slopeGreen;
        this.slopeRed = slopeRed;
        this.style = style;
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
     * Builder for {@link CreateOCIOCDLTransformOptions}.
     */
    public static final class Builder {
        private String cccId;
        private Long direction;
        private String file;
        private Double offsetBlue;
        private Double offsetGreen;
        private Double offsetRed;
        private Double powerBlue;
        private Double powerGreen;
        private Double powerRed;
        private Double saturation;
        private Double slopeBlue;
        private Double slopeGreen;
        private Double slopeRed;
        private Long style;

        /**
         * CCC ID.
         */
        public Builder cccId(String value) {
            this.cccId = value;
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
         * File.
         */
        public Builder file(String value) {
            this.file = value;
            return this;
        }

        /**
         * Offset Blue [range -100..100].
         */
        public Builder offsetBlue(Double value) {
            this.offsetBlue = value;
            return this;
        }

        /**
         * Offset Green [range -100..100].
         */
        public Builder offsetGreen(Double value) {
            this.offsetGreen = value;
            return this;
        }

        /**
         * Offset Red [range -100..100].
         */
        public Builder offsetRed(Double value) {
            this.offsetRed = value;
            return this;
        }

        /**
         * Power Blue [range 0..100].
         */
        public Builder powerBlue(Double value) {
            this.powerBlue = value;
            return this;
        }

        /**
         * Power Green [range 0..100].
         */
        public Builder powerGreen(Double value) {
            this.powerGreen = value;
            return this;
        }

        /**
         * Power Red [range 0..100].
         */
        public Builder powerRed(Double value) {
            this.powerRed = value;
            return this;
        }

        /**
         * Saturation [range 0..100].
         */
        public Builder saturation(Double value) {
            this.saturation = value;
            return this;
        }

        /**
         * Slope Blue [range 0..100].
         */
        public Builder slopeBlue(Double value) {
            this.slopeBlue = value;
            return this;
        }

        /**
         * Slope Green [range 0..100].
         */
        public Builder slopeGreen(Double value) {
            this.slopeGreen = value;
            return this;
        }

        /**
         * Slope Red [range 0..100].
         */
        public Builder slopeRed(Double value) {
            this.slopeRed = value;
            return this;
        }

        /**
         * Style (0: ASC CDL v1.2, 1: No Clamp).
         */
        public Builder style(Long value) {
            this.style = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOCIOCDLTransformOptions build() {
            return new CreateOCIOCDLTransformOptions(this);
        }
    }
}
