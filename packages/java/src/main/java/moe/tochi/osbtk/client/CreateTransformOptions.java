package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Transform` Distort effect.
 */
public final class CreateTransformOptions {
    /**
     * Anchor Point.
     */
    public final Vector2 anchor;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Position.
     */
    public final Vector2 position;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Sampling (0: Bilinear, 1: Bicubic).
     */
    public final Long sampling;
    /**
     * Scale Height [range -30000..30000].
     */
    public final Double scaleHeight;
    /**
     * Scale Width [range -30000..30000].
     */
    public final Double scaleWidth;
    /**
     * Shutter Angle [range 0..720].
     */
    public final Double shutterAngle;
    /**
     * Skew [range -70..70].
     */
    public final Double skew;
    /**
     * Skew Axis.
     */
    public final Double skewAxis;
    /**
     * Uniform Scale.
     */
    public final Boolean uniform;
    /**
     * Use Composition's Shutter Angle.
     */
    public final Boolean useCompositionShutterAngle;

    private CreateTransformOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.opacity = builder.opacity;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.sampling = builder.sampling;
        this.scaleHeight = builder.scaleHeight;
        this.scaleWidth = builder.scaleWidth;
        this.shutterAngle = builder.shutterAngle;
        this.skew = builder.skew;
        this.skewAxis = builder.skewAxis;
        this.uniform = builder.uniform;
        this.useCompositionShutterAngle = builder.useCompositionShutterAngle;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions() {
        this.anchor = null;
        this.opacity = null;
        this.position = null;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = null;
        this.scaleWidth = null;
        this.shutterAngle = null;
        this.skew = null;
        this.skewAxis = null;
        this.uniform = null;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = null;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = null;
        this.scaleWidth = null;
        this.shutterAngle = null;
        this.skew = null;
        this.skewAxis = null;
        this.uniform = null;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = null;
        this.scaleWidth = null;
        this.shutterAngle = null;
        this.skew = null;
        this.skewAxis = null;
        this.uniform = null;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = null;
        this.scaleWidth = null;
        this.shutterAngle = null;
        this.skew = null;
        this.skewAxis = null;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = null;
        this.shutterAngle = null;
        this.skew = null;
        this.skewAxis = null;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = null;
        this.skew = null;
        this.skewAxis = null;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = null;
        this.skew = skew;
        this.skewAxis = null;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = null;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = null;
        this.skew = skew;
        this.skewAxis = skewAxis;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis, Double rotation) {
        this.anchor = anchor;
        this.opacity = null;
        this.position = position;
        this.rotation = rotation;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = null;
        this.skew = skew;
        this.skewAxis = skewAxis;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis, Double rotation, Double opacity) {
        this.anchor = anchor;
        this.opacity = opacity;
        this.position = position;
        this.rotation = rotation;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = null;
        this.skew = skew;
        this.skewAxis = skewAxis;
        this.uniform = uniform;
        this.useCompositionShutterAngle = null;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis, Double rotation, Double opacity, Boolean useCompositionShutterAngle) {
        this.anchor = anchor;
        this.opacity = opacity;
        this.position = position;
        this.rotation = rotation;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = null;
        this.skew = skew;
        this.skewAxis = skewAxis;
        this.uniform = uniform;
        this.useCompositionShutterAngle = useCompositionShutterAngle;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis, Double rotation, Double opacity, Boolean useCompositionShutterAngle, Double shutterAngle) {
        this.anchor = anchor;
        this.opacity = opacity;
        this.position = position;
        this.rotation = rotation;
        this.sampling = null;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = shutterAngle;
        this.skew = skew;
        this.skewAxis = skewAxis;
        this.uniform = uniform;
        this.useCompositionShutterAngle = useCompositionShutterAngle;
    }

    /**
     * Creates options for `CreateTransformOptions` with positional values.
     */
    public CreateTransformOptions(Vector2 anchor, Vector2 position, Boolean uniform, Double scaleHeight, Double scaleWidth, Double skew, Double skewAxis, Double rotation, Double opacity, Boolean useCompositionShutterAngle, Double shutterAngle, Long sampling) {
        this.anchor = anchor;
        this.opacity = opacity;
        this.position = position;
        this.rotation = rotation;
        this.sampling = sampling;
        this.scaleHeight = scaleHeight;
        this.scaleWidth = scaleWidth;
        this.shutterAngle = shutterAngle;
        this.skew = skew;
        this.skewAxis = skewAxis;
        this.uniform = uniform;
        this.useCompositionShutterAngle = useCompositionShutterAngle;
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
     * Builder for {@link CreateTransformOptions}.
     */
    public static final class Builder {
        private Vector2 anchor;
        private Double opacity;
        private Vector2 position;
        private Double rotation;
        private Long sampling;
        private Double scaleHeight;
        private Double scaleWidth;
        private Double shutterAngle;
        private Double skew;
        private Double skewAxis;
        private Boolean uniform;
        private Boolean useCompositionShutterAngle;

        /**
         * Anchor Point.
         */
        public Builder anchor(Vector2 value) {
            this.anchor = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * Sampling (0: Bilinear, 1: Bicubic).
         */
        public Builder sampling(Long value) {
            this.sampling = value;
            return this;
        }

        /**
         * Scale Height [range -30000..30000].
         */
        public Builder scaleHeight(Double value) {
            this.scaleHeight = value;
            return this;
        }

        /**
         * Scale Width [range -30000..30000].
         */
        public Builder scaleWidth(Double value) {
            this.scaleWidth = value;
            return this;
        }

        /**
         * Shutter Angle [range 0..720].
         */
        public Builder shutterAngle(Double value) {
            this.shutterAngle = value;
            return this;
        }

        /**
         * Skew [range -70..70].
         */
        public Builder skew(Double value) {
            this.skew = value;
            return this;
        }

        /**
         * Skew Axis.
         */
        public Builder skewAxis(Double value) {
            this.skewAxis = value;
            return this;
        }

        /**
         * Uniform Scale.
         */
        public Builder uniform(Boolean value) {
            this.uniform = value;
            return this;
        }

        /**
         * Use Composition's Shutter Angle.
         */
        public Builder useCompositionShutterAngle(Boolean value) {
            this.useCompositionShutterAngle = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTransformOptions build() {
            return new CreateTransformOptions(this);
        }
    }
}
