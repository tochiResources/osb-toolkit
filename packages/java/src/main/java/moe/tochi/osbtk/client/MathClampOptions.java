package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Clamp a value to the inclusive range `min..=max`.
 */
public final class MathClampOptions {
    /**
     * The upper bound.
     */
    public final Double max;
    /**
     * The lower bound.
     */
    public final Double min;
    /**
     * The value to clamp.
     */
    public final Double value;

    private MathClampOptions(Builder builder) {
        this.max = builder.max;
        this.min = builder.min;
        this.value = builder.value;
    }

    /**
     * Creates options for `MathClampOptions` with positional values.
     */
    public MathClampOptions(Double value, Double min, Double max) {
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(min, "min");
        java.util.Objects.requireNonNull(max, "max");
        this.max = max;
        this.min = min;
        this.value = value;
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
     * Builder for {@link MathClampOptions}.
     */
    public static final class Builder {
        private Double max;
        private Double min;
        private Double value;

        /**
         * The upper bound.
         */
        public Builder max(Double value) {
            this.max = value;
            return this;
        }

        /**
         * The lower bound.
         */
        public Builder min(Double value) {
            this.min = value;
            return this;
        }

        /**
         * The value to clamp.
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathClampOptions build() {
            java.util.Objects.requireNonNull(max, "max");
            java.util.Objects.requireNonNull(min, "min");
            java.util.Objects.requireNonNull(value, "value");
            return new MathClampOptions(this);
        }
    }
}
