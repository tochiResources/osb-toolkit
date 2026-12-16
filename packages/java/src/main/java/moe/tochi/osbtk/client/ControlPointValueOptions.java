package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ControlPoint;
import java.util.List;

/**
 * A property query against a control point.
 */
public final class ControlPointValueOptions {
    /**
     * The control point whose properties are queried.
     */
    public final ControlPoint controlPoint;

    private ControlPointValueOptions(Builder builder) {
        this.controlPoint = builder.controlPoint;
    }

    /**
     * Creates options for `ControlPointValueOptions` with positional values.
     */
    public ControlPointValueOptions(ControlPoint controlPoint) {
        java.util.Objects.requireNonNull(controlPoint, "controlPoint");
        this.controlPoint = controlPoint;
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
         * The control point whose properties are queried.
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
