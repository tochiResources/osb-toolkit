package libraries

// ImportPlan is the static stateless OsbClient client.
type ImportPlan struct {
	importPlanBase
}

// IsImportPlan reports whether `value` is a `*ImportPlan` client.
func IsImportPlan(value any) bool {
	_, ok := value.(*ImportPlan)
	return ok
}
