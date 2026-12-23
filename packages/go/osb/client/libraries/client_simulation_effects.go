package libraries

// SimulationEffects is the static stateless OsbClient client.
type SimulationEffects struct {
	simulationEffectsBase
}

// IsSimulationEffects reports whether `value` is a `*SimulationEffects` client.
func IsSimulationEffects(value any) bool {
	_, ok := value.(*SimulationEffects)
	return ok
}
