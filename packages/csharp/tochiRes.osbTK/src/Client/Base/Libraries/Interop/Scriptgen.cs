#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Scriptgen` base client.
/// </summary>
public abstract class Scriptgen
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Scriptgen` API client bound to the stateless native bridge.</summary>
    protected static ScriptgenAPI Api =>
        new ScriptgenAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
    /// </summary>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Aebrew() =>
        Aebrew(new ScriptgenAeBrewOptions {  });

    /// <summary>
    /// Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
    /// </summary>
    /// <param name="storyboard">The storyboard to mirror.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Aebrew(Model.Storyboard storyboard) =>
        Aebrew(new ScriptgenAeBrewOptions { Storyboard = storyboard });

    /// <summary>
    /// Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
    /// </summary>
    /// <param name="storyboard">The storyboard to mirror.</param>
    /// <param name="options">The script options.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Aebrew(Model.Storyboard storyboard, Model.AeBrewScriptOptions options) =>
        Aebrew(new ScriptgenAeBrewOptions { Storyboard = storyboard, Options = options });

    /// <summary>
    /// Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
    /// </summary>
    /// <param name="storyboard">The storyboard to mirror.</param>
    /// <param name="options">The script options.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Aebrew(Model.Storyboard storyboard, Model.AeBrewScriptOptions options, ScriptgenAeBrewOptions moreOptions)
    {
        moreOptions.Storyboard = storyboard;
        moreOptions.Options = options;
        return Aebrew(moreOptions);
    }

    /// <summary>
    /// Emit an AeBrew effect: the entry `AeToOsbGenerator` plus the editable source class in `scriptslibrary/`.
    /// </summary>
    /// <param name="options">`Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Aebrew(ScriptgenAeBrewOptions options) => Api.Aebrew(new Model.ScriptgenAeBrewRequest(bake: options.Bake, generate: options.Generate, options: options.Options, project: options.Project, storyboard: options.Storyboard));

    /// <summary>
    /// Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
    /// </summary>
    /// <param name="project">The After Effects project.</param>
    /// <returns>The file</returns>
    public static Model.GeneratedFile Sdk(Model.AeProject project) =>
        Sdk(new ScriptgenSdkOptions { Project = project });

    /// <summary>
    /// Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
    /// </summary>
    /// <param name="project">The After Effects project.</param>
    /// <param name="language">The language to emit.</param>
    /// <returns>The file</returns>
    public static Model.GeneratedFile Sdk(Model.AeProject project, Model.SdkLanguage? language) =>
        Sdk(new ScriptgenSdkOptions { Project = project, Language = language });

    /// <summary>
    /// Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
    /// </summary>
    /// <param name="project">The After Effects project.</param>
    /// <param name="language">The language to emit.</param>
    /// <param name="module">The module (class/constant) name (`AeProject` by default).</param>
    /// <returns>The file</returns>
    public static Model.GeneratedFile Sdk(Model.AeProject project, Model.SdkLanguage? language, string module) =>
        Sdk(new ScriptgenSdkOptions { Project = project, Language = language, Module = module });

    /// <summary>
    /// Emit typed accessors (composition and layer constants) for an After Effects project in an SDK language.
    /// </summary>
    /// <param name="options">`Scriptgen.sdk`.</param>
    /// <returns>The file</returns>
    public static Model.GeneratedFile Sdk(ScriptgenSdkOptions options) => Api.Sdk(new Model.ScriptgenSdkRequest(language: options.Language, module: options.Module, project: options.Project));

    /// <summary>
    /// Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create&lt;Layer&gt;` function per layer.
    /// </summary>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Storybrew() =>
        Storybrew(new ScriptgenStorybrewOptions {  });

    /// <summary>
    /// Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create&lt;Layer&gt;` function per layer.
    /// </summary>
    /// <param name="storyboard">The storyboard to mirror.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Storybrew(Model.Storyboard storyboard) =>
        Storybrew(new ScriptgenStorybrewOptions { Storyboard = storyboard });

    /// <summary>
    /// Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create&lt;Layer&gt;` function per layer.
    /// </summary>
    /// <param name="storyboard">The storyboard to mirror.</param>
    /// <param name="options">The script options.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Storybrew(Model.Storyboard storyboard, Model.StorybrewScriptOptions options) =>
        Storybrew(new ScriptgenStorybrewOptions { Storyboard = storyboard, Options = options });

    /// <summary>
    /// Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create&lt;Layer&gt;` function per layer.
    /// </summary>
    /// <param name="storyboard">The storyboard to mirror.</param>
    /// <param name="options">The script options.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Storybrew(Model.Storyboard storyboard, Model.StorybrewScriptOptions options, ScriptgenStorybrewOptions moreOptions)
    {
        moreOptions.Storyboard = storyboard;
        moreOptions.Options = options;
        return Storybrew(moreOptions);
    }

    /// <summary>
    /// Emit a storybrew effect: the entry `StoryboardObjectGenerator` plus an editable source class with one file per composition and a `Create&lt;Layer&gt;` function per layer.
    /// </summary>
    /// <param name="options">`Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard` composition) or from baking `project` (one source file per composition).</param>
    /// <returns>The files</returns>
    public static Model.GeneratedFiles Storybrew(ScriptgenStorybrewOptions options) => Api.Storybrew(new Model.ScriptgenStorybrewRequest(bake: options.Bake, generate: options.Generate, options: options.Options, project: options.Project, storyboard: options.Storyboard));
}
