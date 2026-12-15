package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Text is the OsbClient high-level client.
type Text struct {
	*textBase
}

func newTextFromSession(session *osbtk.ClientSession, owns bool) *Text {
	return &Text{textBase: newTextBase(session.API.TextAPI, session, owns)}
}

// NewText creates a Text client bound to the stateless native bridge.
func NewText(configuration *osbtk.Configuration) *Text {
	return NewTextWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewTextWithSession creates a Text client sharing an existing bridge session.
func NewTextWithSession(session *osbtk.ClientSession, owns bool) *Text {
	return newTextFromSession(session, owns)
}

// IsText reports whether `value` is a `*Text` client.
func IsText(value any) bool {
	_, ok := value.(*Text)
	return ok
}
