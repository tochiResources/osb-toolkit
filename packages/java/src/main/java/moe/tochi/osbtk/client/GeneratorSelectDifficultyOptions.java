package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A generator runtime difficulty selection request.
 */
public final class GeneratorSelectDifficultyOptions {
    /**
     * The difficulty name (`.osu` `version`) to activate.
     */
    public final String difficulty;
    /**
     * The mapset name (defaults to the active mapset).
     */
    public final String mapset;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    public final Integer timeline;

    private GeneratorSelectDifficultyOptions(Builder builder) {
        this.difficulty = builder.difficulty;
        this.mapset = builder.mapset;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `GeneratorSelectDifficultyOptions` with positional values.
     */
    public GeneratorSelectDifficultyOptions(String difficulty) {
        java.util.Objects.requireNonNull(difficulty, "difficulty");
        this.difficulty = difficulty;
        this.mapset = null;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorSelectDifficultyOptions` with positional values.
     */
    public GeneratorSelectDifficultyOptions(String difficulty, String mapset) {
        java.util.Objects.requireNonNull(difficulty, "difficulty");
        this.difficulty = difficulty;
        this.mapset = mapset;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorSelectDifficultyOptions` with positional values.
     */
    public GeneratorSelectDifficultyOptions(String difficulty, String mapset, Integer timeline) {
        java.util.Objects.requireNonNull(difficulty, "difficulty");
        this.difficulty = difficulty;
        this.mapset = mapset;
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
     * Builder for {@link GeneratorSelectDifficultyOptions}.
     */
    public static final class Builder {
        private String difficulty;
        private String mapset;
        private Integer timeline;

        /**
         * The difficulty name (`.osu` `version`) to activate.
         */
        public Builder difficulty(String value) {
            this.difficulty = value;
            return this;
        }

        /**
         * The mapset name (defaults to the active mapset).
         */
        public Builder mapset(String value) {
            this.mapset = value;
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
        public GeneratorSelectDifficultyOptions build() {
            java.util.Objects.requireNonNull(difficulty, "difficulty");
            return new GeneratorSelectDifficultyOptions(this);
        }
    }
}
