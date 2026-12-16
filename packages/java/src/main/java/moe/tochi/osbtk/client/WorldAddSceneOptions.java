package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.World;
import java.util.List;

/**
 * Wire request for `World.addScene` with its payload fields.
 */
public final class WorldAddSceneOptions {
    /**
     * The scene to add.
     */
    public final Scene scene;
    /**
     * The world to update.
     */
    public final World world;

    private WorldAddSceneOptions(Builder builder) {
        this.scene = builder.scene;
        this.world = builder.world;
    }

    /**
     * Creates options for `WorldAddSceneOptions` with positional values.
     */
    public WorldAddSceneOptions(Scene scene, World world) {
        java.util.Objects.requireNonNull(scene, "scene");
        java.util.Objects.requireNonNull(world, "world");
        this.scene = scene;
        this.world = world;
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
        private World world;

        /**
         * The scene to add.
         */
        public Builder scene(Scene value) {
            this.scene = value;
            return this;
        }

        /**
         * The world to update.
         */
        public Builder world(World value) {
            this.world = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldAddSceneOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            java.util.Objects.requireNonNull(world, "world");
            return new WorldAddSceneOptions(this);
        }
    }
}
