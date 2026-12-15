import { ParsingAPI } from '../../api/ParsingAPI';
import type { Beatmap } from '../../models/Beatmap';
import type { ExportOsuResult } from '../../models/ExportOsuResult';
import type { OszManifest } from '../../models/OszManifest';
import type { ParseOsbResult } from '../../models/ParseOsbResult';
import type { PointListResult } from '../../models/PointListResult';
import type { Vector2 } from '../../models/Vector2';
import type { ExportOsuOptions, OszExportOptions, OszImportOptions, PathOptions, SimplifyOptions, TextOptions } from '../options';
import { isExportOsuOptions, isOszExportOptions, isOszImportOptions, isPathOptions, isSimplifyOptions, isTextOptions } from '../options';

/**
 * The osbClient `Parsing` client.
 */
export class Parsing {
    /**
     * Creates a new `Parsing` client.
     */
    constructor(private readonly api: ParsingAPI) {}

    /**
     * Returns whether `value` is a `Parsing` instance.
     */
    static instanceOf(value: unknown): value is Parsing {
        return value instanceof Parsing;
    }

    /**
     * The serialized .osu text
     *
     * @param beatmap The beatmap to serialize.
     *
     * @returns The serialized .osu text
     */
    async exportOsu(beatmap: Beatmap): Promise<ExportOsuResult>;
    /**
     * The serialized .osu text
     *
     * @param options A request to export a beatmap as `.osu` text.
     *
     * @returns The serialized .osu text
     */
    async exportOsu(options: ExportOsuOptions): Promise<ExportOsuResult>;
    /**
     * The serialized .osu text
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
     * The written archive manifest
     *
     * @param files The files to pack (they are stored under their base names).
     * @param output The output `.osz` path.
     *
     * @returns The written archive manifest
     */
    async exportOsz(files: string[], output: string): Promise<OszManifest>;
    /**
     * The written archive manifest
     *
     * @param options An `.osz` export request.
     *
     * @returns The written archive manifest
     */
    async exportOsz(options: OszExportOptions): Promise<OszManifest>;
    /**
     * The written archive manifest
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
     * The extracted archive manifest
     *
     * @param outputDir The directory to extract into.
     * @param path The `.osz` path.
     *
     * @returns The extracted archive manifest
     */
    async importOsz(outputDir: string, path: string): Promise<OszManifest>;
    /**
     * The extracted archive manifest
     *
     * @param options An `.osz` import request.
     *
     * @returns The extracted archive manifest
     */
    async importOsz(options: OszImportOptions): Promise<OszManifest>;
    /**
     * The extracted archive manifest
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
     * The storyboard summary
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    async parseOsb(text: string): Promise<ParseOsbResult>;
    /**
     * The storyboard summary
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    async parseOsb(options: TextOptions): Promise<ParseOsbResult>;
    /**
     * The storyboard summary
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
     * The parsed beatmap
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    async parseOsu(text: string): Promise<Beatmap>;
    /**
     * The parsed beatmap
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    async parseOsu(options: TextOptions): Promise<Beatmap>;
    /**
     * The parsed beatmap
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
     * The parsed beatmap
     *
     * @param path The input file path.
     *
     * @returns The parsed beatmap
     */
    async parseOsuFile(path: string): Promise<Beatmap>;
    /**
     * The parsed beatmap
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    async parseOsuFile(options: PathOptions): Promise<Beatmap>;
    /**
     * The parsed beatmap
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
     * The simplified polyline
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @returns The simplified polyline
     */
    async simplify(points: Vector2[], tolerance: number): Promise<PointListResult>;
    /**
     * The simplified polyline
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    async simplify(options: SimplifyOptions): Promise<PointListResult>;
    /**
     * The simplified polyline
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
