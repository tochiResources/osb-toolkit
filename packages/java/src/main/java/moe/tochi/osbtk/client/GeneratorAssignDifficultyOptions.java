package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Beatmap;
import java.util.List;
import java.util.Map;

/**
 * A generator runtime difficulty assignment request.
 */
public final class GeneratorAssignDifficultyOptions {
    /**
     * The `.osu` beatmap difficulty to assign.
     */
    public final Beatmap beatmap;
    /**
     * The target mapset name (defaults to the active mapset).
     */
    public final String mapset;
    /**
     * Whether to activate the difficulty (default `true`).
     */
    public final Boolean select;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    public final Integer timeline;

    private GeneratorAssignDifficultyOptions(Builder builder) {
        this.beatmap = builder.beatmap;
        this.mapset = builder.mapset;
        this.select = builder.select;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `GeneratorAssignDifficultyOptions` with positional values.
     */
    public GeneratorAssignDifficultyOptions(Beatmap beatmap) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = null;
        this.select = null;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorAssignDifficultyOptions` with positional values.
     */
    public GeneratorAssignDifficultyOptions(Beatmap beatmap, String mapset) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = mapset;
        this.select = null;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorAssignDifficultyOptions` with positional values.
     */
    public GeneratorAssignDifficultyOptions(Beatmap beatmap, String mapset, Boolean select) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = mapset;
        this.select = select;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorAssignDifficultyOptions` with positional values.
     */
    public GeneratorAssignDifficultyOptions(Beatmap beatmap, String mapset, Boolean select, Integer timeline) {
        java.util.Objects.requireNonNull(beatmap, "beatmap");
        this.beatmap = beatmap;
        this.mapset = mapset;
        this.select = select;
        this.timeline = timeline;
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
     * Builder for {@link GeneratorAssignDifficultyOptions}.
     */
    public static final class Builder {
        private Beatmap beatmap;
        private String mapset;
        private Boolean select;
        private Integer timeline;

        /**
         * The `.osu` beatmap difficulty to assign.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
            return this;
        }

        /**
         * The target mapset name (defaults to the active mapset).
         */
        public Builder mapset(String value) {
            this.mapset = value;
            return this;
        }

        /**
         * Whether to activate the difficulty (default `true`).
         */
        public Builder select(Boolean value) {
            this.select = value;
            return this;
        }

        /**
         * The target timeline index (defaults to the active timeline).
         */
        public Builder timeline(Integer value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorAssignDifficultyOptions build() {
            java.util.Objects.requireNonNull(beatmap, "beatmap");
            return new GeneratorAssignDifficultyOptions(this);
        }
    }
}
