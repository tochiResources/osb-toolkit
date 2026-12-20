package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ScriptgenAPI;
import moe.tochi.osbtk.model.AeBrewScriptOptions;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.AeStoryboardOptions;
import moe.tochi.osbtk.model.GenerateOptions;
import moe.tochi.osbtk.model.GeneratedFile;
import moe.tochi.osbtk.model.GeneratedFiles;
import moe.tochi.osbtk.model.ScriptgenAeBrewRequest;
import moe.tochi.osbtk.model.ScriptgenSdkRequest;
import moe.tochi.osbtk.model.ScriptgenStorybrewRequest;
import moe.tochi.osbtk.model.SdkLanguage;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.StorybrewScriptOptions;
import moe.tochi.osbtk.client.ScriptgenAeBrewOptions;
import moe.tochi.osbtk.client.ScriptgenSdkOptions;
import moe.tochi.osbtk.client.ScriptgenStorybrewOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Scriptgen` base client.
 */
public abstract class Scriptgen {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles aebrew() throws ApiException {
        return aebrew(ScriptgenAeBrewOptions.builder().build());
    }

    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles aebrew(Storyboard storyboard) throws ApiException {
        return aebrew(ScriptgenAeBrewOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles aebrew(Storyboard storyboard, AeBrewScriptOptions options) throws ApiException {
        return aebrew(ScriptgenAeBrewOptions.builder().storyboard(storyboard).options(options).build());
    }

    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles aebrew(Storyboard storyboard, AeBrewScriptOptions options, ScriptgenAeBrewOptions.Builder moreOptions) throws ApiException {
        return aebrew(moreOptions.storyboard(storyboard).options(options).build());
    }

    /**
     * Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
     *
     * @param options `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles aebrew(ScriptgenAeBrewOptions options) throws ApiException {
        return new ScriptgenAPI(configuration()).aebrew(new ScriptgenAeBrewRequest()
            .bake(options.bake)
            .generate(options.generate)
            .options(options.options)
            .project(options.project)
            .storyboard(options.storyboard));
    }

    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     *
     * @return The file
     */
    public static moe.tochi.osbtk.model.GeneratedFile sdk(AeProject project) throws ApiException {
        return sdk(ScriptgenSdkOptions.builder().project(project).build());
    }

    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     * @param language The language to emit.
     *
     * @return The file
     */
    public static moe.tochi.osbtk.model.GeneratedFile sdk(AeProject project, SdkLanguage language) throws ApiException {
        return sdk(ScriptgenSdkOptions.builder().project(project).language(language).build());
    }

    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param project The After Effects project.
     * @param language The language to emit.
     * @param module The module (class/constant) name (`AeProject` by default).
     *
     * @return The file
     */
    public static moe.tochi.osbtk.model.GeneratedFile sdk(AeProject project, SdkLanguage language, String module) throws ApiException {
        return sdk(ScriptgenSdkOptions.builder().project(project).language(language).module(module).build());
    }

    /**
     * Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
     *
     * @param options `Scriptgen.sdk`.
     *
     * @return The file
     */
    public static moe.tochi.osbtk.model.GeneratedFile sdk(ScriptgenSdkOptions options) throws ApiException {
        return new ScriptgenAPI(configuration()).sdk(new ScriptgenSdkRequest()
            .language(options.language)
            .module(options.module)
            .project(options.project));
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles storybrew() throws ApiException {
        return storybrew(ScriptgenStorybrewOptions.builder().build());
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles storybrew(Storyboard storyboard) throws ApiException {
        return storybrew(ScriptgenStorybrewOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles storybrew(Storyboard storyboard, StorybrewScriptOptions options) throws ApiException {
        return storybrew(ScriptgenStorybrewOptions.builder().storyboard(storyboard).options(options).build());
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param storyboard The storyboard to mirror.
     * @param options The script options.
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles storybrew(Storyboard storyboard, StorybrewScriptOptions options, ScriptgenStorybrewOptions.Builder moreOptions) throws ApiException {
        return storybrew(moreOptions.storyboard(storyboard).options(options).build());
    }

    /**
     * Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create<Layer>` function per layer.
     *
     * @param options `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).
     *
     * @return The files
     */
    public static moe.tochi.osbtk.model.GeneratedFiles storybrew(ScriptgenStorybrewOptions options) throws ApiException {
        return new ScriptgenAPI(configuration()).storybrew(new ScriptgenStorybrewRequest()
            .bake(options.bake)
            .generate(options.generate)
            .options(options.options)
            .project(options.project)
            .storyboard(options.storyboard));
    }
}
