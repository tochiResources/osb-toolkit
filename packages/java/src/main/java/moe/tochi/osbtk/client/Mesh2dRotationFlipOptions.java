package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Object2dState;
import java.util.List;
import java.util.Map;

/**
 * A request to reflect a 2D mesh state across its local axes.
 */
public final class Mesh2dRotationFlipOptions {
    /**
     * Whether to negate the rotation.
     */
    public final Boolean flip;
    /**
     * The state to update.
     */
    public final Object2dState state;

    private Mesh2dRotationFlipOptions(Builder builder) {
        this.flip = builder.flip;
        this.state = builder.state;
    }

    /**
     * Creates options for `Mesh2dRotationFlipOptions` with positional values.
     */
    public Mesh2dRotationFlipOptions(Object2dState state) {
        java.util.Objects.requireNonNull(state, "state");
        this.flip = null;
        this.state = state;
    }

    /**
     * Creates options for `Mesh2dRotationFlipOptions` with positional values.
     */
    public Mesh2dRotationFlipOptions(Object2dState state, Boolean flip) {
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
     * Builder for {@link Mesh2dRotationFlipOptions}.
     */
    public static final class Builder {
        private Boolean flip;
        private Object2dState state;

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
        public Builder state(Object2dState value) {
            this.state = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Mesh2dRotationFlipOptions build() {
            java.util.Objects.requireNonNull(state, "state");
            return new Mesh2dRotationFlipOptions(this);
        }
    }
}
