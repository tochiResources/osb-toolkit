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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ControlPoint controlPoint;

        public Builder controlPoint(ControlPoint value) {
            this.controlPoint = value;
            return this;
        }

        public ControlPointValueOptions build() {
            java.util.Objects.requireNonNull(controlPoint, "controlPoint");
            return new ControlPointValueOptions(this);
        }
    }
}
