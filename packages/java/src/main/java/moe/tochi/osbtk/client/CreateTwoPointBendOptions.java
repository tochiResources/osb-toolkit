package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Two-Point Bend` Distort effect.
 */
public final class CreateTwoPointBendOptions {
    /**
     * Bend.
     */
    public final Double bend;
    /**
     * Distort (0: Normal, 1: Preserve Length).
     */
    public final Long distort;
    /**
     * End.
     */
    public final Vector2 end;
    /**
     * Render Prestart (0: None, 1: Static).
     */
    public final Long renderPrestart;
    /**
     * Start.
     */
    public final Vector2 start;

    private CreateTwoPointBendOptions(Builder builder) {
        this.bend = builder.bend;
        this.distort = builder.distort;
        this.end = builder.end;
        this.renderPrestart = builder.renderPrestart;
        this.start = builder.start;
    }

    /**
     * Creates options for `CreateTwoPointBendOptions` with positional values.
     */
    public CreateTwoPointBendOptions() {
        this.bend = null;
        this.distort = null;
        this.end = null;
        this.renderPrestart = null;
        this.start = null;
    }

    /**
     * Creates options for `CreateTwoPointBendOptions` with positional values.
     */
    public CreateTwoPointBendOptions(Double bend) {
        this.bend = bend;
        this.distort = null;
        this.end = null;
        this.renderPrestart = null;
        this.start = null;
    }

    /**
     * Creates options for `CreateTwoPointBendOptions` with positional values.
     */
    public CreateTwoPointBendOptions(Double bend, Vector2 start) {
        this.bend = bend;
        this.distort = null;
        this.end = null;
        this.renderPrestart = null;
        this.start = start;
    }

    /**
     * Creates options for `CreateTwoPointBendOptions` with positional values.
     */
    public CreateTwoPointBendOptions(Double bend, Vector2 start, Vector2 end) {
        this.bend = bend;
        this.distort = null;
        this.end = end;
        this.renderPrestart = null;
        this.start = start;
    }

    /**
     * Creates options for `CreateTwoPointBendOptions` with positional values.
     */
    public CreateTwoPointBendOptions(Double bend, Vector2 start, Vector2 end, Long renderPrestart) {
        this.bend = bend;
        this.distort = null;
        this.end = end;
        this.renderPrestart = renderPrestart;
        this.start = start;
    }

    /**
     * Creates options for `CreateTwoPointBendOptions` with positional values.
     */
    public CreateTwoPointBendOptions(Double bend, Vector2 start, Vector2 end, Long renderPrestart, Long distort) {
        this.bend = bend;
        this.distort = distort;
        this.end = end;
        this.renderPrestart = renderPrestart;
        this.start = start;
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
     * Builder for {@link CreateTwoPointBendOptions}.
     */
    public static final class Builder {
        private Double bend;
        private Long distort;
        private Vector2 end;
        private Long renderPrestart;
        private Vector2 start;

        /**
         * Bend.
         */
        public Builder bend(Double value) {
            this.bend = value;
            return this;
        }

        /**
         * Distort (0: Normal, 1: Preserve Length).
         */
        public Builder distort(Long value) {
            this.distort = value;
            return this;
        }

        /**
         * End.
         */
        public Builder end(Vector2 value) {
            this.end = value;
            return this;
        }

        /**
         * Render Prestart (0: None, 1: Static).
         */
        public Builder renderPrestart(Long value) {
            this.renderPrestart = value;
            return this;
        }

        /**
         * Start.
         */
        public Builder start(Vector2 value) {
            this.start = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTwoPointBendOptions build() {
            return new CreateTwoPointBendOptions(this);
        }
    }
}
