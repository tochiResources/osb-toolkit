package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Cell Pattern` Generate effect.
 */
public final class CreateCellPatternOptions {
    /**
     * Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
     */
    public final Long cellPattern;
    /**
     * Contrast [range 0..10000].
     */
    public final Double contrast;
    /**
     * Disperse [range 0..1.5].
     */
    public final Double disperse;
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
     * Invert.
     */
    public final Boolean invert;
    /**
     * Offset.
     */
    public final Vector2 offset;
    /**
     * Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
     */
    public final Long overflow;
    /**
     * Size [range 2..4000].
     */
    public final Double size;
    /**
     * Cells Horizontal [range 1..1000].
     */
    public final Double tilingOptionsCellsHorizontal;
    /**
     * Cells Vertical [range 1..1000].
     */
    public final Double tilingOptionsCellsVertical;
    /**
     * Enable Tiling.
     */
    public final Boolean tilingOptionsEnableTiling;

    private CreateCellPatternOptions(Builder builder) {
        this.cellPattern = builder.cellPattern;
        this.contrast = builder.contrast;
        this.disperse = builder.disperse;
        this.evolution = builder.evolution;
        this.evolutionOptionsCycle = builder.evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = builder.evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = builder.evolutionOptionsRandomSeed;
        this.invert = builder.invert;
        this.offset = builder.offset;
        this.overflow = builder.overflow;
        this.size = builder.size;
        this.tilingOptionsCellsHorizontal = builder.tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = builder.tilingOptionsCellsVertical;
        this.tilingOptionsEnableTiling = builder.tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions() {
        this.cellPattern = null;
        this.contrast = null;
        this.disperse = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = null;
        this.offset = null;
        this.overflow = null;
        this.size = null;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern) {
        this.cellPattern = cellPattern;
        this.contrast = null;
        this.disperse = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = null;
        this.offset = null;
        this.overflow = null;
        this.size = null;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert) {
        this.cellPattern = cellPattern;
        this.contrast = null;
        this.disperse = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = null;
        this.overflow = null;
        this.size = null;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = null;
        this.overflow = null;
        this.size = null;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = null;
        this.overflow = overflow;
        this.size = null;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = null;
        this.overflow = overflow;
        this.size = null;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = null;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = null;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = null;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = null;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal, Double tilingOptionsCellsVertical) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = tilingOptionsCellsVertical;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal, Double tilingOptionsCellsVertical, Double evolution) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = tilingOptionsCellsVertical;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal, Double tilingOptionsCellsVertical, Double evolution, Boolean evolutionOptionsCycleEvolution) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = tilingOptionsCellsVertical;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal, Double tilingOptionsCellsVertical, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = null;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = tilingOptionsCellsVertical;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
    }

    /**
     * Creates options for `CreateCellPatternOptions` with positional values.
     */
    public CreateCellPatternOptions(Long cellPattern, Boolean invert, Double contrast, Long overflow, Double disperse, Double size, Vector2 offset, Boolean tilingOptionsEnableTiling, Double tilingOptionsCellsHorizontal, Double tilingOptionsCellsVertical, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed) {
        this.cellPattern = cellPattern;
        this.contrast = contrast;
        this.disperse = disperse;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = evolutionOptionsRandomSeed;
        this.invert = invert;
        this.offset = offset;
        this.overflow = overflow;
        this.size = size;
        this.tilingOptionsCellsHorizontal = tilingOptionsCellsHorizontal;
        this.tilingOptionsCellsVertical = tilingOptionsCellsVertical;
        this.tilingOptionsEnableTiling = tilingOptionsEnableTiling;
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
     * Builder for {@link CreateCellPatternOptions}.
     */
    public static final class Builder {
        private Long cellPattern;
        private Double contrast;
        private Double disperse;
        private Double evolution;
        private Double evolutionOptionsCycle;
        private Boolean evolutionOptionsCycleEvolution;
        private Double evolutionOptionsRandomSeed;
        private Boolean invert;
        private Vector2 offset;
        private Long overflow;
        private Double size;
        private Double tilingOptionsCellsHorizontal;
        private Double tilingOptionsCellsVertical;
        private Boolean tilingOptionsEnableTiling;

        /**
         * Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
         */
        public Builder cellPattern(Long value) {
            this.cellPattern = value;
            return this;
        }

        /**
         * Contrast [range 0..10000].
         */
        public Builder contrast(Double value) {
            this.contrast = value;
            return this;
        }

        /**
         * Disperse [range 0..1.5].
         */
        public Builder disperse(Double value) {
            this.disperse = value;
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
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Offset.
         */
        public Builder offset(Vector2 value) {
            this.offset = value;
            return this;
        }

        /**
         * Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
         */
        public Builder overflow(Long value) {
            this.overflow = value;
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
         * Cells Horizontal [range 1..1000].
         */
        public Builder tilingOptionsCellsHorizontal(Double value) {
            this.tilingOptionsCellsHorizontal = value;
            return this;
        }

        /**
         * Cells Vertical [range 1..1000].
         */
        public Builder tilingOptionsCellsVertical(Double value) {
            this.tilingOptionsCellsVertical = value;
            return this;
        }

        /**
         * Enable Tiling.
         */
        public Builder tilingOptionsEnableTiling(Boolean value) {
            this.tilingOptionsEnableTiling = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCellPatternOptions build() {
            return new CreateCellPatternOptions(this);
        }
    }
}
