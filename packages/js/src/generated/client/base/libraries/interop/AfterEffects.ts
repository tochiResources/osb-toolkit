import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { AfterEffectsAPI } from '../../../../api/interop/AfterEffectsAPI';
import type { AeBuildOptions } from '../../../../models/interop/AeBuildOptions';
import type { AeDocument } from '../../../../models/interop/AeDocument';
import type { AeLiveSnapshot } from '../../../../models/interop/AeLiveSnapshot';
import type { AeParseOptions } from '../../../../models/interop/AeParseOptions';
import type { AeProject } from '../../../../models/interop/AeProject';
import type { AeWriteResult } from '../../../../models/api/interop/AeWriteResult';
import type { AeBuildAepOptions, AeDocumentParseOptions, AeParseAepOptions, AeParseAepxOptions, AeParseLiveOptions, AeWriteDocumentOptions } from '../../../options';
import { isAeBuildAepOptions, isAeDocumentParseOptions, isAeParseAepOptions, isAeParseAepxOptions, isAeParseLiveOptions, isAeWriteDocumentOptions } from '../../../options';

/**
 * The stateless osbClient `AfterEffects` base client.
 */
export abstract class AfterEffects {
    /** The stateless native bridge configuration resolved by the `AfterEffects` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `AfterEffects` must be bound to a stateless native bridge.');
    }

    /** The generated `AfterEffects` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `AfterEffects` must be bound to a stateless native bridge.');
    }

    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @returns The built lossless document
     */
    static buildAep(): AeDocument;
    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options Build options.
     *
     * @returns The built lossless document
     */
    static buildAep(options: AeBuildOptions | null): AeDocument;
    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options Build options.
     * @param moreOptions The remaining options (`plan`, `storyboard`).
     *
     * @returns The built lossless document
     */
    static buildAep(options: AeBuildOptions | null, moreOptions?: Omit<AeBuildAepOptions, 'options'>): AeDocument;
    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options `AfterEffects.buildAep`: build an executable `.aep` document from a storyboard or an import plan.
     *
     * @returns The built lossless document
     */
    static buildAep(options: AeBuildAepOptions): AeDocument;
    /**
     * Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.
     *
     * @param options `AfterEffects.buildAep`: build an executable `.aep` document from a storyboard or an import plan.
     *
     * @returns The built lossless document
     */
    static buildAep(...args: unknown[]): AeDocument {
        const options: AeBuildAepOptions =
            args.length === 1 && isAeBuildAepOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as AeBuildAepOptions)
            : args.length === 1
            ? ({ options: args[0] } as AeBuildAepOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), options: args[0] } as AeBuildAepOptions)
            : (() => {
                  throw new TypeError(`buildAep: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).buildAep(options));
    }

    /**
     * Clear the shared memory and disk cache used by After Effects baking and generator caching.
     *
     * @returns The cache was cleared
     */
    static clearCache(): void {
        new AfterEffectsAPI(this.configuration).clearCache();
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @returns The project
     */
    static parseAep(): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     *
     * @returns The project
     */
    static parseAep(bytes: number[]): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     * @param options The remaining options (`options`, `path`).
     *
     * @returns The project
     */
    static parseAep(bytes: number[], options?: Omit<AeParseAepOptions, 'bytes'>): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @returns The project
     */
    static parseAep(options: AeParseAepOptions): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @returns The project
     */
    static parseAep(...args: unknown[]): AeProject {
        const options: AeParseAepOptions =
            args.length === 1 && isAeParseAepOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as AeParseAepOptions)
            : args.length === 1
            ? ({ bytes: args[0] } as AeParseAepOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), bytes: args[0] } as AeParseAepOptions)
            : (() => {
                  throw new TypeError(`parseAep: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).parseAep(options));
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @returns The project
     */
    static parseAepx(): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     *
     * @returns The project
     */
    static parseAepx(options: AeParseOptions | null): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     * @param moreOptions The remaining options (`path`, `text`).
     *
     * @returns The project
     */
    static parseAepx(options: AeParseOptions | null, moreOptions?: Omit<AeParseAepxOptions, 'options'>): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @returns The project
     */
    static parseAepx(options: AeParseAepxOptions): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @returns The project
     */
    static parseAepx(...args: unknown[]): AeProject {
        const options: AeParseAepxOptions =
            args.length === 1 && isAeParseAepxOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as AeParseAepxOptions)
            : args.length === 1
            ? ({ options: args[0] } as AeParseAepxOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), options: args[0] } as AeParseAepxOptions)
            : (() => {
                  throw new TypeError(`parseAepx: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).parseAepx(options));
    }

    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @returns The lossless document
     */
    static parseDocument(): AeDocument;
    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param bytes The file bytes.
     *
     * @returns The lossless document
     */
    static parseDocument(bytes: number[]): AeDocument;
    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`format`, `path`).
     *
     * @returns The lossless document
     */
    static parseDocument(bytes: number[], options?: Omit<AeDocumentParseOptions, 'bytes'>): AeDocument;
    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param options `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
     *
     * @returns The lossless document
     */
    static parseDocument(options: AeDocumentParseOptions): AeDocument;
    /**
     * Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.
     *
     * @param options `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
     *
     * @returns The lossless document
     */
    static parseDocument(...args: unknown[]): AeDocument {
        const options: AeDocumentParseOptions =
            args.length === 1 && isAeDocumentParseOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as AeDocumentParseOptions)
            : args.length === 1
            ? ({ bytes: args[0] } as AeDocumentParseOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), bytes: args[0] } as AeDocumentParseOptions)
            : (() => {
                  throw new TypeError(`parseDocument: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).parseDocument(options));
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     *
     * @returns The project
     */
    static parseLive(snapshot: AeLiveSnapshot): AeProject;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     * @param options The remaining options (`enrichment`, `options`).
     *
     * @returns The project
     */
    static parseLive(snapshot: AeLiveSnapshot, options?: Omit<AeParseLiveOptions, 'snapshot'>): AeProject;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static parseLive(options: AeParseLiveOptions): AeProject;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static parseLive(...args: unknown[]): AeProject {
        const options: AeParseLiveOptions =
            args.length === 1 && isAeParseLiveOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ snapshot: args[0] } as AeParseLiveOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), snapshot: args[0] } as AeParseLiveOptions)
            : (() => {
                  throw new TypeError(`parseLive: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).parseLive(options));
    }

    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param document The document to serialise.
     *
     * @returns The written bytes and loss report
     */
    static writeAep(document: AeDocument): AeWriteResult;
    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param document The document to serialise.
     * @param options The remaining options (`allowLosses`, `path`).
     *
     * @returns The written bytes and loss report
     */
    static writeAep(document: AeDocument, options?: Omit<AeWriteDocumentOptions, 'document'>): AeWriteResult;
    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param options `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
     *
     * @returns The written bytes and loss report
     */
    static writeAep(options: AeWriteDocumentOptions): AeWriteResult;
    /**
     * Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.
     *
     * @param options `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
     *
     * @returns The written bytes and loss report
     */
    static writeAep(...args: unknown[]): AeWriteResult {
        const options: AeWriteDocumentOptions =
            args.length === 1 && isAeWriteDocumentOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ document: args[0] } as AeWriteDocumentOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), document: args[0] } as AeWriteDocumentOptions)
            : (() => {
                  throw new TypeError(`writeAep: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).writeAep(options));
    }

    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param document The document to serialise.
     *
     * @returns The written bytes and loss report
     */
    static writeAepx(document: AeDocument): AeWriteResult;
    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param document The document to serialise.
     * @param options The remaining options (`allowLosses`, `path`).
     *
     * @returns The written bytes and loss report
     */
    static writeAepx(document: AeDocument, options?: Omit<AeWriteDocumentOptions, 'document'>): AeWriteResult;
    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param options `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
     *
     * @returns The written bytes and loss report
     */
    static writeAepx(options: AeWriteDocumentOptions): AeWriteResult;
    /**
     * Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.
     *
     * @param options `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
     *
     * @returns The written bytes and loss report
     */
    static writeAepx(...args: unknown[]): AeWriteResult {
        const options: AeWriteDocumentOptions =
            args.length === 1 && isAeWriteDocumentOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ document: args[0] } as AeWriteDocumentOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), document: args[0] } as AeWriteDocumentOptions)
            : (() => {
                  throw new TypeError(`writeAepx: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new AfterEffectsAPI(this.configuration).writeAepx(options));
    }
}
