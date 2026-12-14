package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3dInput;
import java.util.List;

/**
 * A `Scene3d.timeRange` request: read a scene's keyframed span.
 */
public final class Scene3dTimeRangeOptions {
    /**
     * The scene to inspect.
     */
    public final Scene3dInput scene;

    private Scene3dTimeRangeOptions(Builder builder) {
        this.scene = builder.scene;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Scene3dInput scene;

        public Builder scene(Scene3dInput value) {
            this.scene = value;
            return this;
        }

        public Scene3dTimeRangeOptions build() {
            java.util.Objects.requireNonNull(scene, "scene");
            return new Scene3dTimeRangeOptions(this);
        }
    }
}
