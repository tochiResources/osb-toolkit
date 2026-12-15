package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ParsingAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.ExportOsuRequest;
import moe.tochi.osbtk.model.ExportOsuResult;
import moe.tochi.osbtk.model.OszExportRequest;
import moe.tochi.osbtk.model.OszImportRequest;
import moe.tochi.osbtk.model.OszManifest;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.SimplifyRequest;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.ExportOsuOptions;
import moe.tochi.osbtk.client.OszExportOptions;
import moe.tochi.osbtk.client.OszImportOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.SimplifyOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import java.util.List;

/**
 * The stateless OsbClient `Parsing` base client.
 */
public class Parsing {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Parsing` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static ParsingAPI api() {
        return new ParsingAPI(configuration());
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param beatmap The beatmap to serialize.
     *
     * @return The serialized .osu text
     */
    public static moe.tochi.osbtk.model.ExportOsuResult exportOsu(Beatmap beatmap) throws ApiException {
        return exportOsu(ExportOsuOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @return The serialized .osu text
     */
    public static moe.tochi.osbtk.model.ExportOsuResult exportOsu(ExportOsuOptions options) throws ApiException {
        return api().exportOsu(new ExportOsuRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param files The files to pack (they are stored under their base names).
     * @param output The output `.osz` path.
     *
     * @return The written archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest exportOsz(List<String> files, String output) throws ApiException {
        return exportOsz(OszExportOptions.builder().files(files).output(output).build());
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @return The written archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest exportOsz(OszExportOptions options) throws ApiException {
        return api().exportOsz(new OszExportRequest()
            .files(options.files)
            .output(options.output));
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param outputDir The directory to extract into.
     * @param path The `.osz` path.
     *
     * @return The extracted archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest importOsz(String outputDir, String path) throws ApiException {
        return importOsz(OszImportOptions.builder().outputDir(outputDir).path(path).build());
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @return The extracted archive manifest
     */
    public static moe.tochi.osbtk.model.OszManifest importOsz(OszImportOptions options) throws ApiException {
        return api().importOsz(new OszImportRequest()
            .outputDir(options.outputDir)
            .path(options.path));
    }

    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param text The text payload.
     *
     * @return The storyboard summary
     */
    public static moe.tochi.osbtk.model.ParseOsbResult parseOsb(String text) throws ApiException {
        return parseOsb(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The storyboard summary
     */
    public static moe.tochi.osbtk.model.ParseOsbResult parseOsb(TextRequestOptions options) throws ApiException {
        return api().parseOsb(new TextRequest()
            .text(options.text));
    }

    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param text The text payload.
     *
     * @return The parsed beatmap
     */
    public static moe.tochi.osbtk.model.Beatmap parseOsu(String text) throws ApiException {
        return parseOsu(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The parsed beatmap
     */
    public static moe.tochi.osbtk.model.Beatmap parseOsu(TextRequestOptions options) throws ApiException {
        return api().parseOsu(new TextRequest()
            .text(options.text));
    }

    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param path The input file path.
     *
     * @return The parsed beatmap
     */
    public static moe.tochi.osbtk.model.Beatmap parseOsuFile(String path) throws ApiException {
        return parseOsuFile(PathOptions.builder().path(path).build());
    }

    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @return The parsed beatmap
     */
    public static moe.tochi.osbtk.model.Beatmap parseOsuFile(PathOptions options) throws ApiException {
        return api().parseOsuFile(new PathRequest()
            .path(options.path));
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @return The simplified polyline
     */
    public static moe.tochi.osbtk.model.PointListResult simplify(List<Vector2> points, Double tolerance) throws ApiException {
        return simplify(SimplifyOptions.builder().points(points).tolerance(tolerance).build());
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @return The simplified polyline
     */
    public static moe.tochi.osbtk.model.PointListResult simplify(SimplifyOptions options) throws ApiException {
        return api().simplify(new SimplifyRequest()
            .points(options.points)
            .tolerance(options.tolerance));
    }
}
