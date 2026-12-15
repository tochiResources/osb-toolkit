package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Diagnostics is the OsbClient high-level client.
type Diagnostics struct {
	api *osbtk.DiagnosticsService
}

// NewDiagnostics creates a Diagnostics OsbClient.
func NewDiagnostics(api *osbtk.DiagnosticsService) *Diagnostics {
	return &Diagnostics{api: api}
}

// IsDiagnostics reports whether `value` is a `*Diagnostics` client.
func IsDiagnostics(value any) bool {
	_, ok := value.(*Diagnostics)
	return ok
}

// DiagnoseBeatmap: Diagnose a beatmap model for timing, structure and metadata issues.
//
// ctx: The request context.
// options: A diagnostics request for the beatmap model.
//
// returns: Diagnostics for the beatmap model
func (c *Diagnostics) DiagnoseBeatmap(ctx context.Context, options osbClient.DiagnoseBeatmapOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewDiagnoseBeatmapRequest(options.Beatmap)
	return c.api.DiagnoseBeatmap(ctx).DiagnoseBeatmapRequest(*body).Execute()
}

// DiagnoseOsb: Diagnose .osb storyboard text for parse and authoring issues.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Diagnostics for an `.osb` storyboard
func (c *Diagnostics) DiagnoseOsb(ctx context.Context, options osbClient.TextOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.DiagnoseOsb(ctx).TextRequest(*body).Execute()
}

// DiagnoseOsu: Diagnose .osu beatmap text for timing and structure issues.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Diagnostics for an `.osu` beatmap
func (c *Diagnostics) DiagnoseOsu(ctx context.Context, options osbClient.TextOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.DiagnoseOsu(ctx).TextRequest(*body).Execute()
}

// DiagnoseStoryboard: Diagnose a storyboard model for command, timing and overlap issues.
//
// ctx: The request context.
// options: A diagnostics request for the storyboard model.
//
// returns: Diagnostics for the storyboard model
func (c *Diagnostics) DiagnoseStoryboard(ctx context.Context, options osbClient.DiagnoseStoryboardOptions) (*osbtk.DiagnosticReport, *http.Response, error) {
	body := osbtk.NewDiagnoseStoryboardRequest(options.Storyboard)
	return c.api.DiagnoseStoryboard(ctx).DiagnoseStoryboardRequest(*body).Execute()
}
