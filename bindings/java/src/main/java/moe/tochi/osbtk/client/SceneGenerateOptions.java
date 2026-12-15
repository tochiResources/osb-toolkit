package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneInput;
import java.util.List;

/**
 * A `Generator.generateScene` request: the scene to bake.
 */
public final class SceneGenerateOptions {
    /**
     * The 2D or 3D scene.
     */
    public final SceneInput scene;

    private SceneGenerateOptions(Builder builder) {
        this.scene = builder.scene;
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
        private SceneInput scene;

        /**
         * The 2D or 3D scene.
         */
        public Builder scene(SceneInput value) {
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
