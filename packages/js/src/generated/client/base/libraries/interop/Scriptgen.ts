import type { Configuration } from '../../../../runtime';
import { ScriptgenAPI } from '../../../../api/interop/ScriptgenAPI';
import type { AeBrewScriptOptions } from '../../../../models/interop/AeBrewScriptOptions';
import type { AeProject } from '../../../../models/interop/AeProject';
import type { AeStoryboardOptions } from '../../../../models/interop/AeStoryboardOptions';
import type { GenerateOptions } from '../../../../models/storyboard/GenerateOptions';
import type { GeneratedFile } from '../../../../models/interop/GeneratedFile';
import type { GeneratedFiles } from '../../../../models/interop/GeneratedFiles';
import type { SdkLanguage } from '../../../../models/interop/SdkLanguage';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { StorybrewScriptOptions } from '../../../../models/interop/StorybrewScriptOptions';
import type { ScriptgenAeBrewOptions, ScriptgenSdkOptions, ScriptgenStorybrewOptions } from '../../../options';
import { isScriptgenAeBrewOptions, isScriptgenSdkOptions, isScriptgenStorybrewOptions } from '../../../options';

/**
 * The stateless osbClient `Scriptgen` base client.
 */
export abstract class Scriptgen {
    /** The stateless native bridge configuration resolved by the `Scriptgen` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Scriptgen` must be bound to a stateless native bridge.');
    }

    /** The generated `Scriptgen` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Scriptgen` must be bound to a stateless native bridge.');
    }

    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @returns The files
     */
    static async aebrew(): Promise<GeneratedFiles>;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     *
     * @returns The files
     */
    static async aebrew(storyboard: Storyboard | null): Promise<GeneratedFiles>;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     *
     * @returns The files
     */
    static async aebrew(storyboard: Storyboard | null, options: AeBrewScriptOptions | null): Promise<GeneratedFiles>;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     * @param moreOptions The remaining options (`bake`, `generate`, `project`).
     *
     * @returns The files
     */
    static async aebrew(storyboard: Storyboard | null, options: AeBrewScriptOptions | null, moreOptions?: Omit<ScriptgenAeBrewOptions, 'storyboard' | 'options'>): Promise<GeneratedFiles>;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param options `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
     *
     * @returns The files
     */
    static async aebrew(options: ScriptgenAeBrewOptions): Promise<GeneratedFiles>;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param options `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
     *
     * @returns The files
     */
    static async aebrew(...args: unknown[]): Promise<GeneratedFiles> {
        const options: ScriptgenAeBrewOptions =
            args.length === 1 && isScriptgenAeBrewOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ScriptgenAeBrewOptions)
            : args.length === 1
            ? ({ storyboard: args[0] } as ScriptgenAeBrewOptions)
            : args.length === 2
            ? ({ storyboard: args[0], options: args[1] } as ScriptgenAeBrewOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), storyboard: args[0], options: args[1] } as ScriptgenAeBrewOptions)
            : (() => {
                  throw new TypeError(`aebrew: unsupported arguments`);
              })();
        return new ScriptgenAPI(this.configuration).aebrew(options);
    }

    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     *
     * @returns The file
     */
    static async sdk(project: AeProject): Promise<GeneratedFile>;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     * @param language The language to emit.
     *
     * @returns The file
     */
    static async sdk(project: AeProject, language: SdkLanguage): Promise<GeneratedFile>;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     * @param language The language to emit.
     * @param module The module (class/constant) name (`AeProject` by default).
     *
     * @returns The file
     */
    static async sdk(project: AeProject, language: SdkLanguage, module: string | null): Promise<GeneratedFile>;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param options `Scriptgen.sdk`.
     *
     * @returns The file
     */
    static async sdk(options: ScriptgenSdkOptions): Promise<GeneratedFile>;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param options `Scriptgen.sdk`.
     *
     * @returns The file
     */
    static async sdk(...args: unknown[]): Promise<GeneratedFile> {
        const options: ScriptgenSdkOptions =
            args.length === 1 && isScriptgenSdkOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ project: args[0] } as ScriptgenSdkOptions)
            : args.length === 2
            ? ({ project: args[0], language: args[1] } as ScriptgenSdkOptions)
            : args.length === 3
            ? ({ project: args[0], language: args[1], module: args[2] } as ScriptgenSdkOptions)
            : (() => {
                  throw new TypeError(`sdk: unsupported arguments`);
              })();
        return new ScriptgenAPI(this.configuration).sdk(options);
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @returns The files
     */
    static async storybrew(): Promise<GeneratedFiles>;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     *
     * @returns The files
     */
    static async storybrew(storyboard: Storyboard | null): Promise<GeneratedFiles>;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     *
     * @returns The files
     */
    static async storybrew(storyboard: Storyboard | null, options: StorybrewScriptOptions | null): Promise<GeneratedFiles>;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     * @param moreOptions The remaining options (`bake`, `generate`, `project`).
     *
     * @returns The files
     */
    static async storybrew(storyboard: Storyboard | null, options: StorybrewScriptOptions | null, moreOptions?: Omit<ScriptgenStorybrewOptions, 'storyboard' | 'options'>): Promise<GeneratedFiles>;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param options `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).
     *
     * @returns The files
     */
    static async storybrew(options: ScriptgenStorybrewOptions): Promise<GeneratedFiles>;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param options `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).
     *
     * @returns The files
     */
    static async storybrew(...args: unknown[]): Promise<GeneratedFiles> {
        const options: ScriptgenStorybrewOptions =
            args.length === 1 && isScriptgenStorybrewOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ScriptgenStorybrewOptions)
            : args.length === 1
            ? ({ storyboard: args[0] } as ScriptgenStorybrewOptions)
            : args.length === 2
            ? ({ storyboard: args[0], options: args[1] } as ScriptgenStorybrewOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), storyboard: args[0], options: args[1] } as ScriptgenStorybrewOptions)
            : (() => {
                  throw new TypeError(`storybrew: unsupported arguments`);
              })();
        return new ScriptgenAPI(this.configuration).storybrew(options);
    }
}
