package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ParsingAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.ObjParseOptions;
import moe.tochi.osbtk.model.ParseBytesRequest;
import moe.tochi.osbtk.model.ParseObjRequest;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.ParseStoryboardRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.client.ParseBytesOptions;
import moe.tochi.osbtk.client.ParseObjOptions;
import moe.tochi.osbtk.client.ParseStoryboardOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Parsing` base client.
 */
public abstract class Parsing {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseGltf(List<Integer> bytes) throws ApiException {
        return parseGltf(ParseBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseGltf(List<Integer> bytes, ParseBytesOptions.Builder options) throws ApiException {
        return parseGltf(options.bytes(bytes).build());
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseGltf(ParseBytesOptions options) throws ApiException {
        return new ParsingAPI(configuration()).parseGltf(new ParseBytesRequest()
            .bytes(options.bytes)
            .parseOptions(options.parseOptions));
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseObj(String text) throws ApiException {
        return parseObj(ParseObjOptions.builder().text(text).build());
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseObj(String text, ParseObjOptions.Builder options) throws ApiException {
        return parseObj(options.text(text).build());
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseObj(ParseObjOptions options) throws ApiException {
        return new ParsingAPI(configuration()).parseObj(new ParseObjRequest()
            .parseOptions(options.parseOptions)
            .text(options.text));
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
        return new ParsingAPI(configuration()).parseOsb(new TextRequest()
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
        return new ParsingAPI(configuration()).parseOsu(new TextRequest()
            .text(options.text));
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseStl(List<Integer> bytes) throws ApiException {
        return parseStl(ParseBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseStl(List<Integer> bytes, ParseBytesOptions.Builder options) throws ApiException {
        return parseStl(options.bytes(bytes).build());
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @return The parsed mesh node
     */
    public static moe.tochi.osbtk.model.Node3d parseStl(ParseBytesOptions options) throws ApiException {
        return new ParsingAPI(configuration()).parseStl(new ParseBytesRequest()
            .bytes(options.bytes)
            .parseOptions(options.parseOptions));
    }

    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param text The `.osb` or `.osu [Events]` text payload.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard parseStoryboard(String text) throws ApiException {
        return parseStoryboard(ParseStoryboardOptions.builder().text(text).build());
    }

    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param text The `.osb` or `.osu [Events]` text payload.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard parseStoryboard(String text, ParseStoryboardOptions.Builder options) throws ApiException {
        return parseStoryboard(options.text(text).build());
    }

    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param options A request parsing storyboard text into the storyboard model.
     *
     * @return The parsed storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard parseStoryboard(ParseStoryboardOptions options) throws ApiException {
        return new ParsingAPI(configuration()).parseStoryboard(new ParseStoryboardRequest()
            .detectLoops(options.detectLoops)
            .text(options.text));
    }
}
