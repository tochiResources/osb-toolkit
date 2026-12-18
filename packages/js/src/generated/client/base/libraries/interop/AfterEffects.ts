import type { Configuration } from '../../../../runtime';
import { AfterEffectsAPI } from '../../../../api/interop/AfterEffectsAPI';
import type { AeLiveSnapshot } from '../../../../models/interop/AeLiveSnapshot';
import type { AeProject } from '../../../../models/interop/AeProject';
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
     * @param options The remaining options (`path`).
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
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @returns The project
     */
    static async parseAepx(): Promise<AeProject>;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param path The `.aepx` file path (used when `text` is absent).
     *
     * @returns The project
     */
    static async parseAepx(path: string | null): Promise<AeProject>;
    /**
     * Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.
     *
     * @param path The `.aepx` file path (used when `text` is absent).
     * @param options The remaining options (`text`).
     *
     * @returns The project
     */
    static async parseAepx(path: string | null, options?: Omit<AeParseAepxOptions, 'path'>): Promise<AeProject>;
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
            ? ({ path: args[0] } as AeParseAepxOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as AeParseAepxOptions)
            : (() => {
                  throw new TypeError(`parseAepx: unsupported arguments`);
              })();
        return new AfterEffectsAPI(this.configuration).parseAepx(options);
    }

    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of an AeToOsb project store).
     *
     * @param snapshot The rows (from `Project.snapshot`, or aetoosb's live store).
     *
     * @returns The project
     */
    static async parseLive(snapshot: AeLiveSnapshot): Promise<AeProject>;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of an AeToOsb project store).
     *
     * @param options `AfterEffects.parseLive`: the live-extraction rows of a project database.
     *
     * @returns The project
     */
    static async parseLive(options: AeParseLiveOptions): Promise<AeProject>;
    /**
     * Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of an AeToOsb project store).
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
            : (() => {
                  throw new TypeError(`parseLive: unsupported arguments`);
              })();
        return new AfterEffectsAPI(this.configuration).parseLive(options);
    }
}
