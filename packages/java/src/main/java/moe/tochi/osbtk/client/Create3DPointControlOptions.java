package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `3D Point Control` Expression Controls effect.
 */
public final class Create3DPointControlOptions {
    /**
     * 3D Point.
     */
    public final Vector3 point;

    private Create3DPointControlOptions(Builder builder) {
        this.point = builder.point;
    }

    /**
     * Creates options for `Create3DPointControlOptions` with positional values.
     */
    public Create3DPointControlOptions() {
        this.point = null;
    }

    /**
     * Creates options for `Create3DPointControlOptions` with positional values.
     */
    public Create3DPointControlOptions(Vector3 point) {
        this.point = point;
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
     * Builder for {@link Create3DPointControlOptions}.
     */
    public static final class Builder {
        private Vector3 point;

        /**
         * 3D Point.
         */
        public Builder point(Vector3 value) {
            this.point = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Create3DPointControlOptions build() {
            return new Create3DPointControlOptions(this);
        }
    }
}
