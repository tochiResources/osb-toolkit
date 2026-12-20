package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A control-point update request.
 */
public final class ControlPointConfigureOptions {
    /**
     * Whether kiai time is active.
     */
    public final Boolean isKiai;
    /**
     * The point's start time in milliseconds.
     */
    public final Double time;
    /**
     * The default sample volume.
     */
    public final Double volume;

    private ControlPointConfigureOptions(Builder builder) {
        this.isKiai = builder.isKiai;
        this.time = builder.time;
        this.volume = builder.volume;
    }

    /**
     * Creates options for `ControlPointConfigureOptions` with positional values.
     */
    public ControlPointConfigureOptions() {
        this.isKiai = null;
        this.time = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointConfigureOptions` with positional values.
     */
    public ControlPointConfigureOptions(Boolean isKiai) {
        this.isKiai = isKiai;
        this.time = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointConfigureOptions` with positional values.
     */
    public ControlPointConfigureOptions(Boolean isKiai, Double time) {
        this.isKiai = isKiai;
        this.time = time;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointConfigureOptions` with positional values.
     */
    public ControlPointConfigureOptions(Boolean isKiai, Double time, Double volume) {
        this.isKiai = isKiai;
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
     * Builder for {@link ControlPointConfigureOptions}.
     */
    public static final class Builder {
        private Boolean isKiai;
        private Double time;
        private Double volume;

        /**
         * Whether kiai time is active.
         */
        public Builder isKiai(Boolean value) {
            this.isKiai = value;
            return this;
        }

        /**
         * The point's start time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * The default sample volume.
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
        public ControlPointConfigureOptions build() {
            return new ControlPointConfigureOptions(this);
        }
    }
}
