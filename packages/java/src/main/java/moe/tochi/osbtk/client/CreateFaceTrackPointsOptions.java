package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Face Track Points` Utility effect.
 */
public final class CreateFaceTrackPointsOptions {
    /**
     * Chin.
     */
    public final Vector2 chin;
    /**
     * Left Eye Bottom.
     */
    public final Vector2 leftEyeBottom;
    /**
     * Left Eyebrow Inner.
     */
    public final Vector2 leftEyebrowInner;
    /**
     * Left Eyebrow Middle.
     */
    public final Vector2 leftEyebrowMiddle;
    /**
     * Left Eyebrow Outer.
     */
    public final Vector2 leftEyebrowOuter;
    /**
     * Left Eye Inner.
     */
    public final Vector2 leftEyeInner;
    /**
     * Left Eye Outer.
     */
    public final Vector2 leftEyeOuter;
    /**
     * Left Eye Top.
     */
    public final Vector2 leftEyeTop;
    /**
     * Left Jaw.
     */
    public final Vector2 leftJaw;
    /**
     * Left Nostril.
     */
    public final Vector2 leftNostril;
    /**
     * Left Pupil.
     */
    public final Vector2 leftPupil;
    /**
     * Mouth Bottom.
     */
    public final Vector2 mouthBottom;
    /**
     * Mouth Left.
     */
    public final Vector2 mouthLeft;
    /**
     * Mouth Right.
     */
    public final Vector2 mouthRight;
    /**
     * Mouth Top.
     */
    public final Vector2 mouthTop;
    /**
     * Nose Tip.
     */
    public final Vector2 noseTip;
    /**
     * Right Eye Bottom.
     */
    public final Vector2 rightEyeBottom;
    /**
     * Right Eyebrow Inner.
     */
    public final Vector2 rightEyebrowInner;
    /**
     * Right Eyebrow Middle.
     */
    public final Vector2 rightEyebrowMiddle;
    /**
     * Right Eyebrow Outer.
     */
    public final Vector2 rightEyebrowOuter;
    /**
     * Right Eye Inner.
     */
    public final Vector2 rightEyeInner;
    /**
     * Right Eye Outer.
     */
    public final Vector2 rightEyeOuter;
    /**
     * Right Eye Top.
     */
    public final Vector2 rightEyeTop;
    /**
     * Right Jaw.
     */
    public final Vector2 rightJaw;
    /**
     * Right Nostril.
     */
    public final Vector2 rightNostril;
    /**
     * Right Pupil.
     */
    public final Vector2 rightPupil;

    private CreateFaceTrackPointsOptions(Builder builder) {
        this.chin = builder.chin;
        this.leftEyeBottom = builder.leftEyeBottom;
        this.leftEyebrowInner = builder.leftEyebrowInner;
        this.leftEyebrowMiddle = builder.leftEyebrowMiddle;
        this.leftEyebrowOuter = builder.leftEyebrowOuter;
        this.leftEyeInner = builder.leftEyeInner;
        this.leftEyeOuter = builder.leftEyeOuter;
        this.leftEyeTop = builder.leftEyeTop;
        this.leftJaw = builder.leftJaw;
        this.leftNostril = builder.leftNostril;
        this.leftPupil = builder.leftPupil;
        this.mouthBottom = builder.mouthBottom;
        this.mouthLeft = builder.mouthLeft;
        this.mouthRight = builder.mouthRight;
        this.mouthTop = builder.mouthTop;
        this.noseTip = builder.noseTip;
        this.rightEyeBottom = builder.rightEyeBottom;
        this.rightEyebrowInner = builder.rightEyebrowInner;
        this.rightEyebrowMiddle = builder.rightEyebrowMiddle;
        this.rightEyebrowOuter = builder.rightEyebrowOuter;
        this.rightEyeInner = builder.rightEyeInner;
        this.rightEyeOuter = builder.rightEyeOuter;
        this.rightEyeTop = builder.rightEyeTop;
        this.rightJaw = builder.rightJaw;
        this.rightNostril = builder.rightNostril;
        this.rightPupil = builder.rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions() {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = null;
        this.leftEyebrowMiddle = null;
        this.leftEyebrowOuter = null;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = null;
        this.rightEyebrowMiddle = null;
        this.rightEyebrowOuter = null;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = null;
        this.leftEyebrowOuter = null;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = null;
        this.rightEyebrowMiddle = null;
        this.rightEyebrowOuter = null;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = null;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = null;
        this.rightEyebrowMiddle = null;
        this.rightEyebrowOuter = null;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = null;
        this.rightEyebrowMiddle = null;
        this.rightEyebrowOuter = null;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = null;
        this.rightEyebrowOuter = null;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = null;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = null;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = null;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = null;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop) {
        this.chin = null;
        this.leftEyeBottom = null;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = null;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = null;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = null;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = null;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = null;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = null;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = null;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = null;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = null;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = null;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = mouthLeft;
        this.mouthRight = null;
        this.mouthTop = null;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = mouthLeft;
        this.mouthRight = mouthRight;
        this.mouthTop = null;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight, Vector2 mouthTop) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = null;
        this.mouthLeft = mouthLeft;
        this.mouthRight = mouthRight;
        this.mouthTop = mouthTop;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight, Vector2 mouthTop, Vector2 mouthBottom) {
        this.chin = null;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = mouthBottom;
        this.mouthLeft = mouthLeft;
        this.mouthRight = mouthRight;
        this.mouthTop = mouthTop;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight, Vector2 mouthTop, Vector2 mouthBottom, Vector2 chin) {
        this.chin = chin;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = null;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = mouthBottom;
        this.mouthLeft = mouthLeft;
        this.mouthRight = mouthRight;
        this.mouthTop = mouthTop;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight, Vector2 mouthTop, Vector2 mouthBottom, Vector2 chin, Vector2 leftJaw) {
        this.chin = chin;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = leftJaw;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = mouthBottom;
        this.mouthLeft = mouthLeft;
        this.mouthRight = mouthRight;
        this.mouthTop = mouthTop;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = null;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
    }

    /**
     * Creates options for `CreateFaceTrackPointsOptions` with positional values.
     */
    public CreateFaceTrackPointsOptions(Vector2 leftEyebrowInner, Vector2 leftEyebrowMiddle, Vector2 leftEyebrowOuter, Vector2 rightEyebrowInner, Vector2 rightEyebrowMiddle, Vector2 rightEyebrowOuter, Vector2 leftEyeInner, Vector2 leftEyeOuter, Vector2 leftEyeTop, Vector2 leftEyeBottom, Vector2 leftPupil, Vector2 rightEyeInner, Vector2 rightEyeOuter, Vector2 rightEyeTop, Vector2 rightEyeBottom, Vector2 rightPupil, Vector2 noseTip, Vector2 leftNostril, Vector2 rightNostril, Vector2 mouthLeft, Vector2 mouthRight, Vector2 mouthTop, Vector2 mouthBottom, Vector2 chin, Vector2 leftJaw, Vector2 rightJaw) {
        this.chin = chin;
        this.leftEyeBottom = leftEyeBottom;
        this.leftEyebrowInner = leftEyebrowInner;
        this.leftEyebrowMiddle = leftEyebrowMiddle;
        this.leftEyebrowOuter = leftEyebrowOuter;
        this.leftEyeInner = leftEyeInner;
        this.leftEyeOuter = leftEyeOuter;
        this.leftEyeTop = leftEyeTop;
        this.leftJaw = leftJaw;
        this.leftNostril = leftNostril;
        this.leftPupil = leftPupil;
        this.mouthBottom = mouthBottom;
        this.mouthLeft = mouthLeft;
        this.mouthRight = mouthRight;
        this.mouthTop = mouthTop;
        this.noseTip = noseTip;
        this.rightEyeBottom = rightEyeBottom;
        this.rightEyebrowInner = rightEyebrowInner;
        this.rightEyebrowMiddle = rightEyebrowMiddle;
        this.rightEyebrowOuter = rightEyebrowOuter;
        this.rightEyeInner = rightEyeInner;
        this.rightEyeOuter = rightEyeOuter;
        this.rightEyeTop = rightEyeTop;
        this.rightJaw = rightJaw;
        this.rightNostril = rightNostril;
        this.rightPupil = rightPupil;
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
     * Builder for {@link CreateFaceTrackPointsOptions}.
     */
    public static final class Builder {
        private Vector2 chin;
        private Vector2 leftEyeBottom;
        private Vector2 leftEyebrowInner;
        private Vector2 leftEyebrowMiddle;
        private Vector2 leftEyebrowOuter;
        private Vector2 leftEyeInner;
        private Vector2 leftEyeOuter;
        private Vector2 leftEyeTop;
        private Vector2 leftJaw;
        private Vector2 leftNostril;
        private Vector2 leftPupil;
        private Vector2 mouthBottom;
        private Vector2 mouthLeft;
        private Vector2 mouthRight;
        private Vector2 mouthTop;
        private Vector2 noseTip;
        private Vector2 rightEyeBottom;
        private Vector2 rightEyebrowInner;
        private Vector2 rightEyebrowMiddle;
        private Vector2 rightEyebrowOuter;
        private Vector2 rightEyeInner;
        private Vector2 rightEyeOuter;
        private Vector2 rightEyeTop;
        private Vector2 rightJaw;
        private Vector2 rightNostril;
        private Vector2 rightPupil;

        /**
         * Chin.
         */
        public Builder chin(Vector2 value) {
            this.chin = value;
            return this;
        }

        /**
         * Left Eye Bottom.
         */
        public Builder leftEyeBottom(Vector2 value) {
            this.leftEyeBottom = value;
            return this;
        }

        /**
         * Left Eyebrow Inner.
         */
        public Builder leftEyebrowInner(Vector2 value) {
            this.leftEyebrowInner = value;
            return this;
        }

        /**
         * Left Eyebrow Middle.
         */
        public Builder leftEyebrowMiddle(Vector2 value) {
            this.leftEyebrowMiddle = value;
            return this;
        }

        /**
         * Left Eyebrow Outer.
         */
        public Builder leftEyebrowOuter(Vector2 value) {
            this.leftEyebrowOuter = value;
            return this;
        }

        /**
         * Left Eye Inner.
         */
        public Builder leftEyeInner(Vector2 value) {
            this.leftEyeInner = value;
            return this;
        }

        /**
         * Left Eye Outer.
         */
        public Builder leftEyeOuter(Vector2 value) {
            this.leftEyeOuter = value;
            return this;
        }

        /**
         * Left Eye Top.
         */
        public Builder leftEyeTop(Vector2 value) {
            this.leftEyeTop = value;
            return this;
        }

        /**
         * Left Jaw.
         */
        public Builder leftJaw(Vector2 value) {
            this.leftJaw = value;
            return this;
        }

        /**
         * Left Nostril.
         */
        public Builder leftNostril(Vector2 value) {
            this.leftNostril = value;
            return this;
        }

        /**
         * Left Pupil.
         */
        public Builder leftPupil(Vector2 value) {
            this.leftPupil = value;
            return this;
        }

        /**
         * Mouth Bottom.
         */
        public Builder mouthBottom(Vector2 value) {
            this.mouthBottom = value;
            return this;
        }

        /**
         * Mouth Left.
         */
        public Builder mouthLeft(Vector2 value) {
            this.mouthLeft = value;
            return this;
        }

        /**
         * Mouth Right.
         */
        public Builder mouthRight(Vector2 value) {
            this.mouthRight = value;
            return this;
        }

        /**
         * Mouth Top.
         */
        public Builder mouthTop(Vector2 value) {
            this.mouthTop = value;
            return this;
        }

        /**
         * Nose Tip.
         */
        public Builder noseTip(Vector2 value) {
            this.noseTip = value;
            return this;
        }

        /**
         * Right Eye Bottom.
         */
        public Builder rightEyeBottom(Vector2 value) {
            this.rightEyeBottom = value;
            return this;
        }

        /**
         * Right Eyebrow Inner.
         */
        public Builder rightEyebrowInner(Vector2 value) {
            this.rightEyebrowInner = value;
            return this;
        }

        /**
         * Right Eyebrow Middle.
         */
        public Builder rightEyebrowMiddle(Vector2 value) {
            this.rightEyebrowMiddle = value;
            return this;
        }

        /**
         * Right Eyebrow Outer.
         */
        public Builder rightEyebrowOuter(Vector2 value) {
            this.rightEyebrowOuter = value;
            return this;
        }

        /**
         * Right Eye Inner.
         */
        public Builder rightEyeInner(Vector2 value) {
            this.rightEyeInner = value;
            return this;
        }

        /**
         * Right Eye Outer.
         */
        public Builder rightEyeOuter(Vector2 value) {
            this.rightEyeOuter = value;
            return this;
        }

        /**
         * Right Eye Top.
         */
        public Builder rightEyeTop(Vector2 value) {
            this.rightEyeTop = value;
            return this;
        }

        /**
         * Right Jaw.
         */
        public Builder rightJaw(Vector2 value) {
            this.rightJaw = value;
            return this;
        }

        /**
         * Right Nostril.
         */
        public Builder rightNostril(Vector2 value) {
            this.rightNostril = value;
            return this;
        }

        /**
         * Right Pupil.
         */
        public Builder rightPupil(Vector2 value) {
            this.rightPupil = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFaceTrackPointsOptions build() {
            return new CreateFaceTrackPointsOptions(this);
        }
    }
}
