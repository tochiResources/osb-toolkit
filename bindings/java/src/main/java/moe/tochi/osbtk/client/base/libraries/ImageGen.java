package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImageGenAPI;
import moe.tochi.osbtk.model.AtlasRequest;
import moe.tochi.osbtk.model.AtlasResult;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.RenderShapesRequest;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.client.AtlasOptions;
import moe.tochi.osbtk.client.RenderShapesOptions;
import java.util.List;

/**
 * The stateless OsbClient `ImageGen` base client.
 */
public class ImageGen {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `ImageGen` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static ImageGenAPI api() {
        return new ImageGenAPI(configuration());
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param maxWidth The maximum atlas width in pixels.
     * @param output The atlas output path.
     * @param paths The frame image paths.
     *
     * @return The packed atlas
     */
    public static moe.tochi.osbtk.model.AtlasResult packAtlas(Integer maxWidth, String output, List<String> paths) throws ApiException {
        return packAtlas(AtlasOptions.builder().maxWidth(maxWidth).output(output).paths(paths).build());
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param maxWidth The maximum atlas width in pixels.
     * @param output The atlas output path.
     * @param paths The frame image paths.
     * @param padding The padding between frames in pixels (default `0`).
     *
     * @return The packed atlas
     */
    public static moe.tochi.osbtk.model.AtlasResult packAtlas(Integer maxWidth, String output, List<String> paths, Integer padding) throws ApiException {
        return packAtlas(AtlasOptions.builder().maxWidth(maxWidth).output(output).paths(paths).padding(padding).build());
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param options A sprite-atlas packing request.
     *
     * @return The packed atlas
     */
    public static moe.tochi.osbtk.model.AtlasResult packAtlas(AtlasOptions options) throws ApiException {
        return api().packAtlas(new AtlasRequest()
            .maxWidth(options.maxWidth)
            .output(options.output)
            .padding(options.padding)
            .paths(options.paths));
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     *
     * @return The rendered image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo renderShapes(Integer width, Integer height, List<Shape> shapes, String output) throws ApiException {
        return renderShapes(RenderShapesOptions.builder().width(width).height(height).shapes(shapes).output(output).build());
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The background colour (default transparent).
     *
     * @return The rendered image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo renderShapes(Integer width, Integer height, List<Shape> shapes, String output, RgbaColor background) throws ApiException {
        return renderShapes(RenderShapesOptions.builder().width(width).height(height).shapes(shapes).output(output).background(background).build());
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The background colour (default transparent).
     * @param supersample Render at `n`x and downsample for anti-aliasing (default `1`).
     *
     * @return The rendered image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo renderShapes(Integer width, Integer height, List<Shape> shapes, String output, RgbaColor background, Integer supersample) throws ApiException {
        return renderShapes(RenderShapesOptions.builder().width(width).height(height).shapes(shapes).output(output).background(background).supersample(supersample).build());
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @return The rendered image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo renderShapes(RenderShapesOptions options) throws ApiException {
        return api().renderShapes(new RenderShapesRequest()
            .background(options.background)
            .height(options.height)
            .output(options.output)
            .shapes(options.shapes)
            .supersample(options.supersample)
            .width(options.width));
    }
}
