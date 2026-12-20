package core

// Command is the static stateless OsbClient client.
type Command struct {
	commandBase
}

// IsCommand reports whether `value` is a `*Command` client.
func IsCommand(value any) bool {
	_, ok := value.(*Command)
	return ok
}
