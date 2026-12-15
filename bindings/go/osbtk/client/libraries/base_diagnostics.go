package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// diagnosticsBase is the abstract generated base client for Diagnostics.
type diagnosticsBase struct {
	api *osbtk.DiagnosticsService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newDiagnosticsBase(api *osbtk.DiagnosticsService, session *osbtk.ClientSession, owns bool) *diagnosticsBase {
	return &diagnosticsBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *diagnosticsBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *diagnosticsBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// DiagnoseBeatmap: Diagnose a beatmap model for timing, structure and metadata issues.
//
// ctx: The request context.
// options: A diagnostics request for the beatmap model.
//
// returns: Diagnostics for the beatmap model
func (c *diagnosticsBase) DiagnoseBeatmap(ctx context.Context, options osbClient.DiagnoseBeatmapOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewDiagnoseBeatmapRequest(options.Beatmap)
	return c.api.DiagnoseBeatmap(ctx).DiagnoseBeatmapRequest(*body).Execute()
}

// DiagnoseOsb: Diagnose .osb storyboard text for parse and authoring issues.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Diagnostics for an `.osb` storyboard
func (c *diagnosticsBase) DiagnoseOsb(ctx context.Context, options osbClient.TextOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.DiagnoseOsb(ctx).TextRequest(*body).Execute()
}

// DiagnoseOsu: Diagnose .osu beatmap text for timing and structure issues.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Diagnostics for an `.osu` beatmap
func (c *diagnosticsBase) DiagnoseOsu(ctx context.Context, options osbClient.TextOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.DiagnoseOsu(ctx).TextRequest(*body).Execute()
}

// DiagnoseStoryboard: Diagnose a storyboard model for command, timing and overlap issues.
//
// ctx: The request context.
// options: A diagnostics request for the storyboard model.
//
// returns: Diagnostics for the storyboard model
func (c *diagnosticsBase) DiagnoseStoryboard(ctx context.Context, options osbClient.DiagnoseStoryboardOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewDiagnoseStoryboardRequest(options.Storyboard)
	return c.api.DiagnoseStoryboard(ctx).DiagnoseStoryboardRequest(*body).Execute()
}
