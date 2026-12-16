package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.World;
import java.util.List;

/**
 * Wire request for `World.addCamera` with its payload fields.
 */
public final class WorldAddCameraOptions {
    /**
     * The camera to add.
     */
    public final SceneCameraValue camera;
    /**
     * The world to update.
     */
    public final World world;

    private WorldAddCameraOptions(Builder builder) {
        this.camera = builder.camera;
        this.world = builder.world;
    }

    /**
     * Creates options for `WorldAddCameraOptions` with positional values.
     */
    public WorldAddCameraOptions(SceneCameraValue camera, World world) {
        java.util.Objects.requireNonNull(camera, "camera");
        java.util.Objects.requireNonNull(world, "world");
        this.camera = camera;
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
     * Builder for {@link WorldAddCameraOptions}.
     */
    public static final class Builder {
        private SceneCameraValue camera;
        private World world;

        /**
         * The camera to add.
         */
        public Builder camera(SceneCameraValue value) {
            this.camera = value;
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
        public WorldAddCameraOptions build() {
            java.util.Objects.requireNonNull(camera, "camera");
            java.util.Objects.requireNonNull(world, "world");
            return new WorldAddCameraOptions(this);
        }
    }
}
