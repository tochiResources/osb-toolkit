package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Matte Choker` Matte effect.
 */
public final class CreateMatteChokerOptions {
    /**
     * Choke 1 [range -127..127].
     */
    public final Double choke1;
    /**
     * Choke 2 [range -127..127].
     */
    public final Double choke2;
    /**
     * Geometric Softness 1 [range 0..1000].
     */
    public final Double geometricSoftness1;
    /**
     * Geometric Softness 2 [range 0..1000].
     */
    public final Double geometricSoftness2;
    /**
     * Gray Level Softness 1 [range 0..100].
     */
    public final Double grayLevelSoftness1;
    /**
     * Gray Level Softness 2 [range 0..100].
     */
    public final Double grayLevelSoftness2;
    /**
     * Iterations [range 1..100].
     */
    public final Double iterations;

    private CreateMatteChokerOptions(Builder builder) {
        this.choke1 = builder.choke1;
        this.choke2 = builder.choke2;
        this.geometricSoftness1 = builder.geometricSoftness1;
        this.geometricSoftness2 = builder.geometricSoftness2;
        this.grayLevelSoftness1 = builder.grayLevelSoftness1;
        this.grayLevelSoftness2 = builder.grayLevelSoftness2;
        this.iterations = builder.iterations;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions() {
        this.choke1 = null;
        this.choke2 = null;
        this.geometricSoftness1 = null;
        this.geometricSoftness2 = null;
        this.grayLevelSoftness1 = null;
        this.grayLevelSoftness2 = null;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1) {
        this.choke1 = null;
        this.choke2 = null;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = null;
        this.grayLevelSoftness1 = null;
        this.grayLevelSoftness2 = null;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1, Double choke1) {
        this.choke1 = choke1;
        this.choke2 = null;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = null;
        this.grayLevelSoftness1 = null;
        this.grayLevelSoftness2 = null;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1, Double choke1, Double grayLevelSoftness1) {
        this.choke1 = choke1;
        this.choke2 = null;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = null;
        this.grayLevelSoftness1 = grayLevelSoftness1;
        this.grayLevelSoftness2 = null;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1, Double choke1, Double grayLevelSoftness1, Double geometricSoftness2) {
        this.choke1 = choke1;
        this.choke2 = null;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = geometricSoftness2;
        this.grayLevelSoftness1 = grayLevelSoftness1;
        this.grayLevelSoftness2 = null;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1, Double choke1, Double grayLevelSoftness1, Double geometricSoftness2, Double choke2) {
        this.choke1 = choke1;
        this.choke2 = choke2;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = geometricSoftness2;
        this.grayLevelSoftness1 = grayLevelSoftness1;
        this.grayLevelSoftness2 = null;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1, Double choke1, Double grayLevelSoftness1, Double geometricSoftness2, Double choke2, Double grayLevelSoftness2) {
        this.choke1 = choke1;
        this.choke2 = choke2;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = geometricSoftness2;
        this.grayLevelSoftness1 = grayLevelSoftness1;
        this.grayLevelSoftness2 = grayLevelSoftness2;
        this.iterations = null;
    }

    /**
     * Creates options for `CreateMatteChokerOptions` with positional values.
     */
    public CreateMatteChokerOptions(Double geometricSoftness1, Double choke1, Double grayLevelSoftness1, Double geometricSoftness2, Double choke2, Double grayLevelSoftness2, Double iterations) {
        this.choke1 = choke1;
        this.choke2 = choke2;
        this.geometricSoftness1 = geometricSoftness1;
        this.geometricSoftness2 = geometricSoftness2;
        this.grayLevelSoftness1 = grayLevelSoftness1;
        this.grayLevelSoftness2 = grayLevelSoftness2;
        this.iterations = iterations;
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
     * Builder for {@link CreateMatteChokerOptions}.
     */
    public static final class Builder {
        private Double choke1;
        private Double choke2;
        private Double geometricSoftness1;
        private Double geometricSoftness2;
        private Double grayLevelSoftness1;
        private Double grayLevelSoftness2;
        private Double iterations;

        /**
         * Choke 1 [range -127..127].
         */
        public Builder choke1(Double value) {
            this.choke1 = value;
            return this;
        }

        /**
         * Choke 2 [range -127..127].
         */
        public Builder choke2(Double value) {
            this.choke2 = value;
            return this;
        }

        /**
         * Geometric Softness 1 [range 0..1000].
         */
        public Builder geometricSoftness1(Double value) {
            this.geometricSoftness1 = value;
            return this;
        }

        /**
         * Geometric Softness 2 [range 0..1000].
         */
        public Builder geometricSoftness2(Double value) {
            this.geometricSoftness2 = value;
            return this;
        }

        /**
         * Gray Level Softness 1 [range 0..100].
         */
        public Builder grayLevelSoftness1(Double value) {
            this.grayLevelSoftness1 = value;
            return this;
        }

        /**
         * Gray Level Softness 2 [range 0..100].
         */
        public Builder grayLevelSoftness2(Double value) {
            this.grayLevelSoftness2 = value;
            return this;
        }

        /**
         * Iterations [range 1..100].
         */
        public Builder iterations(Double value) {
            this.iterations = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMatteChokerOptions build() {
            return new CreateMatteChokerOptions(this);
        }
    }
}
