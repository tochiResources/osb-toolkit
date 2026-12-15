package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.WorldInput;
import java.util.List;

/**
 * Wire request for `World.addScene` with its payload fields.
 */
public final class WorldAddSceneOptions {
    /**
     * The scene to add.
     */
    public final SceneInput scene;
    /**
     * The world to update.
     */
    public final WorldInput world;

    private WorldAddSceneOptions(Builder builder) {
        this.scene = builder.scene;
        this.world = builder.world;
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
        private SceneInput scene;
        private WorldInput world;

        /**
         * The scene to add.
         */
        public Builder scene(SceneInput value) {
            this.scene = value;
            return this;
        }

        /**
         * The world to update.
         */
        public Builder world(WorldInput value) {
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
