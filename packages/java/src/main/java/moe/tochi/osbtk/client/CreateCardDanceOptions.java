package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Card Dance` Simulation effect.
 */
public final class CreateCardDanceOptions {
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
     * Columns [range 1..1000].
     */
    public final Double columns;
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
     * Gradient Layer 1.
     */
    public final Integer gradientLayer1;
    /**
     * Gradient Layer 2.
     */
    public final Integer gradientLayer2;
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
     * Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).
     */
    public final Long rotationOrder;
    /**
     * Rows [range 1..1000].
     */
    public final Double rows;
    /**
     * Rows & Columns (0: Independent, 1: Columns Follows Rows).
     */
    public final Long rowsColumns;
    /**
     * Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).
     */
    public final Long transformationOrder;
    /**
     * Multiplier [range -100..100].
     */
    public final Double xPositionXPosMultiplier;
    /**
     * Offset [range -100..100].
     */
    public final Double xPositionXPosOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long xPositionXPosSource;
    /**
     * Multiplier [range -3600..3600].
     */
    public final Double xRotationXRotMultiplier;
    /**
     * Offset [range -3600..3600].
     */
    public final Double xRotationXRotOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long xRotationXRotSource;
    /**
     * Multiplier [range -100..100].
     */
    public final Double xScaleXScaleMultiplier;
    /**
     * Offset [range -100..100].
     */
    public final Double xScaleXScaleOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long xScaleXScaleSource;
    /**
     * Multiplier [range -100..100].
     */
    public final Double yPositionYPosMultiplier;
    /**
     * Offset [range -100..100].
     */
    public final Double yPositionYPosOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long yPositionYPosSource;
    /**
     * Multiplier [range -3600..3600].
     */
    public final Double yRotationYRotMultiplier;
    /**
     * Offset [range -3600..3600].
     */
    public final Double yRotationYRotOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long yRotationYRotSource;
    /**
     * Multiplier [range -100..100].
     */
    public final Double yScaleYScaleMultiplier;
    /**
     * Offset [range -100..100].
     */
    public final Double yScaleYScaleOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long yScaleYScaleSource;
    /**
     * Multiplier [range -100..100].
     */
    public final Double zPositionZPosMultiplier;
    /**
     * Offset [range -100..100].
     */
    public final Double zPositionZPosOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long zPositionZPosSource;
    /**
     * Multiplier [range -3600..3600].
     */
    public final Double zRotationZRotMultiplier;
    /**
     * Offset [range -3600..3600].
     */
    public final Double zRotationZRotOffset;
    /**
     * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
     */
    public final Long zRotationZRotSource;

    private CreateCardDanceOptions(Builder builder) {
        this.backLayer = builder.backLayer;
        this.cameraPositionCameraZ = builder.cameraPositionCameraZ;
        this.cameraPositionFocalLength = builder.cameraPositionFocalLength;
        this.cameraPositionTransformOrder = builder.cameraPositionTransformOrder;
        this.cameraPositionXRotation = builder.cameraPositionXRotation;
        this.cameraPositionXyPosition = builder.cameraPositionXyPosition;
        this.cameraPositionYRotation = builder.cameraPositionYRotation;
        this.cameraPositionZRotation = builder.cameraPositionZRotation;
        this.cameraSystem = builder.cameraSystem;
        this.columns = builder.columns;
        this.cornerPinsAutoFocalLength = builder.cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = builder.cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = builder.cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = builder.cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = builder.cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = builder.cornerPinsUpperRightCorner;
        this.gradientLayer1 = builder.gradientLayer1;
        this.gradientLayer2 = builder.gradientLayer2;
        this.lightingAmbientLight = builder.lightingAmbientLight;
        this.lightingLightColor = builder.lightingLightColor;
        this.lightingLightDepth = builder.lightingLightDepth;
        this.lightingLightIntensity = builder.lightingLightIntensity;
        this.lightingLightPosition = builder.lightingLightPosition;
        this.lightingLightType = builder.lightingLightType;
        this.materialDiffuse = builder.materialDiffuse;
        this.materialHighlightSharpness = builder.materialHighlightSharpness;
        this.materialSpecular = builder.materialSpecular;
        this.rotationOrder = builder.rotationOrder;
        this.rows = builder.rows;
        this.rowsColumns = builder.rowsColumns;
        this.transformationOrder = builder.transformationOrder;
        this.xPositionXPosMultiplier = builder.xPositionXPosMultiplier;
        this.xPositionXPosOffset = builder.xPositionXPosOffset;
        this.xPositionXPosSource = builder.xPositionXPosSource;
        this.xRotationXRotMultiplier = builder.xRotationXRotMultiplier;
        this.xRotationXRotOffset = builder.xRotationXRotOffset;
        this.xRotationXRotSource = builder.xRotationXRotSource;
        this.xScaleXScaleMultiplier = builder.xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = builder.xScaleXScaleOffset;
        this.xScaleXScaleSource = builder.xScaleXScaleSource;
        this.yPositionYPosMultiplier = builder.yPositionYPosMultiplier;
        this.yPositionYPosOffset = builder.yPositionYPosOffset;
        this.yPositionYPosSource = builder.yPositionYPosSource;
        this.yRotationYRotMultiplier = builder.yRotationYRotMultiplier;
        this.yRotationYRotOffset = builder.yRotationYRotOffset;
        this.yRotationYRotSource = builder.yRotationYRotSource;
        this.yScaleYScaleMultiplier = builder.yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = builder.yScaleYScaleOffset;
        this.yScaleYScaleSource = builder.yScaleYScaleSource;
        this.zPositionZPosMultiplier = builder.zPositionZPosMultiplier;
        this.zPositionZPosOffset = builder.zPositionZPosOffset;
        this.zPositionZPosSource = builder.zPositionZPosSource;
        this.zRotationZRotMultiplier = builder.zRotationZRotMultiplier;
        this.zRotationZRotOffset = builder.zRotationZRotOffset;
        this.zRotationZRotSource = builder.zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions() {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = null;
        this.gradientLayer2 = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = null;
        this.rowsColumns = null;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns) {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = null;
        this.gradientLayer2 = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = null;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows) {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = null;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = null;
        this.gradientLayer2 = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns) {
        this.backLayer = null;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = null;
        this.gradientLayer2 = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = null;
        this.gradientLayer2 = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = null;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = null;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = null;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = null;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = null;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = null;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = null;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = null;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = null;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = null;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = null;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = null;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = null;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = null;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = null;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = null;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = null;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = null;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = null;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = null;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = null;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = null;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = null;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = null;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = null;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = null;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = null;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = null;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = null;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = null;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = null;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = null;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = null;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = null;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = null;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = null;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = null;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = null;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = null;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = null;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = null;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = null;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = null;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = null;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = null;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = null;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = null;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = null;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = null;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = null;
        this.materialSpecular = materialSpecular;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
    }

    /**
     * Creates options for `CreateCardDanceOptions` with positional values.
     */
    public CreateCardDanceOptions(Long rowsColumns, Double rows, Double columns, Integer backLayer, Integer gradientLayer1, Integer gradientLayer2, Long rotationOrder, Long transformationOrder, Long xPositionXPosSource, Double xPositionXPosMultiplier, Double xPositionXPosOffset, Long yPositionYPosSource, Double yPositionYPosMultiplier, Double yPositionYPosOffset, Long zPositionZPosSource, Double zPositionZPosMultiplier, Double zPositionZPosOffset, Long xRotationXRotSource, Double xRotationXRotMultiplier, Double xRotationXRotOffset, Long yRotationYRotSource, Double yRotationYRotMultiplier, Double yRotationYRotOffset, Long zRotationZRotSource, Double zRotationZRotMultiplier, Double zRotationZRotOffset, Long xScaleXScaleSource, Double xScaleXScaleMultiplier, Double xScaleXScaleOffset, Long yScaleYScaleSource, Double yScaleYScaleMultiplier, Double yScaleYScaleOffset, Long cameraSystem, Double cameraPositionXRotation, Double cameraPositionYRotation, Double cameraPositionZRotation, Vector2 cameraPositionXyPosition, Double cameraPositionCameraZ, Double cameraPositionFocalLength, Long cameraPositionTransformOrder, Vector2 cornerPinsUpperLeftCorner, Vector2 cornerPinsUpperRightCorner, Vector2 cornerPinsLowerLeftCorner, Vector2 cornerPinsLowerRightCorner, Boolean cornerPinsAutoFocalLength, Double cornerPinsFocalLength, Long lightingLightType, Double lightingLightIntensity, Color4 lightingLightColor, Vector2 lightingLightPosition, Double lightingLightDepth, Double lightingAmbientLight, Double materialDiffuse, Double materialSpecular, Double materialHighlightSharpness) {
        this.backLayer = backLayer;
        this.cameraPositionCameraZ = cameraPositionCameraZ;
        this.cameraPositionFocalLength = cameraPositionFocalLength;
        this.cameraPositionTransformOrder = cameraPositionTransformOrder;
        this.cameraPositionXRotation = cameraPositionXRotation;
        this.cameraPositionXyPosition = cameraPositionXyPosition;
        this.cameraPositionYRotation = cameraPositionYRotation;
        this.cameraPositionZRotation = cameraPositionZRotation;
        this.cameraSystem = cameraSystem;
        this.columns = columns;
        this.cornerPinsAutoFocalLength = cornerPinsAutoFocalLength;
        this.cornerPinsFocalLength = cornerPinsFocalLength;
        this.cornerPinsLowerLeftCorner = cornerPinsLowerLeftCorner;
        this.cornerPinsLowerRightCorner = cornerPinsLowerRightCorner;
        this.cornerPinsUpperLeftCorner = cornerPinsUpperLeftCorner;
        this.cornerPinsUpperRightCorner = cornerPinsUpperRightCorner;
        this.gradientLayer1 = gradientLayer1;
        this.gradientLayer2 = gradientLayer2;
        this.lightingAmbientLight = lightingAmbientLight;
        this.lightingLightColor = lightingLightColor;
        this.lightingLightDepth = lightingLightDepth;
        this.lightingLightIntensity = lightingLightIntensity;
        this.lightingLightPosition = lightingLightPosition;
        this.lightingLightType = lightingLightType;
        this.materialDiffuse = materialDiffuse;
        this.materialHighlightSharpness = materialHighlightSharpness;
        this.materialSpecular = materialSpecular;
        this.rotationOrder = rotationOrder;
        this.rows = rows;
        this.rowsColumns = rowsColumns;
        this.transformationOrder = transformationOrder;
        this.xPositionXPosMultiplier = xPositionXPosMultiplier;
        this.xPositionXPosOffset = xPositionXPosOffset;
        this.xPositionXPosSource = xPositionXPosSource;
        this.xRotationXRotMultiplier = xRotationXRotMultiplier;
        this.xRotationXRotOffset = xRotationXRotOffset;
        this.xRotationXRotSource = xRotationXRotSource;
        this.xScaleXScaleMultiplier = xScaleXScaleMultiplier;
        this.xScaleXScaleOffset = xScaleXScaleOffset;
        this.xScaleXScaleSource = xScaleXScaleSource;
        this.yPositionYPosMultiplier = yPositionYPosMultiplier;
        this.yPositionYPosOffset = yPositionYPosOffset;
        this.yPositionYPosSource = yPositionYPosSource;
        this.yRotationYRotMultiplier = yRotationYRotMultiplier;
        this.yRotationYRotOffset = yRotationYRotOffset;
        this.yRotationYRotSource = yRotationYRotSource;
        this.yScaleYScaleMultiplier = yScaleYScaleMultiplier;
        this.yScaleYScaleOffset = yScaleYScaleOffset;
        this.yScaleYScaleSource = yScaleYScaleSource;
        this.zPositionZPosMultiplier = zPositionZPosMultiplier;
        this.zPositionZPosOffset = zPositionZPosOffset;
        this.zPositionZPosSource = zPositionZPosSource;
        this.zRotationZRotMultiplier = zRotationZRotMultiplier;
        this.zRotationZRotOffset = zRotationZRotOffset;
        this.zRotationZRotSource = zRotationZRotSource;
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
     * Builder for {@link CreateCardDanceOptions}.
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
        private Double columns;
        private Boolean cornerPinsAutoFocalLength;
        private Double cornerPinsFocalLength;
        private Vector2 cornerPinsLowerLeftCorner;
        private Vector2 cornerPinsLowerRightCorner;
        private Vector2 cornerPinsUpperLeftCorner;
        private Vector2 cornerPinsUpperRightCorner;
        private Integer gradientLayer1;
        private Integer gradientLayer2;
        private Double lightingAmbientLight;
        private Color4 lightingLightColor;
        private Double lightingLightDepth;
        private Double lightingLightIntensity;
        private Vector2 lightingLightPosition;
        private Long lightingLightType;
        private Double materialDiffuse;
        private Double materialHighlightSharpness;
        private Double materialSpecular;
        private Long rotationOrder;
        private Double rows;
        private Long rowsColumns;
        private Long transformationOrder;
        private Double xPositionXPosMultiplier;
        private Double xPositionXPosOffset;
        private Long xPositionXPosSource;
        private Double xRotationXRotMultiplier;
        private Double xRotationXRotOffset;
        private Long xRotationXRotSource;
        private Double xScaleXScaleMultiplier;
        private Double xScaleXScaleOffset;
        private Long xScaleXScaleSource;
        private Double yPositionYPosMultiplier;
        private Double yPositionYPosOffset;
        private Long yPositionYPosSource;
        private Double yRotationYRotMultiplier;
        private Double yRotationYRotOffset;
        private Long yRotationYRotSource;
        private Double yScaleYScaleMultiplier;
        private Double yScaleYScaleOffset;
        private Long yScaleYScaleSource;
        private Double zPositionZPosMultiplier;
        private Double zPositionZPosOffset;
        private Long zPositionZPosSource;
        private Double zRotationZRotMultiplier;
        private Double zRotationZRotOffset;
        private Long zRotationZRotSource;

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
         * Columns [range 1..1000].
         */
        public Builder columns(Double value) {
            this.columns = value;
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
         * Gradient Layer 1.
         */
        public Builder gradientLayer1(Integer value) {
            this.gradientLayer1 = value;
            return this;
        }

        /**
         * Gradient Layer 2.
         */
        public Builder gradientLayer2(Integer value) {
            this.gradientLayer2 = value;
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
         * Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).
         */
        public Builder rotationOrder(Long value) {
            this.rotationOrder = value;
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
        public Builder rowsColumns(Long value) {
            this.rowsColumns = value;
            return this;
        }

        /**
         * Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).
         */
        public Builder transformationOrder(Long value) {
            this.transformationOrder = value;
            return this;
        }

        /**
         * Multiplier [range -100..100].
         */
        public Builder xPositionXPosMultiplier(Double value) {
            this.xPositionXPosMultiplier = value;
            return this;
        }

        /**
         * Offset [range -100..100].
         */
        public Builder xPositionXPosOffset(Double value) {
            this.xPositionXPosOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder xPositionXPosSource(Long value) {
            this.xPositionXPosSource = value;
            return this;
        }

        /**
         * Multiplier [range -3600..3600].
         */
        public Builder xRotationXRotMultiplier(Double value) {
            this.xRotationXRotMultiplier = value;
            return this;
        }

        /**
         * Offset [range -3600..3600].
         */
        public Builder xRotationXRotOffset(Double value) {
            this.xRotationXRotOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder xRotationXRotSource(Long value) {
            this.xRotationXRotSource = value;
            return this;
        }

        /**
         * Multiplier [range -100..100].
         */
        public Builder xScaleXScaleMultiplier(Double value) {
            this.xScaleXScaleMultiplier = value;
            return this;
        }

        /**
         * Offset [range -100..100].
         */
        public Builder xScaleXScaleOffset(Double value) {
            this.xScaleXScaleOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder xScaleXScaleSource(Long value) {
            this.xScaleXScaleSource = value;
            return this;
        }

        /**
         * Multiplier [range -100..100].
         */
        public Builder yPositionYPosMultiplier(Double value) {
            this.yPositionYPosMultiplier = value;
            return this;
        }

        /**
         * Offset [range -100..100].
         */
        public Builder yPositionYPosOffset(Double value) {
            this.yPositionYPosOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder yPositionYPosSource(Long value) {
            this.yPositionYPosSource = value;
            return this;
        }

        /**
         * Multiplier [range -3600..3600].
         */
        public Builder yRotationYRotMultiplier(Double value) {
            this.yRotationYRotMultiplier = value;
            return this;
        }

        /**
         * Offset [range -3600..3600].
         */
        public Builder yRotationYRotOffset(Double value) {
            this.yRotationYRotOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder yRotationYRotSource(Long value) {
            this.yRotationYRotSource = value;
            return this;
        }

        /**
         * Multiplier [range -100..100].
         */
        public Builder yScaleYScaleMultiplier(Double value) {
            this.yScaleYScaleMultiplier = value;
            return this;
        }

        /**
         * Offset [range -100..100].
         */
        public Builder yScaleYScaleOffset(Double value) {
            this.yScaleYScaleOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder yScaleYScaleSource(Long value) {
            this.yScaleYScaleSource = value;
            return this;
        }

        /**
         * Multiplier [range -100..100].
         */
        public Builder zPositionZPosMultiplier(Double value) {
            this.zPositionZPosMultiplier = value;
            return this;
        }

        /**
         * Offset [range -100..100].
         */
        public Builder zPositionZPosOffset(Double value) {
            this.zPositionZPosOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder zPositionZPosSource(Long value) {
            this.zPositionZPosSource = value;
            return this;
        }

        /**
         * Multiplier [range -3600..3600].
         */
        public Builder zRotationZRotMultiplier(Double value) {
            this.zRotationZRotMultiplier = value;
            return this;
        }

        /**
         * Offset [range -3600..3600].
         */
        public Builder zRotationZRotOffset(Double value) {
            this.zRotationZRotOffset = value;
            return this;
        }

        /**
         * Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
         */
        public Builder zRotationZRotSource(Long value) {
            this.zRotationZRotSource = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCardDanceOptions build() {
            return new CreateCardDanceOptions(this);
        }
    }
}
