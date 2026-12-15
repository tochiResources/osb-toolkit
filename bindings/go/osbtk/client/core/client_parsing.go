package core

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Parsing is the OsbClient high-level client.
type Parsing struct {
	*parsingBase
}

func newParsingFromSession(session *osbtk.ClientSession, owns bool) *Parsing {
	return &Parsing{parsingBase: newParsingBase(session.API.ParsingAPI, session, owns)}
}

// NewParsing creates a Parsing client bound to the stateless native bridge.
func NewParsing(configuration *osbtk.Configuration) *Parsing {
	return NewParsingWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewParsingWithSession creates a Parsing client sharing an existing bridge session.
func NewParsingWithSession(session *osbtk.ClientSession, owns bool) *Parsing {
	return newParsingFromSession(session, owns)
}

// IsParsing reports whether `value` is a `*Parsing` client.
func IsParsing(value any) bool {
	_, ok := value.(*Parsing)
	return ok
}
