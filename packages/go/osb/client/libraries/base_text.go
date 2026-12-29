package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// textBase is the stateless generated base client for Text.
type textBase struct{}

// api returns the generated Text service bound to the shared stateless native bridge.
func (c textBase) api() *osb.TextService {
	return osb.StatelessAPI().TextAPI
}

// CreateStyle: Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
//
// ctx: The request context.
// options: A request to create a text style with defaults filled in.
//
// returns: The text style
func (c textBase) CreateStyle(ctx context.Context, options osbClient.TextStyleCreateOptions) (*osb.TextStyle, *http.Response, error) {
	body := osb.NewTextStyleCreateRequest()
	if options.Align != nil {
		body.SetAlign(*options.Align)
	}
	if options.BoxHeight != nil {
		body.SetBoxHeight(*options.BoxHeight)
	}
	if options.BoxWidth != nil {
		body.SetBoxWidth(*options.BoxWidth)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Direction != nil {
		body.SetDirection(*options.Direction)
	}
	if options.Effects != nil {
		body.SetEffects(*options.Effects)
	}
	if options.Font != nil {
		body.SetFont(*options.Font)
	}
	if options.Justify != nil {
		body.SetJustify(*options.Justify)
	}
	if options.Kerning != nil {
		body.SetKerning(options.Kerning)
	}
	if options.LetterSpacing != nil {
		body.SetLetterSpacing(*options.LetterSpacing)
	}
	if options.LineHeight != nil {
		body.SetLineHeight(*options.LineHeight)
	}
	if options.MaxWidth != nil {
		body.SetMaxWidth(*options.MaxWidth)
	}
	if options.Padding != nil {
		body.SetPadding(*options.Padding)
	}
	if options.Runs != nil {
		body.SetRuns(options.Runs)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.WordSpacing != nil {
		body.SetWordSpacing(*options.WordSpacing)
	}
	return c.api().CreateStyle(ctx).TextStyleCreateRequest(*body).Execute()
}

// Layout: Lay out text against a bitmap glyph atlas and return positioned glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: The laid-out glyphs
func (c textBase) Layout(ctx context.Context, options osbClient.TextLayoutOptions) (*osb.TextLayoutResult, *http.Response, error) {
	body := osb.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api().Layout(ctx).TextLayoutRequest(*body).Execute()
}

// Measure: Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
//
// ctx: The request context.
// options: A request to measure a text without rendering it.
//
// returns: The measured layout
func (c textBase) Measure(ctx context.Context, options osbClient.TextMeasureOptions) (*osb.TextMetrics, *http.Response, error) {
	body := osb.NewTextMeasureRequest(options.Text)
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	return c.api().Measure(ctx).TextMeasureRequest(*body).Execute()
}

// Plane: Create a 3D text node ready to add to a scene from laid-out glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: A text node ready for a scene
func (c textBase) Plane(ctx context.Context, options osbClient.TextLayoutOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api().Plane(ctx).TextLayoutRequest(*body).Execute()
}

// Render: Render a whole text into one image with a font, style and image effects.
//
// ctx: The request context.
// options: A request to render a whole text into one image.
//
// returns: The rendered image and its layout
func (c textBase) Render(ctx context.Context, options osbClient.TextRenderOptions) (*osb.TextImage, *http.Response, error) {
	body := osb.NewTextRenderRequest(options.Output, options.Text)
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	return c.api().Render(ctx).TextRenderRequest(*body).Execute()
}

// RenderUnits: Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
//
// ctx: The request context.
// options: A request to render each unit of a text into its own cached image.
//
// returns: The rendered units and the layout
func (c textBase) RenderUnits(ctx context.Context, options osbClient.TextUnitsOptions) (*osb.TextUnitsResult, *http.Response, error) {
	body := osb.NewTextUnitsRequest(options.Directory, options.Text)
	if options.Cache != nil {
		body.SetCache(*options.Cache)
	}
	if options.Cleanup != nil {
		body.SetCleanup(*options.Cleanup)
	}
	if options.Prefix != nil {
		body.SetPrefix(*options.Prefix)
	}
	if options.Style != nil {
		body.SetStyle(*options.Style)
	}
	if options.Unit != nil {
		body.SetUnit(*options.Unit)
	}
	return c.api().RenderUnits(ctx).TextUnitsRequest(*body).Execute()
}
