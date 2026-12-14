package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Scene3dInput;
import java.util.List;

/**
 * A `Scene3d.generate` request: a plain 3D scene.
 */
public final class Scene3dGenerateOptions {
    /**
     * The 3D scene.
     */
    public final Scene3dInput input;

    private Scene3dGenerateOptions(Builder builder) {
        this.input = builder.input;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Scene3dInput input;

        public Builder input(Scene3dInput value) {
            this.input = value;
            return this;
        }

        public Scene3dGenerateOptions build() {
            java.util.Objects.requireNonNull(input, "input");
            return new Scene3dGenerateOptions(this);
        }
    }
}
