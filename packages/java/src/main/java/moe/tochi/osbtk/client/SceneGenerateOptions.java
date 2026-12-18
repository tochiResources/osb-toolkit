package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.GenerateOptions;
import moe.tochi.osbtk.model.Scene;
import java.util.List;
import java.util.Map;

/**
 * A `Generator.generateScene` request: the scene to bake.
 */
public final class SceneGenerateOptions {
    /**
     * The generate options (time step, sampling, filters, easing intensities,
     * offsets and loops), from `Generator.createGenerateOptions`.
     */
    public final GenerateOptions options;
    /**
     * The 2D or 3D scene.
     */
    public final Scene scene;

    private SceneGenerateOptions(Builder builder) {
        this.options = builder.options;
        this.scene = builder.scene;
    }

    /**
     * Creates options for `SceneGenerateOptions` with positional values.
     */
    public SceneGenerateOptions(Scene scene) {
        java.util.Objects.requireNonNull(scene, "scene");
        this.options = null;
        this.scene = scene;
    }

    /**
     * Creates options for `SceneGenerateOptions` with positional values.
     */
    public SceneGenerateOptions(Scene scene, GenerateOptions options) {
        java.util.Objects.requireNonNull(scene, "scene");
        this.options = options;
        this.scene = scene;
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
     * Builder for {@link SceneGenerateOptions}.
     */
    public static final class Builder {
        private GenerateOptions options;
        private Scene scene;

        /**
         * The generate options (time step, sampling, filters, easing intensities,
         * offsets and loops), from `Generator.createGenerateOptions`.
         */
        public Builder options(GenerateOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The 2D or 3D scene.
         */
        public Builder scene(Scene value) {
            this.scene = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SceneGenerateOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new SceneGenerateOptions(this);
        }
    }
}
