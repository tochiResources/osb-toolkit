package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.BooleanOperation;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;

/**
 * A polygon boolean request.
 */
public final class BooleanOptions {
    /**
     * The clip polygon.
     */
    public final List<Vector2> clip;
    /**
     * The operation to apply.
     */
    public final BooleanOperation operation;
    /**
     * The subject polygon.
     */
    public final List<Vector2> subject;

    private BooleanOptions(Builder builder) {
        this.clip = builder.clip;
        this.operation = builder.operation;
        this.subject = builder.subject;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Vector2> clip;
        private BooleanOperation operation;
        private List<Vector2> subject;

        public Builder clip(List<Vector2> value) {
            this.clip = value;
            return this;
        }

        public Builder operation(BooleanOperation value) {
            this.operation = value;
            return this;
        }

        public Builder subject(List<Vector2> value) {
            this.subject = value;
            return this;
        }

        public BooleanOptions build() {
            java.util.Objects.requireNonNull(clip, "clip");
            java.util.Objects.requireNonNull(operation, "operation");
            java.util.Objects.requireNonNull(subject, "subject");
            return new BooleanOptions(this);
        }
    }
}
