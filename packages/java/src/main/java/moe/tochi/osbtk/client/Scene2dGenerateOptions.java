package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2d;
import java.util.List;
import java.util.Map;

/**
 * A `Scene2d.generate` request: a plain 2D scene.
 */
public final class Scene2dGenerateOptions {
    /**
     * The 2D scene.
     */
    public final Scene2d input;

    private Scene2dGenerateOptions(Builder builder) {
        this.input = builder.input;
    }

    /**
     * Creates options for `Scene2dGenerateOptions` with positional values.
     */
    public Scene2dGenerateOptions(Scene2d input) {
        java.util.Objects.requireNonNull(input, "input");
        this.input = input;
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
     * Builder for {@link Scene2dGenerateOptions}.
     */
    public static final class Builder {
        private Scene2d input;

        /**
         * The 2D scene.
         */
        public Builder input(Scene2d value) {
            this.input = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene2dGenerateOptions build() {
            java.util.Objects.requireNonNull(input, "input");
            return new Scene2dGenerateOptions(this);
        }
    }
}
