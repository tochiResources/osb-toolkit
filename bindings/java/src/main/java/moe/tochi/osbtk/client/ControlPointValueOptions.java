package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ControlPoint;
import java.util.List;

/**
 * A `ControlPoint.*` value query.
 */
public final class ControlPointValueOptions {
    /**
     * The control point value.
     */
    public final ControlPoint controlPoint;

    private ControlPointValueOptions(Builder builder) {
        this.controlPoint = builder.controlPoint;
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
     * Builder for {@link ControlPointValueOptions}.
     */
    public static final class Builder {
        private ControlPoint controlPoint;

        /**
         * The control point value.
         */
        public Builder controlPoint(ControlPoint value) {
            this.controlPoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ControlPointValueOptions build() {
            java.util.Objects.requireNonNull(controlPoint, "controlPoint");
            return new ControlPointValueOptions(this);
        }
    }
}
