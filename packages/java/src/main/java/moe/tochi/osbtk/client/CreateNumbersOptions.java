package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Numbers` Text effect.
 */
public final class CreateNumbersOptions {
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
     */
    public final Long fillAndStrokeDisplayOptions;
    /**
     * Fill Color.
     */
    public final Color4 fillAndStrokeFillColor;
    /**
     * Position.
     */
    public final Vector2 fillAndStrokePosition;
    /**
     * Stroke Color.
     */
    public final Color4 fillAndStrokeStrokeColor;
    /**
     * Stroke Width [range 0..50].
     */
    public final Double fillAndStrokeStrokeWidth;
    /**
     * Current Time/Date.
     */
    public final Boolean formatCurrentTimeDate;
    /**
     * Decimal Places [range 0..10].
     */
    public final Double formatDecimalPlaces;
    /**
     * Random Values.
     */
    public final Boolean formatRandomValues;
    /**
     * Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
     */
    public final Long formatType;
    /**
     * Value/Offset/Random Max [range -30000..30000].
     */
    public final Double formatValue;
    /**
     * Proportional Spacing.
     */
    public final Boolean proportionalSpacing;
    /**
     * Size [range 0..512].
     */
    public final Double size;
    /**
     * Tracking [range -100..100].
     */
    public final Double tracking;

    private CreateNumbersOptions(Builder builder) {
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.fillAndStrokeDisplayOptions = builder.fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = builder.fillAndStrokeFillColor;
        this.fillAndStrokePosition = builder.fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = builder.fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = builder.fillAndStrokeStrokeWidth;
        this.formatCurrentTimeDate = builder.formatCurrentTimeDate;
        this.formatDecimalPlaces = builder.formatDecimalPlaces;
        this.formatRandomValues = builder.formatRandomValues;
        this.formatType = builder.formatType;
        this.formatValue = builder.formatValue;
        this.proportionalSpacing = builder.proportionalSpacing;
        this.size = builder.size;
        this.tracking = builder.tracking;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions() {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = null;
        this.formatDecimalPlaces = null;
        this.formatRandomValues = null;
        this.formatType = null;
        this.formatValue = null;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = null;
        this.formatDecimalPlaces = null;
        this.formatRandomValues = null;
        this.formatType = formatType;
        this.formatValue = null;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = null;
        this.formatDecimalPlaces = null;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = null;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = null;
        this.formatDecimalPlaces = null;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = null;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = null;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = null;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = null;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = null;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = null;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = null;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = size;
        this.tracking = null;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = null;
        this.size = size;
        this.tracking = tracking;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking, Boolean proportionalSpacing) {
        this.compositeOnOriginal = null;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = proportionalSpacing;
        this.size = size;
        this.tracking = tracking;
    }

    /**
     * Creates options for `CreateNumbersOptions` with positional values.
     */
    public CreateNumbersOptions(Long formatType, Boolean formatRandomValues, Double formatValue, Double formatDecimalPlaces, Boolean formatCurrentTimeDate, Vector2 fillAndStrokePosition, Long fillAndStrokeDisplayOptions, Color4 fillAndStrokeFillColor, Color4 fillAndStrokeStrokeColor, Double fillAndStrokeStrokeWidth, Double size, Double tracking, Boolean proportionalSpacing, Boolean compositeOnOriginal) {
        this.compositeOnOriginal = compositeOnOriginal;
        this.fillAndStrokeDisplayOptions = fillAndStrokeDisplayOptions;
        this.fillAndStrokeFillColor = fillAndStrokeFillColor;
        this.fillAndStrokePosition = fillAndStrokePosition;
        this.fillAndStrokeStrokeColor = fillAndStrokeStrokeColor;
        this.fillAndStrokeStrokeWidth = fillAndStrokeStrokeWidth;
        this.formatCurrentTimeDate = formatCurrentTimeDate;
        this.formatDecimalPlaces = formatDecimalPlaces;
        this.formatRandomValues = formatRandomValues;
        this.formatType = formatType;
        this.formatValue = formatValue;
        this.proportionalSpacing = proportionalSpacing;
        this.size = size;
        this.tracking = tracking;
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
     * Builder for {@link CreateNumbersOptions}.
     */
    public static final class Builder {
        private Boolean compositeOnOriginal;
        private Long fillAndStrokeDisplayOptions;
        private Color4 fillAndStrokeFillColor;
        private Vector2 fillAndStrokePosition;
        private Color4 fillAndStrokeStrokeColor;
        private Double fillAndStrokeStrokeWidth;
        private Boolean formatCurrentTimeDate;
        private Double formatDecimalPlaces;
        private Boolean formatRandomValues;
        private Long formatType;
        private Double formatValue;
        private Boolean proportionalSpacing;
        private Double size;
        private Double tracking;

        /**
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
         */
        public Builder fillAndStrokeDisplayOptions(Long value) {
            this.fillAndStrokeDisplayOptions = value;
            return this;
        }

        /**
         * Fill Color.
         */
        public Builder fillAndStrokeFillColor(Color4 value) {
            this.fillAndStrokeFillColor = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder fillAndStrokePosition(Vector2 value) {
            this.fillAndStrokePosition = value;
            return this;
        }

        /**
         * Stroke Color.
         */
        public Builder fillAndStrokeStrokeColor(Color4 value) {
            this.fillAndStrokeStrokeColor = value;
            return this;
        }

        /**
         * Stroke Width [range 0..50].
         */
        public Builder fillAndStrokeStrokeWidth(Double value) {
            this.fillAndStrokeStrokeWidth = value;
            return this;
        }

        /**
         * Current Time/Date.
         */
        public Builder formatCurrentTimeDate(Boolean value) {
            this.formatCurrentTimeDate = value;
            return this;
        }

        /**
         * Decimal Places [range 0..10].
         */
        public Builder formatDecimalPlaces(Double value) {
            this.formatDecimalPlaces = value;
            return this;
        }

        /**
         * Random Values.
         */
        public Builder formatRandomValues(Boolean value) {
            this.formatRandomValues = value;
            return this;
        }

        /**
         * Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
         */
        public Builder formatType(Long value) {
            this.formatType = value;
            return this;
        }

        /**
         * Value/Offset/Random Max [range -30000..30000].
         */
        public Builder formatValue(Double value) {
            this.formatValue = value;
            return this;
        }

        /**
         * Proportional Spacing.
         */
        public Builder proportionalSpacing(Boolean value) {
            this.proportionalSpacing = value;
            return this;
        }

        /**
         * Size [range 0..512].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Tracking [range -100..100].
         */
        public Builder tracking(Double value) {
            this.tracking = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateNumbersOptions build() {
            return new CreateNumbersOptions(this);
        }
    }
}
