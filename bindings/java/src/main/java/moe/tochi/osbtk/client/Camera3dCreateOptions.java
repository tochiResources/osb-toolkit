package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dKind;
import java.util.List;

/**
 * A `Camera3d.create` request.
 */
public final class Camera3dCreateOptions {
    /**
     * The camera projection (default perspective).
     */
    public final Camera3dKind kind;

    private Camera3dCreateOptions(Builder builder) {
        this.kind = builder.kind;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Camera3dKind kind;

        public Builder kind(Camera3dKind value) {
            this.kind = value;
            return this;
        }

        public Camera3dCreateOptions build() {
            return new Camera3dCreateOptions(this);
        }
    }
}
