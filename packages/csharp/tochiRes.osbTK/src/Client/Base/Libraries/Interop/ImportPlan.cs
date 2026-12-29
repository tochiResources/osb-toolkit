#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ImportPlan` base client.
/// </summary>
public abstract class ImportPlan
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ImportPlan` API client bound to the stateless native bridge.</summary>
    protected static ImportPlanAPI Api =>
        new ImportPlanAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
    /// </summary>
    /// <returns>The storyboard and bake report</returns>
    public static Model.AeBakeResult BakeAeProject() =>
        BakeAeProject(new ImportPlanFromAeProjectOptions {  });

    /// <summary>
    /// Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <returns>The storyboard and bake report</returns>
    public static Model.AeBakeResult BakeAeProject(Model.AeProject project) =>
        BakeAeProject(new ImportPlanFromAeProjectOptions { Project = project });

    /// <summary>
    /// Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <param name="options">The baking options.</param>
    /// <returns>The storyboard and bake report</returns>
    public static Model.AeBakeResult BakeAeProject(Model.AeProject project, Model.AeStoryboardOptions options) =>
        BakeAeProject(new ImportPlanFromAeProjectOptions { Project = project, Options = options });

    /// <summary>
    /// Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <param name="options">The baking options.</param>
    /// <param name="generate">Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.</param>
    /// <returns>The storyboard and bake report</returns>
    public static Model.AeBakeResult BakeAeProject(Model.AeProject project, Model.AeStoryboardOptions options, Model.GenerateOptions generate) =>
        BakeAeProject(new ImportPlanFromAeProjectOptions { Project = project, Options = options, Generate = generate });

    /// <summary>
    /// Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <param name="options">The baking options.</param>
    /// <param name="generate">Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The storyboard and bake report</returns>
    public static Model.AeBakeResult BakeAeProject(Model.AeProject project, Model.AeStoryboardOptions options, Model.GenerateOptions generate, ImportPlanFromAeProjectOptions moreOptions)
    {
        moreOptions.Project = project;
        moreOptions.Options = options;
        moreOptions.Generate = generate;
        return BakeAeProject(moreOptions);
    }

    /// <summary>
    /// Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
    /// </summary>
    /// <param name="options">`ImportPlan.fromAeProject`.</param>
    /// <returns>The storyboard and bake report</returns>
    public static Model.AeBakeResult BakeAeProject(ImportPlanFromAeProjectOptions options) => Api.BakeAeProject(new Model.ImportPlanFromAeProjectRequest(exportSettings: options.ExportSettings, generate: options.Generate, options: options.Options, project: options.Project, snapshot: options.Snapshot));

    /// <summary>
    /// The storyboard base name for a mapset folder and optional beatmap metadata: `&lt;mapsetId&gt; &lt;artist&gt; - &lt;title&gt;`.
    /// </summary>
    /// <param name="mapset">The mapset folder name (e.g. `37292 Chata - Remind`).</param>
    /// <returns>The base name</returns>
    public static string BaseName(string mapset) =>
        BaseName(new ImportPlanBaseNameOptions { Mapset = mapset });

    /// <summary>
    /// The storyboard base name for a mapset folder and optional beatmap metadata: `&lt;mapsetId&gt; &lt;artist&gt; - &lt;title&gt;`.
    /// </summary>
    /// <param name="mapset">The mapset folder name (e.g. `37292 Chata - Remind`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The base name</returns>
    public static string BaseName(string mapset, ImportPlanBaseNameOptions options)
    {
        options.Mapset = mapset;
        return BaseName(options);
    }

    /// <summary>
    /// The storyboard base name for a mapset folder and optional beatmap metadata: `&lt;mapsetId&gt; &lt;artist&gt; - &lt;title&gt;`.
    /// </summary>
    /// <param name="options">`ImportPlan.baseName`.</param>
    /// <returns>The base name</returns>
    public static string BaseName(ImportPlanBaseNameOptions options) => Api.BaseName(new Model.ImportPlanBaseNameRequest(artist: options.Artist, mapset: options.Mapset, title: options.Title)).Value;

    /// <summary>
    /// Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
    /// </summary>
    /// <returns>The import plan</returns>
    public static Model.ImportPlan Create() =>
        Create(new ImportPlanCreateOptions {  });

    /// <summary>
    /// Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
    /// </summary>
    /// <param name="storyboard">The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.</param>
    /// <returns>The import plan</returns>
    public static Model.ImportPlan Create(Model.Storyboard storyboard) =>
        Create(new ImportPlanCreateOptions { Storyboard = storyboard });

    /// <summary>
    /// Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
    /// </summary>
    /// <param name="storyboard">The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.</param>
    /// <param name="options">The plan options.</param>
    /// <returns>The import plan</returns>
    public static Model.ImportPlan Create(Model.Storyboard storyboard, Model.ImportPlanOptions options) =>
        Create(new ImportPlanCreateOptions { Storyboard = storyboard, Options = options });

    /// <summary>
    /// Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
    /// </summary>
    /// <param name="storyboard">The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.</param>
    /// <param name="options">The plan options.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The import plan</returns>
    public static Model.ImportPlan Create(Model.Storyboard storyboard, Model.ImportPlanOptions options, ImportPlanCreateOptions moreOptions)
    {
        moreOptions.Storyboard = storyboard;
        moreOptions.Options = options;
        return Create(moreOptions);
    }

    /// <summary>
    /// Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
    /// </summary>
    /// <param name="options">`ImportPlan.create`.</param>
    /// <returns>The import plan</returns>
    public static Model.ImportPlan Create(ImportPlanCreateOptions options) => Api.Create(new Model.ImportPlanCreateRequest(options: options.Options, storyboard: options.Storyboard, text: options.Text));

    /// <summary>
    /// Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
    /// </summary>
    /// <param name="plan">The plan to estimate.</param>
    /// <returns>The estimate</returns>
    public static Model.ImportEstimate Estimate(Model.ImportPlan plan) =>
        Estimate(new ImportPlanEstimateOptions { Plan = plan });

    /// <summary>
    /// Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
    /// </summary>
    /// <param name="plan">The plan to estimate.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The estimate</returns>
    public static Model.ImportEstimate Estimate(Model.ImportPlan plan, ImportPlanEstimateOptions options)
    {
        options.Plan = plan;
        return Estimate(options);
    }

    /// <summary>
    /// Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
    /// </summary>
    /// <param name="options">`ImportPlan.estimate`.</param>
    /// <returns>The estimate</returns>
    public static Model.ImportEstimate Estimate(ImportPlanEstimateOptions options) => Api.Estimate(new Model.ImportPlanEstimateRequest(maxLayersPerComp: options.MaxLayersPerComp, plan: options.Plan));

    /// <summary>
    /// Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
    /// </summary>
    /// <returns>The storyboard</returns>
    public static Model.Storyboard FromAeProject() =>
        FromAeProject(new ImportPlanFromAeProjectOptions {  });

    /// <summary>
    /// Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <returns>The storyboard</returns>
    public static Model.Storyboard FromAeProject(Model.AeProject project) =>
        FromAeProject(new ImportPlanFromAeProjectOptions { Project = project });

    /// <summary>
    /// Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <param name="options">The baking options.</param>
    /// <returns>The storyboard</returns>
    public static Model.Storyboard FromAeProject(Model.AeProject project, Model.AeStoryboardOptions options) =>
        FromAeProject(new ImportPlanFromAeProjectOptions { Project = project, Options = options });

    /// <summary>
    /// Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <param name="options">The baking options.</param>
    /// <param name="generate">Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.</param>
    /// <returns>The storyboard</returns>
    public static Model.Storyboard FromAeProject(Model.AeProject project, Model.AeStoryboardOptions options, Model.GenerateOptions generate) =>
        FromAeProject(new ImportPlanFromAeProjectOptions { Project = project, Options = options, Generate = generate });

    /// <summary>
    /// Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
    /// </summary>
    /// <param name="project">The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.</param>
    /// <param name="options">The baking options.</param>
    /// <param name="generate">Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The storyboard</returns>
    public static Model.Storyboard FromAeProject(Model.AeProject project, Model.AeStoryboardOptions options, Model.GenerateOptions generate, ImportPlanFromAeProjectOptions moreOptions)
    {
        moreOptions.Project = project;
        moreOptions.Options = options;
        moreOptions.Generate = generate;
        return FromAeProject(moreOptions);
    }

    /// <summary>
    /// Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
    /// </summary>
    /// <param name="options">`ImportPlan.fromAeProject`.</param>
    /// <returns>The storyboard</returns>
    public static Model.Storyboard FromAeProject(ImportPlanFromAeProjectOptions options) => Api.FromAeProject(new Model.ImportPlanFromAeProjectRequest(exportSettings: options.ExportSettings, generate: options.Generate, options: options.Options, project: options.Project, snapshot: options.Snapshot));
}
