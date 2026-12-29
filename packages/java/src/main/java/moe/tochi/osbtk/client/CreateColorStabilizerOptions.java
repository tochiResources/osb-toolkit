package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Color Stabilizer` Color Correction effect.
 */
public final class CreateColorStabilizerOptions {
    /**
     * Black Point.
     */
    public final Vector2 blackPoint;
    /**
     * Mid Point.
     */
    public final Vector2 midPoint;
    /**
     * Reference Frame (s) [range -100000..100000].
     */
    public final Double referenceFrame;
    /**
     * Sample Size [range 1..100].
     */
    public final Double sampleSize;
    /**
     * Stabilize (0: Brightness, 1: Levels, 2: Curves).
     */
    public final Long stabilize;
    /**
     * White Point.
     */
    public final Vector2 whitePoint;

    private CreateColorStabilizerOptions(Builder builder) {
        this.blackPoint = builder.blackPoint;
        this.midPoint = builder.midPoint;
        this.referenceFrame = builder.referenceFrame;
        this.sampleSize = builder.sampleSize;
        this.stabilize = builder.stabilize;
        this.whitePoint = builder.whitePoint;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions() {
        this.blackPoint = null;
        this.midPoint = null;
        this.referenceFrame = null;
        this.sampleSize = null;
        this.stabilize = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions(Double referenceFrame) {
        this.blackPoint = null;
        this.midPoint = null;
        this.referenceFrame = referenceFrame;
        this.sampleSize = null;
        this.stabilize = null;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions(Double referenceFrame, Long stabilize) {
        this.blackPoint = null;
        this.midPoint = null;
        this.referenceFrame = referenceFrame;
        this.sampleSize = null;
        this.stabilize = stabilize;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions(Double referenceFrame, Long stabilize, Vector2 blackPoint) {
        this.blackPoint = blackPoint;
        this.midPoint = null;
        this.referenceFrame = referenceFrame;
        this.sampleSize = null;
        this.stabilize = stabilize;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions(Double referenceFrame, Long stabilize, Vector2 blackPoint, Vector2 midPoint) {
        this.blackPoint = blackPoint;
        this.midPoint = midPoint;
        this.referenceFrame = referenceFrame;
        this.sampleSize = null;
        this.stabilize = stabilize;
        this.whitePoint = null;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions(Double referenceFrame, Long stabilize, Vector2 blackPoint, Vector2 midPoint, Vector2 whitePoint) {
        this.blackPoint = blackPoint;
        this.midPoint = midPoint;
        this.referenceFrame = referenceFrame;
        this.sampleSize = null;
        this.stabilize = stabilize;
        this.whitePoint = whitePoint;
    }

    /**
     * Creates options for `CreateColorStabilizerOptions` with positional values.
     */
    public CreateColorStabilizerOptions(Double referenceFrame, Long stabilize, Vector2 blackPoint, Vector2 midPoint, Vector2 whitePoint, Double sampleSize) {
        this.blackPoint = blackPoint;
        this.midPoint = midPoint;
        this.referenceFrame = referenceFrame;
        this.sampleSize = sampleSize;
        this.stabilize = stabilize;
        this.whitePoint = whitePoint;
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
     * Builder for {@link CreateColorStabilizerOptions}.
     */
    public static final class Builder {
        private Vector2 blackPoint;
        private Vector2 midPoint;
        private Double referenceFrame;
        private Double sampleSize;
        private Long stabilize;
        private Vector2 whitePoint;

        /**
         * Black Point.
         */
        public Builder blackPoint(Vector2 value) {
            this.blackPoint = value;
            return this;
        }

        /**
         * Mid Point.
         */
        public Builder midPoint(Vector2 value) {
            this.midPoint = value;
            return this;
        }

        /**
         * Reference Frame (s) [range -100000..100000].
         */
        public Builder referenceFrame(Double value) {
            this.referenceFrame = value;
            return this;
        }

        /**
         * Sample Size [range 1..100].
         */
        public Builder sampleSize(Double value) {
            this.sampleSize = value;
            return this;
        }

        /**
         * Stabilize (0: Brightness, 1: Levels, 2: Curves).
         */
        public Builder stabilize(Long value) {
            this.stabilize = value;
            return this;
        }

        /**
         * White Point.
         */
        public Builder whitePoint(Vector2 value) {
            this.whitePoint = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateColorStabilizerOptions build() {
            return new CreateColorStabilizerOptions(this);
        }
    }
}
