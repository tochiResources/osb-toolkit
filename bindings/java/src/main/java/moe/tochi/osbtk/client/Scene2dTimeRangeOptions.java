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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Scene2dInput scene;

        public Builder scene(Scene2dInput value) {
            this.scene = value;
            return this;
        }

        public Scene2dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene2dTimeRangeOptions(this);
        }
    }
}
