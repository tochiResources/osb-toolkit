package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Command is the OsbClient high-level client.
type Command struct {
	*commandBase
}

func newCommandFromSession(session *osbtk.ClientSession, owns bool) *Command {
	return &Command{commandBase: newCommandBase(session.API.CommandAPI, session, owns)}
}

// NewCommand creates a Command client bound to the stateless native bridge.
func NewCommand(configuration *osbtk.Configuration) *Command {
	return NewCommandWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewCommandWithSession creates a Command client sharing an existing bridge session.
func NewCommandWithSession(session *osbtk.ClientSession, owns bool) *Command {
	return newCommandFromSession(session, owns)
}

// IsCommand reports whether `value` is a `*Command` client.
func IsCommand(value any) bool {
	_, ok := value.(*Command)
	return ok
}
