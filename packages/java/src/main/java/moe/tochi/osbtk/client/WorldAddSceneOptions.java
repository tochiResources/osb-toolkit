package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene;
import java.util.List;
import java.util.Map;

/**
 * Wire request for `World.addScene` with its payload fields.
 */
public final class WorldAddSceneOptions {
    /**
     * The scene to add.
     */
    public final Scene scene;

    private WorldAddSceneOptions(Builder builder) {
        this.scene = builder.scene;
    }

    /**
     * Creates options for `WorldAddSceneOptions` with positional values.
     */
    public WorldAddSceneOptions(Scene scene) {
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
     * Builder for {@link WorldAddSceneOptions}.
     */
    public static final class Builder {
        private Scene scene;

        /**
         * The scene to add.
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
        public WorldAddSceneOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new WorldAddSceneOptions(this);
        }
    }
}
