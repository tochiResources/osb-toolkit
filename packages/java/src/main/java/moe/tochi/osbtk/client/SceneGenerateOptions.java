package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene;
import java.util.List;
import java.util.Map;

/**
 * A `Generator.generateScene` request: the scene to bake.
 */
public final class SceneGenerateOptions {
    /**
     * The 2D or 3D scene.
     */
    public final Scene scene;

    private SceneGenerateOptions(Builder builder) {
        this.scene = builder.scene;
    }

    /**
     * Creates options for `SceneGenerateOptions` with positional values.
     */
    public SceneGenerateOptions(Scene scene) {
        java.util.Objects.requireNonNull(scene, "scene");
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
        private Scene scene;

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
