package libraries

// ExpressionControlsEffects is the static stateless OsbClient client.
type ExpressionControlsEffects struct {
	expressionControlsEffectsBase
}

// IsExpressionControlsEffects reports whether `value` is a `*ExpressionControlsEffects` client.
func IsExpressionControlsEffects(value any) bool {
	_, ok := value.(*ExpressionControlsEffects)
	return ok
}
