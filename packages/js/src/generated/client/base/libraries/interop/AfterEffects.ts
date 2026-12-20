import type { Configuration } from '../../../../runtime';
import { AfterEffectsAPI } from '../../../../api/interop/AfterEffectsAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { AeLiveSnapshot } from '../../../../models/interop/AeLiveSnapshot';
import type { AeParseOptions } from '../../../../models/interop/AeParseOptions';
import type { AeProject } from '../../../../models/interop/AeProject';
import { AeParseAepRequestToJSON } from '../../../../models/api/interop/AeParseAepRequest';
import { AeParseAepxRequestToJSON } from '../../../../models/api/interop/AeParseAepxRequest';
import { AeParseLiveRequestToJSON } from '../../../../models/api/interop/AeParseLiveRequest';
import { AeProjectFromJSON } from '../../../../models/interop/AeProject';
import type { AeParseAepOptions, AeParseAepxOptions, AeParseLiveOptions } from '../../../options';
import { isAeParseAepOptions, isAeParseAepxOptions, isAeParseLiveOptions } from '../../../options';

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
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @returns The project
     */
    static async parseAep(): Promise<AeProject>;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     *
     * @returns The project
     */
    static async parseAep(bytes: number[]): Promise<AeProject>;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param bytes The `.aep` file bytes.
     * @param options The remaining options (`options`, `path`).
     *
     * @returns The project
     */
    static async parseAep(bytes: number[], options?: Omit<AeParseAepOptions, 'bytes'>): Promise<AeProject>;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @returns The project
     */
    static async parseAep(options: AeParseAepOptions): Promise<AeProject>;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @returns The project
     */
    static async parseAep(...args: unknown[]): Promise<AeProject> {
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
        return new AfterEffectsAPI(this.configuration).parseAep(options);
    }

    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * Synchronous variant of `parseAep`.
     *
     * @returns The project
     */
    static parseAepSync(): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * Synchronous variant of `parseAep`.
     *
     * @param bytes The `.aep` file bytes.
     *
     * @returns The project
     */
    static parseAepSync(bytes: number[]): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * Synchronous variant of `parseAep`.
     *
     * @param bytes The `.aep` file bytes.
     * @param options The remaining options (`options`, `path`).
     *
     * @returns The project
     */
    static parseAepSync(bytes: number[], options?: Omit<AeParseAepOptions, 'bytes'>): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * Synchronous variant of `parseAep`.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @returns The project
     */
    static parseAepSync(options: AeParseAepOptions): AeProject;
    /**
     * Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.
     *
     * Synchronous variant of `parseAep`.
     *
     * @param options `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
     *
     * @returns The project
     */
    static parseAepSync(...args: unknown[]): AeProject {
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
        return syncBridgeCall(this.configuration, 'AfterEffects.parseAep', AeParseAepRequestToJSON(options), AeProjectFromJSON);
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @returns The project
     */
    static async parseAepx(): Promise<AeProject>;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     *
     * @returns The project
     */
    static async parseAepx(options: AeParseOptions | null): Promise<AeProject>;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     * @param moreOptions The remaining options (`path`, `text`).
     *
     * @returns The project
     */
    static async parseAepx(options: AeParseOptions | null, moreOptions?: Omit<AeParseAepxOptions, 'options'>): Promise<AeProject>;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @returns The project
     */
    static async parseAepx(options: AeParseAepxOptions): Promise<AeProject>;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @returns The project
     */
    static async parseAepx(...args: unknown[]): Promise<AeProject> {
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
        return new AfterEffectsAPI(this.configuration).parseAepx(options);
    }

    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * Synchronous variant of `parseAepx`.
     *
     * @returns The project
     */
    static parseAepxSync(): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * Synchronous variant of `parseAepx`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     *
     * @returns The project
     */
    static parseAepxSync(options: AeParseOptions | null): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * Synchronous variant of `parseAepx`.
     *
     * @param options How keyframes are parsed (custom easing intensity, ...).
     * @param moreOptions The remaining options (`path`, `text`).
     *
     * @returns The project
     */
    static parseAepxSync(options: AeParseOptions | null, moreOptions?: Omit<AeParseAepxOptions, 'options'>): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * Synchronous variant of `parseAepx`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @returns The project
     */
    static parseAepxSync(options: AeParseAepxOptions): AeProject;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * Synchronous variant of `parseAepx`.
     *
     * @param options `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
     *
     * @returns The project
     */
    static parseAepxSync(...args: unknown[]): AeProject {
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
        return syncBridgeCall(this.configuration, 'AfterEffects.parseAepx', AeParseAepxRequestToJSON(options), AeProjectFromJSON);
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     *
     * @returns The project
     */
    static async parseLive(snapshot: AeLiveSnapshot): Promise<AeProject>;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     * @param options The remaining options (`options`).
     *
     * @returns The project
     */
    static async parseLive(snapshot: AeLiveSnapshot, options?: Omit<AeParseLiveOptions, 'snapshot'>): Promise<AeProject>;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static async parseLive(options: AeParseLiveOptions): Promise<AeProject>;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static async parseLive(...args: unknown[]): Promise<AeProject> {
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
        return new AfterEffectsAPI(this.configuration).parseLive(options);
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * Synchronous variant of `parseLive`.
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     *
     * @returns The project
     */
    static parseLiveSync(snapshot: AeLiveSnapshot): AeProject;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * Synchronous variant of `parseLive`.
     *
     * @param snapshot The rows (from `Project.snapshotAe` or a live extraction).
     * @param options The remaining options (`options`).
     *
     * @returns The project
     */
    static parseLiveSync(snapshot: AeLiveSnapshot, options?: Omit<AeParseLiveOptions, 'snapshot'>): AeProject;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * Synchronous variant of `parseLive`.
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static parseLiveSync(options: AeParseLiveOptions): AeProject;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).
     *
     * Synchronous variant of `parseLive`.
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static parseLiveSync(...args: unknown[]): AeProject {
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
        return syncBridgeCall(this.configuration, 'AfterEffects.parseLive', AeParseLiveRequestToJSON(options), AeProjectFromJSON);
    }
}
