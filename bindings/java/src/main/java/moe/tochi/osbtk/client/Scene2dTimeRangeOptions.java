package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene2dInput;
import java.util.List;

/**
 * A `Scene2d.timeRange` request: read a scene's keyframed span.
 */
public final class Scene2dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    public final Scene2dInput scene;

    private Scene2dTimeRangeOptions(Builder builder) {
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
     * Builder for {@link Scene2dTimeRangeOptions}.
     */
    public static final class Builder {
        private Scene2dInput scene;

        /**
         * The scene to inspect.
         */
        public Builder scene(Scene2dInput value) {
            this.scene = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Scene2dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dTimeRangeOptions(this);
        }
    }
}
