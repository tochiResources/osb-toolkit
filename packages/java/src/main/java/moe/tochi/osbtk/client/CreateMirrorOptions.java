package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Mirror` Distort effect.
 */
public final class CreateMirrorOptions {
    /**
     * Reflection Angle.
     */
    public final Double angle;
    /**
     * Reflection Center.
     */
    public final Vector2 center;

    private CreateMirrorOptions(Builder builder) {
        this.angle = builder.angle;
        this.center = builder.center;
    }

    /**
     * Creates options for `CreateMirrorOptions` with positional values.
     */
    public CreateMirrorOptions() {
        this.angle = null;
        this.center = null;
    }

    /**
     * Creates options for `CreateMirrorOptions` with positional values.
     */
    public CreateMirrorOptions(Vector2 center) {
        this.angle = null;
        this.center = center;
    }

    /**
     * Creates options for `CreateMirrorOptions` with positional values.
     */
    public CreateMirrorOptions(Vector2 center, Double angle) {
        this.angle = angle;
        this.center = center;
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
     * Builder for {@link CreateMirrorOptions}.
     */
    public static final class Builder {
        private Double angle;
        private Vector2 center;

        /**
         * Reflection Angle.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * Reflection Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMirrorOptions build() {
            return new CreateMirrorOptions(this);
        }
    }
}
