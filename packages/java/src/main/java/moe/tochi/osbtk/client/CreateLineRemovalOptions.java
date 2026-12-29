package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Line Removal` Keying effect.
 */
public final class CreateLineRemovalOptions {
    /**
     * Frame Offset [range -100..100].
     */
    public final Double frameOffset;
    /**
     * Mirror Blend [range 0..100].
     */
    public final Double mirrorBlend;
    /**
     * Point A.
     */
    public final Vector2 pointA;
    /**
     * Point B.
     */
    public final Vector2 pointB;
    /**
     * Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).
     */
    public final Long removalStyle;
    /**
     * Slope [range 0..100].
     */
    public final Double slope;
    /**
     * Thickness [range 0..100].
     */
    public final Double thickness;

    private CreateLineRemovalOptions(Builder builder) {
        this.frameOffset = builder.frameOffset;
        this.mirrorBlend = builder.mirrorBlend;
        this.pointA = builder.pointA;
        this.pointB = builder.pointB;
        this.removalStyle = builder.removalStyle;
        this.slope = builder.slope;
        this.thickness = builder.thickness;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions() {
        this.frameOffset = null;
        this.mirrorBlend = null;
        this.pointA = null;
        this.pointB = null;
        this.removalStyle = null;
        this.slope = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA) {
        this.frameOffset = null;
        this.mirrorBlend = null;
        this.pointA = pointA;
        this.pointB = null;
        this.removalStyle = null;
        this.slope = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA, Vector2 pointB) {
        this.frameOffset = null;
        this.mirrorBlend = null;
        this.pointA = pointA;
        this.pointB = pointB;
        this.removalStyle = null;
        this.slope = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA, Vector2 pointB, Long removalStyle) {
        this.frameOffset = null;
        this.mirrorBlend = null;
        this.pointA = pointA;
        this.pointB = pointB;
        this.removalStyle = removalStyle;
        this.slope = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA, Vector2 pointB, Long removalStyle, Double thickness) {
        this.frameOffset = null;
        this.mirrorBlend = null;
        this.pointA = pointA;
        this.pointB = pointB;
        this.removalStyle = removalStyle;
        this.slope = null;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA, Vector2 pointB, Long removalStyle, Double thickness, Double slope) {
        this.frameOffset = null;
        this.mirrorBlend = null;
        this.pointA = pointA;
        this.pointB = pointB;
        this.removalStyle = removalStyle;
        this.slope = slope;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA, Vector2 pointB, Long removalStyle, Double thickness, Double slope, Double mirrorBlend) {
        this.frameOffset = null;
        this.mirrorBlend = mirrorBlend;
        this.pointA = pointA;
        this.pointB = pointB;
        this.removalStyle = removalStyle;
        this.slope = slope;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateLineRemovalOptions` with positional values.
     */
    public CreateLineRemovalOptions(Vector2 pointA, Vector2 pointB, Long removalStyle, Double thickness, Double slope, Double mirrorBlend, Double frameOffset) {
        this.frameOffset = frameOffset;
        this.mirrorBlend = mirrorBlend;
        this.pointA = pointA;
        this.pointB = pointB;
        this.removalStyle = removalStyle;
        this.slope = slope;
        this.thickness = thickness;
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
     * Builder for {@link CreateLineRemovalOptions}.
     */
    public static final class Builder {
        private Double frameOffset;
        private Double mirrorBlend;
        private Vector2 pointA;
        private Vector2 pointB;
        private Long removalStyle;
        private Double slope;
        private Double thickness;

        /**
         * Frame Offset [range -100..100].
         */
        public Builder frameOffset(Double value) {
            this.frameOffset = value;
            return this;
        }

        /**
         * Mirror Blend [range 0..100].
         */
        public Builder mirrorBlend(Double value) {
            this.mirrorBlend = value;
            return this;
        }

        /**
         * Point A.
         */
        public Builder pointA(Vector2 value) {
            this.pointA = value;
            return this;
        }

        /**
         * Point B.
         */
        public Builder pointB(Vector2 value) {
            this.pointB = value;
            return this;
        }

        /**
         * Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).
         */
        public Builder removalStyle(Long value) {
            this.removalStyle = value;
            return this;
        }

        /**
         * Slope [range 0..100].
         */
        public Builder slope(Double value) {
            this.slope = value;
            return this;
        }

        /**
         * Thickness [range 0..100].
         */
        public Builder thickness(Double value) {
            this.thickness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLineRemovalOptions build() {
            return new CreateLineRemovalOptions(this);
        }
    }
}
