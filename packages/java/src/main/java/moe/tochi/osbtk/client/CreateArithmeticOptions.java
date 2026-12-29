package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Arithmetic` Channel effect.
 */
public final class CreateArithmeticOptions {
    /**
     * Blue Value [range 0..255].
     */
    public final Double blueValue;
    /**
     * Clip Result Values.
     */
    public final Boolean clip;
    /**
     * Green Value [range 0..255].
     */
    public final Double greenValue;
    /**
     * Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).
     */
    public final Long operator;
    /**
     * Red Value [range 0..255].
     */
    public final Double redValue;

    private CreateArithmeticOptions(Builder builder) {
        this.blueValue = builder.blueValue;
        this.clip = builder.clip;
        this.greenValue = builder.greenValue;
        this.operator = builder.operator;
        this.redValue = builder.redValue;
    }

    /**
     * Creates options for `CreateArithmeticOptions` with positional values.
     */
    public CreateArithmeticOptions() {
        this.blueValue = null;
        this.clip = null;
        this.greenValue = null;
        this.operator = null;
        this.redValue = null;
    }

    /**
     * Creates options for `CreateArithmeticOptions` with positional values.
     */
    public CreateArithmeticOptions(Long operator) {
        this.blueValue = null;
        this.clip = null;
        this.greenValue = null;
        this.operator = operator;
        this.redValue = null;
    }

    /**
     * Creates options for `CreateArithmeticOptions` with positional values.
     */
    public CreateArithmeticOptions(Long operator, Double redValue) {
        this.blueValue = null;
        this.clip = null;
        this.greenValue = null;
        this.operator = operator;
        this.redValue = redValue;
    }

    /**
     * Creates options for `CreateArithmeticOptions` with positional values.
     */
    public CreateArithmeticOptions(Long operator, Double redValue, Double greenValue) {
        this.blueValue = null;
        this.clip = null;
        this.greenValue = greenValue;
        this.operator = operator;
        this.redValue = redValue;
    }

    /**
     * Creates options for `CreateArithmeticOptions` with positional values.
     */
    public CreateArithmeticOptions(Long operator, Double redValue, Double greenValue, Double blueValue) {
        this.blueValue = blueValue;
        this.clip = null;
        this.greenValue = greenValue;
        this.operator = operator;
        this.redValue = redValue;
    }

    /**
     * Creates options for `CreateArithmeticOptions` with positional values.
     */
    public CreateArithmeticOptions(Long operator, Double redValue, Double greenValue, Double blueValue, Boolean clip) {
        this.blueValue = blueValue;
        this.clip = clip;
        this.greenValue = greenValue;
        this.operator = operator;
        this.redValue = redValue;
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
     * Builder for {@link CreateArithmeticOptions}.
     */
    public static final class Builder {
        private Double blueValue;
        private Boolean clip;
        private Double greenValue;
        private Long operator;
        private Double redValue;

        /**
         * Blue Value [range 0..255].
         */
        public Builder blueValue(Double value) {
            this.blueValue = value;
            return this;
        }

        /**
         * Clip Result Values.
         */
        public Builder clip(Boolean value) {
            this.clip = value;
            return this;
        }

        /**
         * Green Value [range 0..255].
         */
        public Builder greenValue(Double value) {
            this.greenValue = value;
            return this;
        }

        /**
         * Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).
         */
        public Builder operator(Long value) {
            this.operator = value;
            return this;
        }

        /**
         * Red Value [range 0..255].
         */
        public Builder redValue(Double value) {
            this.redValue = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateArithmeticOptions build() {
            return new CreateArithmeticOptions(this);
        }
    }
}
