package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImportPlanAPI;
import moe.tochi.osbtk.model.AeBakeResult;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.AeStoryboardOptions;
import moe.tochi.osbtk.model.GenerateOptions;
import moe.tochi.osbtk.model.ImportEstimate;
import moe.tochi.osbtk.model.ImportPlanBaseNameRequest;
import moe.tochi.osbtk.model.ImportPlanCreateRequest;
import moe.tochi.osbtk.model.ImportPlanEstimateRequest;
import moe.tochi.osbtk.model.ImportPlanFromAeProjectRequest;
import moe.tochi.osbtk.model.ImportPlanOptions;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.ImportPlanBaseNameOptions;
import moe.tochi.osbtk.client.ImportPlanCreateOptions;
import moe.tochi.osbtk.client.ImportPlanEstimateOptions;
import moe.tochi.osbtk.client.ImportPlanFromAeProjectOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `ImportPlan` base client.
 */
public abstract class ImportPlan {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     *
     * @return The storyboard and bake report
     */
    public static moe.tochi.osbtk.model.AeBakeResult bakeAeProject(AeProject project) throws ApiException {
        return bakeAeProject(ImportPlanFromAeProjectOptions.builder().project(project).build());
    }

    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     *
     * @return The storyboard and bake report
     */
    public static moe.tochi.osbtk.model.AeBakeResult bakeAeProject(AeProject project, AeStoryboardOptions options) throws ApiException {
        return bakeAeProject(ImportPlanFromAeProjectOptions.builder().project(project).options(options).build());
    }

    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     *
     * @return The storyboard and bake report
     */
    public static moe.tochi.osbtk.model.AeBakeResult bakeAeProject(AeProject project, AeStoryboardOptions options, GenerateOptions generate) throws ApiException {
        return bakeAeProject(ImportPlanFromAeProjectOptions.builder().project(project).options(options).generate(generate).build());
    }

    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @return The storyboard and bake report
     */
    public static moe.tochi.osbtk.model.AeBakeResult bakeAeProject(ImportPlanFromAeProjectOptions options) throws ApiException {
        return new ImportPlanAPI(configuration()).bakeAeProject(new ImportPlanFromAeProjectRequest()
            .generate(options.generate)
            .options(options.options)
            .project(options.project));
    }

    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param mapset The mapset folder name (e.g. `37292 Chata - Remind`).
     *
     * @return The base name
     */
    public static String baseName(String mapset) throws ApiException {
        return baseName(ImportPlanBaseNameOptions.builder().mapset(mapset).build());
    }

    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param mapset The mapset folder name (e.g. `37292 Chata - Remind`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The base name
     */
    public static String baseName(String mapset, ImportPlanBaseNameOptions.Builder options) throws ApiException {
        return baseName(options.mapset(mapset).build());
    }

    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param options `ImportPlan.baseName`.
     *
     * @return The base name
     */
    public static String baseName(ImportPlanBaseNameOptions options) throws ApiException {
        return new ImportPlanAPI(configuration()).baseName(new ImportPlanBaseNameRequest()
            .artist(options.artist)
            .mapset(options.mapset)
            .title(options.title)).getValue();
    }

    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`).
     *
     * @return The import plan
     */
    public static moe.tochi.osbtk.model.ImportPlan create(Storyboard storyboard) throws ApiException {
        return create(ImportPlanCreateOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The import plan
     */
    public static moe.tochi.osbtk.model.ImportPlan create(Storyboard storyboard, ImportPlanCreateOptions.Builder options) throws ApiException {
        return create(options.storyboard(storyboard).build());
    }

    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param options `ImportPlan.create`.
     *
     * @return The import plan
     */
    public static moe.tochi.osbtk.model.ImportPlan create(ImportPlanCreateOptions options) throws ApiException {
        return new ImportPlanAPI(configuration()).create(new ImportPlanCreateRequest()
            .options(options.options)
            .storyboard(options.storyboard));
    }

    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param plan The plan to estimate.
     *
     * @return The estimate
     */
    public static moe.tochi.osbtk.model.ImportEstimate estimate(moe.tochi.osbtk.model.ImportPlan plan) throws ApiException {
        return estimate(ImportPlanEstimateOptions.builder().plan(plan).build());
    }

    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param plan The plan to estimate.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The estimate
     */
    public static moe.tochi.osbtk.model.ImportEstimate estimate(moe.tochi.osbtk.model.ImportPlan plan, ImportPlanEstimateOptions.Builder options) throws ApiException {
        return estimate(options.plan(plan).build());
    }

    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param options `ImportPlan.estimate`.
     *
     * @return The estimate
     */
    public static moe.tochi.osbtk.model.ImportEstimate estimate(ImportPlanEstimateOptions options) throws ApiException {
        return new ImportPlanAPI(configuration()).estimate(new ImportPlanEstimateRequest()
            .maxLayersPerComp(options.maxLayersPerComp)
            .plan(options.plan));
    }

    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     *
     * @return The storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard fromAeProject(AeProject project) throws ApiException {
        return fromAeProject(ImportPlanFromAeProjectOptions.builder().project(project).build());
    }

    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     *
     * @return The storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard fromAeProject(AeProject project, AeStoryboardOptions options) throws ApiException {
        return fromAeProject(ImportPlanFromAeProjectOptions.builder().project(project).options(options).build());
    }

    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     *
     * @return The storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard fromAeProject(AeProject project, AeStoryboardOptions options, GenerateOptions generate) throws ApiException {
        return fromAeProject(ImportPlanFromAeProjectOptions.builder().project(project).options(options).generate(generate).build());
    }

    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @return The storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard fromAeProject(ImportPlanFromAeProjectOptions options) throws ApiException {
        return new ImportPlanAPI(configuration()).fromAeProject(new ImportPlanFromAeProjectRequest()
            .generate(options.generate)
            .options(options.options)
            .project(options.project));
    }
}
