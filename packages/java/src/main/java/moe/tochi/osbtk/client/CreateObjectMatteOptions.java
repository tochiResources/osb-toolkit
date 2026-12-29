package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Object Matte` Matte effect.
 */
public final class CreateObjectMatteOptions {
    /**
     * Box Bottom Right.
     */
    public final Vector2 boxBottomRight;
    /**
     * Box Top Left.
     */
    public final Vector2 boxTopLeft;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Contrast [range 0..100].
     */
    public final Double objectMatteContrast;
    /**
     * Feather [range 0..100].
     */
    public final Double objectMatteFeather;
    /**
     * Shift Edge [range -100..100].
     */
    public final Double objectMatteShiftEdge;
    /**
     * Object Point.
     */
    public final Vector2 objectPoint;
    /**
     * Frames After [range 0..600].
     */
    public final Double objectTrackingFramesAfter;
    /**
     * Frames Before [range 0..600].
     */
    public final Double objectTrackingFramesBefore;
    /**
     * Reference Frame.
     */
    public final Double objectTrackingReferenceFrame;
    /**
     * Track Object.
     */
    public final Boolean objectTrackingTrackObject;
    /**
     * Use Box.
     */
    public final Boolean useBox;
    /**
     * View (0: Final Output, 1: Matte).
     */
    public final Long view;

    private CreateObjectMatteOptions(Builder builder) {
        this.boxBottomRight = builder.boxBottomRight;
        this.boxTopLeft = builder.boxTopLeft;
        this.invert = builder.invert;
        this.objectMatteContrast = builder.objectMatteContrast;
        this.objectMatteFeather = builder.objectMatteFeather;
        this.objectMatteShiftEdge = builder.objectMatteShiftEdge;
        this.objectPoint = builder.objectPoint;
        this.objectTrackingFramesAfter = builder.objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = builder.objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = builder.objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = builder.objectTrackingTrackObject;
        this.useBox = builder.useBox;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions() {
        this.boxBottomRight = null;
        this.boxTopLeft = null;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = null;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = null;
        this.objectTrackingTrackObject = null;
        this.useBox = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint) {
        this.boxBottomRight = null;
        this.boxTopLeft = null;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = null;
        this.objectTrackingTrackObject = null;
        this.useBox = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox) {
        this.boxBottomRight = null;
        this.boxTopLeft = null;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = null;
        this.objectTrackingTrackObject = null;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft) {
        this.boxBottomRight = null;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = null;
        this.objectTrackingTrackObject = null;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = null;
        this.objectTrackingTrackObject = null;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = null;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = null;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = null;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = null;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter, Double objectMatteFeather) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = null;
        this.objectMatteFeather = objectMatteFeather;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter, Double objectMatteFeather, Double objectMatteContrast) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = objectMatteContrast;
        this.objectMatteFeather = objectMatteFeather;
        this.objectMatteShiftEdge = null;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter, Double objectMatteFeather, Double objectMatteContrast, Double objectMatteShiftEdge) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = null;
        this.objectMatteContrast = objectMatteContrast;
        this.objectMatteFeather = objectMatteFeather;
        this.objectMatteShiftEdge = objectMatteShiftEdge;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter, Double objectMatteFeather, Double objectMatteContrast, Double objectMatteShiftEdge, Boolean invert) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = invert;
        this.objectMatteContrast = objectMatteContrast;
        this.objectMatteFeather = objectMatteFeather;
        this.objectMatteShiftEdge = objectMatteShiftEdge;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = null;
    }

    /**
     * Creates options for `CreateObjectMatteOptions` with positional values.
     */
    public CreateObjectMatteOptions(Vector2 objectPoint, Boolean useBox, Vector2 boxTopLeft, Vector2 boxBottomRight, Boolean objectTrackingTrackObject, Double objectTrackingReferenceFrame, Double objectTrackingFramesBefore, Double objectTrackingFramesAfter, Double objectMatteFeather, Double objectMatteContrast, Double objectMatteShiftEdge, Boolean invert, Long view) {
        this.boxBottomRight = boxBottomRight;
        this.boxTopLeft = boxTopLeft;
        this.invert = invert;
        this.objectMatteContrast = objectMatteContrast;
        this.objectMatteFeather = objectMatteFeather;
        this.objectMatteShiftEdge = objectMatteShiftEdge;
        this.objectPoint = objectPoint;
        this.objectTrackingFramesAfter = objectTrackingFramesAfter;
        this.objectTrackingFramesBefore = objectTrackingFramesBefore;
        this.objectTrackingReferenceFrame = objectTrackingReferenceFrame;
        this.objectTrackingTrackObject = objectTrackingTrackObject;
        this.useBox = useBox;
        this.view = view;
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
     * Builder for {@link CreateObjectMatteOptions}.
     */
    public static final class Builder {
        private Vector2 boxBottomRight;
        private Vector2 boxTopLeft;
        private Boolean invert;
        private Double objectMatteContrast;
        private Double objectMatteFeather;
        private Double objectMatteShiftEdge;
        private Vector2 objectPoint;
        private Double objectTrackingFramesAfter;
        private Double objectTrackingFramesBefore;
        private Double objectTrackingReferenceFrame;
        private Boolean objectTrackingTrackObject;
        private Boolean useBox;
        private Long view;

        /**
         * Box Bottom Right.
         */
        public Builder boxBottomRight(Vector2 value) {
            this.boxBottomRight = value;
            return this;
        }

        /**
         * Box Top Left.
         */
        public Builder boxTopLeft(Vector2 value) {
            this.boxTopLeft = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Contrast [range 0..100].
         */
        public Builder objectMatteContrast(Double value) {
            this.objectMatteContrast = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder objectMatteFeather(Double value) {
            this.objectMatteFeather = value;
            return this;
        }

        /**
         * Shift Edge [range -100..100].
         */
        public Builder objectMatteShiftEdge(Double value) {
            this.objectMatteShiftEdge = value;
            return this;
        }

        /**
         * Object Point.
         */
        public Builder objectPoint(Vector2 value) {
            this.objectPoint = value;
            return this;
        }

        /**
         * Frames After [range 0..600].
         */
        public Builder objectTrackingFramesAfter(Double value) {
            this.objectTrackingFramesAfter = value;
            return this;
        }

        /**
         * Frames Before [range 0..600].
         */
        public Builder objectTrackingFramesBefore(Double value) {
            this.objectTrackingFramesBefore = value;
            return this;
        }

        /**
         * Reference Frame.
         */
        public Builder objectTrackingReferenceFrame(Double value) {
            this.objectTrackingReferenceFrame = value;
            return this;
        }

        /**
         * Track Object.
         */
        public Builder objectTrackingTrackObject(Boolean value) {
            this.objectTrackingTrackObject = value;
            return this;
        }

        /**
         * Use Box.
         */
        public Builder useBox(Boolean value) {
            this.useBox = value;
            return this;
        }

        /**
         * View (0: Final Output, 1: Matte).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateObjectMatteOptions build() {
            return new CreateObjectMatteOptions(this);
        }
    }
}
