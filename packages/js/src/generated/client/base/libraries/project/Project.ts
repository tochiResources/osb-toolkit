import type { Configuration } from '../../../../runtime';
import { ProjectAPI } from '../../../../api/project/ProjectAPI';
import type { AeLiveSnapshot } from '../../../../models/interop/AeLiveSnapshot';
import type { ArchiveEntry } from '../../../../models/project/ArchiveEntry';
import type { ProjectArchive } from '../../../../models/project/ProjectArchive';
import type { ProjectArchiveEntries } from '../../../../models/project/ProjectArchiveEntries';
import type { ProjectArchiveListing } from '../../../../models/project/ProjectArchiveListing';
import type { ProjectInfo } from '../../../../models/project/ProjectInfo';
import type { ProjectManifest } from '../../../../models/project/ProjectManifest';
import type { ProjectBytesOptions, ProjectFolderOptions, ProjectManifestOptions, ProjectPackFolderOptions, ProjectPackOptions, ProjectSetExtensionOptions, ProjectUnpackFolderOptions, TextRequestOptions } from '../../../options';
import { isProjectBytesOptions, isProjectFolderOptions, isProjectManifestOptions, isProjectPackFolderOptions, isProjectPackOptions, isProjectSetExtensionOptions, isProjectUnpackFolderOptions, isTextRequestOptions } from '../../../options';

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
     * List a project archive's entries without extracting them.
     *
     * @param bytes The archive bytes.
     *
     * @returns The entries
     */
    static async list(bytes: number[]): Promise<ProjectArchiveListing>;
    /**
     * List a project archive's entries without extracting them.
     *
     * @param options An archive's bytes.
     *
     * @returns The entries
     */
    static async list(options: ProjectBytesOptions): Promise<ProjectArchiveListing>;
    /**
     * List a project archive's entries without extracting them.
     *
     * @param options An archive's bytes.
     *
     * @returns The entries
     */
    static async list(...args: unknown[]): Promise<ProjectArchiveListing> {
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
    static async open(root: string): Promise<ProjectInfo>;
    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param root The project root.
     * @param options The remaining options (`manifestFile`).
     *
     * @returns The project
     */
    static async open(root: string, options?: Omit<ProjectFolderOptions, 'root'>): Promise<ProjectInfo>;
    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param options A project folder.
     *
     * @returns The project
     */
    static async open(options: ProjectFolderOptions): Promise<ProjectInfo>;
    /**
     * Open a project folder: its manifest, asset files and whether its database exists.
     *
     * @param options A project folder.
     *
     * @returns The project
     */
    static async open(...args: unknown[]): Promise<ProjectInfo> {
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
    static async pack(entries: ArchiveEntry[]): Promise<ProjectArchive>;
    /**
     * Pack files into a gzipped project archive.
     *
     * @param entries The files to archive.
     * @param options The remaining options (`level`).
     *
     * @returns The archive
     */
    static async pack(entries: ArchiveEntry[], options?: Omit<ProjectPackOptions, 'entries'>): Promise<ProjectArchive>;
    /**
     * Pack files into a gzipped project archive.
     *
     * @param options `Project.pack`: archive entries.
     *
     * @returns The archive
     */
    static async pack(options: ProjectPackOptions): Promise<ProjectArchive>;
    /**
     * Pack files into a gzipped project archive.
     *
     * @param options `Project.pack`: archive entries.
     *
     * @returns The archive
     */
    static async pack(...args: unknown[]): Promise<ProjectArchive> {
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
    static async packFolder(root: string): Promise<ProjectArchive>;
    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param root The project root.
     * @param options The remaining options (`extraEntries`, `level`, `manifestFile`, `output`).
     *
     * @returns The archive
     */
    static async packFolder(root: string, options?: Omit<ProjectPackFolderOptions, 'root'>): Promise<ProjectArchive>;
    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param options `Project.packFolder`.
     *
     * @returns The archive
     */
    static async packFolder(options: ProjectPackFolderOptions): Promise<ProjectArchive>;
    /**
     * Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.
     *
     * @param options `Project.packFolder`.
     *
     * @returns The archive
     */
    static async packFolder(...args: unknown[]): Promise<ProjectArchive> {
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
    static async parseManifest(text: string): Promise<ProjectManifest>;
    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The manifest
     */
    static async parseManifest(options: TextRequestOptions): Promise<ProjectManifest>;
    /**
     * Parse project manifest YAML; unknown fields are kept verbatim.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The manifest
     */
    static async parseManifest(...args: unknown[]): Promise<ProjectManifest> {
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
    static async setExtension(manifest: ProjectManifest, adapterId: string, value: unknown): Promise<ProjectManifest>;
    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param options `Project.setExtension`.
     *
     * @returns The manifest
     */
    static async setExtension(options: ProjectSetExtensionOptions): Promise<ProjectManifest>;
    /**
     * Set (or with `null` remove) an adapter's data in a manifest's `extensions`.
     *
     * @param options `Project.setExtension`.
     *
     * @returns The manifest
     */
    static async setExtension(...args: unknown[]): Promise<ProjectManifest> {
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
    static async snapshotAe(root: string): Promise<AeLiveSnapshot>;
    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param root The project root.
     * @param options The remaining options (`manifestFile`).
     *
     * @returns The rows
     */
    static async snapshotAe(root: string, options?: Omit<ProjectFolderOptions, 'root'>): Promise<AeLiveSnapshot>;
    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param options A project folder.
     *
     * @returns The rows
     */
    static async snapshotAe(options: ProjectFolderOptions): Promise<AeLiveSnapshot>;
    /**
     * Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).
     *
     * @param options A project folder.
     *
     * @returns The rows
     */
    static async snapshotAe(...args: unknown[]): Promise<AeLiveSnapshot> {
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
    static async unpack(bytes: number[]): Promise<ProjectArchiveEntries>;
    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param options An archive's bytes.
     *
     * @returns The files
     */
    static async unpack(options: ProjectBytesOptions): Promise<ProjectArchiveEntries>;
    /**
     * Unpack a project archive's files (unsafe paths are rejected).
     *
     * @param options An archive's bytes.
     *
     * @returns The files
     */
    static async unpack(...args: unknown[]): Promise<ProjectArchiveEntries> {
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
    static async unpackFolder(target: string): Promise<ProjectManifest>;
    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param target The folder to extract into.
     * @param options The remaining options (`bytes`, `manifestFile`, `path`).
     *
     * @returns The manifest
     */
    static async unpackFolder(target: string, options?: Omit<ProjectUnpackFolderOptions, 'target'>): Promise<ProjectManifest>;
    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param options `Project.unpackFolder`.
     *
     * @returns The manifest
     */
    static async unpackFolder(options: ProjectUnpackFolderOptions): Promise<ProjectManifest>;
    /**
     * Extract a project archive (bytes or file) into a folder and return its manifest.
     *
     * @param options `Project.unpackFolder`.
     *
     * @returns The manifest
     */
    static async unpackFolder(...args: unknown[]): Promise<ProjectManifest> {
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
    static async writeManifest(manifest: ProjectManifest): Promise<string>;
    /**
     * Write a project manifest as YAML.
     *
     * @param options A manifest.
     *
     * @returns The YAML
     */
    static async writeManifest(options: ProjectManifestOptions): Promise<string>;
    /**
     * Write a project manifest as YAML.
     *
     * @param options A manifest.
     *
     * @returns The YAML
     */
    static async writeManifest(...args: unknown[]): Promise<string> {
        const options: ProjectManifestOptions =
            args.length === 1 && isProjectManifestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ manifest: args[0] } as ProjectManifestOptions)
            : (() => {
                  throw new TypeError(`writeManifest: unsupported arguments`);
              })();
        return (await new ProjectAPI(this.configuration).writeManifest(options)).value;
    }
}
