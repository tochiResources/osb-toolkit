package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.ParsingAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.SimplifyRequest;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SimplifyOptions;
import moe.tochi.osbtk.client.TextOptions;
import java.util.List;

/**
 * The clean `Parsing` client.
 */
public final class Parsing {
    private final ParsingAPI api;

    public Parsing(ParsingAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Parsing;
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @return The storyboard summary
     */
    public ParseOsbResult parseOsb(String text) throws ApiException {
        return parseOsb(TextOptions.builder().text(text).build());
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The storyboard summary
     */
    public ParseOsbResult parseOsb(TextOptions options) throws ApiException {
        return api.parseOsb(new TextRequest()
            .text(options.text));
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @return The parsed beatmap
     */
    public Beatmap parseOsu(String text) throws ApiException {
        return parseOsu(TextOptions.builder().text(text).build());
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The parsed beatmap
     */
    public Beatmap parseOsu(TextOptions options) throws ApiException {
        return api.parseOsu(new TextRequest()
            .text(options.text));
    }

    /**
     * A Douglas-Peucker simplification request.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @return The simplified polyline
     */
    public PointListResult simplify(List<Vector2> points, Double tolerance) throws ApiException {
        return simplify(SimplifyOptions.builder().points(points).tolerance(tolerance).build());
    }

    /**
     * A Douglas-Peucker simplification request.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @return The simplified polyline
     */
    public PointListResult simplify(SimplifyOptions options) throws ApiException {
        return api.simplify(new SimplifyRequest()
            .points(options.points)
            .tolerance(options.tolerance));
    }
}
