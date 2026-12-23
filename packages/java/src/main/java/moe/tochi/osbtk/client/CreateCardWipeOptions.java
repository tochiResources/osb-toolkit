package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Card Wipe` Transition effect.
 */
public final class CreateCardWipeOptions {
    /**
     * Back Layer.
     */
    public final Integer backLayer;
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
     * Card Scale [range 0.01..10].
     */
    public final Double cardScale;
    /**
     * Columns [range 1..1000].
     */
    public final Double columns;
    /**
     * Transition Completion [range 0..100].
     */
    public final Double completion;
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
     * Flip Axis (0: X, 1: Y, 2: Random).
     */
    public final Long flipAxis;
    /**
     * Flip Direction (0: Positive, 1: Negative, 2: Random).
     */
    public final Long flipDirection;
    /**
     * Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).
     */
    public final Long flipOrder;
    /**
     * Gradient Layer.
     */
    public final Integer gradientLayer;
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
     * Jitter Speed [range 0..100].
     */
    public final Double positionJitterJitterSpeed;
    /**
     * X Jitter Amount [range 0..100].
     */
    public final Double positionJitterXJitterAmount;
    /**
     * Y Jitter Amount [range 0..100].
     */
    public final Double positionJitterYJitterAmount;
    /**
     * Y Jitter Speed [range 0..100].
     */
    public final Double positionJitterYJitterSpeed;
    /**
     * Z Jitter Amount [range 0..100].
     */
    public final Double positionJitterZJitterAmount;
    /**
     * Z Jitter Speed [range 0..100].
     */
    public final Double positionJitterZJitterSpeed;
    /**
     * Random Seed [range 0..10000].
     */
    public final Double randomSeed;
    /**
     * Rot Jitter Speed [range 0..100].
     */
    public final Double rotationJitterRotJitterSpeed;
    /**
     * X Rot Jitter Amount [range 0..360].
     */
    public final Double rotationJitterXRotJitterAmount;
    /**
     * Y Rot Jitter Amount [range 0..360].
     */
    public final Double rotationJitterYRotJitterAmount;
    /**
     * Y Rot Jitter Speed [range 0..100].
     */
    public final Double rotationJitterYRotJitterSpeed;
    /**
     * Z Rot Jitter Amount [range 0..360].
     */
    public final Double rotationJitterZRotJitterAmount;
    /**
     * Z Rot Jitter Speed [range 0..100].
     */
    public final Double rotationJitterZRotJitterSpeed;
    /**
     * Rows [range 1..1000].
     */
    public final Double rows;
    /**
     * Rows & Columns (0: Independent, 1: Columns Follows Rows).
     */
    public final Long rowsAndColumns;
    /**
     * Timing Randomness [range 0..1].
     */
    public final Double timingRandomness;
    /**
     * Transition Width [range 1..100].
     */
    public final Double transitionWidth;

    private CreateCardWipeOptions(Builder builder) {
        this.backLayer = builder.backLayer;
        this.cameraPositionCameraZ = builder.cameraPositionCameraZ;
        this.cameraPositionFocalLength = builder.cameraPositionFocalLength;
        this.cameraPositionTransformOrder = builder.cameraPositionTransformOrder;
        this.cameraPositionXRotation = builder.cameraPositionXRotation;
        this.cameraPositionXyPosition = builder.cameraPositionXyPosition;
        this.cameraPositionYRotation = builder.cameraPositionYRotation;
        this.cameraPositionZRotation = builder.cameraPositionZRotation;
        this.cameraSystem = builder.cameraSystem;
        this.cardScale = builder.cardScale;
        this.columns = builder.columns;
        this.completion = builder.completion;
        this.cornerPinsAutoFocalLength = builder.cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = builder.cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = builder.cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = builder.cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = builder.cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = builder.cornerPinsUpperRightCorner;
        this.flipAxis = builder.flipAxis;
        this.flipDirection = builder.flipDirection;
        this.flipOrder = builder.flipOrder;
        this.gradientLayer = builder.gradientLayer;
        this.lightingAmbientLight = builder.lightingAmbientLight;
        this.lightingLightColor = builder.lightingLightColor;
        this.lightingLightDepth = builder.lightingLightDepth;
        this.lightingLightIntensity = builder.lightingLightIntensity;
        this.lightingLightPosition = builder.lightingLightPosition;
        this.lightingLightType = builder.lightingLightType;
        this.materialDiffuse = builder.materialDiffuse;
        this.materialHighlightSharpness = builder.materialHighlightSharpness;
        this.materialSpecular = builder.materialSpecular;
        this.positionJitterJitterSpeed = builder.positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = builder.positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = builder.positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = builder.positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = builder.positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = builder.positionJitterZJitterSpeed;
        this.randomSeed = builder.randomSeed;
        this.rotationJitterRotJitterSpeed = builder.rotationJitterRotJitterSpeed;
        this.rotationJitterXRotJitterAmount = builder.rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = builder.rotationJitterYRotJitterAmount;
        this.rotationJitterYRotJitterSpeed = builder.rotationJitterYRotJitterSpeed;
        this.rotationJitterZRotJitterAmount = builder.rotationJitterZRotJitterAmount;
        this.rotationJitterZRotJitterSpeed = builder.rotationJitterZRotJitterSpeed;
        this.rows = builder.rows;
        this.rowsAndColumns = builder.rowsAndColumns;
        this.timingRandomness = builder.timingRandomness;
        this.transitionWidth = builder.transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions() {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = null;
        this.completion = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = null;
        this.rowsAndColumns = null;
        this.timingRandomness = null;
        this.transitionWidth = null;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion) {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = null;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = null;
        this.rowsAndColumns = null;
        this.timingRandomness = null;
        this.transitionWidth = null;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth) {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = null;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = null;
        this.rowsAndColumns = null;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = null;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = null;
        this.rowsAndColumns = null;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = null;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = null;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = null;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = null;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = null;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = null;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = null;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = null;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = null;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = null;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = null;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = null;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = null;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = null;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = null;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = null;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = null;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = null;
        this.rotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount, Double rotationJitterRotJitterSpeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = rotationJitterRotJitterSpeed;
        this.rotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = null;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount, Double rotationJitterRotJitterSpeed, Double rotationJitterYRotJitterAmount) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = rotationJitterRotJitterSpeed;
        this.rotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = rotationJitterYRotJitterAmount;
        this.rotationJitterYRotJitterSpeed = null;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount, Double rotationJitterRotJitterSpeed, Double rotationJitterYRotJitterAmount, Double rotationJitterYRotJitterSpeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = rotationJitterRotJitterSpeed;
        this.rotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = rotationJitterYRotJitterAmount;
        this.rotationJitterYRotJitterSpeed = rotationJitterYRotJitterSpeed;
        this.rotationJitterZRotJitterAmount = null;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount, Double rotationJitterRotJitterSpeed, Double rotationJitterYRotJitterAmount, Double rotationJitterYRotJitterSpeed, Double rotationJitterZRotJitterAmount) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = rotationJitterRotJitterSpeed;
        this.rotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = rotationJitterYRotJitterAmount;
        this.rotationJitterYRotJitterSpeed = rotationJitterYRotJitterSpeed;
        this.rotationJitterZRotJitterAmount = rotationJitterZRotJitterAmount;
        this.rotationJitterZRotJitterSpeed = null;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
    }

    /**
     * Creates options for `CreateCardWipeOptions` with positional values.
     */
    public CreateCardWipeOptions(Double completion, Double transitionWidth, Integer backLayer, Long rowsAndColumns, Double rows, Double columns, Double cardScale, Long flipAxis, Long flipDirection, Long flipOrder, Integer gradientLayer, Double timingRandomness, Double randomSeed, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness, Double positionJitterXJitterAmount, Double positionJitterJitterSpeed, Double positionJitterYJitterAmount, Double positionJitterYJitterSpeed, Double positionJitterZJitterAmount, Double positionJitterZJitterSpeed, Double rotationJitterXRotJitterAmount, Double rotationJitterRotJitterSpeed, Double rotationJitterYRotJitterAmount, Double rotationJitterYRotJitterSpeed, Double rotationJitterZRotJitterAmount, Double rotationJitterZRotJitterSpeed) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.cardScale = cardScale;
        this.columns = columns;
        this.completion = completion;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.flipAxis = flipAxis;
        this.flipDirection = flipDirection;
        this.flipOrder = flipOrder;
        this.gradientLayer = gradientLayer;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.positionJitterJitterSpeed = positionJitterJitterSpeed;
        this.positionJitterXJitterAmount = positionJitterXJitterAmount;
        this.positionJitterYJitterAmount = positionJitterYJitterAmount;
        this.positionJitterYJitterSpeed = positionJitterYJitterSpeed;
        this.positionJitterZJitterAmount = positionJitterZJitterAmount;
        this.positionJitterZJitterSpeed = positionJitterZJitterSpeed;
        this.randomSeed = randomSeed;
        this.rotationJitterRotJitterSpeed = rotationJitterRotJitterSpeed;
        this.rotationJitterXRotJitterAmount = rotationJitterXRotJitterAmount;
        this.rotationJitterYRotJitterAmount = rotationJitterYRotJitterAmount;
        this.rotationJitterYRotJitterSpeed = rotationJitterYRotJitterSpeed;
        this.rotationJitterZRotJitterAmount = rotationJitterZRotJitterAmount;
        this.rotationJitterZRotJitterSpeed = rotationJitterZRotJitterSpeed;
        this.rows = rows;
        this.rowsAndColumns = rowsAndColumns;
        this.timingRandomness = timingRandomness;
        this.transitionWidth = transitionWidth;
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
     * Builder for {@link CreateCardWipeOptions}.
     */
    public static final class Builder {
        private Integer backLayer;
        private Double cameraPositionCameraZ;
        private Double cameraPositionFocalLength;
        private Long cameraPositionTransformOrder;
        private Double cameraPositionXRotation;
        private Vector2 cameraPositionXyPosition;
        private Double cameraPositionYRotation;
        private Double cameraPositionZRotation;
        private Long cameraSystem;
        private Double cardScale;
        private Double columns;
        private Double completion;
        private Boolean cornerPinsAutoFocalLength;
        private Double cornerPinsFocalLength;
        private Vector2 cornerPinsLowerLeftCorner;
        private Vector2 cornerPinsLowerRightCorner;
        private Vector2 cornerPinsUpperLeftCorner;
        private Vector2 cornerPinsUpperRightCorner;
        private Long flipAxis;
        private Long flipDirection;
        private Long flipOrder;
        private Integer gradientLayer;
        private Double lightingAmbientLight;
        private Color4 lightingLightColor;
        private Double lightingLightDepth;
        private Double lightingLightIntensity;
        private Vector2 lightingLightPosition;
        private Long lightingLightType;
        private Double materialDiffuse;
        private Double materialHighlightSharpness;
        private Double materialSpecular;
        private Double positionJitterJitterSpeed;
        private Double positionJitterXJitterAmount;
        private Double positionJitterYJitterAmount;
        private Double positionJitterYJitterSpeed;
        private Double positionJitterZJitterAmount;
        private Double positionJitterZJitterSpeed;
        private Double randomSeed;
        private Double rotationJitterRotJitterSpeed;
        private Double rotationJitterXRotJitterAmount;
        private Double rotationJitterYRotJitterAmount;
        private Double rotationJitterYRotJitterSpeed;
        private Double rotationJitterZRotJitterAmount;
        private Double rotationJitterZRotJitterSpeed;
        private Double rows;
        private Long rowsAndColumns;
        private Double timingRandomness;
        private Double transitionWidth;

        /**
         * Back Layer.
         */
        public Builder backLayer(Integer value) {
            this.backLayer = value;
            return this;
        }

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
         * Card Scale [range 0.01..10].
         */
        public Builder cardScale(Double value) {
            this.cardScale = value;
            return this;
        }

        /**
         * Columns [range 1..1000].
         */
        public Builder columns(Double value) {
            this.columns = value;
            return this;
        }

        /**
         * Transition Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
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
         * Flip Axis (0: X, 1: Y, 2: Random).
         */
        public Builder flipAxis(Long value) {
            this.flipAxis = value;
            return this;
        }

        /**
         * Flip Direction (0: Positive, 1: Negative, 2: Random).
         */
        public Builder flipDirection(Long value) {
            this.flipDirection = value;
            return this;
        }

        /**
         * Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).
         */
        public Builder flipOrder(Long value) {
            this.flipOrder = value;
            return this;
        }

        /**
         * Gradient Layer.
         */
        public Builder gradientLayer(Integer value) {
            this.gradientLayer = value;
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
         * Jitter Speed [range 0..100].
         */
        public Builder positionJitterJitterSpeed(Double value) {
            this.positionJitterJitterSpeed = value;
            return this;
        }

        /**
         * X Jitter Amount [range 0..100].
         */
        public Builder positionJitterXJitterAmount(Double value) {
            this.positionJitterXJitterAmount = value;
            return this;
        }

        /**
         * Y Jitter Amount [range 0..100].
         */
        public Builder positionJitterYJitterAmount(Double value) {
            this.positionJitterYJitterAmount = value;
            return this;
        }

        /**
         * Y Jitter Speed [range 0..100].
         */
        public Builder positionJitterYJitterSpeed(Double value) {
            this.positionJitterYJitterSpeed = value;
            return this;
        }

        /**
         * Z Jitter Amount [range 0..100].
         */
        public Builder positionJitterZJitterAmount(Double value) {
            this.positionJitterZJitterAmount = value;
            return this;
        }

        /**
         * Z Jitter Speed [range 0..100].
         */
        public Builder positionJitterZJitterSpeed(Double value) {
            this.positionJitterZJitterSpeed = value;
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
         * Rot Jitter Speed [range 0..100].
         */
        public Builder rotationJitterRotJitterSpeed(Double value) {
            this.rotationJitterRotJitterSpeed = value;
            return this;
        }

        /**
         * X Rot Jitter Amount [range 0..360].
         */
        public Builder rotationJitterXRotJitterAmount(Double value) {
            this.rotationJitterXRotJitterAmount = value;
            return this;
        }

        /**
         * Y Rot Jitter Amount [range 0..360].
         */
        public Builder rotationJitterYRotJitterAmount(Double value) {
            this.rotationJitterYRotJitterAmount = value;
            return this;
        }

        /**
         * Y Rot Jitter Speed [range 0..100].
         */
        public Builder rotationJitterYRotJitterSpeed(Double value) {
            this.rotationJitterYRotJitterSpeed = value;
            return this;
        }

        /**
         * Z Rot Jitter Amount [range 0..360].
         */
        public Builder rotationJitterZRotJitterAmount(Double value) {
            this.rotationJitterZRotJitterAmount = value;
            return this;
        }

        /**
         * Z Rot Jitter Speed [range 0..100].
         */
        public Builder rotationJitterZRotJitterSpeed(Double value) {
            this.rotationJitterZRotJitterSpeed = value;
            return this;
        }

        /**
         * Rows [range 1..1000].
         */
        public Builder rows(Double value) {
            this.rows = value;
            return this;
        }

        /**
         * Rows & Columns (0: Independent, 1: Columns Follows Rows).
         */
        public Builder rowsAndColumns(Long value) {
            this.rowsAndColumns = value;
            return this;
        }

        /**
         * Timing Randomness [range 0..1].
         */
        public Builder timingRandomness(Double value) {
            this.timingRandomness = value;
            return this;
        }

        /**
         * Transition Width [range 1..100].
         */
        public Builder transitionWidth(Double value) {
            this.transitionWidth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCardWipeOptions build() {
            return new CreateCardWipeOptions(this);
        }
    }
}
