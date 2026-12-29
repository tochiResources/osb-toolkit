package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Turbulent Displace` Distort effect.
 */
public final class CreateTurbulentDisplaceOptions {
    /**
     * Amount [range -10000..10000].
     */
    public final Double amount;
    /**
     * Antialiasing for Best Quality (0: Low, 1: High).
     */
    public final Long antialiasing;
    /**
     * Complexity [range 1..10].
     */
    public final Double complexity;
    /**
     * Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
     */
    public final Long displacement;
    /**
     * Evolution.
     */
    public final Double evolution;
    /**
     * Cycle (in Revolutions) [range 1..1000].
     */
    public final Double evolutionOptionsCycle;
    /**
     * Cycle Evolution.
     */
    public final Boolean evolutionOptionsCycleEvolution;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double evolutionOptionsRandomSeed;
    /**
     * Offset (Turbulence).
     */
    public final Vector2 offset;
    /**
     * Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
     */
    public final Long pinning;
    /**
     * Resize Layer.
     */
    public final Boolean resizeLayer;
    /**
     * Size [range 2..4000].
     */
    public final Double size;

    private CreateTurbulentDisplaceOptions(Builder builder) {
        this.amount = builder.amount;
        this.antialiasing = builder.antialiasing;
        this.complexity = builder.complexity;
        this.displacement = builder.displacement;
        this.evolution = builder.evolution;
        this.evolutionOptionsCycle = builder.evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = builder.evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = builder.evolutionOptionsRandomSeed;
        this.offset = builder.offset;
        this.pinning = builder.pinning;
        this.resizeLayer = builder.resizeLayer;
        this.size = builder.size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions() {
        this.amount = null;
        this.antialiasing = null;
        this.complexity = null;
        this.displacement = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = null;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement) {
        this.amount = null;
        this.antialiasing = null;
        this.complexity = null;
        this.displacement = displacement;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = null;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = null;
        this.displacement = displacement;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = null;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = null;
        this.displacement = displacement;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = null;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = null;
        this.displacement = displacement;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = offset;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = offset;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.offset = offset;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = null;
        this.offset = offset;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = null;
        this.offset = offset;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = evolutionOptionsRandomSeed;
        this.offset = offset;
        this.pinning = null;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed, Long pinning) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = evolutionOptionsRandomSeed;
        this.offset = offset;
        this.pinning = pinning;
        this.resizeLayer = null;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed, Long pinning, Boolean resizeLayer) {
        this.amount = amount;
        this.antialiasing = null;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = evolutionOptionsRandomSeed;
        this.offset = offset;
        this.pinning = pinning;
        this.resizeLayer = resizeLayer;
        this.size = size;
    }

    /**
     * Creates options for `CreateTurbulentDisplaceOptions` with positional values.
     */
    public CreateTurbulentDisplaceOptions(Long displacement, Double amount, Double size, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed, Long pinning, Boolean resizeLayer, Long antialiasing) {
        this.amount = amount;
        this.antialiasing = antialiasing;
        this.complexity = complexity;
        this.displacement = displacement;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = evolutionOptionsRandomSeed;
        this.offset = offset;
        this.pinning = pinning;
        this.resizeLayer = resizeLayer;
        this.size = size;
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
     * Builder for {@link CreateTurbulentDisplaceOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Long antialiasing;
        private Double complexity;
        private Long displacement;
        private Double evolution;
        private Double evolutionOptionsCycle;
        private Boolean evolutionOptionsCycleEvolution;
        private Double evolutionOptionsRandomSeed;
        private Vector2 offset;
        private Long pinning;
        private Boolean resizeLayer;
        private Double size;

        /**
         * Amount [range -10000..10000].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Antialiasing for Best Quality (0: Low, 1: High).
         */
        public Builder antialiasing(Long value) {
            this.antialiasing = value;
            return this;
        }

        /**
         * Complexity [range 1..10].
         */
        public Builder complexity(Double value) {
            this.complexity = value;
            return this;
        }

        /**
         * Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
         */
        public Builder displacement(Long value) {
            this.displacement = value;
            return this;
        }

        /**
         * Evolution.
         */
        public Builder evolution(Double value) {
            this.evolution = value;
            return this;
        }

        /**
         * Cycle (in Revolutions) [range 1..1000].
         */
        public Builder evolutionOptionsCycle(Double value) {
            this.evolutionOptionsCycle = value;
            return this;
        }

        /**
         * Cycle Evolution.
         */
        public Builder evolutionOptionsCycleEvolution(Boolean value) {
            this.evolutionOptionsCycleEvolution = value;
            return this;
        }

        /**
         * Random Seed [range 0..100000].
         */
        public Builder evolutionOptionsRandomSeed(Double value) {
            this.evolutionOptionsRandomSeed = value;
            return this;
        }

        /**
         * Offset (Turbulence).
         */
        public Builder offset(Vector2 value) {
            this.offset = value;
            return this;
        }

        /**
         * Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
         */
        public Builder pinning(Long value) {
            this.pinning = value;
            return this;
        }

        /**
         * Resize Layer.
         */
        public Builder resizeLayer(Boolean value) {
            this.resizeLayer = value;
            return this;
        }

        /**
         * Size [range 2..4000].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTurbulentDisplaceOptions build() {
            return new CreateTurbulentDisplaceOptions(this);
        }
    }
}
