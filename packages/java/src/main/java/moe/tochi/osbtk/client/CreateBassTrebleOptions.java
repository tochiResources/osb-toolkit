package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bass & Treble` Audio effect.
 */
public final class CreateBassTrebleOptions {
    /**
     * Bass [range -100..100].
     */
    public final Double bass;
    /**
     * Treble [range -100..100].
     */
    public final Double treble;

    private CreateBassTrebleOptions(Builder builder) {
        this.bass = builder.bass;
        this.treble = builder.treble;
    }

    /**
     * Creates options for `CreateBassTrebleOptions` with positional values.
     */
    public CreateBassTrebleOptions() {
        this.bass = null;
        this.treble = null;
    }

    /**
     * Creates options for `CreateBassTrebleOptions` with positional values.
     */
    public CreateBassTrebleOptions(Double bass) {
        this.bass = bass;
        this.treble = null;
    }

    /**
     * Creates options for `CreateBassTrebleOptions` with positional values.
     */
    public CreateBassTrebleOptions(Double bass, Double treble) {
        this.bass = bass;
        this.treble = treble;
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
     * Builder for {@link CreateBassTrebleOptions}.
     */
    public static final class Builder {
        private Double bass;
        private Double treble;

        /**
         * Bass [range -100..100].
         */
        public Builder bass(Double value) {
            this.bass = value;
            return this;
        }

        /**
         * Treble [range -100..100].
         */
        public Builder treble(Double value) {
            this.treble = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBassTrebleOptions build() {
            return new CreateBassTrebleOptions(this);
        }
    }
}
