package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Paint Beads` Generate effect.
 */
public final class CreatePaintBeadsOptions {
    /**
     * Brush Position.
     */
    public final Vector2 brushPosition;
    /**
     * Density [range 0..32].
     */
    public final Double density;
    /**
     * Light Color.
     */
    public final Color4 lightLightColor;
    /**
     * Light Direction.
     */
    public final Double lightLightDirection;
    /**
     * Light Height [range -100..100].
     */
    public final Double lightLightHeight;
    /**
     * Light Intensity [range 0..1000].
     */
    public final Double lightLightIntensity;
    /**
     * Light Position.
     */
    public final Vector2 lightLightPosition;
    /**
     * Light Type (0: Distant Light, 1: Point Light).
     */
    public final Long lightLightType;
    /**
     * Using (0: Effect Light, 1: AE Lights).
     */
    public final Long lightUsing;
    /**
     * Reflection.
     */
    public final Double reflection;
    /**
     * Ambient [range 0..200].
     */
    public final Double shadingAmbient;
    /**
     * Diffuse [range 0..200].
     */
    public final Double shadingDiffuse;
    /**
     * Metal [range 0..100].
     */
    public final Double shadingMetal;
    /**
     * Roughness [range 0.001..1].
     */
    public final Double shadingRoughness;
    /**
     * Specular [range 0..200].
     */
    public final Double shadingSpecular;
    /**
     * Strength [range 0..100].
     */
    public final Double strength;
    /**
     * Stroke Width [range 0..500].
     */
    public final Double strokeWidth;
    /**
     * Style (0: Over Layer, 1: Glue Only).
     */
    public final Long style;
    /**
     * Time Span (sec) [range 0..60].
     */
    public final Double timeSpan;
    /**
     * Wobble Height [range 0..1000].
     */
    public final Double wobbleHeight;
    /**
     * Wobble Speed [range -100..100].
     */
    public final Double wobbleSpeed;
    /**
     * Wobble Width [range 0..1000].
     */
    public final Double wobbleWidth;

    private CreatePaintBeadsOptions(Builder builder) {
        this.brushPosition = builder.brushPosition;
        this.density = builder.density;
        this.lightLightColor = builder.lightLightColor;
        this.lightLightDirection = builder.lightLightDirection;
        this.lightLightHeight = builder.lightLightHeight;
        this.lightLightIntensity = builder.lightLightIntensity;
        this.lightLightPosition = builder.lightLightPosition;
        this.lightLightType = builder.lightLightType;
        this.lightUsing = builder.lightUsing;
        this.reflection = builder.reflection;
        this.shadingAmbient = builder.shadingAmbient;
        this.shadingDiffuse = builder.shadingDiffuse;
        this.shadingMetal = builder.shadingMetal;
        this.shadingRoughness = builder.shadingRoughness;
        this.shadingSpecular = builder.shadingSpecular;
        this.strength = builder.strength;
        this.strokeWidth = builder.strokeWidth;
        this.style = builder.style;
        this.timeSpan = builder.timeSpan;
        this.wobbleHeight = builder.wobbleHeight;
        this.wobbleSpeed = builder.wobbleSpeed;
        this.wobbleWidth = builder.wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions() {
        this.brushPosition = null;
        this.density = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = null;
        this.strokeWidth = null;
        this.style = null;
        this.timeSpan = null;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition) {
        this.brushPosition = brushPosition;
        this.density = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = null;
        this.strokeWidth = null;
        this.style = null;
        this.timeSpan = null;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth) {
        this.brushPosition = brushPosition;
        this.density = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = null;
        this.strokeWidth = strokeWidth;
        this.style = null;
        this.timeSpan = null;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = null;
        this.strokeWidth = strokeWidth;
        this.style = null;
        this.timeSpan = null;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = null;
        this.strokeWidth = strokeWidth;
        this.style = null;
        this.timeSpan = timeSpan;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = null;
        this.strokeWidth = strokeWidth;
        this.style = null;
        this.timeSpan = timeSpan;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = null;
        this.timeSpan = timeSpan;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = null;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = null;
        this.wobbleSpeed = null;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = null;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = shadingSpecular;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = null;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
    }

    /**
     * Creates options for `CreatePaintBeadsOptions` with positional values.
     */
    public CreatePaintBeadsOptions(Vector2 brushPosition, Double strokeWidth, Double density, Double timeSpan, Double reflection, Double strength, Long style, Double wobbleWidth, Double wobbleHeight, Double wobbleSpeed, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal) {
        this.brushPosition = brushPosition;
        this.density = density;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.reflection = reflection;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = shadingMetal;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.strength = strength;
        this.strokeWidth = strokeWidth;
        this.style = style;
        this.timeSpan = timeSpan;
        this.wobbleHeight = wobbleHeight;
        this.wobbleSpeed = wobbleSpeed;
        this.wobbleWidth = wobbleWidth;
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
     * Builder for {@link CreatePaintBeadsOptions}.
     */
    public static final class Builder {
        private Vector2 brushPosition;
        private Double density;
        private Color4 lightLightColor;
        private Double lightLightDirection;
        private Double lightLightHeight;
        private Double lightLightIntensity;
        private Vector2 lightLightPosition;
        private Long lightLightType;
        private Long lightUsing;
        private Double reflection;
        private Double shadingAmbient;
        private Double shadingDiffuse;
        private Double shadingMetal;
        private Double shadingRoughness;
        private Double shadingSpecular;
        private Double strength;
        private Double strokeWidth;
        private Long style;
        private Double timeSpan;
        private Double wobbleHeight;
        private Double wobbleSpeed;
        private Double wobbleWidth;

        /**
         * Brush Position.
         */
        public Builder brushPosition(Vector2 value) {
            this.brushPosition = value;
            return this;
        }

        /**
         * Density [range 0..32].
         */
        public Builder density(Double value) {
            this.density = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightLightColor(Color4 value) {
            this.lightLightColor = value;
            return this;
        }

        /**
         * Light Direction.
         */
        public Builder lightLightDirection(Double value) {
            this.lightLightDirection = value;
            return this;
        }

        /**
         * Light Height [range -100..100].
         */
        public Builder lightLightHeight(Double value) {
            this.lightLightHeight = value;
            return this;
        }

        /**
         * Light Intensity [range 0..1000].
         */
        public Builder lightLightIntensity(Double value) {
            this.lightLightIntensity = value;
            return this;
        }

        /**
         * Light Position.
         */
        public Builder lightLightPosition(Vector2 value) {
            this.lightLightPosition = value;
            return this;
        }

        /**
         * Light Type (0: Distant Light, 1: Point Light).
         */
        public Builder lightLightType(Long value) {
            this.lightLightType = value;
            return this;
        }

        /**
         * Using (0: Effect Light, 1: AE Lights).
         */
        public Builder lightUsing(Long value) {
            this.lightUsing = value;
            return this;
        }

        /**
         * Reflection.
         */
        public Builder reflection(Double value) {
            this.reflection = value;
            return this;
        }

        /**
         * Ambient [range 0..200].
         */
        public Builder shadingAmbient(Double value) {
            this.shadingAmbient = value;
            return this;
        }

        /**
         * Diffuse [range 0..200].
         */
        public Builder shadingDiffuse(Double value) {
            this.shadingDiffuse = value;
            return this;
        }

        /**
         * Metal [range 0..100].
         */
        public Builder shadingMetal(Double value) {
            this.shadingMetal = value;
            return this;
        }

        /**
         * Roughness [range 0.001..1].
         */
        public Builder shadingRoughness(Double value) {
            this.shadingRoughness = value;
            return this;
        }

        /**
         * Specular [range 0..200].
         */
        public Builder shadingSpecular(Double value) {
            this.shadingSpecular = value;
            return this;
        }

        /**
         * Strength [range 0..100].
         */
        public Builder strength(Double value) {
            this.strength = value;
            return this;
        }

        /**
         * Stroke Width [range 0..500].
         */
        public Builder strokeWidth(Double value) {
            this.strokeWidth = value;
            return this;
        }

        /**
         * Style (0: Over Layer, 1: Glue Only).
         */
        public Builder style(Long value) {
            this.style = value;
            return this;
        }

        /**
         * Time Span (sec) [range 0..60].
         */
        public Builder timeSpan(Double value) {
            this.timeSpan = value;
            return this;
        }

        /**
         * Wobble Height [range 0..1000].
         */
        public Builder wobbleHeight(Double value) {
            this.wobbleHeight = value;
            return this;
        }

        /**
         * Wobble Speed [range -100..100].
         */
        public Builder wobbleSpeed(Double value) {
            this.wobbleSpeed = value;
            return this;
        }

        /**
         * Wobble Width [range 0..1000].
         */
        public Builder wobbleWidth(Double value) {
            this.wobbleWidth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePaintBeadsOptions build() {
            return new CreatePaintBeadsOptions(this);
        }
    }
}
