package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Advanced Spill Suppressor` Keying effect.
 */
public final class CreateAdvancedSpillSuppressorOptions {
    /**
     * Method (0: Standard, 1: Ultra).
     */
    public final Long method;
    /**
     * Suppression [range 0..200].
     */
    public final Double suppression;
    /**
     * Desaturate [range 0..100].
     */
    public final Double ultraSettingsDesaturate;
    /**
     * Key Color.
     */
    public final Color4 ultraSettingsKeyColor;
    /**
     * Luma Correction [range 0..100].
     */
    public final Double ultraSettingsLumaCorrection;
    /**
     * Spill Color Correction [range 0..100].
     */
    public final Double ultraSettingsSpillColorCorrection;
    /**
     * Spill Range [range 0..100].
     */
    public final Double ultraSettingsSpillRange;
    /**
     * Tolerance [range 0..100].
     */
    public final Double ultraSettingsTolerance;

    private CreateAdvancedSpillSuppressorOptions(Builder builder) {
        this.method = builder.method;
        this.suppression = builder.suppression;
        this.ultraSettingsDesaturate = builder.ultraSettingsDesaturate;
        this.ultraSettingsKeyColor = builder.ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = builder.ultraSettingsLumaCorrection;
        this.ultraSettingsSpillColorCorrection = builder.ultraSettingsSpillColorCorrection;
        this.ultraSettingsSpillRange = builder.ultraSettingsSpillRange;
        this.ultraSettingsTolerance = builder.ultraSettingsTolerance;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions() {
        this.method = null;
        this.suppression = null;
        this.ultraSettingsDesaturate = null;
        this.ultraSettingsKeyColor = null;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = null;
        this.ultraSettingsTolerance = null;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method) {
        this.method = method;
        this.suppression = null;
        this.ultraSettingsDesaturate = null;
        this.ultraSettingsKeyColor = null;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = null;
        this.ultraSettingsTolerance = null;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = null;
        this.ultraSettingsKeyColor = null;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = null;
        this.ultraSettingsTolerance = null;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression, Color4 ultraSettingsKeyColor) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = null;
        this.ultraSettingsKeyColor = ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = null;
        this.ultraSettingsTolerance = null;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression, Color4 ultraSettingsKeyColor, Double ultraSettingsTolerance) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = null;
        this.ultraSettingsKeyColor = ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = null;
        this.ultraSettingsTolerance = ultraSettingsTolerance;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression, Color4 ultraSettingsKeyColor, Double ultraSettingsTolerance, Double ultraSettingsDesaturate) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = ultraSettingsDesaturate;
        this.ultraSettingsKeyColor = ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = null;
        this.ultraSettingsTolerance = ultraSettingsTolerance;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression, Color4 ultraSettingsKeyColor, Double ultraSettingsTolerance, Double ultraSettingsDesaturate, Double ultraSettingsSpillRange) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = ultraSettingsDesaturate;
        this.ultraSettingsKeyColor = ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = null;
        this.ultraSettingsSpillRange = ultraSettingsSpillRange;
        this.ultraSettingsTolerance = ultraSettingsTolerance;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression, Color4 ultraSettingsKeyColor, Double ultraSettingsTolerance, Double ultraSettingsDesaturate, Double ultraSettingsSpillRange, Double ultraSettingsSpillColorCorrection) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = ultraSettingsDesaturate;
        this.ultraSettingsKeyColor = ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = null;
        this.ultraSettingsSpillColorCorrection = ultraSettingsSpillColorCorrection;
        this.ultraSettingsSpillRange = ultraSettingsSpillRange;
        this.ultraSettingsTolerance = ultraSettingsTolerance;
    }

    /**
     * Creates options for `CreateAdvancedSpillSuppressorOptions` with positional values.
     */
    public CreateAdvancedSpillSuppressorOptions(Long method, Double suppression, Color4 ultraSettingsKeyColor, Double ultraSettingsTolerance, Double ultraSettingsDesaturate, Double ultraSettingsSpillRange, Double ultraSettingsSpillColorCorrection, Double ultraSettingsLumaCorrection) {
        this.method = method;
        this.suppression = suppression;
        this.ultraSettingsDesaturate = ultraSettingsDesaturate;
        this.ultraSettingsKeyColor = ultraSettingsKeyColor;
        this.ultraSettingsLumaCorrection = ultraSettingsLumaCorrection;
        this.ultraSettingsSpillColorCorrection = ultraSettingsSpillColorCorrection;
        this.ultraSettingsSpillRange = ultraSettingsSpillRange;
        this.ultraSettingsTolerance = ultraSettingsTolerance;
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
     * Builder for {@link CreateAdvancedSpillSuppressorOptions}.
     */
    public static final class Builder {
        private Long method;
        private Double suppression;
        private Double ultraSettingsDesaturate;
        private Color4 ultraSettingsKeyColor;
        private Double ultraSettingsLumaCorrection;
        private Double ultraSettingsSpillColorCorrection;
        private Double ultraSettingsSpillRange;
        private Double ultraSettingsTolerance;

        /**
         * Method (0: Standard, 1: Ultra).
         */
        public Builder method(Long value) {
            this.method = value;
            return this;
        }

        /**
         * Suppression [range 0..200].
         */
        public Builder suppression(Double value) {
            this.suppression = value;
            return this;
        }

        /**
         * Desaturate [range 0..100].
         */
        public Builder ultraSettingsDesaturate(Double value) {
            this.ultraSettingsDesaturate = value;
            return this;
        }

        /**
         * Key Color.
         */
        public Builder ultraSettingsKeyColor(Color4 value) {
            this.ultraSettingsKeyColor = value;
            return this;
        }

        /**
         * Luma Correction [range 0..100].
         */
        public Builder ultraSettingsLumaCorrection(Double value) {
            this.ultraSettingsLumaCorrection = value;
            return this;
        }

        /**
         * Spill Color Correction [range 0..100].
         */
        public Builder ultraSettingsSpillColorCorrection(Double value) {
            this.ultraSettingsSpillColorCorrection = value;
            return this;
        }

        /**
         * Spill Range [range 0..100].
         */
        public Builder ultraSettingsSpillRange(Double value) {
            this.ultraSettingsSpillRange = value;
            return this;
        }

        /**
         * Tolerance [range 0..100].
         */
        public Builder ultraSettingsTolerance(Double value) {
            this.ultraSettingsTolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAdvancedSpillSuppressorOptions build() {
            return new CreateAdvancedSpillSuppressorOptions(this);
        }
    }
}
