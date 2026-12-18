package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// imageBase is the stateless generated base client for Image.
type imageBase struct{}

// api returns the generated Image service bound to the shared stateless native bridge.
func (c imageBase) api() *osb.ImageService {
	return osb.StatelessAPI().ImageAPI
}

// Bevel: Bevel an image's alpha edges and write the result.
//
// ctx: The request context.
// options: A request to bevel an image's alpha edges.
//
// returns: The written image's metadata
func (c imageBase) Bevel(ctx context.Context, options osbClient.ImageBevelOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageBevelRequest(options.Highlight, options.Shadow, options.Strength, options.Output, options.Path)
	return c.api().Bevel(ctx).ImageBevelRequest(*body).Execute()
}

// Blur: Gaussian-blur an image by a sigma and write the result.
//
// ctx: The request context.
// options: A request to apply one scalar adjustment to an image.
//
// returns: The written image's metadata
func (c imageBase) Blur(ctx context.Context, options osbClient.ImageAdjustOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageAdjustRequest(options.Amount, options.Output, options.Path)
	return c.api().Blur(ctx).ImageAdjustRequest(*body).Execute()
}

// Brightness: Change an image's brightness (`-1..=1`) and write the result.
//
// ctx: The request context.
// options: A request to apply one scalar adjustment to an image.
//
// returns: The written image's metadata
func (c imageBase) Brightness(ctx context.Context, options osbClient.ImageAdjustOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageAdjustRequest(options.Amount, options.Output, options.Path)
	return c.api().Brightness(ctx).ImageAdjustRequest(*body).Execute()
}

// Contrast: Change an image's contrast (`-1..=1`) and write the result.
//
// ctx: The request context.
// options: A request to apply one scalar adjustment to an image.
//
// returns: The written image's metadata
func (c imageBase) Contrast(ctx context.Context, options osbClient.ImageAdjustOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageAdjustRequest(options.Amount, options.Output, options.Path)
	return c.api().Contrast(ctx).ImageAdjustRequest(*body).Execute()
}

// CreateBevel: Create a reusable bevel effect.
//
// ctx: The request context.
// options: A request to create a bevel effect.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreateBevel(ctx context.Context, options osbClient.ImageBevelCreateOptions) (*osb.ImageBevel, *http.Response, error) {
	body := osb.NewImageBevelCreateRequest(options.Highlight, options.Shadow, options.Strength)
	return c.api().CreateBevel(ctx).ImageBevelCreateRequest(*body).Execute()
}

// CreateColor: Create an 8-bit RGBA image color.
//
// ctx: The request context.
// options: A request to create an 8-bit RGBA image color.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreateColor(ctx context.Context, options osbClient.ImageColorCreateOptions) (*osb.ImageColor, *http.Response, error) {
	body := osb.NewImageColorCreateRequest(options.A, options.B, options.G, options.R)
	return c.api().CreateColor(ctx).ImageColorCreateRequest(*body).Execute()
}

// CreateDropShadow: Create a reusable drop-shadow effect.
//
// ctx: The request context.
// options: A request to create a drop-shadow effect.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreateDropShadow(ctx context.Context, options osbClient.ImageDropShadowCreateOptions) (*osb.ImageDropShadow, *http.Response, error) {
	body := osb.NewImageDropShadowCreateRequest(options.Blur, options.Color, options.OffsetX, options.OffsetY)
	return c.api().CreateDropShadow(ctx).ImageDropShadowCreateRequest(*body).Execute()
}

// CreateGlow: Create a reusable glow effect.
//
// ctx: The request context.
// options: A request to create a glow effect.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreateGlow(ctx context.Context, options osbClient.ImageGlowCreateOptions) (*osb.ImageGlow, *http.Response, error) {
	body := osb.NewImageGlowCreateRequest(options.Color, options.Radius)
	return c.api().CreateGlow(ctx).ImageGlowCreateRequest(*body).Execute()
}

// CreateGradientMap: Create a reusable gradient-map effect.
//
// ctx: The request context.
// options: A request to create a gradient-map effect.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreateGradientMap(ctx context.Context, options osbClient.ImageGradientMapCreateOptions) (*osb.ImageGradientMap, *http.Response, error) {
	body := osb.NewImageGradientMapCreateRequest(options.Black, options.White)
	return c.api().CreateGradientMap(ctx).ImageGradientMapCreateRequest(*body).Execute()
}

// CreateOutline: Create a reusable outline effect.
//
// ctx: The request context.
// options: A request to create an outline effect.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreateOutline(ctx context.Context, options osbClient.ImageOutlineCreateOptions) (*osb.ImageOutline, *http.Response, error) {
	body := osb.NewImageOutlineCreateRequest(options.Color, options.Width)
	return c.api().CreateOutline(ctx).ImageOutlineCreateRequest(*body).Execute()
}

// CreatePattern: Create a reusable pattern effect.
//
// ctx: The request context.
// options: A request to create a pattern effect.
//
// returns: The effect value, reusable in image and text options
func (c imageBase) CreatePattern(ctx context.Context, options osbClient.ImagePatternCreateOptions) (*osb.ImagePattern, *http.Response, error) {
	body := osb.NewImagePatternCreateRequest(options.Color, options.Kind, options.Opacity, options.Size)
	return c.api().CreatePattern(ctx).ImagePatternCreateRequest(*body).Execute()
}

// DropShadow: Draw a drop shadow behind an image and write the result.
//
// ctx: The request context.
// options: A request to draw a drop shadow behind an image.
//
// returns: The written image's metadata
func (c imageBase) DropShadow(ctx context.Context, options osbClient.ImageDropShadowOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageDropShadowRequest(options.Blur, options.Color, options.OffsetX, options.OffsetY, options.Output, options.Path)
	return c.api().DropShadow(ctx).ImageDropShadowRequest(*body).Execute()
}

// Glow: Draw a glow behind an image and write the result.
//
// ctx: The request context.
// options: A request to draw a glow behind an image.
//
// returns: The written image's metadata
func (c imageBase) Glow(ctx context.Context, options osbClient.ImageGlowOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageGlowRequest(options.Color, options.Radius, options.Output, options.Path)
	return c.api().Glow(ctx).ImageGlowRequest(*body).Execute()
}

// GradientMap: Remap an image's luminance between two colors and write the result.
//
// ctx: The request context.
// options: A request to remap an image's luminance between two colors.
//
// returns: The written image's metadata
func (c imageBase) GradientMap(ctx context.Context, options osbClient.ImageGradientMapOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageGradientMapRequest(options.Black, options.White, options.Output, options.Path)
	return c.api().GradientMap(ctx).ImageGradientMapRequest(*body).Execute()
}

// Grayscale: Convert an image to grayscale and write the result.
//
// ctx: The request context.
// options: A request to apply a parameterless filter to an image.
//
// returns: The written image's metadata
func (c imageBase) Grayscale(ctx context.Context, options osbClient.ImageFilterOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageFilterRequest(options.Output, options.Path)
	return c.api().Grayscale(ctx).ImageFilterRequest(*body).Execute()
}

// Info: Read an image's dimensions and format metadata from a file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image's metadata
func (c imageBase) Info(ctx context.Context, options osbClient.PathOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().Info(ctx).PathRequest(*body).Execute()
}

// Invert: Invert an image's colors and write the result.
//
// ctx: The request context.
// options: A request to apply a parameterless filter to an image.
//
// returns: The written image's metadata
func (c imageBase) Invert(ctx context.Context, options osbClient.ImageFilterOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageFilterRequest(options.Output, options.Path)
	return c.api().Invert(ctx).ImageFilterRequest(*body).Execute()
}

// Outline: Draw an outline behind an image and write the result.
//
// ctx: The request context.
// options: A request to draw an outline behind an image.
//
// returns: The written image's metadata
func (c imageBase) Outline(ctx context.Context, options osbClient.ImageOutlineOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageOutlineRequest(options.Color, options.Width, options.Output, options.Path)
	return c.api().Outline(ctx).ImageOutlineRequest(*body).Execute()
}

// Pattern: Overlay a repeating pattern on an image and write the result.
//
// ctx: The request context.
// options: A request to overlay a repeating pattern on an image.
//
// returns: The written image's metadata
func (c imageBase) Pattern(ctx context.Context, options osbClient.ImagePatternOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImagePatternRequest(options.Color, options.Kind, options.Opacity, options.Size, options.Output, options.Path)
	return c.api().Pattern(ctx).ImagePatternRequest(*body).Execute()
}

// Pixelate: Pixelate an image with a block size and write the result.
//
// ctx: The request context.
// options: A request to apply one scalar adjustment to an image.
//
// returns: The written image's metadata
func (c imageBase) Pixelate(ctx context.Context, options osbClient.ImageAdjustOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageAdjustRequest(options.Amount, options.Output, options.Path)
	return c.api().Pixelate(ctx).ImageAdjustRequest(*body).Execute()
}

// Process: Apply image filters, transforms and effects and write the result to an output path.
//
// ctx: The request context.
// options: An image processing request: read `path`, apply `options`, write `output`.
//
// returns: The processed image's metadata
func (c imageBase) Process(ctx context.Context, options osbClient.ImageProcessOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageProcessRequest(options.Options, options.Output, options.Path)
	return c.api().Process(ctx).ImageProcessRequest(*body).Execute()
}

// Resize: Resize an image and write the result.
//
// ctx: The request context.
// options: A request to resize an image (a missing side keeps the aspect ratio).
//
// returns: The written image's metadata
func (c imageBase) Resize(ctx context.Context, options osbClient.ImageResizeOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageResizeRequest(options.Output, options.Path)
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().Resize(ctx).ImageResizeRequest(*body).Execute()
}

// Sharpen: Unsharp-mask an image by a sigma and write the result.
//
// ctx: The request context.
// options: A request to apply one scalar adjustment to an image.
//
// returns: The written image's metadata
func (c imageBase) Sharpen(ctx context.Context, options osbClient.ImageAdjustOptions) (*osb.ImageInfo, *http.Response, error) {
	body := osb.NewImageAdjustRequest(options.Amount, options.Output, options.Path)
	return c.api().Sharpen(ctx).ImageAdjustRequest(*body).Execute()
}
