package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Create a sound sample on a layer.
 */
public final class CreateSampleOptions {
    /**
     * The target layer name.
     */
    public final String layer;
    /**
     * The sample path (relative to the mapset).
     */
    public final String path;
    /**
     * The sample time in milliseconds.
     */
    public final Double time;
    /**
     * The sample volume (`0..=100`).
     */
    public final Double volume;

    private CreateSampleOptions(Builder builder) {
        this.layer = builder.layer;
        this.path = builder.path;
        this.time = builder.time;
        this.volume = builder.volume;
    }

    /**
     * Creates options for `CreateSampleOptions` with positional values.
     */
    public CreateSampleOptions(String path, Double time) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(time, "time");
        this.layer = null;
        this.path = path;
        this.time = time;
        this.volume = null;
    }

    /**
     * Creates options for `CreateSampleOptions` with positional values.
     */
    public CreateSampleOptions(String path, Double time, Double volume) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(time, "time");
        this.layer = null;
        this.path = path;
        this.time = time;
        this.volume = volume;
    }

    /**
     * Creates options for `CreateSampleOptions` with positional values.
     */
    public CreateSampleOptions(String path, Double time, Double volume, String layer) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(time, "time");
        this.layer = layer;
        this.path = path;
        this.time = time;
        this.volume = volume;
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
     * Builder for {@link CreateSampleOptions}.
     */
    public static final class Builder {
        private String layer;
        private String path;
        private Double time;
        private Double volume;

        /**
         * The target layer name.
         */
        public Builder layer(String value) {
            this.layer = value;
            return this;
        }

        /**
         * The sample path (relative to the mapset).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * The sample time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * The sample volume (`0..=100`).
         */
        public Builder volume(Double value) {
            this.volume = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSampleOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(time, "time");
            return new CreateSampleOptions(this);
        }
    }
}
