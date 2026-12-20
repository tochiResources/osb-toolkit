package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Object3dState;
import java.util.List;
import java.util.Map;

/**
 * A request to reflect a 3D mesh state across its local axes.
 */
public final class Mesh3dRotationFlipOptions {
    /**
     * Whether to negate the rotation.
     */
    public final Boolean flip;
    /**
     * The state to update.
     */
    public final Object3dState state;

    private Mesh3dRotationFlipOptions(Builder builder) {
        this.flip = builder.flip;
        this.state = builder.state;
    }

    /**
     * Creates options for `Mesh3dRotationFlipOptions` with positional values.
     */
    public Mesh3dRotationFlipOptions(Object3dState state) {
        java.util.Objects.requireNonNull(state, "state");
        this.flip = null;
        this.state = state;
    }

    /**
     * Creates options for `Mesh3dRotationFlipOptions` with positional values.
     */
    public Mesh3dRotationFlipOptions(Object3dState state, Boolean flip) {
        java.util.Objects.requireNonNull(state, "state");
        this.flip = flip;
        this.state = state;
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
     * Builder for {@link Mesh3dRotationFlipOptions}.
     */
    public static final class Builder {
        private Boolean flip;
        private Object3dState state;

        /**
         * Whether to negate the rotation.
         */
        public Builder flip(Boolean value) {
            this.flip = value;
            return this;
        }

        /**
         * The state to update.
         */
        public Builder state(Object3dState value) {
            this.state = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Mesh3dRotationFlipOptions build() {
            java.util.Objects.requireNonNull(state, "state");
            return new Mesh3dRotationFlipOptions(this);
        }
    }
}
