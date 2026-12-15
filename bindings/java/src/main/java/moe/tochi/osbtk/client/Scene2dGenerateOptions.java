package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2dInput;
import java.util.List;

/**
 * A `Scene2d.generate` request: a plain 2D scene.
 */
public final class Scene2dGenerateOptions {
    /**
     * The 2D scene.
     */
    public final Scene2dInput input;

    private Scene2dGenerateOptions(Builder builder) {
        this.input = builder.input;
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
        private Scene2dInput input;

        /**
         * The 2D scene.
         */
        public Builder input(Scene2dInput value) {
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
