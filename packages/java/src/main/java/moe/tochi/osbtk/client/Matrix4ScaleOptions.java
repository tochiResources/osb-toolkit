package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Build a scale matrix.
 */
public final class Matrix4ScaleOptions {
    /**
     * The per-axis scale.
     */
    public final Vector3 scale;

    private Matrix4ScaleOptions(Builder builder) {
        this.scale = builder.scale;
    }

    /**
     * Creates options for `Matrix4ScaleOptions` with positional values.
     */
    public Matrix4ScaleOptions(Vector3 scale) {
        java.util.Objects.requireNonNull(scale, "scale");
        this.scale = scale;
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
     * Builder for {@link Matrix4ScaleOptions}.
     */
    public static final class Builder {
        private Vector3 scale;

        /**
         * The per-axis scale.
         */
        public Builder scale(Vector3 value) {
            this.scale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Matrix4ScaleOptions build() {
            java.util.Objects.requireNonNull(scale, "scale");
            return new Matrix4ScaleOptions(this);
        }
    }
}
