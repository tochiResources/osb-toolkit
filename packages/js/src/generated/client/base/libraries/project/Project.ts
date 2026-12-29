import type { Configuration } from '../../../../runtime';
import { ProjectAPI } from '../../../../api/project/ProjectAPI';
import type { AeLiveSnapshot } from '../../../../models/interop/AeLiveSnapshot';
import type { ArchiveEntry } from '../../../../models/project/ArchiveEntry';
import type { ProjectArchive } from '../../../../models/project/ProjectArchive';
import type { ProjectArchiveEntries } from '../../../../models/project/ProjectArchiveEntries';
import type { ProjectArchiveListing } from '../../../../models/project/ProjectArchiveListing';
import type { ProjectClearDataResult } from '../../../../models/api/project/ProjectClearDataResult';
import type { ProjectInfo } from '../../../../models/project/ProjectInfo';
import type { ProjectManifest } from '../../../../models/project/ProjectManifest';
import type { ProjectBytesOptions, ProjectClearDataOptions, ProjectFolderOptions, ProjectManifestOptions, ProjectPackFolderOptions, ProjectPackOptions, ProjectSetExtensionOptions, ProjectUnpackFolderOptions, TextRequestOptions } from '../../../options';
import { isProjectBytesOptions, isProjectClearDataOptions, isProjectFolderOptions, isProjectManifestOptions, isProjectPackFolderOptions, isProjectPackOptions, isProjectSetExtensionOptions, isProjectUnpackFolderOptions, isTextRequestOptions } from '../../../options';

/**
 * The stateless osbClient `Project` base client.
 */
export abstract class Project {
    /** The stateless native bridge configuration resolved by the `Project` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Project` must be bound to a stateless native bridge.');
    }

    /** The generated `Project` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Project` must be bound to a stateless native bridge.');
    }

    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param root The project root.
     *
     * @returns What was removed
     */
    static clearData(root: string): ProjectClearDataResult;
    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param root The project root.
     * @param options The remaining options (`keep`, `manifestFile`).
     *
     * @returns What was removed
     */
    static clearData(root: string, options?: Omit<ProjectClearDataOptions, 'root'>): ProjectClearDataResult;
    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param options `Project.clearData`: a project folder and the tables whose rows stay.
     *
     * @returns What was removed
     */
    static clearData(options: ProjectClearDataOptions): ProjectClearDataResult;
    /**
     * Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.
     *
     * @param options `Project.clearData`: a project folder and the tables whose rows stay.
     *
     * @returns What was removed
     */
    static clearData(...args: unknown[]): ProjectClearDataResult {
        const options: ProjectClearDataOptions =
            args.length === 1 && isProjectClearDataOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ root: args[0] } as ProjectClearDataOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), root: args[0] } as ProjectClearDataOptions)
            : (() => {
                  throw new TypeError(`clearData: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).clearData(options);
    }

    /**
     * List a project archive's entries without extracting them.
     *
     * @param bytes The archive bytes.
     *
     * @returns The entries
     */
    static list(bytes: Uint8Array): ProjectArchiveListing;
    /**
     * List a project archive's entries without extracting them.
     *
     * @param options An archive's bytes.
     *
     * @returns The entries
     */
    static list(options: ProjectBytesOptions): ProjectArchiveListing;
    /**
     * List a project archive's entries without extracting them.
     *
     * @param options An archive's bytes.
     *
     * @returns The entries
     */
    static list(...args: unknown[]): ProjectArchiveListing {
        const options: ProjectBytesOptions =
            args.length === 1 && isProjectBytesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ bytes: args[0] } as ProjectBytesOptions)
            : (() => {
                  throw new TypeError(`list: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).list(options);
    }

    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param root The project root.
     *
     * @returns The project
     */
    static open(root: string): ProjectInfo;
    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param root The project root.
     * @param options The remaining options (`manifestFile`).
     *
     * @returns The project
     */
    static open(root: string, options?: Omit<ProjectFolderOptions, 'root'>): ProjectInfo;
    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param options A project folder.
     *
     * @returns The project
     */
    static open(options: ProjectFolderOptions): ProjectInfo;
    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param options A project folder.
     *
     * @returns The project
     */
    static open(...args: unknown[]): ProjectInfo {
        const options: ProjectFolderOptions =
            args.length === 1 && isProjectFolderOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ root: args[0] } as ProjectFolderOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), root: args[0] } as ProjectFolderOptions)
            : (() => {
                  throw new TypeError(`open: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).open(options);
    }

    /**
     * Pack files into a gzipped project archive.
     *
     * @param entries The files to archive.
     *
     * @returns The archive
     */
    static pack(entries: ArchiveEntry[]): ProjectArchive;
    /**
     * Pack files into a gzipped project archive.
     *
     * @param entries The files to archive.
     * @param options The remaining options (`level`).
     *
     * @returns The archive
     */
    static pack(entries: ArchiveEntry[], options?: Omit<ProjectPackOptions, 'entries'>): ProjectArchive;
    /**
     * Pack files into a gzipped project archive.
     *
     * @param options `Project.pack`: archive entries.
     *
     * @returns The archive
     */
    static pack(options: ProjectPackOptions): ProjectArchive;
    /**
     * Pack files into a gzipped project archive.
     *
     * @param options `Project.pack`: archive entries.
     *
     * @returns The archive
     */
    static pack(...args: unknown[]): ProjectArchive {
        const options: ProjectPackOptions =
            args.length === 1 && isProjectPackOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ entries: args[0] } as ProjectPackOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), entries: args[0] } as ProjectPackOptions)
            : (() => {
                  throw new TypeError(`pack: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).pack(options);
    }

    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param root The project root.
     *
     * @returns The archive
     */
    static packFolder(root: string): ProjectArchive;
    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param root The project root.
     * @param options The remaining options (`extraEntries`, `extraFiles`, `level`, `manifestFile`, `output`).
     *
     * @returns The archive
     */
    static packFolder(root: string, options?: Omit<ProjectPackFolderOptions, 'root'>): ProjectArchive;
    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param options `Project.packFolder`.
     *
     * @returns The archive
     */
    static packFolder(options: ProjectPackFolderOptions): ProjectArchive;
    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param options `Project.packFolder`.
     *
     * @returns The archive
     */
    static packFolder(...args: unknown[]): ProjectArchive {
        const options: ProjectPackFolderOptions =
            args.length === 1 && isProjectPackFolderOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ root: args[0] } as ProjectPackFolderOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), root: args[0] } as ProjectPackFolderOptions)
            : (() => {
                  throw new TypeError(`packFolder: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).packFolder(options);
    }

    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param text The text payload.
     *
     * @returns The manifest
     */
    static parseManifest(text: string): ProjectManifest;
    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The manifest
     */
    static parseManifest(options: TextRequestOptions): ProjectManifest;
    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The manifest
     */
    static parseManifest(...args: unknown[]): ProjectManifest {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseManifest: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).parseManifest(options);
    }

    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param manifest The manifest.
     * @param adapterId The adapter id.
     * @param value The adapter's data (`null` removes it).
     *
     * @returns The manifest
     */
    static setExtension(manifest: ProjectManifest, adapterId: string, value: unknown): ProjectManifest;
    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param options `Project.setExtension`.
     *
     * @returns The manifest
     */
    static setExtension(options: ProjectSetExtensionOptions): ProjectManifest;
    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param options `Project.setExtension`.
     *
     * @returns The manifest
     */
    static setExtension(...args: unknown[]): ProjectManifest {
        const options: ProjectSetExtensionOptions =
            args.length === 1 && isProjectSetExtensionOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ manifest: args[0], adapterId: args[1], value: args[2] } as ProjectSetExtensionOptions)
            : (() => {
                  throw new TypeError(`setExtension: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).setExtension(options);
    }

    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param root The project root.
     *
     * @returns The rows
     */
    static snapshotAe(root: string): AeLiveSnapshot;
    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param root The project root.
     * @param options The remaining options (`manifestFile`).
     *
     * @returns The rows
     */
    static snapshotAe(root: string, options?: Omit<ProjectFolderOptions, 'root'>): AeLiveSnapshot;
    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param options A project folder.
     *
     * @returns The rows
     */
    static snapshotAe(options: ProjectFolderOptions): AeLiveSnapshot;
    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param options A project folder.
     *
     * @returns The rows
     */
    static snapshotAe(...args: unknown[]): AeLiveSnapshot {
        const options: ProjectFolderOptions =
            args.length === 1 && isProjectFolderOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ root: args[0] } as ProjectFolderOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), root: args[0] } as ProjectFolderOptions)
            : (() => {
                  throw new TypeError(`snapshotAe: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).snapshotAe(options);
    }

    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param bytes The archive bytes.
     *
     * @returns The files
     */
    static unpack(bytes: Uint8Array): ProjectArchiveEntries;
    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param options An archive's bytes.
     *
     * @returns The files
     */
    static unpack(options: ProjectBytesOptions): ProjectArchiveEntries;
    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param options An archive's bytes.
     *
     * @returns The files
     */
    static unpack(...args: unknown[]): ProjectArchiveEntries {
        const options: ProjectBytesOptions =
            args.length === 1 && isProjectBytesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ bytes: args[0] } as ProjectBytesOptions)
            : (() => {
                  throw new TypeError(`unpack: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).unpack(options);
    }

    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param target The folder to extract into.
     *
     * @returns The manifest
     */
    static unpackFolder(target: string): ProjectManifest;
    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param target The folder to extract into.
     * @param options The remaining options (`bytes`, `manifestFile`, `path`).
     *
     * @returns The manifest
     */
    static unpackFolder(target: string, options?: Omit<ProjectUnpackFolderOptions, 'target'>): ProjectManifest;
    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param options `Project.unpackFolder`.
     *
     * @returns The manifest
     */
    static unpackFolder(options: ProjectUnpackFolderOptions): ProjectManifest;
    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param options `Project.unpackFolder`.
     *
     * @returns The manifest
     */
    static unpackFolder(...args: unknown[]): ProjectManifest {
        const options: ProjectUnpackFolderOptions =
            args.length === 1 && isProjectUnpackFolderOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ target: args[0] } as ProjectUnpackFolderOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), target: args[0] } as ProjectUnpackFolderOptions)
            : (() => {
                  throw new TypeError(`unpackFolder: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).unpackFolder(options);
    }

    /**
     * Write a project manifest as YAML.
     *
     * @param manifest The manifest.
     *
     * @returns The YAML
     */
    static writeManifest(manifest: ProjectManifest): string;
    /**
     * Write a project manifest as YAML.
     *
     * @param options A manifest.
     *
     * @returns The YAML
     */
    static writeManifest(options: ProjectManifestOptions): string;
    /**
     * Write a project manifest as YAML.
     *
     * @param options A manifest.
     *
     * @returns The YAML
     */
    static writeManifest(...args: unknown[]): string {
        const options: ProjectManifestOptions =
            args.length === 1 && isProjectManifestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ manifest: args[0] } as ProjectManifestOptions)
            : (() => {
                  throw new TypeError(`writeManifest: unsupported arguments`);
              })();
        return new ProjectAPI(this.configuration).writeManifest(options).value;
    }
}
