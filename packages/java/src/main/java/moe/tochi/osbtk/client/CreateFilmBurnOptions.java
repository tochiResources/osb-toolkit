package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Film Burn` Stylize effect.
 */
public final class CreateFilmBurnOptions {
    /**
     * Burn [range 0..100].
     */
    public final Double burn;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;

    private CreateFilmBurnOptions(Builder builder) {
        this.burn = builder.burn;
        this.center = builder.center;
        this.randomSeed = builder.randomSeed;
    }

    /**
     * Creates options for `CreateFilmBurnOptions` with positional values.
     */
    public CreateFilmBurnOptions() {
        this.burn = null;
        this.center = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateFilmBurnOptions` with positional values.
     */
    public CreateFilmBurnOptions(Double burn) {
        this.burn = burn;
        this.center = null;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateFilmBurnOptions` with positional values.
     */
    public CreateFilmBurnOptions(Double burn, Vector2 center) {
        this.burn = burn;
        this.center = center;
        this.randomSeed = null;
    }

    /**
     * Creates options for `CreateFilmBurnOptions` with positional values.
     */
    public CreateFilmBurnOptions(Double burn, Vector2 center, Double randomSeed) {
        this.burn = burn;
        this.center = center;
        this.randomSeed = randomSeed;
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
     * Builder for {@link CreateFilmBurnOptions}.
     */
    public static final class Builder {
        private Double burn;
        private Vector2 center;
        private Double randomSeed;

        /**
         * Burn [range 0..100].
         */
        public Builder burn(Double value) {
            this.burn = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Random Seed [range 0..10000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFilmBurnOptions build() {
            return new CreateFilmBurnOptions(this);
        }
    }
}
