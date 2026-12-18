package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeBrewScriptOptions;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.AeStoryboardOptions;
import moe.tochi.osbtk.model.GenerateOptions;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
 */
public final class ScriptgenAeBrewOptions {
    /**
     * The baking options for `project`.
     */
    public final AeStoryboardOptions bake;
    /**
     * Generate options applied to `project`'s keyframes before baking.
     */
    public final GenerateOptions generate;
    /**
     * The script options.
     */
    public final AeBrewScriptOptions options;
    /**
     * The After Effects project to bake (used when `storyboard` is omitted).
     */
    public final AeProject project;
    /**
     * The storyboard to mirror.
     */
    public final Storyboard storyboard;

    private ScriptgenAeBrewOptions(Builder builder) {
        this.bake = builder.bake;
        this.generate = builder.generate;
        this.options = builder.options;
        this.project = builder.project;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `ScriptgenAeBrewOptions` with positional values.
     */
    public ScriptgenAeBrewOptions() {
        this.bake = null;
        this.generate = null;
        this.options = null;
        this.project = null;
        this.storyboard = null;
    }

    /**
     * Creates options for `ScriptgenAeBrewOptions` with positional values.
     */
    public ScriptgenAeBrewOptions(Storyboard storyboard) {
        this.bake = null;
        this.generate = null;
        this.options = null;
        this.project = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `ScriptgenAeBrewOptions` with positional values.
     */
    public ScriptgenAeBrewOptions(Storyboard storyboard, AeBrewScriptOptions options) {
        this.bake = null;
        this.generate = null;
        this.options = options;
        this.project = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `ScriptgenAeBrewOptions` with positional values.
     */
    public ScriptgenAeBrewOptions(Storyboard storyboard, AeBrewScriptOptions options, AeStoryboardOptions bake) {
        this.bake = bake;
        this.generate = null;
        this.options = options;
        this.project = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `ScriptgenAeBrewOptions` with positional values.
     */
    public ScriptgenAeBrewOptions(Storyboard storyboard, AeBrewScriptOptions options, AeStoryboardOptions bake, GenerateOptions generate) {
        this.bake = bake;
        this.generate = generate;
        this.options = options;
        this.project = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `ScriptgenAeBrewOptions` with positional values.
     */
    public ScriptgenAeBrewOptions(Storyboard storyboard, AeBrewScriptOptions options, AeStoryboardOptions bake, GenerateOptions generate, AeProject project) {
        this.bake = bake;
        this.generate = generate;
        this.options = options;
        this.project = project;
        this.storyboard = storyboard;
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
     * Builder for {@link ScriptgenAeBrewOptions}.
     */
    public static final class Builder {
        private AeStoryboardOptions bake;
        private GenerateOptions generate;
        private AeBrewScriptOptions options;
        private AeProject project;
        private Storyboard storyboard;

        /**
         * The baking options for `project`.
         */
        public Builder bake(AeStoryboardOptions value) {
            this.bake = value;
            return this;
        }

        /**
         * Generate options applied to `project`'s keyframes before baking.
         */
        public Builder generate(GenerateOptions value) {
            this.generate = value;
            return this;
        }

        /**
         * The script options.
         */
        public Builder options(AeBrewScriptOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The After Effects project to bake (used when `storyboard` is omitted).
         */
        public Builder project(AeProject value) {
            this.project = value;
            return this;
        }

        /**
         * The storyboard to mirror.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ScriptgenAeBrewOptions build() {
            return new ScriptgenAeBrewOptions(this);
        }
    }
}
