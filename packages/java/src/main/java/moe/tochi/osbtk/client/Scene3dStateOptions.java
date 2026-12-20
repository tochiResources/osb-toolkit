package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A 3D scene sampling request.
 */
public final class Scene3dStateOptions {
    /**
     * The sample time in milliseconds.
     */
    public final Double time;

    private Scene3dStateOptions(Builder builder) {
        this.time = builder.time;
    }

    /**
     * Creates options for `Scene3dStateOptions` with positional values.
     */
    public Scene3dStateOptions(Double time) {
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
     * Builder for {@link Scene3dStateOptions}.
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
        public Scene3dStateOptions build() {
            java.util.Objects.requireNonNull(time, "time");
            return new Scene3dStateOptions(this);
        }
    }
}
