package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/bindings/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/options"
	"net/http"
)

// diagnosticsBase is the stateless generated base client for Diagnostics.
type diagnosticsBase struct{}

// api returns the generated Diagnostics service bound to the shared stateless native bridge.
func (c diagnosticsBase) api() *osb.DiagnosticsService {
	return osb.StatelessAPI().DiagnosticsAPI
}

// DiagnoseBeatmap: Diagnose a beatmap model for timing, structure and metadata issues.
//
// ctx: The request context.
// options: A diagnostics request for the beatmap model.
//
// returns: Diagnostics for the beatmap model
func (c diagnosticsBase) DiagnoseBeatmap(ctx context.Context, options osbClient.DiagnoseBeatmapOptions) (*osb.DiagnosticReport, *http.Response, error) {
	body := osb.NewDiagnoseBeatmapRequest(options.Beatmap)
	return c.api().DiagnoseBeatmap(ctx).DiagnoseBeatmapRequest(*body).Execute()
}

// DiagnoseOsb: Diagnose .osb storyboard text for parse and authoring issues.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Diagnostics for an `.osb` storyboard
func (c diagnosticsBase) DiagnoseOsb(ctx context.Context, options osbClient.TextRequestOptions) (*osb.DiagnosticReport, *http.Response, error) {
	body := osb.NewTextRequest(options.Text)
	return c.api().DiagnoseOsb(ctx).TextRequest(*body).Execute()
}

// DiagnoseOsu: Diagnose .osu beatmap text for timing and structure issues.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Diagnostics for an `.osu` beatmap
func (c diagnosticsBase) DiagnoseOsu(ctx context.Context, options osbClient.TextRequestOptions) (*osb.DiagnosticReport, *http.Response, error) {
	body := osb.NewTextRequest(options.Text)
	return c.api().DiagnoseOsu(ctx).TextRequest(*body).Execute()
}

// DiagnoseStoryboard: Diagnose a storyboard model for command, timing and overlap issues.
//
// ctx: The request context.
// options: A diagnostics request for the storyboard model.
//
// returns: Diagnostics for the storyboard model
func (c diagnosticsBase) DiagnoseStoryboard(ctx context.Context, options osbClient.DiagnoseStoryboardOptions) (*osb.DiagnosticReport, *http.Response, error) {
	body := osb.NewDiagnoseStoryboardRequest(options.Storyboard)
	return c.api().DiagnoseStoryboard(ctx).DiagnoseStoryboardRequest(*body).Execute()
}
