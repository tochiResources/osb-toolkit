package libraries

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Diagnostics is the OsbClient high-level client.
type Diagnostics struct {
	*diagnosticsBase
}

func newDiagnosticsFromSession(session *osbtk.ClientSession, owns bool) *Diagnostics {
	return &Diagnostics{diagnosticsBase: newDiagnosticsBase(session.API.DiagnosticsAPI, session, owns)}
}

// NewDiagnostics creates a Diagnostics client bound to the stateless native bridge.
func NewDiagnostics(configuration *osbtk.Configuration) *Diagnostics {
	return NewDiagnosticsWithSession(osbtk.NewStatelessSession(configuration), true)
}

// NewDiagnosticsWithSession creates a Diagnostics client sharing an existing bridge session.
func NewDiagnosticsWithSession(session *osbtk.ClientSession, owns bool) *Diagnostics {
	return newDiagnosticsFromSession(session, owns)
}

// IsDiagnostics reports whether `value` is a `*Diagnostics` client.
func IsDiagnostics(value any) bool {
	_, ok := value.(*Diagnostics)
	return ok
}
