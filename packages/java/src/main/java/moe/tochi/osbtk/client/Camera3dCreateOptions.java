package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Camera3dKind;
import java.util.List;
import java.util.Map;

/**
 * Create an empty 3D camera value of the requested kind.
 */
public final class Camera3dCreateOptions {
    /**
     * The camera projection (default perspective).
     */
    public final Camera3dKind kind;

    private Camera3dCreateOptions(Builder builder) {
        this.kind = builder.kind;
    }

    /**
     * Creates options for `Camera3dCreateOptions` with positional values.
     */
    public Camera3dCreateOptions() {
        this.kind = null;
    }

    /**
     * Creates options for `Camera3dCreateOptions` with positional values.
     */
    public Camera3dCreateOptions(Camera3dKind kind) {
        this.kind = kind;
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
     * Builder for {@link Camera3dCreateOptions}.
     */
    public static final class Builder {
        private Camera3dKind kind;

        /**
         * The camera projection (default perspective).
         */
        public Builder kind(Camera3dKind value) {
            this.kind = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Camera3dCreateOptions build() {
            return new Camera3dCreateOptions(this);
        }
    }
}
