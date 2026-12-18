package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A line-segment intersection request.
 */
public final class LineIntersectOptions {
    /**
     * The first segment's start.
     */
    public final Vector2 a1;
    /**
     * The first segment's end.
     */
    public final Vector2 a2;
    /**
     * The second segment's start.
     */
    public final Vector2 b1;
    /**
     * The second segment's end.
     */
    public final Vector2 b2;

    private LineIntersectOptions(Builder builder) {
        this.a1 = builder.a1;
        this.a2 = builder.a2;
        this.b1 = builder.b1;
        this.b2 = builder.b2;
    }

    /**
     * Creates options for `LineIntersectOptions` with positional values.
     */
    public LineIntersectOptions(Vector2 a1, Vector2 a2, Vector2 b1, Vector2 b2) {
        java.util.Objects.requireNonNull(a1, "a1");
        java.util.Objects.requireNonNull(a2, "a2");
        java.util.Objects.requireNonNull(b1, "b1");
        java.util.Objects.requireNonNull(b2, "b2");
        this.a1 = a1;
        this.a2 = a2;
        this.b1 = b1;
        this.b2 = b2;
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
     * Builder for {@link LineIntersectOptions}.
     */
    public static final class Builder {
        private Vector2 a1;
        private Vector2 a2;
        private Vector2 b1;
        private Vector2 b2;

        /**
         * The first segment's start.
         */
        public Builder a1(Vector2 value) {
            this.a1 = value;
            return this;
        }

        /**
         * The first segment's end.
         */
        public Builder a2(Vector2 value) {
            this.a2 = value;
            return this;
        }

        /**
         * The second segment's start.
         */
        public Builder b1(Vector2 value) {
            this.b1 = value;
            return this;
        }

        /**
         * The second segment's end.
         */
        public Builder b2(Vector2 value) {
            this.b2 = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public LineIntersectOptions build() {
            java.util.Objects.requireNonNull(a1, "a1");
            java.util.Objects.requireNonNull(a2, "a2");
            java.util.Objects.requireNonNull(b1, "b1");
            java.util.Objects.requireNonNull(b2, "b2");
            return new LineIntersectOptions(this);
        }
    }
}
