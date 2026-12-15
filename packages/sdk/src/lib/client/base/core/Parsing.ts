import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { ParsingAPI } from '../../../api/ParsingAPI';
import type { Beatmap } from '../../../models/Beatmap';
import type { ExportOsuResult } from '../../../models/ExportOsuResult';
import type { OszManifest } from '../../../models/OszManifest';
import type { ParseOsbResult } from '../../../models/ParseOsbResult';
import type { PointListResult } from '../../../models/PointListResult';
import type { Vector2 } from '../../../models/Vector2';
import type { ExportOsuOptions, OszExportOptions, OszImportOptions, PathOptions, SimplifyOptions, TextOptions } from '../../options';
import { isExportOsuOptions, isOszExportOptions, isOszImportOptions, isPathOptions, isSimplifyOptions, isTextOptions } from '../../options';

/**
 * The abstract osbClient `Parsing` base client.
 */
export abstract class Parsing implements Disposable {
    /** Creates a new `Parsing` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: ParsingAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param beatmap The beatmap to serialize.
     *
     * @returns The serialized .osu text
     */
    async exportOsu(beatmap: Beatmap): Promise<ExportOsuResult>;
    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    async exportOsu(options: ExportOsuOptions): Promise<ExportOsuResult>;
    /**
     * Serialize a beatmap model back to .osu text.
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    async exportOsu(optionsOrBeatmap?: ExportOsuOptions | Beatmap): Promise<ExportOsuResult> {
        const options: ExportOsuOptions = isExportOsuOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as ExportOsuOptions);
        return this.api.exportOsu(options);
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param files The files to pack (they are stored under their base names).
     * @param output The output `.osz` path.
     *
     * @returns The written archive manifest
     */
    async exportOsz(files: string[], output: string): Promise<OszManifest>;
    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    async exportOsz(options: OszExportOptions): Promise<OszManifest>;
    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    async exportOsz(optionsOrFiles?: OszExportOptions | string[], output?: string): Promise<OszManifest> {
        const options: OszExportOptions = isOszExportOptions(optionsOrFiles)
            ? optionsOrFiles
            : ({ files: optionsOrFiles, output: output } as OszExportOptions);
        return this.api.exportOsz(options);
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param outputDir The directory to extract into.
     * @param path The `.osz` path.
     *
     * @returns The extracted archive manifest
     */
    async importOsz(outputDir: string, path: string): Promise<OszManifest>;
    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    async importOsz(options: OszImportOptions): Promise<OszManifest>;
    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    async importOsz(optionsOrOutputDir?: OszImportOptions | string, path?: string): Promise<OszManifest> {
        const options: OszImportOptions = isOszImportOptions(optionsOrOutputDir)
            ? optionsOrOutputDir
            : ({ outputDir: optionsOrOutputDir, path: path } as OszImportOptions);
        return this.api.importOsz(options);
    }

    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    async parseOsb(text: string): Promise<ParseOsbResult>;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    async parseOsb(options: TextOptions): Promise<ParseOsbResult>;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    async parseOsb(optionsOrText?: TextOptions | string): Promise<ParseOsbResult> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.parseOsb(options);
    }

    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    async parseOsu(text: string): Promise<Beatmap>;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    async parseOsu(options: TextOptions): Promise<Beatmap>;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    async parseOsu(optionsOrText?: TextOptions | string): Promise<Beatmap> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.parseOsu(options);
    }

    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param path The input file path.
     *
     * @returns The parsed beatmap
     */
    async parseOsuFile(path: string): Promise<Beatmap>;
    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    async parseOsuFile(options: PathOptions): Promise<Beatmap>;
    /**
     * Parse a .osu beatmap file into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    async parseOsuFile(optionsOrPath?: PathOptions | string): Promise<Beatmap> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.parseOsuFile(options);
    }

    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @returns The simplified polyline
     */
    async simplify(points: Vector2[], tolerance: number): Promise<PointListResult>;
    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    async simplify(options: SimplifyOptions): Promise<PointListResult>;
    /**
     * Simplify a polyline with Douglas-Peucker tolerance.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    async simplify(optionsOrPoints?: SimplifyOptions | Vector2[], tolerance?: number): Promise<PointListResult> {
        const options: SimplifyOptions = isSimplifyOptions(optionsOrPoints)
            ? optionsOrPoints
            : ({ points: optionsOrPoints, tolerance: tolerance } as SimplifyOptions);
        return this.api.simplify(options);
    }
}
