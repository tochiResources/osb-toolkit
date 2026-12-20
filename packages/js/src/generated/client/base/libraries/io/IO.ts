import type { Configuration } from '../../../../runtime';
import { IOAPI } from '../../../../api/io/IOAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { ExportOsuResult } from '../../../../models/api/io/ExportOsuResult';
import type { IoListEntriesResult } from '../../../../models/api/io/IoListEntriesResult';
import type { IoListResult } from '../../../../models/api/io/IoListResult';
import type { IoReadResult } from '../../../../models/api/io/IoReadResult';
import type { IoStat } from '../../../../models/io/IoStat';
import type { IoWriteResult } from '../../../../models/api/io/IoWriteResult';
import type { IoWriteTextResult } from '../../../../models/api/io/IoWriteTextResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OszManifest } from '../../../../models/beatmap/OszManifest';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { ExportOsbOptions, ExportOsuOptions, ExportStoryboardOptions, InjectOsuEventsOptions, IoListEntriesOptions, IoSetModifiedOptions, IoTransferOptions, IoWriteOptions, IoWriteTextOptions, OszExportOptions, OszImportOptions, PathOptions } from '../../../options';
import { isExportOsbOptions, isExportOsuOptions, isExportStoryboardOptions, isInjectOsuEventsOptions, isIoListEntriesOptions, isIoSetModifiedOptions, isIoTransferOptions, isIoWriteOptions, isIoWriteTextOptions, isOszExportOptions, isOszImportOptions, isPathOptions } from '../../../options';

/**
 * The stateless osbClient `IO` base client.
 */
export abstract class IO {
    /** The stateless native bridge configuration resolved by the `IO` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `IO` must be bound to a stateless native bridge.');
    }

    /** The generated `IO` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `IO` must be bound to a stateless native bridge.');
    }

    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param path The input file path.
     *
     * @returns The absolute path
     */
    static async absolute(path: string): Promise<string>;
    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The absolute path
     */
    static async absolute(options: PathOptions): Promise<string>;
    /**
     * Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The absolute path
     */
    static async absolute(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`absolute: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).absolute(options)).value;
    }

    /**
     * Append bytes to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param content The bytes to write.
     *
     * @returns The bytes were appended
     */
    static async append(path: string, content: number[]): Promise<void>;
    /**
     * Append bytes to a file, creating it when missing.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @returns The bytes were appended
     */
    static async append(options: IoWriteOptions): Promise<void>;
    /**
     * Append bytes to a file, creating it when missing.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @returns The bytes were appended
     */
    static async append(...args: unknown[]): Promise<void> {
        const options: IoWriteOptions =
            args.length === 1 && isIoWriteOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteOptions)
            : (() => {
                  throw new TypeError(`append: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).append(options);
    }

    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @returns The text was appended
     */
    static async appendString(path: string, content: string): Promise<void>;
    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The text was appended
     */
    static async appendString(options: IoWriteTextOptions): Promise<void>;
    /**
     * Append UTF-8 text to a file, creating it when missing.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The text was appended
     */
    static async appendString(...args: unknown[]): Promise<void> {
        const options: IoWriteTextOptions =
            args.length === 1 && isIoWriteTextOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteTextOptions)
            : (() => {
                  throw new TypeError(`appendString: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).appendString(options);
    }

    /**
     * Copy a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was copied
     */
    static async copy(from: string, to: string): Promise<void>;
    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static async copy(options: IoTransferOptions): Promise<void>;
    /**
     * Copy a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was copied
     */
    static async copy(...args: unknown[]): Promise<void> {
        const options: IoTransferOptions =
            args.length === 1 && isIoTransferOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ from: args[0], to: args[1] } as IoTransferOptions)
            : (() => {
                  throw new TypeError(`copy: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).copy(options);
    }

    /**
     * Create a directory and any missing parents.
     *
     * @param path The input file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(path: string): Promise<void>;
    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(options: PathOptions): Promise<void>;
    /**
     * Create a directory and any missing parents.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was created
     */
    static async createDirAll(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`createDirAll: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).createDirAll(options);
    }

    /**
     * Detect the host environment the filesystem bridge is running in.
     *
     * @returns The detected host environment name
     */
    static async environment(): Promise<string> {
        return (await new IOAPI(this.configuration).environment()).value;
    }

    /**
     * Whether a path exists.
     *
     * @param path The input file path.
     *
     * @returns Whether the path exists
     */
    static async exists(path: string): Promise<boolean>;
    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static async exists(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path exists.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path exists
     */
    static async exists(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`exists: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration)._exists(options)).value;
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(text: string): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param options The remaining options (`exportSettings`).
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(text: string, options?: Omit<ExportOsbOptions, 'text'>): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(options: ExportOsbOptions): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(...args: unknown[]): Promise<string> {
        const options: ExportOsbOptions =
            args.length === 1 && isExportOsbOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as ExportOsbOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), text: args[0] } as ExportOsbOptions)
            : (() => {
                  throw new TypeError(`exportOsb: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).exportOsb(options)).value;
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
    static async exportOsu(...args: unknown[]): Promise<ExportOsuResult> {
        const options: ExportOsuOptions =
            args.length === 1 && isExportOsuOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ beatmap: args[0] } as ExportOsuOptions)
            : (() => {
                  throw new TypeError(`exportOsu: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).exportOsu(options);
    }

    /**
     * Pack the listed files into an .osz archive and return its manifest.
     *
     * @param output The output `.osz` path.
     * @param files The files to pack (they are stored under their base names).
     *
     * @returns The written archive manifest
     */
    static async exportOsz(output: string, files: string[]): Promise<OszManifest>;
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
    static async exportOsz(...args: unknown[]): Promise<OszManifest> {
        const options: OszExportOptions =
            args.length === 1 && isOszExportOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ output: args[0], files: args[1] } as OszExportOptions)
            : (() => {
                  throw new TypeError(`exportOsz: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).exportOsz(options);
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(storyboard: Storyboard): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     * @param options The remaining options (`exportSettings`).
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(storyboard: Storyboard, options?: Omit<ExportStoryboardOptions, 'storyboard'>): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(options: ExportStoryboardOptions): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(...args: unknown[]): Promise<string> {
        const options: ExportStoryboardOptions =
            args.length === 1 && isExportStoryboardOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as ExportStoryboardOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), storyboard: args[0] } as ExportStoryboardOptions)
            : (() => {
                  throw new TypeError(`exportStoryboard: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).exportStoryboard(options)).value;
    }

    /**
     * Return the size of a file in bytes.
     *
     * @param path The input file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(path: string): Promise<number>;
    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(options: PathOptions): Promise<number>;
    /**
     * Return the size of a file in bytes.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file size in bytes
     */
    static async fileSize(...args: unknown[]): Promise<number> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`fileSize: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).fileSize(options)).value;
    }

    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param path The input file path.
     *
     * @returns The parsed storyboard
     */
    static async importOsb(path: string): Promise<Storyboard>;
    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed storyboard
     */
    static async importOsb(options: PathOptions): Promise<Storyboard>;
    /**
     * Read a .osb storyboard file and parse it into the typed storyboard model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed storyboard
     */
    static async importOsb(...args: unknown[]): Promise<Storyboard> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsb: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).importOsb(options);
    }

    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param path The input file path.
     *
     * @returns The parsed beatmap
     */
    static async importOsu(path: string): Promise<Beatmap>;
    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    static async importOsu(options: PathOptions): Promise<Beatmap>;
    /**
     * Read a .osu beatmap file and parse it into the typed beatmap model.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The parsed beatmap
     */
    static async importOsu(...args: unknown[]): Promise<Beatmap> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`importOsu: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).importOsu(options);
    }

    /**
     * Extract an .osz archive into a directory and return its manifest.
     *
     * @param path The `.osz` path.
     * @param outputDir The directory to extract into.
     *
     * @returns The extracted archive manifest
     */
    static async importOsz(path: string, outputDir: string): Promise<OszManifest>;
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
    static async importOsz(...args: unknown[]): Promise<OszManifest> {
        const options: OszImportOptions =
            args.length === 1 && isOszImportOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], outputDir: args[1] } as OszImportOptions)
            : (() => {
                  throw new TypeError(`importOsz: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).importOsz(options);
    }

    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(osu: string, storyboard: Storyboard): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     * @param layers Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(osu: string, storyboard: Storyboard, layers: OsbLayer[]): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param osu The `.osu` file text.
     * @param storyboard The storyboard whose events are written.
     * @param layers Only the objects on these osu! layers (difficulty-specific layers); every layer when empty.
     * @param options The remaining options (`exportSettings`).
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(osu: string, storyboard: Storyboard, layers: OsbLayer[], options?: Omit<InjectOsuEventsOptions, 'osu' | 'storyboard' | 'layers'>): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param options `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(options: InjectOsuEventsOptions): Promise<string>;
    /**
     * Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.
     *
     * @param options `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
     *
     * @returns The `.osu` text with the storyboard events
     */
    static async injectOsuEvents(...args: unknown[]): Promise<string> {
        const options: InjectOsuEventsOptions =
            args.length === 1 && isInjectOsuEventsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ osu: args[0], storyboard: args[1] } as InjectOsuEventsOptions)
            : args.length === 3
            ? ({ osu: args[0], storyboard: args[1], layers: args[2] } as InjectOsuEventsOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), osu: args[0], storyboard: args[1], layers: args[2] } as InjectOsuEventsOptions)
            : (() => {
                  throw new TypeError(`injectOsuEvents: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).injectOsuEvents(options)).value;
    }

    /**
     * Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
     *
     * @returns The detected host environment name
     */
    static async installGlobalHost(): Promise<string> {
        return (await new IOAPI(this.configuration).installGlobalHost()).value;
    }

    /**
     * Whether a path is a directory.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(path: string): Promise<boolean>;
    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path is a directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a directory
     */
    static async isDir(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isDir: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).isDir(options)).value;
    }

    /**
     * Whether a path is a regular file.
     *
     * @param path The input file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(path: string): Promise<boolean>;
    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(options: PathOptions): Promise<boolean>;
    /**
     * Whether a path is a regular file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns Whether the path is a file
     */
    static async isFile(...args: unknown[]): Promise<boolean> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`isFile: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).isFile(options)).value;
    }

    /**
     * List a directory's entry names, sorted.
     *
     * @param path The input file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(path: string): Promise<IoListResult>;
    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(options: PathOptions): Promise<IoListResult>;
    /**
     * List a directory's entry names, sorted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The sorted directory entry names
     */
    static async list(...args: unknown[]): Promise<IoListResult> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`list: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).list(options);
    }

    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param path The directory path.
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(path: string): Promise<IoListEntriesResult>;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param path The directory path.
     * @param options The remaining options (`recursive`).
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(path: string, options?: Omit<IoListEntriesOptions, 'path'>): Promise<IoListEntriesResult>;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(options: IoListEntriesOptions): Promise<IoListEntriesResult>;
    /**
     * List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.
     *
     * @param options A request to list a directory's entries with their stats.
     *
     * @returns The directory entries with their stats
     */
    static async listEntries(...args: unknown[]): Promise<IoListEntriesResult> {
        const options: IoListEntriesOptions =
            args.length === 1 && isIoListEntriesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as IoListEntriesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as IoListEntriesOptions)
            : (() => {
                  throw new TypeError(`listEntries: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).listEntries(options);
    }

    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param path The input file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static async modifiedTime(path: string): Promise<number>;
    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static async modifiedTime(options: PathOptions): Promise<number>;
    /**
     * Return when a file or directory was last modified, in milliseconds since the Unix epoch.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The modification time in milliseconds since the Unix epoch
     */
    static async modifiedTime(...args: unknown[]): Promise<number> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`modifiedTime: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).modifiedTime(options)).value;
    }

    /**
     * Read a file into a byte array.
     *
     * @param path The input file path.
     *
     * @returns The file's bytes
     */
    static async read(path: string): Promise<IoReadResult>;
    /**
     * Read a file into a byte array.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's bytes
     */
    static async read(options: PathOptions): Promise<IoReadResult>;
    /**
     * Read a file into a byte array.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's bytes
     */
    static async read(...args: unknown[]): Promise<IoReadResult> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`read: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).read(options);
    }

    /**
     * Read a file into a UTF-8 string.
     *
     * @param path The input file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(path: string): Promise<string>;
    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(options: PathOptions): Promise<string>;
    /**
     * Read a file into a UTF-8 string.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file's UTF-8 text
     */
    static async readString(...args: unknown[]): Promise<string> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`readString: unsupported arguments`);
              })();
        return (await new IOAPI(this.configuration).readString(options)).value;
    }

    /**
     * Remove an empty directory.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static async removeDir(path: string): Promise<void>;
    /**
     * Remove an empty directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDir(options: PathOptions): Promise<void>;
    /**
     * Remove an empty directory.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDir(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeDir: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).removeDir(options);
    }

    /**
     * Remove a directory and everything inside it.
     *
     * @param path The input file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(path: string): Promise<void>;
    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(options: PathOptions): Promise<void>;
    /**
     * Remove a directory and everything inside it.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The directory was removed
     */
    static async removeDirAll(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeDirAll: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).removeDirAll(options);
    }

    /**
     * Remove a file.
     *
     * @param path The input file path.
     *
     * @returns The file was removed
     */
    static async removeFile(path: string): Promise<void>;
    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static async removeFile(options: PathOptions): Promise<void>;
    /**
     * Remove a file.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was removed
     */
    static async removeFile(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`removeFile: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).removeFile(options);
    }

    /**
     * Rename or move a file from one path to another.
     *
     * @param from The source path.
     * @param to The destination path.
     *
     * @returns The file was renamed
     */
    static async rename(from: string, to: string): Promise<void>;
    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static async rename(options: IoTransferOptions): Promise<void>;
    /**
     * Rename or move a file from one path to another.
     *
     * @param options A request to copy or rename a path.
     *
     * @returns The file was renamed
     */
    static async rename(...args: unknown[]): Promise<void> {
        const options: IoTransferOptions =
            args.length === 1 && isIoTransferOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ from: args[0], to: args[1] } as IoTransferOptions)
            : (() => {
                  throw new TypeError(`rename: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).rename(options);
    }

    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param path The file path.
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(path: string): Promise<void>;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param path The file path.
     * @param options The remaining options (`modifiedMs`).
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(path: string, options?: Omit<IoSetModifiedOptions, 'path'>): Promise<void>;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param options A request to set when a file was last modified.
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(options: IoSetModifiedOptions): Promise<void>;
    /**
     * Set when a file was last modified, in milliseconds since the Unix epoch (default: now).
     *
     * @param options A request to set when a file was last modified.
     *
     * @returns The modification time was set
     */
    static async setModifiedTime(...args: unknown[]): Promise<void> {
        const options: IoSetModifiedOptions =
            args.length === 1 && isIoSetModifiedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as IoSetModifiedOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as IoSetModifiedOptions)
            : (() => {
                  throw new TypeError(`setModifiedTime: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).setModifiedTime(options);
    }

    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param path The input file path.
     *
     * @returns The path stat
     */
    static async stat(path: string): Promise<IoStat>;
    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The path stat
     */
    static async stat(options: PathOptions): Promise<IoStat>;
    /**
     * Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The path stat
     */
    static async stat(...args: unknown[]): Promise<IoStat> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`stat: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).stat(options);
    }

    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param path The input file path.
     *
     * @returns The file was touched
     */
    static async touch(path: string): Promise<void>;
    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was touched
     */
    static async touch(options: PathOptions): Promise<void>;
    /**
     * Create a file when it is missing, then set its modification time to now.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The file was touched
     */
    static async touch(...args: unknown[]): Promise<void> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`touch: unsupported arguments`);
              })();
        await new IOAPI(this.configuration).touch(options);
    }

    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param path The destination file path.
     * @param content The bytes to write.
     *
     * @returns The written bytes, resolved file path and persisted flag
     */
    static async write(path: string, content: number[]): Promise<IoWriteResult>;
    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @returns The written bytes, resolved file path and persisted flag
     */
    static async write(options: IoWriteOptions): Promise<IoWriteResult>;
    /**
     * Write bytes to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write raw bytes to a file.
     *
     * @returns The written bytes, resolved file path and persisted flag
     */
    static async write(...args: unknown[]): Promise<IoWriteResult> {
        const options: IoWriteOptions =
            args.length === 1 && isIoWriteOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteOptions)
            : (() => {
                  throw new TypeError(`write: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).write(options);
    }

    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param path The destination file path.
     * @param content The UTF-8 text to write.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(path: string, content: string): Promise<IoWriteTextResult>;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(options: IoWriteTextOptions): Promise<IoWriteTextResult>;
    /**
     * Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
     *
     * @param options A request to write UTF-8 text to a file.
     *
     * @returns The written text, resolved file path and persisted flag
     */
    static async writeString(...args: unknown[]): Promise<IoWriteTextResult> {
        const options: IoWriteTextOptions =
            args.length === 1 && isIoWriteTextOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], content: args[1] } as IoWriteTextOptions)
            : (() => {
                  throw new TypeError(`writeString: unsupported arguments`);
              })();
        return new IOAPI(this.configuration).writeString(options);
    }
}
