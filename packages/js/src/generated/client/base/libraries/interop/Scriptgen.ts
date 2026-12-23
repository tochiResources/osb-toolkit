import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ScriptgenAPI } from '../../../../api/interop/ScriptgenAPI';
import type { AeBrewScriptOptions } from '../../../../models/interop/AeBrewScriptOptions';
import type { AeProject } from '../../../../models/interop/AeProject';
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
    static aebrew(): GeneratedFiles;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     *
     * @returns The files
     */
    static aebrew(storyboard: Storyboard | null): GeneratedFiles;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     *
     * @returns The files
     */
    static aebrew(storyboard: Storyboard | null, options: AeBrewScriptOptions | null): GeneratedFiles;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     * @param moreOptions The remaining options (`bake`, `generate`, `project`).
     *
     * @returns The files
     */
    static aebrew(storyboard: Storyboard | null, options: AeBrewScriptOptions | null, moreOptions?: Omit<ScriptgenAeBrewOptions, 'storyboard' | 'options'>): GeneratedFiles;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param options `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
     *
     * @returns The files
     */
    static aebrew(options: ScriptgenAeBrewOptions): GeneratedFiles;
    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param options `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
     *
     * @returns The files
     */
    static aebrew(...args: unknown[]): GeneratedFiles {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ScriptgenAPI(this.configuration).aebrew(options));
    }

    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     *
     * @returns The file
     */
    static sdk(project: AeProject): GeneratedFile;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     * @param language The language to emit.
     *
     * @returns The file
     */
    static sdk(project: AeProject, language: SdkLanguage): GeneratedFile;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     * @param language The language to emit.
     * @param module The module (class/constant) name (`AeProject` by default).
     *
     * @returns The file
     */
    static sdk(project: AeProject, language: SdkLanguage, module: string | null): GeneratedFile;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param options `Scriptgen.sdk`.
     *
     * @returns The file
     */
    static sdk(options: ScriptgenSdkOptions): GeneratedFile;
    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param options `Scriptgen.sdk`.
     *
     * @returns The file
     */
    static sdk(...args: unknown[]): GeneratedFile {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ScriptgenAPI(this.configuration).sdk(options));
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @returns The files
     */
    static storybrew(): GeneratedFiles;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     *
     * @returns The files
     */
    static storybrew(storyboard: Storyboard | null): GeneratedFiles;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     *
     * @returns The files
     */
    static storybrew(storyboard: Storyboard | null, options: StorybrewScriptOptions | null): GeneratedFiles;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     * @param moreOptions The remaining options (`bake`, `generate`, `project`).
     *
     * @returns The files
     */
    static storybrew(storyboard: Storyboard | null, options: StorybrewScriptOptions | null, moreOptions?: Omit<ScriptgenStorybrewOptions, 'storyboard' | 'options'>): GeneratedFiles;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param options `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).
     *
     * @returns The files
     */
    static storybrew(options: ScriptgenStorybrewOptions): GeneratedFiles;
    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param options `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).
     *
     * @returns The files
     */
    static storybrew(...args: unknown[]): GeneratedFiles {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ScriptgenAPI(this.configuration).storybrew(options));
    }
}
