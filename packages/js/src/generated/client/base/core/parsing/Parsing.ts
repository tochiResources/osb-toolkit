import type { Configuration } from '../../../../runtime';
import { ParsingAPI } from '../../../../api/parsing/ParsingAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { ExportOsuResult } from '../../../../models/api/parsing/ExportOsuResult';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { ObjParseOptions } from '../../../../models/parsing/ObjParseOptions';
import type { OszManifest } from '../../../../models/beatmap/OszManifest';
import type { ParseOsbResult } from '../../../../models/api/parsing/ParseOsbResult';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { ExportOsuOptions, OszExportOptions, OszImportOptions, ParseBytesOptions, ParseObjOptions, PathOptions, SimplifyOptions, TextRequestOptions } from '../../../options';
import { isExportOsuOptions, isOszExportOptions, isOszImportOptions, isParseBytesOptions, isParseObjOptions, isPathOptions, isSimplifyOptions, isTextRequestOptions } from '../../../options';

/**
 * The stateless osbClient `Parsing` base client.
 */
export abstract class Parsing {
    /** The stateless native bridge configuration resolved by the `Parsing` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Parsing` must be bound to a stateless native bridge.');
    }

    /** The generated `Parsing` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Parsing` must be bound to a stateless native bridge.');
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param beatmap The beatmap to serialize.
     *
     * @returns The serialized .osu text
     */
    static async exportOsu(beatmap: Beatmap): Promise<ExportOsuResult>;
    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    static async exportOsu(options: ExportOsuOptions): Promise<ExportOsuResult>;
    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    static async exportOsu(optionsOrBeatmap?: ExportOsuOptions | Beatmap): Promise<ExportOsuResult> {
        const options: ExportOsuOptions = isExportOsuOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as ExportOsuOptions);
        return new ParsingAPI(this.configuration).exportOsu(options);
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param files The files to pack (they are stored under their base names).
     * @param output The output `.osz` path.
     *
     * @returns The written archive manifest
     */
    static async exportOsz(files: string[], output: string): Promise<OszManifest>;
    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    static async exportOsz(options: OszExportOptions): Promise<OszManifest>;
    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    static async exportOsz(optionsOrFiles?: OszExportOptions | string[], output?: string): Promise<OszManifest> {
        const options: OszExportOptions = isOszExportOptions(optionsOrFiles)
            ? optionsOrFiles
            : ({ files: optionsOrFiles, output: output } as OszExportOptions);
        return new ParsingAPI(this.configuration).exportOsz(options);
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param outputDir The directory to extract into.
     * @param path The `.osz` path.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(outputDir: string, path: string): Promise<OszManifest>;
    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(options: OszImportOptions): Promise<OszManifest>;
    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(optionsOrOutputDir?: OszImportOptions | string, path?: string): Promise<OszManifest> {
        const options: OszImportOptions = isOszImportOptions(optionsOrOutputDir)
            ? optionsOrOutputDir
            : ({ outputDir: optionsOrOutputDir, path: path } as OszImportOptions);
        return new ParsingAPI(this.configuration).importOsz(options);
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(bytes: number[]): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(bytes: number[], parseOptions: ObjParseOptions): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(options: ParseBytesOptions): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(optionsOrBytes?: ParseBytesOptions | number[], parseOptions?: ObjParseOptions): Promise<Node3d> {
        const options: ParseBytesOptions = isParseBytesOptions(optionsOrBytes)
            ? optionsOrBytes
            : ({ bytes: optionsOrBytes, parseOptions: parseOptions } as ParseBytesOptions);
        return new ParsingAPI(this.configuration).parseGltf(options);
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(text: string): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(text: string, parseOptions: ObjParseOptions): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(options: ParseObjOptions): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(optionsOrText?: ParseObjOptions | string, parseOptions?: ObjParseOptions): Promise<Node3d> {
        const options: ParseObjOptions = isParseObjOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText, parseOptions: parseOptions } as ParseObjOptions);
        return new ParsingAPI(this.configuration).parseObj(options);
    }

    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    static async parseOsb(text: string): Promise<ParseOsbResult>;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static async parseOsb(options: TextRequestOptions): Promise<ParseOsbResult>;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static async parseOsb(optionsOrText?: TextRequestOptions | string): Promise<ParseOsbResult> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
        return new ParsingAPI(this.configuration).parseOsb(options);
    }

    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    static async parseOsu(text: string): Promise<Beatmap>;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static async parseOsu(options: TextRequestOptions): Promise<Beatmap>;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static async parseOsu(optionsOrText?: TextRequestOptions | string): Promise<Beatmap> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
        return new ParsingAPI(this.configuration).parseOsu(options);
    }

    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param path The input file path.
     *
     * @returns The parsed beatmap
     */
    static async parseOsuFile(path: string): Promise<Beatmap>;
    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    static async parseOsuFile(options: PathOptions): Promise<Beatmap>;
    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    static async parseOsuFile(optionsOrPath?: PathOptions | string): Promise<Beatmap> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return new ParsingAPI(this.configuration).parseOsuFile(options);
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(bytes: number[]): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(bytes: number[], parseOptions: ObjParseOptions): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(options: ParseBytesOptions): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(optionsOrBytes?: ParseBytesOptions | number[], parseOptions?: ObjParseOptions): Promise<Node3d> {
        const options: ParseBytesOptions = isParseBytesOptions(optionsOrBytes)
            ? optionsOrBytes
            : ({ bytes: optionsOrBytes, parseOptions: parseOptions } as ParseBytesOptions);
        return new ParsingAPI(this.configuration).parseStl(options);
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @returns The simplified polyline
     */
    static async simplify(points: Vector2[], tolerance: number): Promise<PointListResult>;
    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    static async simplify(options: SimplifyOptions): Promise<PointListResult>;
    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    static async simplify(optionsOrPoints?: SimplifyOptions | Vector2[], tolerance?: number): Promise<PointListResult> {
        const options: SimplifyOptions = isSimplifyOptions(optionsOrPoints)
            ? optionsOrPoints
            : ({ points: optionsOrPoints, tolerance: tolerance } as SimplifyOptions);
        return new ParsingAPI(this.configuration).simplify(options);
    }
}
