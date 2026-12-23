package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Change to Color` Color Correction effect.
 */
public final class CreateChangeToColorOptions {
    /**
     * Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation).
     */
    public final Long change;
    /**
     * Change By (0: Setting To Color, 1: Transforming To Color).
     */
    public final Long changeBy;
    /**
     * From.
     */
    public final Color4 from;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;
    /**
     * To.
     */
    public final Color4 to;
    /**
     * Hue [range 0..100].
     */
    public final Double toleranceGroupHue;
    /**
     * Lightness [range 0..100].
     */
    public final Double toleranceGroupLightness;
    /**
     * Saturation [range 0..100].
     */
    public final Double toleranceGroupSaturation;
    /**
     * View Correction Matte.
     */
    public final Boolean viewCorrectionMatte;

    private CreateChangeToColorOptions(Builder builder) {
        this.change = builder.change;
        this.changeBy = builder.changeBy;
        this.from = builder.from;
        this.softness = builder.softness;
        this.to = builder.to;
        this.toleranceGroupHue = builder.toleranceGroupHue;
        this.toleranceGroupLightness = builder.toleranceGroupLightness;
        this.toleranceGroupSaturation = builder.toleranceGroupSaturation;
        this.viewCorrectionMatte = builder.viewCorrectionMatte;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions() {
        this.change = null;
        this.changeBy = null;
        this.from = null;
        this.softness = null;
        this.to = null;
        this.toleranceGroupHue = null;
        this.toleranceGroupLightness = null;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from) {
        this.change = null;
        this.changeBy = null;
        this.from = from;
        this.softness = null;
        this.to = null;
        this.toleranceGroupHue = null;
        this.toleranceGroupLightness = null;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to) {
        this.change = null;
        this.changeBy = null;
        this.from = from;
        this.softness = null;
        this.to = to;
        this.toleranceGroupHue = null;
        this.toleranceGroupLightness = null;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change) {
        this.change = change;
        this.changeBy = null;
        this.from = from;
        this.softness = null;
        this.to = to;
        this.toleranceGroupHue = null;
        this.toleranceGroupLightness = null;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change, Long changeBy) {
        this.change = change;
        this.changeBy = changeBy;
        this.from = from;
        this.softness = null;
        this.to = to;
        this.toleranceGroupHue = null;
        this.toleranceGroupLightness = null;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change, Long changeBy, Double toleranceGroupHue) {
        this.change = change;
        this.changeBy = changeBy;
        this.from = from;
        this.softness = null;
        this.to = to;
        this.toleranceGroupHue = toleranceGroupHue;
        this.toleranceGroupLightness = null;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change, Long changeBy, Double toleranceGroupHue, Double toleranceGroupLightness) {
        this.change = change;
        this.changeBy = changeBy;
        this.from = from;
        this.softness = null;
        this.to = to;
        this.toleranceGroupHue = toleranceGroupHue;
        this.toleranceGroupLightness = toleranceGroupLightness;
        this.toleranceGroupSaturation = null;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change, Long changeBy, Double toleranceGroupHue, Double toleranceGroupLightness, Double toleranceGroupSaturation) {
        this.change = change;
        this.changeBy = changeBy;
        this.from = from;
        this.softness = null;
        this.to = to;
        this.toleranceGroupHue = toleranceGroupHue;
        this.toleranceGroupLightness = toleranceGroupLightness;
        this.toleranceGroupSaturation = toleranceGroupSaturation;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change, Long changeBy, Double toleranceGroupHue, Double toleranceGroupLightness, Double toleranceGroupSaturation, Double softness) {
        this.change = change;
        this.changeBy = changeBy;
        this.from = from;
        this.softness = softness;
        this.to = to;
        this.toleranceGroupHue = toleranceGroupHue;
        this.toleranceGroupLightness = toleranceGroupLightness;
        this.toleranceGroupSaturation = toleranceGroupSaturation;
        this.viewCorrectionMatte = null;
    }

    /**
     * Creates options for `CreateChangeToColorOptions` with positional values.
     */
    public CreateChangeToColorOptions(Color4 from, Color4 to, Long change, Long changeBy, Double toleranceGroupHue, Double toleranceGroupLightness, Double toleranceGroupSaturation, Double softness, Boolean viewCorrectionMatte) {
        this.change = change;
        this.changeBy = changeBy;
        this.from = from;
        this.softness = softness;
        this.to = to;
        this.toleranceGroupHue = toleranceGroupHue;
        this.toleranceGroupLightness = toleranceGroupLightness;
        this.toleranceGroupSaturation = toleranceGroupSaturation;
        this.viewCorrectionMatte = viewCorrectionMatte;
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
     * Builder for {@link CreateChangeToColorOptions}.
     */
    public static final class Builder {
        private Long change;
        private Long changeBy;
        private Color4 from;
        private Double softness;
        private Color4 to;
        private Double toleranceGroupHue;
        private Double toleranceGroupLightness;
        private Double toleranceGroupSaturation;
        private Boolean viewCorrectionMatte;

        /**
         * Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation).
         */
        public Builder change(Long value) {
            this.change = value;
            return this;
        }

        /**
         * Change By (0: Setting To Color, 1: Transforming To Color).
         */
        public Builder changeBy(Long value) {
            this.changeBy = value;
            return this;
        }

        /**
         * From.
         */
        public Builder from(Color4 value) {
            this.from = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * To.
         */
        public Builder to(Color4 value) {
            this.to = value;
            return this;
        }

        /**
         * Hue [range 0..100].
         */
        public Builder toleranceGroupHue(Double value) {
            this.toleranceGroupHue = value;
            return this;
        }

        /**
         * Lightness [range 0..100].
         */
        public Builder toleranceGroupLightness(Double value) {
            this.toleranceGroupLightness = value;
            return this;
        }

        /**
         * Saturation [range 0..100].
         */
        public Builder toleranceGroupSaturation(Double value) {
            this.toleranceGroupSaturation = value;
            return this;
        }

        /**
         * View Correction Matte.
         */
        public Builder viewCorrectionMatte(Boolean value) {
            this.viewCorrectionMatte = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChangeToColorOptions build() {
            return new CreateChangeToColorOptions(this);
        }
    }
}
