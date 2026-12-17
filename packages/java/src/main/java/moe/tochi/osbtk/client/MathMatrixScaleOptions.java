package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Build a scale matrix.
 */
public final class MathMatrixScaleOptions {
    /**
     * The per-axis scale.
     */
    public final Vector3 scale;

    private MathMatrixScaleOptions(Builder builder) {
        this.scale = builder.scale;
    }

    /**
     * Creates options for `MathMatrixScaleOptions` with positional values.
     */
    public MathMatrixScaleOptions(Vector3 scale) {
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
     * Builder for {@link MathMatrixScaleOptions}.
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
        public MathMatrixScaleOptions build() {
            java.util.Objects.requireNonNull(scale, "scale");
            return new MathMatrixScaleOptions(this);
        }
    }
}
