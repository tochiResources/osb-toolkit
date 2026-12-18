package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.GenerateOptions;
import java.util.List;
import java.util.Map;

/**
 * `Generator.generate`: options for the built storyboard.
 */
public final class GeneratorGenerateOptions {
    /**
     * The generate options (time step, sampling, filters, easing intensities,
     * offsets and loops), from `Generator.createGenerateOptions`.
     */
    public final GenerateOptions options;

    private GeneratorGenerateOptions(Builder builder) {
        this.options = builder.options;
    }

    /**
     * Creates options for `GeneratorGenerateOptions` with positional values.
     */
    public GeneratorGenerateOptions() {
        this.options = null;
    }

    /**
     * Creates options for `GeneratorGenerateOptions` with positional values.
     */
    public GeneratorGenerateOptions(GenerateOptions options) {
        this.options = options;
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
     * Builder for {@link GeneratorGenerateOptions}.
     */
    public static final class Builder {
        private GenerateOptions options;

        /**
         * The generate options (time step, sampling, filters, easing intensities,
         * offsets and loops), from `Generator.createGenerateOptions`.
         */
        public Builder options(GenerateOptions value) {
            this.options = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorGenerateOptions build() {
            return new GeneratorGenerateOptions(this);
        }
    }
}
