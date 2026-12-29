package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Beam` Generate effect.
 */
public final class CreateBeamOptions {
    /**
     * Composite On Original.
     */
    public final Boolean compositeOnOriginal;
    /**
     * Ending Point.
     */
    public final Vector2 endPoint;
    /**
     * Ending Thickness [range 0..4000].
     */
    public final Double endThickness;
    /**
     * Inside Color.
     */
    public final Color4 insideColor;
    /**
     * Length [range 0..100].
     */
    public final Double length;
    /**
     * Outside Color.
     */
    public final Color4 outsideColor;
    /**
     * 3D Perspective.
     */
    public final Boolean perspective3d;
    /**
     * Softness [range 0..100].
     */
    public final Double softness;
    /**
     * Starting Point.
     */
    public final Vector2 startPoint;
    /**
     * Starting Thickness [range 0..4000].
     */
    public final Double startThickness;
    /**
     * Time [range 0..100].
     */
    public final Double time;

    private CreateBeamOptions(Builder builder) {
        this.compositeOnOriginal = builder.compositeOnOriginal;
        this.endPoint = builder.endPoint;
        this.endThickness = builder.endThickness;
        this.insideColor = builder.insideColor;
        this.length = builder.length;
        this.outsideColor = builder.outsideColor;
        this.perspective3d = builder.perspective3d;
        this.softness = builder.softness;
        this.startPoint = builder.startPoint;
        this.startThickness = builder.startThickness;
        this.time = builder.time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions() {
        this.compositeOnOriginal = null;
        this.endPoint = null;
        this.endThickness = null;
        this.insideColor = null;
        this.length = null;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = null;
        this.startThickness = null;
        this.time = null;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint) {
        this.compositeOnOriginal = null;
        this.endPoint = null;
        this.endThickness = null;
        this.insideColor = null;
        this.length = null;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.startThickness = null;
        this.time = null;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = null;
        this.insideColor = null;
        this.length = null;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.startThickness = null;
        this.time = null;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = null;
        this.insideColor = null;
        this.length = length;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.startThickness = null;
        this.time = null;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = null;
        this.insideColor = null;
        this.length = length;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.startThickness = null;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = null;
        this.insideColor = null;
        this.length = length;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = endThickness;
        this.insideColor = null;
        this.length = length;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = null;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness, Double softness) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = endThickness;
        this.insideColor = null;
        this.length = length;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = softness;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness, Double softness, Color4 insideColor) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = endThickness;
        this.insideColor = insideColor;
        this.length = length;
        this.outsideColor = null;
        this.perspective3d = null;
        this.softness = softness;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness, Double softness, Color4 insideColor, Color4 outsideColor) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = endThickness;
        this.insideColor = insideColor;
        this.length = length;
        this.outsideColor = outsideColor;
        this.perspective3d = null;
        this.softness = softness;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean perspective3d) {
        this.compositeOnOriginal = null;
        this.endPoint = endPoint;
        this.endThickness = endThickness;
        this.insideColor = insideColor;
        this.length = length;
        this.outsideColor = outsideColor;
        this.perspective3d = perspective3d;
        this.softness = softness;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
    }

    /**
     * Creates options for `CreateBeamOptions` with positional values.
     */
    public CreateBeamOptions(Vector2 startPoint, Vector2 endPoint, Double length, Double time, Double startThickness, Double endThickness, Double softness, Color4 insideColor, Color4 outsideColor, Boolean perspective3d, Boolean compositeOnOriginal) {
        this.compositeOnOriginal = compositeOnOriginal;
        this.endPoint = endPoint;
        this.endThickness = endThickness;
        this.insideColor = insideColor;
        this.length = length;
        this.outsideColor = outsideColor;
        this.perspective3d = perspective3d;
        this.softness = softness;
        this.startPoint = startPoint;
        this.startThickness = startThickness;
        this.time = time;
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
     * Builder for {@link CreateBeamOptions}.
     */
    public static final class Builder {
        private Boolean compositeOnOriginal;
        private Vector2 endPoint;
        private Double endThickness;
        private Color4 insideColor;
        private Double length;
        private Color4 outsideColor;
        private Boolean perspective3d;
        private Double softness;
        private Vector2 startPoint;
        private Double startThickness;
        private Double time;

        /**
         * Composite On Original.
         */
        public Builder compositeOnOriginal(Boolean value) {
            this.compositeOnOriginal = value;
            return this;
        }

        /**
         * Ending Point.
         */
        public Builder endPoint(Vector2 value) {
            this.endPoint = value;
            return this;
        }

        /**
         * Ending Thickness [range 0..4000].
         */
        public Builder endThickness(Double value) {
            this.endThickness = value;
            return this;
        }

        /**
         * Inside Color.
         */
        public Builder insideColor(Color4 value) {
            this.insideColor = value;
            return this;
        }

        /**
         * Length [range 0..100].
         */
        public Builder length(Double value) {
            this.length = value;
            return this;
        }

        /**
         * Outside Color.
         */
        public Builder outsideColor(Color4 value) {
            this.outsideColor = value;
            return this;
        }

        /**
         * 3D Perspective.
         */
        public Builder perspective3d(Boolean value) {
            this.perspective3d = value;
            return this;
        }

        /**
         * Softness [range 0..100].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Starting Point.
         */
        public Builder startPoint(Vector2 value) {
            this.startPoint = value;
            return this;
        }

        /**
         * Starting Thickness [range 0..4000].
         */
        public Builder startThickness(Double value) {
            this.startThickness = value;
            return this;
        }

        /**
         * Time [range 0..100].
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBeamOptions build() {
            return new CreateBeamOptions(this);
        }
    }
}
