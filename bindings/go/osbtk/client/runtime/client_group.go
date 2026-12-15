package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Group is the OsbClient high-level client.
type Group struct {
	*groupBase
}

func newGroupFromSession(session *osbtk.ClientSession, handle int32, owns bool) *Group {
	return &Group{groupBase: newGroupBase(session.API.GroupAPI, session, owns, handle)}
}

// NewGroup creates a Group client bound to a live native runtime.
func NewGroup(configuration *osbtk.Configuration, handle int32) (*Group, error) {
	session, err := osbtk.NewRuntimeSession(configuration, 640.0, 480.0)
	if err != nil {
		return nil, err
	}
	return NewGroupWithSession(session, handle, true), nil
}

// NewGroupWithSession creates a Group client sharing an existing bridge session.
func NewGroupWithSession(session *osbtk.ClientSession, handle int32, owns bool) *Group {
	return newGroupFromSession(session, handle, owns)
}

// IsGroup reports whether `value` is a `*Group` client.
func IsGroup(value any) bool {
	_, ok := value.(*Group)
	return ok
}
