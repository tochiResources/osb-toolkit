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
import java.util.Map;

/**
 * The abstract stateless OsbClient `ImageGen` base client.
 */
public abstract class ImageGen {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param paths The frame image paths.
     * @param output The atlas output path.
     * @param maxWidth The maximum atlas width in pixels.
     *
     * @return The packed atlas
     */
    public static moe.tochi.osbtk.model.AtlasResult packAtlas(List<String> paths, String output, Integer maxWidth) throws ApiException {
        return packAtlas(AtlasOptions.builder().paths(paths).output(output).maxWidth(maxWidth).build());
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param paths The frame image paths.
     * @param output The atlas output path.
     * @param maxWidth The maximum atlas width in pixels.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The packed atlas
     */
    public static moe.tochi.osbtk.model.AtlasResult packAtlas(List<String> paths, String output, Integer maxWidth, AtlasOptions.Builder options) throws ApiException {
        return packAtlas(options.paths(paths).output(output).maxWidth(maxWidth).build());
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param options A sprite-atlas packing request.
     *
     * @return The packed atlas
     */
    public static moe.tochi.osbtk.model.AtlasResult packAtlas(AtlasOptions options) throws ApiException {
        return new ImageGenAPI(configuration()).packAtlas(new AtlasRequest()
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The rendered image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo renderShapes(Integer width, Integer height, List<Shape> shapes, String output, RgbaColor background, RenderShapesOptions.Builder options) throws ApiException {
        return renderShapes(options.width(width).height(height).shapes(shapes).output(output).background(background).build());
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @return The rendered image's metadata
     */
    public static moe.tochi.osbtk.model.ImageInfo renderShapes(RenderShapesOptions options) throws ApiException {
        return new ImageGenAPI(configuration()).renderShapes(new RenderShapesRequest()
            .background(options.background)
            .height(options.height)
            .output(options.output)
            .shapes(options.shapes)
            .supersample(options.supersample)
            .width(options.width));
    }
}
