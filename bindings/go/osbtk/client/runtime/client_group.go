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

// IsGroup reports whether `value` is a `*Group` client.
func IsGroup(value any) bool {
	_, ok := value.(*Group)
	return ok
}
