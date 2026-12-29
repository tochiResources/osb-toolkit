package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Ball Grid` Simulation effect.
 */
public final class CreateBallGridOptions {
    /**
     * Ball Size [range 0..400].
     */
    public final Double ballSize;
    /**
     * Coloring (0: Crisp, 1: Medium, 2: Smooth).
     */
    public final Long coloring;
    /**
     * Displace [range -1000..1000].
     */
    public final Double displace;
    /**
     * Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).
     */
    public final Long displaceProperty;
    /**
     * Grid Spacing [range 1..200].
     */
    public final Double gridSpacing;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).
     */
    public final Long rotationAxis;
    /**
     * Scatter [range 0..2000].
     */
    public final Double scatter;
    /**
     * Scatter Motion.
     */
    public final Double scatterMotion;
    /**
     * Shading [range -100..100].
     */
    public final Double shading;
    /**
     * Twist Angle.
     */
    public final Double twistAngle;
    /**
     * Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).
     */
    public final Long twistProperty;

    private CreateBallGridOptions(Builder builder) {
        this.ballSize = builder.ballSize;
        this.coloring = builder.coloring;
        this.displace = builder.displace;
        this.displaceProperty = builder.displaceProperty;
        this.gridSpacing = builder.gridSpacing;
        this.rotation = builder.rotation;
        this.rotationAxis = builder.rotationAxis;
        this.scatter = builder.scatter;
        this.scatterMotion = builder.scatterMotion;
        this.shading = builder.shading;
        this.twistAngle = builder.twistAngle;
        this.twistProperty = builder.twistProperty;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions() {
        this.ballSize = null;
        this.coloring = null;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = null;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = null;
        this.scatterMotion = null;
        this.shading = null;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing) {
        this.ballSize = null;
        this.coloring = null;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = null;
        this.scatterMotion = null;
        this.shading = null;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize) {
        this.ballSize = ballSize;
        this.coloring = null;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = null;
        this.scatterMotion = null;
        this.shading = null;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = null;
        this.scatterMotion = null;
        this.shading = null;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = null;
        this.scatterMotion = null;
        this.shading = shading;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = scatter;
        this.scatterMotion = null;
        this.shading = shading;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = null;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = displace;
        this.displaceProperty = null;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace, Long displaceProperty) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = displace;
        this.displaceProperty = displaceProperty;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = null;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace, Long displaceProperty, Double twistAngle) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = displace;
        this.displaceProperty = displaceProperty;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = twistAngle;
        this.twistProperty = null;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace, Long displaceProperty, Double twistAngle, Long twistProperty) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = displace;
        this.displaceProperty = displaceProperty;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = null;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = twistAngle;
        this.twistProperty = twistProperty;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace, Long displaceProperty, Double twistAngle, Long twistProperty, Long rotationAxis) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = displace;
        this.displaceProperty = displaceProperty;
        this.gridSpacing = gridSpacing;
        this.rotation = null;
        this.rotationAxis = rotationAxis;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = twistAngle;
        this.twistProperty = twistProperty;
    }

    /**
     * Creates options for `CreateBallGridOptions` with positional values.
     */
    public CreateBallGridOptions(Double gridSpacing, Double ballSize, Long coloring, Double shading, Double scatter, Double scatterMotion, Double displace, Long displaceProperty, Double twistAngle, Long twistProperty, Long rotationAxis, Double rotation) {
        this.ballSize = ballSize;
        this.coloring = coloring;
        this.displace = displace;
        this.displaceProperty = displaceProperty;
        this.gridSpacing = gridSpacing;
        this.rotation = rotation;
        this.rotationAxis = rotationAxis;
        this.scatter = scatter;
        this.scatterMotion = scatterMotion;
        this.shading = shading;
        this.twistAngle = twistAngle;
        this.twistProperty = twistProperty;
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
     * Builder for {@link CreateBallGridOptions}.
     */
    public static final class Builder {
        private Double ballSize;
        private Long coloring;
        private Double displace;
        private Long displaceProperty;
        private Double gridSpacing;
        private Double rotation;
        private Long rotationAxis;
        private Double scatter;
        private Double scatterMotion;
        private Double shading;
        private Double twistAngle;
        private Long twistProperty;

        /**
         * Ball Size [range 0..400].
         */
        public Builder ballSize(Double value) {
            this.ballSize = value;
            return this;
        }

        /**
         * Coloring (0: Crisp, 1: Medium, 2: Smooth).
         */
        public Builder coloring(Long value) {
            this.coloring = value;
            return this;
        }

        /**
         * Displace [range -1000..1000].
         */
        public Builder displace(Double value) {
            this.displace = value;
            return this;
        }

        /**
         * Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).
         */
        public Builder displaceProperty(Long value) {
            this.displaceProperty = value;
            return this;
        }

        /**
         * Grid Spacing [range 1..200].
         */
        public Builder gridSpacing(Double value) {
            this.gridSpacing = value;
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
         * Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).
         */
        public Builder rotationAxis(Long value) {
            this.rotationAxis = value;
            return this;
        }

        /**
         * Scatter [range 0..2000].
         */
        public Builder scatter(Double value) {
            this.scatter = value;
            return this;
        }

        /**
         * Scatter Motion.
         */
        public Builder scatterMotion(Double value) {
            this.scatterMotion = value;
            return this;
        }

        /**
         * Shading [range -100..100].
         */
        public Builder shading(Double value) {
            this.shading = value;
            return this;
        }

        /**
         * Twist Angle.
         */
        public Builder twistAngle(Double value) {
            this.twistAngle = value;
            return this;
        }

        /**
         * Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).
         */
        public Builder twistProperty(Long value) {
            this.twistProperty = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBallGridOptions build() {
            return new CreateBallGridOptions(this);
        }
    }
}
