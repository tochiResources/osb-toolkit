package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Shatter` Simulation effect.
 */
public final class CreateShatterOptions {
    /**
     * Z Position [range 0.05..10].
     */
    public final Double cameraPositionCameraZ;
    /**
     * Focal Length [range 1..500].
     */
    public final Double cameraPositionFocalLength;
    /**
     * Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
     */
    public final Long cameraPositionTransformOrder;
    /**
     * X Rotation.
     */
    public final Double cameraPositionXRotation;
    /**
     * X, Y Position.
     */
    public final Vector2 cameraPositionXyPosition;
    /**
     * Y Rotation.
     */
    public final Double cameraPositionYRotation;
    /**
     * Z Rotation.
     */
    public final Double cameraPositionZRotation;
    /**
     * Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
     */
    public final Long cameraSystem;
    /**
     * Auto Focal Length.
     */
    public final Boolean cornerPinsAutoFocalLength;
    /**
     * Focal Length [range 1..500].
     */
    public final Double cornerPinsFocalLength;
    /**
     * Lower Left Corner.
     */
    public final Vector2 cornerPinsLowerLeftCorner;
    /**
     * Lower Right Corner.
     */
    public final Vector2 cornerPinsLowerRightCorner;
    /**
     * Upper Left Corner.
     */
    public final Vector2 cornerPinsUpperLeftCorner;
    /**
     * Upper Right Corner.
     */
    public final Vector2 cornerPinsUpperRightCorner;
    /**
     * Depth [range -1..1].
     */
    public final Double force1Force1Depth;
    /**
     * Position.
     */
    public final Vector2 force1Force1Position;
    /**
     * Radius [range 0..4].
     */
    public final Double force1Force1Radius;
    /**
     * Strength [range -20..20].
     */
    public final Double force1Force1Strength;
    /**
     * Depth [range -1..1].
     */
    public final Double force2Force2Depth;
    /**
     * Position.
     */
    public final Vector2 force2Force2Position;
    /**
     * Radius [range 0..4].
     */
    public final Double force2Force2Radius;
    /**
     * Strength [range -20..20].
     */
    public final Double force2Force2Strength;
    /**
     * Gradient Layer.
     */
    public final Integer gradientGradientLayer;
    /**
     * Invert Gradient.
     */
    public final Boolean gradientInvertGradient;
    /**
     * Shatter Threshold [range 0..100].
     */
    public final Double gradientShatterThreshold;
    /**
     * Ambient Light [range 0..2].
     */
    public final Double lightingAmbientLight;
    /**
     * Light Color.
     */
    public final Color4 lightingLightColor;
    /**
     * Light Depth [range -10..10].
     */
    public final Double lightingLightDepth;
    /**
     * Light Intensity [range 0..4].
     */
    public final Double lightingLightIntensity;
    /**
     * Light Position.
     */
    public final Vector2 lightingLightPosition;
    /**
     * Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
     */
    public final Long lightingLightType;
    /**
     * Diffuse Reflection [range 0..2].
     */
    public final Double materialDiffuse;
    /**
     * Highlight Sharpness [range 1..100].
     */
    public final Double materialHighlightSharpness;
    /**
     * Specular Reflection [range 0..2].
     */
    public final Double materialSpecular;
    /**
     * Gravity [range 0..100].
     */
    public final Double physicsGravity;
    /**
     * Gravity Direction.
     */
    public final Double physicsGravityDirection;
    /**
     * Gravity Inclination [range -90..90].
     */
    public final Double physicsGravityInclination;
    /**
     * Mass Variance [range 0..100].
     */
    public final Double physicsMassVariance;
    /**
     * Randomness [range 0..1].
     */
    public final Double physicsRandomness;
    /**
     * Rotation Speed [range 0..5].
     */
    public final Double physicsRotationSpeed;
    /**
     * Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).
     */
    public final Long physicsTumbleAxis;
    /**
     * Viscosity [range 0..1].
     */
    public final Double physicsViscosity;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Render (0: All, 1: Layer, 2: Pieces).
     */
    public final Long render;
    /**
     * Custom Shatter Map.
     */
    public final Integer shapeCustomShatterMap;
    /**
     * Direction.
     */
    public final Double shapeDirection;
    /**
     * Extrusion Depth [range 0..1].
     */
    public final Double shapeExtrusionDepth;
    /**
     * Origin.
     */
    public final Vector2 shapeOrigin;
    /**
     * Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).
     */
    public final Long shapePattern;
    /**
     * Repetitions [range 1..500].
     */
    public final Double shapeRepetitions;
    /**
     * White Tiles Fixed.
     */
    public final Boolean shapeWhiteTilesFixed;
    /**
     * Back Layer.
     */
    public final Integer texturesBackLayer;
    /**
     * Back Mode (0: Color, 1: Layer, 2: Tinted Layer).
     */
    public final Long texturesBackMode;
    /**
     * Color.
     */
    public final Color4 texturesColor;
    /**
     * Front Layer.
     */
    public final Integer texturesFrontLayer;
    /**
     * Front Mode (0: Color, 1: Layer, 2: Tinted Layer).
     */
    public final Long texturesFrontMode;
    /**
     * Opacity [range 0..1].
     */
    public final Double texturesOpacity;
    /**
     * Side Layer.
     */
    public final Integer texturesSideLayer;
    /**
     * Side Mode (0: Color, 1: Layer, 2: Tinted Layer).
     */
    public final Long texturesSideMode;
    /**
     * View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).
     */
    public final Long view;

    private CreateShatterOptions(Builder builder) {
        this.cameraPositionCameraZ = builder.cameraPositionCameraZ;
        this.cameraPositionFocalLength = builder.cameraPositionFocalLength;
        this.cameraPositionTransformOrder = builder.cameraPositionTransformOrder;
        this.cameraPositionXRotation = builder.cameraPositionXRotation;
        this.cameraPositionXyPosition = builder.cameraPositionXyPosition;
        this.cameraPositionYRotation = builder.cameraPositionYRotation;
        this.cameraPositionZRotation = builder.cameraPositionZRotation;
        this.cameraSystem = builder.cameraSystem;
        this.cornerPinsAutoFocalLength = builder.cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = builder.cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = builder.cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = builder.cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = builder.cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = builder.cornerPinsUpperRightCorner;
        this.force1Force1Depth = builder.force1Force1Depth;
        this.force1Force1Position = builder.force1Force1Position;
        this.force1Force1Radius = builder.force1Force1Radius;
        this.force1Force1Strength = builder.force1Force1Strength;
        this.force2Force2Depth = builder.force2Force2Depth;
        this.force2Force2Position = builder.force2Force2Position;
        this.force2Force2Radius = builder.force2Force2Radius;
        this.force2Force2Strength = builder.force2Force2Strength;
        this.gradientGradientLayer = builder.gradientGradientLayer;
        this.gradientInvertGradient = builder.gradientInvertGradient;
        this.gradientShatterThreshold = builder.gradientShatterThreshold;
        this.lightingAmbientLight = builder.lightingAmbientLight;
        this.lightingLightColor = builder.lightingLightColor;
        this.lightingLightDepth = builder.lightingLightDepth;
        this.lightingLightIntensity = builder.lightingLightIntensity;
        this.lightingLightPosition = builder.lightingLightPosition;
        this.lightingLightType = builder.lightingLightType;
        this.materialDiffuse = builder.materialDiffuse;
        this.materialHighlightSharpness = builder.materialHighlightSharpness;
        this.materialSpecular = builder.materialSpecular;
        this.physicsGravity = builder.physicsGravity;
        this.physicsGravityDirection = builder.physicsGravityDirection;
        this.physicsGravityInclination = builder.physicsGravityInclination;
        this.physicsMassVariance = builder.physicsMassVariance;
        this.physicsRandomness = builder.physicsRandomness;
        this.physicsRotationSpeed = builder.physicsRotationSpeed;
        this.physicsTumbleAxis = builder.physicsTumbleAxis;
        this.physicsViscosity = builder.physicsViscosity;
        this.randomSeed = builder.randomSeed;
        this.render = builder.render;
        this.shapeCustomShatterMap = builder.shapeCustomShatterMap;
        this.shapeDirection = builder.shapeDirection;
        this.shapeExtrusionDepth = builder.shapeExtrusionDepth;
        this.shapeOrigin = builder.shapeOrigin;
        this.shapePattern = builder.shapePattern;
        this.shapeRepetitions = builder.shapeRepetitions;
        this.shapeWhiteTilesFixed = builder.shapeWhiteTilesFixed;
        this.texturesBackLayer = builder.texturesBackLayer;
        this.texturesBackMode = builder.texturesBackMode;
        this.texturesColor = builder.texturesColor;
        this.texturesFrontLayer = builder.texturesFrontLayer;
        this.texturesFrontMode = builder.texturesFrontMode;
        this.texturesOpacity = builder.texturesOpacity;
        this.texturesSideLayer = builder.texturesSideLayer;
        this.texturesSideMode = builder.texturesSideMode;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions() {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = null;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = null;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = null;
        this.shapePattern = null;
        this.shapeRepetitions = null;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = null;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = null;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = null;
        this.shapePattern = null;
        this.shapeRepetitions = null;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = null;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = null;
        this.shapePattern = null;
        this.shapeRepetitions = null;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = null;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = null;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = null;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = null;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = null;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = null;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = null;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = null;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = null;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = null;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = null;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = null;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = null;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = null;
        this.force2Force2Position = null;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = null;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = null;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = null;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = null;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = null;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = null;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = null;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = null;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = null;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = null;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = null;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = null;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = null;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = null;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = null;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = null;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = null;
        this.texturesSideMode = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = null;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = null;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = null;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = null;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = null;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = null;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition) {
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = null;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = materialSpecular;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = null;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
        this.view = view;
    }

    /**
     * Creates options for `CreateShatterOptions` with positional values.
     */
    public CreateShatterOptions(Long view, Long render, Long shapePattern, Double shapeRepetitions, Double shapeDirection, Vector2 shapeOrigin, Integer shapeCustomShatterMap, Boolean shapeWhiteTilesFixed, Double shapeExtrusionDepth, Vector2 force1Force1Position, Double force1Force1Depth, Double force1Force1Radius, Double force1Force1Strength, Vector2 force2Force2Position, Double force2Force2Depth, Double force2Force2Radius, Double force2Force2Strength, Double physicsRotationSpeed, Long physicsTumbleAxis, Double physicsRandomness, Double physicsViscosity, Double physicsMassVariance, Double physicsGravity, Double physicsGravityDirection, Double physicsGravityInclination, Double gradientShatterThreshold, Integer gradientGradientLayer, Boolean gradientInvertGradient, Color4 texturesColor, Double texturesOpacity, Long texturesFrontMode, Long texturesSideMode, Long texturesBackMode, Integer texturesFrontLayer, Integer texturesSideLayer, Integer texturesBackLayer, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double randomSeed) {
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.force1Force1Depth = force1Force1Depth;
        this.force1Force1Position = force1Force1Position;
        this.force1Force1Radius = force1Force1Radius;
        this.force1Force1Strength = force1Force1Strength;
        this.force2Force2Depth = force2Force2Depth;
        this.force2Force2Position = force2Force2Position;
        this.force2Force2Radius = force2Force2Radius;
        this.force2Force2Strength = force2Force2Strength;
        this.gradientGradientLayer = gradientGradientLayer;
        this.gradientInvertGradient = gradientInvertGradient;
        this.gradientShatterThreshold = gradientShatterThreshold;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.physicsGravity = physicsGravity;
        this.physicsGravityDirection = physicsGravityDirection;
        this.physicsGravityInclination = physicsGravityInclination;
        this.physicsMassVariance = physicsMassVariance;
        this.physicsRandomness = physicsRandomness;
        this.physicsRotationSpeed = physicsRotationSpeed;
        this.physicsTumbleAxis = physicsTumbleAxis;
        this.physicsViscosity = physicsViscosity;
        this.randomSeed = randomSeed;
        this.render = render;
        this.shapeCustomShatterMap = shapeCustomShatterMap;
        this.shapeDirection = shapeDirection;
        this.shapeExtrusionDepth = shapeExtrusionDepth;
        this.shapeOrigin = shapeOrigin;
        this.shapePattern = shapePattern;
        this.shapeRepetitions = shapeRepetitions;
        this.shapeWhiteTilesFixed = shapeWhiteTilesFixed;
        this.texturesBackLayer = texturesBackLayer;
        this.texturesBackMode = texturesBackMode;
        this.texturesColor = texturesColor;
        this.texturesFrontLayer = texturesFrontLayer;
        this.texturesFrontMode = texturesFrontMode;
        this.texturesOpacity = texturesOpacity;
        this.texturesSideLayer = texturesSideLayer;
        this.texturesSideMode = texturesSideMode;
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
     * Builder for {@link CreateShatterOptions}.
     */
    public static final class Builder {
        private Double cameraPositionCameraZ;
        private Double cameraPositionFocalLength;
        private Long cameraPositionTransformOrder;
        private Double cameraPositionXRotation;
        private Vector2 cameraPositionXyPosition;
        private Double cameraPositionYRotation;
        private Double cameraPositionZRotation;
        private Long cameraSystem;
        private Boolean cornerPinsAutoFocalLength;
        private Double cornerPinsFocalLength;
        private Vector2 cornerPinsLowerLeftCorner;
        private Vector2 cornerPinsLowerRightCorner;
        private Vector2 cornerPinsUpperLeftCorner;
        private Vector2 cornerPinsUpperRightCorner;
        private Double force1Force1Depth;
        private Vector2 force1Force1Position;
        private Double force1Force1Radius;
        private Double force1Force1Strength;
        private Double force2Force2Depth;
        private Vector2 force2Force2Position;
        private Double force2Force2Radius;
        private Double force2Force2Strength;
        private Integer gradientGradientLayer;
        private Boolean gradientInvertGradient;
        private Double gradientShatterThreshold;
        private Double lightingAmbientLight;
        private Color4 lightingLightColor;
        private Double lightingLightDepth;
        private Double lightingLightIntensity;
        private Vector2 lightingLightPosition;
        private Long lightingLightType;
        private Double materialDiffuse;
        private Double materialHighlightSharpness;
        private Double materialSpecular;
        private Double physicsGravity;
        private Double physicsGravityDirection;
        private Double physicsGravityInclination;
        private Double physicsMassVariance;
        private Double physicsRandomness;
        private Double physicsRotationSpeed;
        private Long physicsTumbleAxis;
        private Double physicsViscosity;
        private Double randomSeed;
        private Long render;
        private Integer shapeCustomShatterMap;
        private Double shapeDirection;
        private Double shapeExtrusionDepth;
        private Vector2 shapeOrigin;
        private Long shapePattern;
        private Double shapeRepetitions;
        private Boolean shapeWhiteTilesFixed;
        private Integer texturesBackLayer;
        private Long texturesBackMode;
        private Color4 texturesColor;
        private Integer texturesFrontLayer;
        private Long texturesFrontMode;
        private Double texturesOpacity;
        private Integer texturesSideLayer;
        private Long texturesSideMode;
        private Long view;

        /**
         * Z Position [range 0.05..10].
         */
        public Builder cameraPositionCameraZ(Double value) {
            this.cameraPositionCameraZ = value;
            return this;
        }

        /**
         * Focal Length [range 1..500].
         */
        public Builder cameraPositionFocalLength(Double value) {
            this.cameraPositionFocalLength = value;
            return this;
        }

        /**
         * Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
         */
        public Builder cameraPositionTransformOrder(Long value) {
            this.cameraPositionTransformOrder = value;
            return this;
        }

        /**
         * X Rotation.
         */
        public Builder cameraPositionXRotation(Double value) {
            this.cameraPositionXRotation = value;
            return this;
        }

        /**
         * X, Y Position.
         */
        public Builder cameraPositionXyPosition(Vector2 value) {
            this.cameraPositionXyPosition = value;
            return this;
        }

        /**
         * Y Rotation.
         */
        public Builder cameraPositionYRotation(Double value) {
            this.cameraPositionYRotation = value;
            return this;
        }

        /**
         * Z Rotation.
         */
        public Builder cameraPositionZRotation(Double value) {
            this.cameraPositionZRotation = value;
            return this;
        }

        /**
         * Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
         */
        public Builder cameraSystem(Long value) {
            this.cameraSystem = value;
            return this;
        }

        /**
         * Auto Focal Length.
         */
        public Builder cornerPinsAutoFocalLength(Boolean value) {
            this.cornerPinsAutoFocalLength = value;
            return this;
        }

        /**
         * Focal Length [range 1..500].
         */
        public Builder cornerPinsFocalLength(Double value) {
            this.cornerPinsFocalLength = value;
            return this;
        }

        /**
         * Lower Left Corner.
         */
        public Builder cornerPinsLowerLeftCorner(Vector2 value) {
            this.cornerPinsLowerLeftCorner = value;
            return this;
        }

        /**
         * Lower Right Corner.
         */
        public Builder cornerPinsLowerRightCorner(Vector2 value) {
            this.cornerPinsLowerRightCorner = value;
            return this;
        }

        /**
         * Upper Left Corner.
         */
        public Builder cornerPinsUpperLeftCorner(Vector2 value) {
            this.cornerPinsUpperLeftCorner = value;
            return this;
        }

        /**
         * Upper Right Corner.
         */
        public Builder cornerPinsUpperRightCorner(Vector2 value) {
            this.cornerPinsUpperRightCorner = value;
            return this;
        }

        /**
         * Depth [range -1..1].
         */
        public Builder force1Force1Depth(Double value) {
            this.force1Force1Depth = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder force1Force1Position(Vector2 value) {
            this.force1Force1Position = value;
            return this;
        }

        /**
         * Radius [range 0..4].
         */
        public Builder force1Force1Radius(Double value) {
            this.force1Force1Radius = value;
            return this;
        }

        /**
         * Strength [range -20..20].
         */
        public Builder force1Force1Strength(Double value) {
            this.force1Force1Strength = value;
            return this;
        }

        /**
         * Depth [range -1..1].
         */
        public Builder force2Force2Depth(Double value) {
            this.force2Force2Depth = value;
            return this;
        }

        /**
         * Position.
         */
        public Builder force2Force2Position(Vector2 value) {
            this.force2Force2Position = value;
            return this;
        }

        /**
         * Radius [range 0..4].
         */
        public Builder force2Force2Radius(Double value) {
            this.force2Force2Radius = value;
            return this;
        }

        /**
         * Strength [range -20..20].
         */
        public Builder force2Force2Strength(Double value) {
            this.force2Force2Strength = value;
            return this;
        }

        /**
         * Gradient Layer.
         */
        public Builder gradientGradientLayer(Integer value) {
            this.gradientGradientLayer = value;
            return this;
        }

        /**
         * Invert Gradient.
         */
        public Builder gradientInvertGradient(Boolean value) {
            this.gradientInvertGradient = value;
            return this;
        }

        /**
         * Shatter Threshold [range 0..100].
         */
        public Builder gradientShatterThreshold(Double value) {
            this.gradientShatterThreshold = value;
            return this;
        }

        /**
         * Ambient Light [range 0..2].
         */
        public Builder lightingAmbientLight(Double value) {
            this.lightingAmbientLight = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightingLightColor(Color4 value) {
            this.lightingLightColor = value;
            return this;
        }

        /**
         * Light Depth [range -10..10].
         */
        public Builder lightingLightDepth(Double value) {
            this.lightingLightDepth = value;
            return this;
        }

        /**
         * Light Intensity [range 0..4].
         */
        public Builder lightingLightIntensity(Double value) {
            this.lightingLightIntensity = value;
            return this;
        }

        /**
         * Light Position.
         */
        public Builder lightingLightPosition(Vector2 value) {
            this.lightingLightPosition = value;
            return this;
        }

        /**
         * Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
         */
        public Builder lightingLightType(Long value) {
            this.lightingLightType = value;
            return this;
        }

        /**
         * Diffuse Reflection [range 0..2].
         */
        public Builder materialDiffuse(Double value) {
            this.materialDiffuse = value;
            return this;
        }

        /**
         * Highlight Sharpness [range 1..100].
         */
        public Builder materialHighlightSharpness(Double value) {
            this.materialHighlightSharpness = value;
            return this;
        }

        /**
         * Specular Reflection [range 0..2].
         */
        public Builder materialSpecular(Double value) {
            this.materialSpecular = value;
            return this;
        }

        /**
         * Gravity [range 0..100].
         */
        public Builder physicsGravity(Double value) {
            this.physicsGravity = value;
            return this;
        }

        /**
         * Gravity Direction.
         */
        public Builder physicsGravityDirection(Double value) {
            this.physicsGravityDirection = value;
            return this;
        }

        /**
         * Gravity Inclination [range -90..90].
         */
        public Builder physicsGravityInclination(Double value) {
            this.physicsGravityInclination = value;
            return this;
        }

        /**
         * Mass Variance [range 0..100].
         */
        public Builder physicsMassVariance(Double value) {
            this.physicsMassVariance = value;
            return this;
        }

        /**
         * Randomness [range 0..1].
         */
        public Builder physicsRandomness(Double value) {
            this.physicsRandomness = value;
            return this;
        }

        /**
         * Rotation Speed [range 0..5].
         */
        public Builder physicsRotationSpeed(Double value) {
            this.physicsRotationSpeed = value;
            return this;
        }

        /**
         * Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).
         */
        public Builder physicsTumbleAxis(Long value) {
            this.physicsTumbleAxis = value;
            return this;
        }

        /**
         * Viscosity [range 0..1].
         */
        public Builder physicsViscosity(Double value) {
            this.physicsViscosity = value;
            return this;
        }

        /**
         * Random Seed [range 0..10000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Render (0: All, 1: Layer, 2: Pieces).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * Custom Shatter Map.
         */
        public Builder shapeCustomShatterMap(Integer value) {
            this.shapeCustomShatterMap = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder shapeDirection(Double value) {
            this.shapeDirection = value;
            return this;
        }

        /**
         * Extrusion Depth [range 0..1].
         */
        public Builder shapeExtrusionDepth(Double value) {
            this.shapeExtrusionDepth = value;
            return this;
        }

        /**
         * Origin.
         */
        public Builder shapeOrigin(Vector2 value) {
            this.shapeOrigin = value;
            return this;
        }

        /**
         * Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).
         */
        public Builder shapePattern(Long value) {
            this.shapePattern = value;
            return this;
        }

        /**
         * Repetitions [range 1..500].
         */
        public Builder shapeRepetitions(Double value) {
            this.shapeRepetitions = value;
            return this;
        }

        /**
         * White Tiles Fixed.
         */
        public Builder shapeWhiteTilesFixed(Boolean value) {
            this.shapeWhiteTilesFixed = value;
            return this;
        }

        /**
         * Back Layer.
         */
        public Builder texturesBackLayer(Integer value) {
            this.texturesBackLayer = value;
            return this;
        }

        /**
         * Back Mode (0: Color, 1: Layer, 2: Tinted Layer).
         */
        public Builder texturesBackMode(Long value) {
            this.texturesBackMode = value;
            return this;
        }

        /**
         * Color.
         */
        public Builder texturesColor(Color4 value) {
            this.texturesColor = value;
            return this;
        }

        /**
         * Front Layer.
         */
        public Builder texturesFrontLayer(Integer value) {
            this.texturesFrontLayer = value;
            return this;
        }

        /**
         * Front Mode (0: Color, 1: Layer, 2: Tinted Layer).
         */
        public Builder texturesFrontMode(Long value) {
            this.texturesFrontMode = value;
            return this;
        }

        /**
         * Opacity [range 0..1].
         */
        public Builder texturesOpacity(Double value) {
            this.texturesOpacity = value;
            return this;
        }

        /**
         * Side Layer.
         */
        public Builder texturesSideLayer(Integer value) {
            this.texturesSideLayer = value;
            return this;
        }

        /**
         * Side Mode (0: Color, 1: Layer, 2: Tinted Layer).
         */
        public Builder texturesSideMode(Long value) {
            this.texturesSideMode = value;
            return this;
        }

        /**
         * View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).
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
        public CreateShatterOptions build() {
            return new CreateShatterOptions(this);
        }
    }
}
