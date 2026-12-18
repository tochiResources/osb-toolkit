package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImageAPI;
import moe.tochi.osbtk.model.ImageAdjustRequest;
import moe.tochi.osbtk.model.ImageBevel;
import moe.tochi.osbtk.model.ImageBevelCreateRequest;
import moe.tochi.osbtk.model.ImageBevelRequest;
import moe.tochi.osbtk.model.ImageColor;
import moe.tochi.osbtk.model.ImageColorCreateRequest;
import moe.tochi.osbtk.model.ImageDropShadow;
import moe.tochi.osbtk.model.ImageDropShadowCreateRequest;
import moe.tochi.osbtk.model.ImageDropShadowRequest;
import moe.tochi.osbtk.model.ImageFilterRequest;
import moe.tochi.osbtk.model.ImageGlow;
import moe.tochi.osbtk.model.ImageGlowCreateRequest;
import moe.tochi.osbtk.model.ImageGlowRequest;
import moe.tochi.osbtk.model.ImageGradientMap;
import moe.tochi.osbtk.model.ImageGradientMapCreateRequest;
import moe.tochi.osbtk.model.ImageGradientMapRequest;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.ImageOutline;
import moe.tochi.osbtk.model.ImageOutlineCreateRequest;
import moe.tochi.osbtk.model.ImageOutlineRequest;
import moe.tochi.osbtk.model.ImagePattern;
import moe.tochi.osbtk.model.ImagePatternCreateRequest;
import moe.tochi.osbtk.model.ImagePatternKind;
import moe.tochi.osbtk.model.ImagePatternRequest;
import moe.tochi.osbtk.model.ImageProcessRequest;
import moe.tochi.osbtk.model.ImageResizeRequest;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.client.ImageAdjustOptions;
import moe.tochi.osbtk.client.ImageBevelCreateOptions;
import moe.tochi.osbtk.client.ImageBevelOptions;
import moe.tochi.osbtk.client.ImageColorCreateOptions;
import moe.tochi.osbtk.client.ImageDropShadowCreateOptions;
import moe.tochi.osbtk.client.ImageDropShadowOptions;
import moe.tochi.osbtk.client.ImageFilterOptions;
import moe.tochi.osbtk.client.ImageGlowCreateOptions;
import moe.tochi.osbtk.client.ImageGlowOptions;
import moe.tochi.osbtk.client.ImageGradientMapCreateOptions;
import moe.tochi.osbtk.client.ImageGradientMapOptions;
import moe.tochi.osbtk.client.ImageOutlineCreateOptions;
import moe.tochi.osbtk.client.ImageOutlineOptions;
import moe.tochi.osbtk.client.ImagePatternCreateOptions;
import moe.tochi.osbtk.client.ImagePatternOptions;
import moe.tochi.osbtk.client.ImageProcessOptions;
import moe.tochi.osbtk.client.ImageResizeOptions;
import moe.tochi.osbtk.client.PathOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Image` base client.
 */
public abstract class Image {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Bevel an image's alpha edges and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param strength The bevel strength in `0..=255`.
     * @param highlight The highlight colour (lit from the top-left).
     * @param shadow The shadow colour (away from the light).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo bevel(String path, String output, Integer strength, ImageColor highlight, ImageColor shadow) throws ApiException {
        return bevel(ImageBevelOptions.builder().path(path).output(output).strength(strength).highlight(highlight).shadow(shadow).build());
    }

    /**
     * Bevel an image's alpha edges and write the result.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo bevel(ImageBevelOptions options) throws ApiException {
        return new ImageAPI(configuration()).bevel(new ImageBevelRequest()
            .highlight(options.highlight)
            .output(options.output)
            .path(options.path)
            .shadow(options.shadow)
            .strength(options.strength));
    }

    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo blur(String path, String output, Double amount) throws ApiException {
        return blur(ImageAdjustOptions.builder().path(path).output(output).amount(amount).build());
    }

    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo blur(ImageAdjustOptions options) throws ApiException {
        return new ImageAPI(configuration()).blur(new ImageAdjustRequest()
            .amount(options.amount)
            .output(options.output)
            .path(options.path));
    }

    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo brightness(String path, String output, Double amount) throws ApiException {
        return brightness(ImageAdjustOptions.builder().path(path).output(output).amount(amount).build());
    }

    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo brightness(ImageAdjustOptions options) throws ApiException {
        return new ImageAPI(configuration()).brightness(new ImageAdjustRequest()
            .amount(options.amount)
            .output(options.output)
            .path(options.path));
    }

    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo contrast(String path, String output, Double amount) throws ApiException {
        return contrast(ImageAdjustOptions.builder().path(path).output(output).amount(amount).build());
    }

    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo contrast(ImageAdjustOptions options) throws ApiException {
        return new ImageAPI(configuration()).contrast(new ImageAdjustRequest()
            .amount(options.amount)
            .output(options.output)
            .path(options.path));
    }

    /**
     * Create a reusable bevel effect.
     *
     * @param strength The bevel strength in `0..=255`.
     * @param highlight The highlight colour (lit from the top-left).
     * @param shadow The shadow colour (away from the light).
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageBevel createBevel(Integer strength, ImageColor highlight, ImageColor shadow) throws ApiException {
        return createBevel(ImageBevelCreateOptions.builder().strength(strength).highlight(highlight).shadow(shadow).build());
    }

    /**
     * Create a reusable bevel effect.
     *
     * @param options A request to create a bevel effect.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageBevel createBevel(ImageBevelCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createBevel(new ImageBevelCreateRequest()
            .highlight(options.highlight)
            .shadow(options.shadow)
            .strength(options.strength));
    }

    /**
     * Create an 8-bit RGBA image color.
     *
     * @param r The red channel.
     * @param g The green channel.
     * @param b The blue channel.
     * @param a The alpha channel.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageColor createColor(Integer r, Integer g, Integer b, Integer a) throws ApiException {
        return createColor(ImageColorCreateOptions.builder().r(r).g(g).b(b).a(a).build());
    }

    /**
     * Create an 8-bit RGBA image color.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageColor createColor(ImageColorCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createColor(new ImageColorCreateRequest()
            .a(options.a)
            .b(options.b)
            .g(options.g)
            .r(options.r));
    }

    /**
     * Create a reusable drop-shadow effect.
     *
     * @param offsetX The horizontal offset in pixels.
     * @param offsetY The vertical offset in pixels.
     * @param blur The Gaussian blur radius.
     * @param color The shadow colour.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageDropShadow createDropShadow(Integer offsetX, Integer offsetY, Integer blur, ImageColor color) throws ApiException {
        return createDropShadow(ImageDropShadowCreateOptions.builder().offsetX(offsetX).offsetY(offsetY).blur(blur).color(color).build());
    }

    /**
     * Create a reusable drop-shadow effect.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageDropShadow createDropShadow(ImageDropShadowCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createDropShadow(new ImageDropShadowCreateRequest()
            .blur(options.blur)
            .color(options.color)
            .offsetX(options.offsetX)
            .offsetY(options.offsetY));
    }

    /**
     * Create a reusable glow effect.
     *
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageGlow createGlow(Integer radius, ImageColor color) throws ApiException {
        return createGlow(ImageGlowCreateOptions.builder().radius(radius).color(color).build());
    }

    /**
     * Create a reusable glow effect.
     *
     * @param options A request to create a glow effect.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageGlow createGlow(ImageGlowCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createGlow(new ImageGlowCreateRequest()
            .color(options.color)
            .radius(options.radius));
    }

    /**
     * Create a reusable gradient-map effect.
     *
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageGradientMap createGradientMap(ImageColor black, ImageColor white) throws ApiException {
        return createGradientMap(ImageGradientMapCreateOptions.builder().black(black).white(white).build());
    }

    /**
     * Create a reusable gradient-map effect.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageGradientMap createGradientMap(ImageGradientMapCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createGradientMap(new ImageGradientMapCreateRequest()
            .black(options.black)
            .white(options.white));
    }

    /**
     * Create a reusable outline effect.
     *
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageOutline createOutline(Integer width, ImageColor color) throws ApiException {
        return createOutline(ImageOutlineCreateOptions.builder().width(width).color(color).build());
    }

    /**
     * Create a reusable outline effect.
     *
     * @param options A request to create an outline effect.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImageOutline createOutline(ImageOutlineCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createOutline(new ImageOutlineCreateRequest()
            .color(options.color)
            .width(options.width));
    }

    /**
     * Create a reusable pattern effect.
     *
     * @param kind The pattern kind.
     * @param size The cell size in pixels.
     * @param color The pattern colour.
     * @param opacity The pattern opacity in `0.0..=1.0`.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImagePattern createPattern(ImagePatternKind kind, Integer size, ImageColor color, Double opacity) throws ApiException {
        return createPattern(ImagePatternCreateOptions.builder().kind(kind).size(size).color(color).opacity(opacity).build());
    }

    /**
     * Create a reusable pattern effect.
     *
     * @param options A request to create a pattern effect.
     *
     * @return The effect value, reusable in image and text options
     */
    public static moe.tochi.osbtk.model.ImagePattern createPattern(ImagePatternCreateOptions options) throws ApiException {
        return new ImageAPI(configuration()).createPattern(new ImagePatternCreateRequest()
            .color(options.color)
            .kind(options.kind)
            .opacity(options.opacity)
            .size(options.size));
    }

    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param offsetX The horizontal offset in pixels.
     * @param offsetY The vertical offset in pixels.
     * @param blur The Gaussian blur radius.
     * @param color The shadow colour.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo dropShadow(String path, String output, Integer offsetX, Integer offsetY, Integer blur, ImageColor color) throws ApiException {
        return dropShadow(ImageDropShadowOptions.builder().path(path).output(output).offsetX(offsetX).offsetY(offsetY).blur(blur).color(color).build());
    }

    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo dropShadow(ImageDropShadowOptions options) throws ApiException {
        return new ImageAPI(configuration()).dropShadow(new ImageDropShadowRequest()
            .blur(options.blur)
            .color(options.color)
            .offsetX(options.offsetX)
            .offsetY(options.offsetY)
            .output(options.output)
            .path(options.path));
    }

    /**
     * Draw a glow behind an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo glow(String path, String output, Integer radius, ImageColor color) throws ApiException {
        return glow(ImageGlowOptions.builder().path(path).output(output).radius(radius).color(color).build());
    }

    /**
     * Draw a glow behind an image and write the result.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo glow(ImageGlowOptions options) throws ApiException {
        return new ImageAPI(configuration()).glow(new ImageGlowRequest()
            .color(options.color)
            .output(options.output)
            .path(options.path)
            .radius(options.radius));
    }

    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo gradientMap(String path, String output, ImageColor black, ImageColor white) throws ApiException {
        return gradientMap(ImageGradientMapOptions.builder().path(path).output(output).black(black).white(white).build());
    }

    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo gradientMap(ImageGradientMapOptions options) throws ApiException {
        return new ImageAPI(configuration()).gradientMap(new ImageGradientMapRequest()
            .black(options.black)
            .output(options.output)
            .path(options.path)
            .white(options.white));
    }

    /**
     * Convert an image to grayscale and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo grayscale(String path, String output) throws ApiException {
        return grayscale(ImageFilterOptions.builder().path(path).output(output).build());
    }

    /**
     * Convert an image to grayscale and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo grayscale(ImageFilterOptions options) throws ApiException {
        return new ImageAPI(configuration()).grayscale(new ImageFilterRequest()
            .output(options.output)
            .path(options.path));
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param path The input file path.
     *
     * @return The image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo info(String path) throws ApiException {
        return info(PathOptions.builder().path(path).build());
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @return The image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo info(PathOptions options) throws ApiException {
        return new ImageAPI(configuration()).info(new PathRequest()
            .path(options.path));
    }

    /**
     * Invert an image's colors and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo invert(String path, String output) throws ApiException {
        return invert(ImageFilterOptions.builder().path(path).output(output).build());
    }

    /**
     * Invert an image's colors and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo invert(ImageFilterOptions options) throws ApiException {
        return new ImageAPI(configuration()).invert(new ImageFilterRequest()
            .output(options.output)
            .path(options.path));
    }

    /**
     * Draw an outline behind an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo outline(String path, String output, Integer width, ImageColor color) throws ApiException {
        return outline(ImageOutlineOptions.builder().path(path).output(output).width(width).color(color).build());
    }

    /**
     * Draw an outline behind an image and write the result.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo outline(ImageOutlineOptions options) throws ApiException {
        return new ImageAPI(configuration()).outline(new ImageOutlineRequest()
            .color(options.color)
            .output(options.output)
            .path(options.path)
            .width(options.width));
    }

    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param kind The pattern kind.
     * @param size The cell size in pixels.
     * @param color The pattern colour.
     * @param opacity The pattern opacity in `0.0..=1.0`.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo pattern(String path, String output, ImagePatternKind kind, Integer size, ImageColor color, Double opacity) throws ApiException {
        return pattern(ImagePatternOptions.builder().path(path).output(output).kind(kind).size(size).color(color).opacity(opacity).build());
    }

    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo pattern(ImagePatternOptions options) throws ApiException {
        return new ImageAPI(configuration()).pattern(new ImagePatternRequest()
            .color(options.color)
            .kind(options.kind)
            .opacity(options.opacity)
            .output(options.output)
            .path(options.path)
            .size(options.size));
    }

    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo pixelate(String path, String output, Double amount) throws ApiException {
        return pixelate(ImageAdjustOptions.builder().path(path).output(output).amount(amount).build());
    }

    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo pixelate(ImageAdjustOptions options) throws ApiException {
        return new ImageAPI(configuration()).pixelate(new ImageAdjustRequest()
            .amount(options.amount)
            .output(options.output)
            .path(options.path));
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param path The input file path.
     * @param output The output file path (its extension selects the format).
     * @param options The processing options.
     *
     * @return The processed image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo process(String path, String output, ImageOptions options) throws ApiException {
        return process(ImageProcessOptions.builder().path(path).output(output).options(options).build());
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @return The processed image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo process(ImageProcessOptions options) throws ApiException {
        return new ImageAPI(configuration()).process(new ImageProcessRequest()
            .options(options.options)
            .output(options.output)
            .path(options.path));
    }

    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo resize(String path, String output) throws ApiException {
        return resize(ImageResizeOptions.builder().path(path).output(output).build());
    }

    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo resize(String path, String output, Integer width) throws ApiException {
        return resize(ImageResizeOptions.builder().path(path).output(output).width(width).build());
    }

    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     * @param height The target height in pixels.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo resize(String path, String output, Integer width, Integer height) throws ApiException {
        return resize(ImageResizeOptions.builder().path(path).output(output).width(width).height(height).build());
    }

    /**
     * Resize an image and write the result.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo resize(ImageResizeOptions options) throws ApiException {
        return new ImageAPI(configuration()).resize(new ImageResizeRequest()
            .height(options.height)
            .output(options.output)
            .path(options.path)
            .width(options.width));
    }

    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo sharpen(String path, String output, Double amount) throws ApiException {
        return sharpen(ImageAdjustOptions.builder().path(path).output(output).amount(amount).build());
    }

    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @return The written image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo sharpen(ImageAdjustOptions options) throws ApiException {
        return new ImageAPI(configuration()).sharpen(new ImageAdjustRequest()
            .amount(options.amount)
            .output(options.output)
            .path(options.path));
    }
}
