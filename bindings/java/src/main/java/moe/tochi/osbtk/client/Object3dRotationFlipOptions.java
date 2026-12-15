package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Object3dState;
import java.util.List;

/**
 * An `Object3d.rotationFlip` request: optionally negates a state's rotation.
 */
public final class Object3dRotationFlipOptions {
    /**
     * Whether to negate the rotation.
     */
    public final Boolean flip;
    /**
     * The state to update.
     */
    public final Object3dState state;

    private Object3dRotationFlipOptions(Builder builder) {
        this.flip = builder.flip;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean flip;
        private Object3dState state;

        public Builder flip(Boolean value) {
            this.flip = value;
            return this;
        }

        public Builder state(Object3dState value) {
            this.state = value;
            return this;
        }

        public Object3dRotationFlipOptions build() {
            java.util.Objects.requireNonNull(state, "state");
            return new Object3dRotationFlipOptions(this);
        }
    }
}
