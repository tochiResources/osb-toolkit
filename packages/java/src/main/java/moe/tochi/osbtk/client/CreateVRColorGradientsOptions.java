package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `VR Color Gradients` Immersive Video effect.
 */
public final class CreateVRColorGradientsOptions {
    /**
     * Gradient Power [range 0.1..10].
     */
    public final Double blend;
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
     */
    public final Long blendingMode;
    /**
     * Color 1.
     */
    public final Color4 color1;
    /**
     * Color 2.
     */
    public final Color4 color2;
    /**
     * Color 3.
     */
    public final Color4 color3;
    /**
     * Color 4.
     */
    public final Color4 color4;
    /**
     * Color 5.
     */
    public final Color4 color5;
    /**
     * Color 6.
     */
    public final Color4 color6;
    /**
     * Color 7.
     */
    public final Color4 color7;
    /**
     * Color 8.
     */
    public final Color4 color8;
    /**
     * Enable Point 1.
     */
    public final Boolean enablePoint1;
    /**
     * Enable Point 2.
     */
    public final Boolean enablePoint2;
    /**
     * Enable Point 3.
     */
    public final Boolean enablePoint3;
    /**
     * Enable Point 4.
     */
    public final Boolean enablePoint4;
    /**
     * Enable Point 5.
     */
    public final Boolean enablePoint5;
    /**
     * Enable Point 6.
     */
    public final Boolean enablePoint6;
    /**
     * Enable Point 7.
     */
    public final Boolean enablePoint7;
    /**
     * Enable Point 8.
     */
    public final Boolean enablePoint8;
    /**
     * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
     */
    public final Long frameLayout;
    /**
     * Gradient Blend [range 0..100].
     */
    public final Double gradientBlend;
    /**
     * Horizontal Field of View [range 1..360].
     */
    public final Double horizontalFieldOfView;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Point 1.
     */
    public final Vector2 point1;
    /**
     * Point 2.
     */
    public final Vector2 point2;
    /**
     * Point 3.
     */
    public final Vector2 point3;
    /**
     * Point 4.
     */
    public final Vector2 point4;
    /**
     * Point 5.
     */
    public final Vector2 point5;
    /**
     * Point 6.
     */
    public final Vector2 point6;
    /**
     * Point 7.
     */
    public final Vector2 point7;
    /**
     * Point 8.
     */
    public final Vector2 point8;
    /**
     * Vertical Field of View [range 1..180].
     */
    public final Double verticalFieldOfView;

    private CreateVRColorGradientsOptions(Builder builder) {
        this.blend = builder.blend;
        this.blendingMode = builder.blendingMode;
        this.color1 = builder.color1;
        this.color2 = builder.color2;
        this.color3 = builder.color3;
        this.color4 = builder.color4;
        this.color5 = builder.color5;
        this.color6 = builder.color6;
        this.color7 = builder.color7;
        this.color8 = builder.color8;
        this.enablePoint1 = builder.enablePoint1;
        this.enablePoint2 = builder.enablePoint2;
        this.enablePoint3 = builder.enablePoint3;
        this.enablePoint4 = builder.enablePoint4;
        this.enablePoint5 = builder.enablePoint5;
        this.enablePoint6 = builder.enablePoint6;
        this.enablePoint7 = builder.enablePoint7;
        this.enablePoint8 = builder.enablePoint8;
        this.frameLayout = builder.frameLayout;
        this.gradientBlend = builder.gradientBlend;
        this.horizontalFieldOfView = builder.horizontalFieldOfView;
        this.opacity = builder.opacity;
        this.point1 = builder.point1;
        this.point2 = builder.point2;
        this.point3 = builder.point3;
        this.point4 = builder.point4;
        this.point5 = builder.point5;
        this.point6 = builder.point6;
        this.point7 = builder.point7;
        this.point8 = builder.point8;
        this.verticalFieldOfView = builder.verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions() {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = null;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = null;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = null;
        this.gradientBlend = null;
        this.horizontalFieldOfView = null;
        this.opacity = null;
        this.point1 = null;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = null;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = null;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = null;
        this.opacity = null;
        this.point1 = null;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = null;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = null;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = null;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = null;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = null;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = null;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = null;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = null;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = null;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = null;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = null;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = null;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = null;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = null;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = null;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = null;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = null;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = null;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = null;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = null;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = null;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = null;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5) {
        this.blend = null;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = null;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = null;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = null;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = null;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = null;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = null;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = null;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = color7;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = null;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7, Boolean enablePoint8) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = color7;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = enablePoint8;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = null;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7, Boolean enablePoint8, Vector2 point8) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = color7;
        this.color8 = null;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = enablePoint8;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = point8;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7, Boolean enablePoint8, Vector2 point8, Color4 color8) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = color7;
        this.color8 = color8;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = enablePoint8;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = null;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = point8;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7, Boolean enablePoint8, Vector2 point8, Color4 color8, Double opacity) {
        this.blend = blend;
        this.blendingMode = null;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = color7;
        this.color8 = color8;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = enablePoint8;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = opacity;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = point8;
        this.verticalFieldOfView = verticalFieldOfView;
    }

    /**
     * Creates options for `CreateVRColorGradientsOptions` with positional values.
     */
    public CreateVRColorGradientsOptions(Long frameLayout, Double horizontalFieldOfView, Double verticalFieldOfView, Boolean enablePoint1, Vector2 point1, Color4 color1, Boolean enablePoint2, Vector2 point2, Color4 color2, Boolean enablePoint3, Vector2 point3, Color4 color3, Boolean enablePoint4, Vector2 point4, Color4 color4, Boolean enablePoint5, Vector2 point5, Color4 color5, Double blend, Double gradientBlend, Boolean enablePoint6, Vector2 point6, Color4 color6, Boolean enablePoint7, Vector2 point7, Color4 color7, Boolean enablePoint8, Vector2 point8, Color4 color8, Double opacity, Long blendingMode) {
        this.blend = blend;
        this.blendingMode = blendingMode;
        this.color1 = color1;
        this.color2 = color2;
        this.color3 = color3;
        this.color4 = color4;
        this.color5 = color5;
        this.color6 = color6;
        this.color7 = color7;
        this.color8 = color8;
        this.enablePoint1 = enablePoint1;
        this.enablePoint2 = enablePoint2;
        this.enablePoint3 = enablePoint3;
        this.enablePoint4 = enablePoint4;
        this.enablePoint5 = enablePoint5;
        this.enablePoint6 = enablePoint6;
        this.enablePoint7 = enablePoint7;
        this.enablePoint8 = enablePoint8;
        this.frameLayout = frameLayout;
        this.gradientBlend = gradientBlend;
        this.horizontalFieldOfView = horizontalFieldOfView;
        this.opacity = opacity;
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        this.point4 = point4;
        this.point5 = point5;
        this.point6 = point6;
        this.point7 = point7;
        this.point8 = point8;
        this.verticalFieldOfView = verticalFieldOfView;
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
     * Builder for {@link CreateVRColorGradientsOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Long blendingMode;
        private Color4 color1;
        private Color4 color2;
        private Color4 color3;
        private Color4 color4;
        private Color4 color5;
        private Color4 color6;
        private Color4 color7;
        private Color4 color8;
        private Boolean enablePoint1;
        private Boolean enablePoint2;
        private Boolean enablePoint3;
        private Boolean enablePoint4;
        private Boolean enablePoint5;
        private Boolean enablePoint6;
        private Boolean enablePoint7;
        private Boolean enablePoint8;
        private Long frameLayout;
        private Double gradientBlend;
        private Double horizontalFieldOfView;
        private Double opacity;
        private Vector2 point1;
        private Vector2 point2;
        private Vector2 point3;
        private Vector2 point4;
        private Vector2 point5;
        private Vector2 point6;
        private Vector2 point7;
        private Vector2 point8;
        private Double verticalFieldOfView;

        /**
         * Gradient Power [range 0.1..10].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Color 1.
         */
        public Builder color1(Color4 value) {
            this.color1 = value;
            return this;
        }

        /**
         * Color 2.
         */
        public Builder color2(Color4 value) {
            this.color2 = value;
            return this;
        }

        /**
         * Color 3.
         */
        public Builder color3(Color4 value) {
            this.color3 = value;
            return this;
        }

        /**
         * Color 4.
         */
        public Builder color4(Color4 value) {
            this.color4 = value;
            return this;
        }

        /**
         * Color 5.
         */
        public Builder color5(Color4 value) {
            this.color5 = value;
            return this;
        }

        /**
         * Color 6.
         */
        public Builder color6(Color4 value) {
            this.color6 = value;
            return this;
        }

        /**
         * Color 7.
         */
        public Builder color7(Color4 value) {
            this.color7 = value;
            return this;
        }

        /**
         * Color 8.
         */
        public Builder color8(Color4 value) {
            this.color8 = value;
            return this;
        }

        /**
         * Enable Point 1.
         */
        public Builder enablePoint1(Boolean value) {
            this.enablePoint1 = value;
            return this;
        }

        /**
         * Enable Point 2.
         */
        public Builder enablePoint2(Boolean value) {
            this.enablePoint2 = value;
            return this;
        }

        /**
         * Enable Point 3.
         */
        public Builder enablePoint3(Boolean value) {
            this.enablePoint3 = value;
            return this;
        }

        /**
         * Enable Point 4.
         */
        public Builder enablePoint4(Boolean value) {
            this.enablePoint4 = value;
            return this;
        }

        /**
         * Enable Point 5.
         */
        public Builder enablePoint5(Boolean value) {
            this.enablePoint5 = value;
            return this;
        }

        /**
         * Enable Point 6.
         */
        public Builder enablePoint6(Boolean value) {
            this.enablePoint6 = value;
            return this;
        }

        /**
         * Enable Point 7.
         */
        public Builder enablePoint7(Boolean value) {
            this.enablePoint7 = value;
            return this;
        }

        /**
         * Enable Point 8.
         */
        public Builder enablePoint8(Boolean value) {
            this.enablePoint8 = value;
            return this;
        }

        /**
         * Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
         */
        public Builder frameLayout(Long value) {
            this.frameLayout = value;
            return this;
        }

        /**
         * Gradient Blend [range 0..100].
         */
        public Builder gradientBlend(Double value) {
            this.gradientBlend = value;
            return this;
        }

        /**
         * Horizontal Field of View [range 1..360].
         */
        public Builder horizontalFieldOfView(Double value) {
            this.horizontalFieldOfView = value;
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
         * Point 1.
         */
        public Builder point1(Vector2 value) {
            this.point1 = value;
            return this;
        }

        /**
         * Point 2.
         */
        public Builder point2(Vector2 value) {
            this.point2 = value;
            return this;
        }

        /**
         * Point 3.
         */
        public Builder point3(Vector2 value) {
            this.point3 = value;
            return this;
        }

        /**
         * Point 4.
         */
        public Builder point4(Vector2 value) {
            this.point4 = value;
            return this;
        }

        /**
         * Point 5.
         */
        public Builder point5(Vector2 value) {
            this.point5 = value;
            return this;
        }

        /**
         * Point 6.
         */
        public Builder point6(Vector2 value) {
            this.point6 = value;
            return this;
        }

        /**
         * Point 7.
         */
        public Builder point7(Vector2 value) {
            this.point7 = value;
            return this;
        }

        /**
         * Point 8.
         */
        public Builder point8(Vector2 value) {
            this.point8 = value;
            return this;
        }

        /**
         * Vertical Field of View [range 1..180].
         */
        public Builder verticalFieldOfView(Double value) {
            this.verticalFieldOfView = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVRColorGradientsOptions build() {
            return new CreateVRColorGradientsOptions(this);
        }
    }
}
