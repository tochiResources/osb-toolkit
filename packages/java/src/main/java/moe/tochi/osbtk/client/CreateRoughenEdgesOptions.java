package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Roughen Edges` Stylize effect.
 */
public final class CreateRoughenEdgesOptions {
    /**
     * Border [range 0..500].
     */
    public final Double border;
    /**
     * Complexity [range 1..10].
     */
    public final Double complexity;
    /**
     * Edge Color.
     */
    public final Color4 edgeColor;
    /**
     * Edge Sharpness [range 0..10].
     */
    public final Double edgeSharpness;
    /**
     * Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).
     */
    public final Long edgeType;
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
     * Random Seed [range 0..10000].
     */
    public final Double evolutionOptionsRandomSeed;
    /**
     * Fractal Influence [range 0..1].
     */
    public final Double fractalInfluence;
    /**
     * Offset (Turbulence).
     */
    public final Vector2 offset;
    /**
     * Scale [range 10..1000].
     */
    public final Double scale;
    /**
     * Stretch Width or Height [range -10..10].
     */
    public final Double stretch;

    private CreateRoughenEdgesOptions(Builder builder) {
        this.border = builder.border;
        this.complexity = builder.complexity;
        this.edgeColor = builder.edgeColor;
        this.edgeSharpness = builder.edgeSharpness;
        this.edgeType = builder.edgeType;
        this.evolution = builder.evolution;
        this.evolutionOptionsCycle = builder.evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = builder.evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = builder.evolutionOptionsRandomSeed;
        this.fractalInfluence = builder.fractalInfluence;
        this.offset = builder.offset;
        this.scale = builder.scale;
        this.stretch = builder.stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions() {
        this.border = null;
        this.complexity = null;
        this.edgeColor = null;
        this.edgeSharpness = null;
        this.edgeType = null;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = null;
        this.offset = null;
        this.scale = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType) {
        this.border = null;
        this.complexity = null;
        this.edgeColor = null;
        this.edgeSharpness = null;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = null;
        this.offset = null;
        this.scale = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor) {
        this.border = null;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = null;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = null;
        this.offset = null;
        this.scale = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border) {
        this.border = border;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = null;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = null;
        this.offset = null;
        this.scale = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness) {
        this.border = border;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = null;
        this.offset = null;
        this.scale = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence) {
        this.border = border;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = null;
        this.scale = null;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale) {
        this.border = border;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = null;
        this.scale = scale;
        this.stretch = null;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch) {
        this.border = border;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = null;
        this.scale = scale;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset) {
        this.border = border;
        this.complexity = null;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = offset;
        this.scale = scale;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset, Double complexity) {
        this.border = border;
        this.complexity = complexity;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = null;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = offset;
        this.scale = scale;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset, Double complexity, Double evolution) {
        this.border = border;
        this.complexity = complexity;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = null;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = offset;
        this.scale = scale;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution) {
        this.border = border;
        this.complexity = complexity;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = evolution;
        this.evolutionOptionsCycle = null;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = offset;
        this.scale = scale;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle) {
        this.border = border;
        this.complexity = complexity;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = null;
        this.fractalInfluence = fractalInfluence;
        this.offset = offset;
        this.scale = scale;
        this.stretch = stretch;
    }

    /**
     * Creates options for `CreateRoughenEdgesOptions` with positional values.
     */
    public CreateRoughenEdgesOptions(Long edgeType, Color4 edgeColor, Double border, Double edgeSharpness, Double fractalInfluence, Double scale, Double stretch, Vector2 offset, Double complexity, Double evolution, Boolean evolutionOptionsCycleEvolution, Double evolutionOptionsCycle, Double evolutionOptionsRandomSeed) {
        this.border = border;
        this.complexity = complexity;
        this.edgeColor = edgeColor;
        this.edgeSharpness = edgeSharpness;
        this.edgeType = edgeType;
        this.evolution = evolution;
        this.evolutionOptionsCycle = evolutionOptionsCycle;
        this.evolutionOptionsCycleEvolution = evolutionOptionsCycleEvolution;
        this.evolutionOptionsRandomSeed = evolutionOptionsRandomSeed;
        this.fractalInfluence = fractalInfluence;
        this.offset = offset;
        this.scale = scale;
        this.stretch = stretch;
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
     * Builder for {@link CreateRoughenEdgesOptions}.
     */
    public static final class Builder {
        private Double border;
        private Double complexity;
        private Color4 edgeColor;
        private Double edgeSharpness;
        private Long edgeType;
        private Double evolution;
        private Double evolutionOptionsCycle;
        private Boolean evolutionOptionsCycleEvolution;
        private Double evolutionOptionsRandomSeed;
        private Double fractalInfluence;
        private Vector2 offset;
        private Double scale;
        private Double stretch;

        /**
         * Border [range 0..500].
         */
        public Builder border(Double value) {
            this.border = value;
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
         * Edge Color.
         */
        public Builder edgeColor(Color4 value) {
            this.edgeColor = value;
            return this;
        }

        /**
         * Edge Sharpness [range 0..10].
         */
        public Builder edgeSharpness(Double value) {
            this.edgeSharpness = value;
            return this;
        }

        /**
         * Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).
         */
        public Builder edgeType(Long value) {
            this.edgeType = value;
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
         * Random Seed [range 0..10000].
         */
        public Builder evolutionOptionsRandomSeed(Double value) {
            this.evolutionOptionsRandomSeed = value;
            return this;
        }

        /**
         * Fractal Influence [range 0..1].
         */
        public Builder fractalInfluence(Double value) {
            this.fractalInfluence = value;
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
         * Scale [range 10..1000].
         */
        public Builder scale(Double value) {
            this.scale = value;
            return this;
        }

        /**
         * Stretch Width or Height [range -10..10].
         */
        public Builder stretch(Double value) {
            this.stretch = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRoughenEdgesOptions build() {
            return new CreateRoughenEdgesOptions(this);
        }
    }
}
