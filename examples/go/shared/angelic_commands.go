package shared

import (
	"context"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// Live runtime command helpers used by the 2D effects. They mirror the typed
// convenience overloads of the runtime sprite handle: single-value calls are
// instant commands with `None` easing, range calls use `None` easing unless an
// easing is supplied, and parameter commands use scalar 1 endpoints.

func angelicLayer(ctx context.Context, generator *osbClientRuntime.Generator, name string, layer osb.OsbLayer) *osbClientRuntime.Layer {
	value, _, err := generator.GetLayer(ctx, options.LayerHandleOptions{
		Name:     Ptr(name),
		OsbLayer: &layer,
	})
	if err != nil {
		panic(err)
	}
	return value
}

func angelicSprite(ctx context.Context, layer *osbClientRuntime.Layer, path string, origin osb.OsbOrigin, x, y float64) *osbClientRuntime.Sprite {
	sprite, _, err := layer.CreateSprite(ctx, options.CreateSpriteOptions{
		Path:     path,
		Origin:   origin,
		Position: &osb.Vector2{X: x, Y: y},
	})
	if err != nil {
		panic(err)
	}
	return sprite
}

func angelicSample(ctx context.Context, layer *osbClientRuntime.Layer, path string, time, volume float64) *osbClientRuntime.Sample {
	sample, _, err := layer.CreateSample(ctx, options.CreateSampleOptions{
		Path:   path,
		Time:   time,
		Volume: Ptr(volume),
	})
	if err != nil {
		panic(err)
	}
	return sample
}

func spriteCommand(ctx context.Context, sprite *osbClientRuntime.Sprite, opts options.CommandOptions) {
	if _, err := sprite.Command(ctx, opts); err != nil {
		panic(err)
	}
}

func spriteScalarRange(ctx context.Context, sprite *osbClientRuntime.Sprite, kind osb.CommandRequestKind, easing osb.OsbEasing, startTime, endTime, startValue, endValue float64) {
	spriteCommand(ctx, sprite, options.CommandOptions{
		Kind:      kind,
		StartTime: startTime,
		EndTime:   endTime,
		Easing:    osb.OsbEasingValue(easing),
		Start:     Ptr(ScalarCommandValue(startValue)),
		End:       Ptr(ScalarCommandValue(endValue)),
	})
}

func spriteScalarInstant(ctx context.Context, sprite *osbClientRuntime.Sprite, kind osb.CommandRequestKind, time, value float64) {
	spriteScalarRange(ctx, sprite, kind, osb.OSBEASING_NONE, time, time, value, value)
}

func spriteVectorRange(ctx context.Context, sprite *osbClientRuntime.Sprite, kind osb.CommandRequestKind, easing osb.OsbEasing, startTime, endTime float64, startX, startY, endX, endY float64) {
	spriteCommand(ctx, sprite, options.CommandOptions{
		Kind:      kind,
		StartTime: startTime,
		EndTime:   endTime,
		Easing:    osb.OsbEasingValue(easing),
		Start:     Ptr(VectorCommandValue(startX, startY)),
		End:       Ptr(VectorCommandValue(endX, endY)),
	})
}

func spriteVectorInstant(ctx context.Context, sprite *osbClientRuntime.Sprite, kind osb.CommandRequestKind, time, x, y float64) {
	spriteVectorRange(ctx, sprite, kind, osb.OSBEASING_NONE, time, time, x, y, x, y)
}

func spriteParameterRange(ctx context.Context, sprite *osbClientRuntime.Sprite, parameter osb.ParameterType, startTime, endTime float64) {
	spriteCommand(ctx, sprite, options.CommandOptions{
		Kind:      osb.COMMANDREQUESTKIND_PARAMETER,
		Parameter: &parameter,
		StartTime: startTime,
		EndTime:   endTime,
		Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
		Start:     Ptr(ScalarCommandValue(1)),
		End:       Ptr(ScalarCommandValue(1)),
	})
}

func spriteFadeEase(ctx context.Context, sprite *osbClientRuntime.Sprite, easing osb.OsbEasing, startTime, endTime, startValue, endValue float64) {
	spriteScalarRange(ctx, sprite, osb.COMMANDREQUESTKIND_FADE, easing, startTime, endTime, startValue, endValue)
}

func spriteFade(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, endTime, startValue, endValue float64) {
	spriteFadeEase(ctx, sprite, osb.OSBEASING_NONE, startTime, endTime, startValue, endValue)
}

func spriteFadeTo(ctx context.Context, sprite *osbClientRuntime.Sprite, time, value float64) {
	spriteScalarInstant(ctx, sprite, osb.COMMANDREQUESTKIND_FADE, time, value)
}

func spriteScaleEase(ctx context.Context, sprite *osbClientRuntime.Sprite, easing osb.OsbEasing, startTime, endTime, startValue, endValue float64) {
	spriteScalarRange(ctx, sprite, osb.COMMANDREQUESTKIND_SCALE, easing, startTime, endTime, startValue, endValue)
}

func spriteScale(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, endTime, startValue, endValue float64) {
	spriteScaleEase(ctx, sprite, osb.OSBEASING_NONE, startTime, endTime, startValue, endValue)
}

func spriteScaleTo(ctx context.Context, sprite *osbClientRuntime.Sprite, time, value float64) {
	spriteScalarInstant(ctx, sprite, osb.COMMANDREQUESTKIND_SCALE, time, value)
}

func spriteScaleVecRange(ctx context.Context, sprite *osbClientRuntime.Sprite, easing osb.OsbEasing, startTime, endTime float64, startScale, endScale vec2) {
	spriteVectorRange(ctx, sprite, osb.COMMANDREQUESTKIND_SCALE_VEC, easing, startTime, endTime, startScale.X, startScale.Y, endScale.X, endScale.Y)
}

func spriteScaleVecTo(ctx context.Context, sprite *osbClientRuntime.Sprite, time float64, scale vec2) {
	spriteVectorInstant(ctx, sprite, osb.COMMANDREQUESTKIND_SCALE_VEC, time, scale.X, scale.Y)
}

func spriteRotateEase(ctx context.Context, sprite *osbClientRuntime.Sprite, easing osb.OsbEasing, startTime, endTime, startValue, endValue float64) {
	spriteScalarRange(ctx, sprite, osb.COMMANDREQUESTKIND_ROTATE, easing, startTime, endTime, startValue, endValue)
}

func spriteRotate(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, endTime, startValue, endValue float64) {
	spriteRotateEase(ctx, sprite, osb.OSBEASING_NONE, startTime, endTime, startValue, endValue)
}

func spriteRotateTo(ctx context.Context, sprite *osbClientRuntime.Sprite, time, value float64) {
	spriteScalarInstant(ctx, sprite, osb.COMMANDREQUESTKIND_ROTATE, time, value)
}

func spriteMoveEase(ctx context.Context, sprite *osbClientRuntime.Sprite, easing osb.OsbEasing, startTime, endTime float64, startPosition, endPosition vec2) {
	spriteVectorRange(ctx, sprite, osb.COMMANDREQUESTKIND_MOVE, easing, startTime, endTime, startPosition.X, startPosition.Y, endPosition.X, endPosition.Y)
}

func spriteMove(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, endTime float64, startPosition, endPosition vec2) {
	spriteMoveEase(ctx, sprite, osb.OSBEASING_NONE, startTime, endTime, startPosition, endPosition)
}

func spriteMoveTo(ctx context.Context, sprite *osbClientRuntime.Sprite, time float64, position vec2) {
	spriteVectorInstant(ctx, sprite, osb.COMMANDREQUESTKIND_MOVE, time, position.X, position.Y)
}

func spriteColorTo(ctx context.Context, sprite *osbClientRuntime.Sprite, time float64, color osb.Color4) {
	spriteCommand(ctx, sprite, options.CommandOptions{
		Kind:      osb.COMMANDREQUESTKIND_COLOR,
		StartTime: time,
		EndTime:   time,
		Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
		Start:     Ptr(ColorCommandValue(color)),
		End:       Ptr(ColorCommandValue(color)),
	})
}

func spriteAdditive(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, endTime float64) {
	spriteParameterRange(ctx, sprite, osb.PARAMETERTYPE_ADDITIVE, startTime, endTime)
}

func spriteFlipH(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, endTime float64) {
	spriteParameterRange(ctx, sprite, osb.PARAMETERTYPE_FLIP_HORIZONTAL, startTime, endTime)
}

func spriteStartLoop(ctx context.Context, sprite *osbClientRuntime.Sprite, startTime, count float64) {
	if _, err := sprite.StartLoopGroup(ctx, options.StartLoopGroupOptions{
		StartTime: startTime,
		Count:     count,
	}); err != nil {
		panic(err)
	}
}

func spriteEndGroup(ctx context.Context, sprite *osbClientRuntime.Sprite) {
	if _, err := sprite.EndGroup(ctx); err != nil {
		panic(err)
	}
}
