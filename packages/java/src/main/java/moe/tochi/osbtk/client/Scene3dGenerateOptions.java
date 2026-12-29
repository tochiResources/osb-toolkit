package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3d;
import java.util.List;
import java.util.Map;

/**
 * A `Scene3d.generate` request: a plain 3D scene.
 */
public final class Scene3dGenerateOptions {
    /**
     * The 3D scene.
     */
    public final Scene3d input;

    private Scene3dGenerateOptions(Builder builder) {
        this.input = builder.input;
    }

    /**
     * Creates options for `Scene3dGenerateOptions` with positional values.
     */
    public Scene3dGenerateOptions(Scene3d input) {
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
     * Builder for {@link Scene3dGenerateOptions}.
     */
    public static final class Builder {
        private Scene3d input;

        /**
         * The 3D scene.
         */
        public Builder input(Scene3d value) {
            this.input = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene3dGenerateOptions build() {
            java.util.Objects.requireNonNull(input, "input");
            return new Scene3dGenerateOptions(this);
        }
    }
}
