package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.BooleanOperation;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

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

    /**
     * Creates options for `BooleanOptions` with positional values.
     */
    public BooleanOptions(List<Vector2> subject, List<Vector2> clip, BooleanOperation operation) {
        java.util.Objects.requireNonNull(subject, "subject");
        java.util.Objects.requireNonNull(clip, "clip");
        java.util.Objects.requireNonNull(operation, "operation");
        this.clip = clip;
        this.operation = operation;
        this.subject = subject;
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
     * Builder for {@link BooleanOptions}.
     */
    public static final class Builder {
        private List<Vector2> clip;
        private BooleanOperation operation;
        private List<Vector2> subject;

        /**
         * The clip polygon.
         */
        public Builder clip(List<Vector2> value) {
            this.clip = value;
            return this;
        }

        /**
         * The operation to apply.
         */
        public Builder operation(BooleanOperation value) {
            this.operation = value;
            return this;
        }

        /**
         * The subject polygon.
         */
        public Builder subject(List<Vector2> value) {
            this.subject = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public BooleanOptions build() {
            java.util.Objects.requireNonNull(clip, "clip");
            java.util.Objects.requireNonNull(operation, "operation");
            java.util.Objects.requireNonNull(subject, "subject");
            return new BooleanOptions(this);
        }
    }
}
