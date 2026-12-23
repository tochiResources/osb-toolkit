package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Echo` Time effect.
 */
public final class CreateEchoOptions {
    /**
     * Decay [range 0..1].
     */
    public final Double decay;
    /**
     * Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).
     */
    public final Long echoOperator;
    /**
     * Echo Time (seconds) [range -30..30].
     */
    public final Double echoTime;
    /**
     * Number Of Echoes [range 0..255].
     */
    public final Double numberOfEchoes;
    /**
     * Starting Intensity [range 0..1].
     */
    public final Double startingIntensity;

    private CreateEchoOptions(Builder builder) {
        this.decay = builder.decay;
        this.echoOperator = builder.echoOperator;
        this.echoTime = builder.echoTime;
        this.numberOfEchoes = builder.numberOfEchoes;
        this.startingIntensity = builder.startingIntensity;
    }

    /**
     * Creates options for `CreateEchoOptions` with positional values.
     */
    public CreateEchoOptions() {
        this.decay = null;
        this.echoOperator = null;
        this.echoTime = null;
        this.numberOfEchoes = null;
        this.startingIntensity = null;
    }

    /**
     * Creates options for `CreateEchoOptions` with positional values.
     */
    public CreateEchoOptions(Double echoTime) {
        this.decay = null;
        this.echoOperator = null;
        this.echoTime = echoTime;
        this.numberOfEchoes = null;
        this.startingIntensity = null;
    }

    /**
     * Creates options for `CreateEchoOptions` with positional values.
     */
    public CreateEchoOptions(Double echoTime, Double numberOfEchoes) {
        this.decay = null;
        this.echoOperator = null;
        this.echoTime = echoTime;
        this.numberOfEchoes = numberOfEchoes;
        this.startingIntensity = null;
    }

    /**
     * Creates options for `CreateEchoOptions` with positional values.
     */
    public CreateEchoOptions(Double echoTime, Double numberOfEchoes, Double startingIntensity) {
        this.decay = null;
        this.echoOperator = null;
        this.echoTime = echoTime;
        this.numberOfEchoes = numberOfEchoes;
        this.startingIntensity = startingIntensity;
    }

    /**
     * Creates options for `CreateEchoOptions` with positional values.
     */
    public CreateEchoOptions(Double echoTime, Double numberOfEchoes, Double startingIntensity, Double decay) {
        this.decay = decay;
        this.echoOperator = null;
        this.echoTime = echoTime;
        this.numberOfEchoes = numberOfEchoes;
        this.startingIntensity = startingIntensity;
    }

    /**
     * Creates options for `CreateEchoOptions` with positional values.
     */
    public CreateEchoOptions(Double echoTime, Double numberOfEchoes, Double startingIntensity, Double decay, Long echoOperator) {
        this.decay = decay;
        this.echoOperator = echoOperator;
        this.echoTime = echoTime;
        this.numberOfEchoes = numberOfEchoes;
        this.startingIntensity = startingIntensity;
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
     * Builder for {@link CreateEchoOptions}.
     */
    public static final class Builder {
        private Double decay;
        private Long echoOperator;
        private Double echoTime;
        private Double numberOfEchoes;
        private Double startingIntensity;

        /**
         * Decay [range 0..1].
         */
        public Builder decay(Double value) {
            this.decay = value;
            return this;
        }

        /**
         * Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).
         */
        public Builder echoOperator(Long value) {
            this.echoOperator = value;
            return this;
        }

        /**
         * Echo Time (seconds) [range -30..30].
         */
        public Builder echoTime(Double value) {
            this.echoTime = value;
            return this;
        }

        /**
         * Number Of Echoes [range 0..255].
         */
        public Builder numberOfEchoes(Double value) {
            this.numberOfEchoes = value;
            return this;
        }

        /**
         * Starting Intensity [range 0..1].
         */
        public Builder startingIntensity(Double value) {
            this.startingIntensity = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateEchoOptions build() {
            return new CreateEchoOptions(this);
        }
    }
}
