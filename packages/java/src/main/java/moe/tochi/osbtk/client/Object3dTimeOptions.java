package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An active-state query for a 3D object.
 */
public final class Object3dTimeOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Object3dTimeOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `Object3dTimeOptions` with positional values.
     */
    public Object3dTimeOptions(Double time) {
        java.util.Objects.requireNonNull(time, "time");
        this.time = time;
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
     * Builder for {@link Object3dTimeOptions}.
     */
    public static final class Builder {
        private Double time;

        /**
         * The sample time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object3dTimeOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new Object3dTimeOptions(this);
        }
    }
}
