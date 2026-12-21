import type { Configuration } from '../../../../runtime';
import { ImportPlanAPI } from '../../../../api/interop/ImportPlanAPI';
import type { AeBakeResult } from '../../../../models/api/interop/AeBakeResult';
import type { AeProject } from '../../../../models/interop/AeProject';
import type { AeStoryboardOptions } from '../../../../models/interop/AeStoryboardOptions';
import type { GenerateOptions } from '../../../../models/storyboard/GenerateOptions';
import type { ImportEstimate } from '../../../../models/interop/ImportEstimate';
import type { ImportPlan as ImportPlanModel } from '../../../../models/interop/ImportPlan';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { ImportPlanBaseNameOptions, ImportPlanCreateOptions, ImportPlanEstimateOptions, ImportPlanFromAeProjectOptions } from '../../../options';
import { isImportPlanBaseNameOptions, isImportPlanCreateOptions, isImportPlanEstimateOptions, isImportPlanFromAeProjectOptions } from '../../../options';

/**
 * The stateless osbClient `ImportPlan` base client.
 */
export abstract class ImportPlan {
    /** The stateless native bridge configuration resolved by the `ImportPlan` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ImportPlan` must be bound to a stateless native bridge.');
    }

    /** The generated `ImportPlan` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ImportPlan` must be bound to a stateless native bridge.');
    }

    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     *
     * @returns The storyboard and bake report
     */
    static async bakeAeProject(project: AeProject): Promise<AeBakeResult>;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     *
     * @returns The storyboard and bake report
     */
    static async bakeAeProject(project: AeProject, options: AeStoryboardOptions | null): Promise<AeBakeResult>;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     *
     * @returns The storyboard and bake report
     */
    static async bakeAeProject(project: AeProject, options: AeStoryboardOptions | null, generate: GenerateOptions | null): Promise<AeBakeResult>;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard and bake report
     */
    static async bakeAeProject(options: ImportPlanFromAeProjectOptions): Promise<AeBakeResult>;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard and bake report
     */
    static async bakeAeProject(...args: unknown[]): Promise<AeBakeResult> {
        const options: ImportPlanFromAeProjectOptions =
            args.length === 1 && isImportPlanFromAeProjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ project: args[0] } as ImportPlanFromAeProjectOptions)
            : args.length === 2
            ? ({ project: args[0], options: args[1] } as ImportPlanFromAeProjectOptions)
            : args.length === 3
            ? ({ project: args[0], options: args[1], generate: args[2] } as ImportPlanFromAeProjectOptions)
            : (() => {
                  throw new TypeError(`bakeAeProject: unsupported arguments`);
              })();
        return new ImportPlanAPI(this.configuration).bakeAeProject(options);
    }

    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param mapset The mapset folder name (e.g. `37292 Chata - Remind`).
     *
     * @returns The base name
     */
    static async baseName(mapset: string): Promise<string>;
    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param mapset The mapset folder name (e.g. `37292 Chata - Remind`).
     * @param options The remaining options (`artist`, `title`).
     *
     * @returns The base name
     */
    static async baseName(mapset: string, options?: Omit<ImportPlanBaseNameOptions, 'mapset'>): Promise<string>;
    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param options `ImportPlan.baseName`.
     *
     * @returns The base name
     */
    static async baseName(options: ImportPlanBaseNameOptions): Promise<string>;
    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param options `ImportPlan.baseName`.
     *
     * @returns The base name
     */
    static async baseName(...args: unknown[]): Promise<string> {
        const options: ImportPlanBaseNameOptions =
            args.length === 1 && isImportPlanBaseNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ mapset: args[0] } as ImportPlanBaseNameOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), mapset: args[0] } as ImportPlanBaseNameOptions)
            : (() => {
                  throw new TypeError(`baseName: unsupported arguments`);
              })();
        return (await new ImportPlanAPI(this.configuration).baseName(options)).value;
    }

    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`).
     *
     * @returns The import plan
     */
    static async create(storyboard: Storyboard): Promise<ImportPlanModel>;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`).
     * @param options The remaining options (`options`).
     *
     * @returns The import plan
     */
    static async create(storyboard: Storyboard, options?: Omit<ImportPlanCreateOptions, 'storyboard'>): Promise<ImportPlanModel>;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param options `ImportPlan.create`.
     *
     * @returns The import plan
     */
    static async create(options: ImportPlanCreateOptions): Promise<ImportPlanModel>;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param options `ImportPlan.create`.
     *
     * @returns The import plan
     */
    static async create(...args: unknown[]): Promise<ImportPlanModel> {
        const options: ImportPlanCreateOptions =
            args.length === 1 && isImportPlanCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as ImportPlanCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), storyboard: args[0] } as ImportPlanCreateOptions)
            : (() => {
                  throw new TypeError(`create: unsupported arguments`);
              })();
        return new ImportPlanAPI(this.configuration).create(options);
    }

    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param plan The plan to estimate.
     *
     * @returns The estimate
     */
    static async estimate(plan: ImportPlanModel): Promise<ImportEstimate>;
    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param plan The plan to estimate.
     * @param options The remaining options (`maxLayersPerComp`).
     *
     * @returns The estimate
     */
    static async estimate(plan: ImportPlanModel, options?: Omit<ImportPlanEstimateOptions, 'plan'>): Promise<ImportEstimate>;
    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param options `ImportPlan.estimate`.
     *
     * @returns The estimate
     */
    static async estimate(options: ImportPlanEstimateOptions): Promise<ImportEstimate>;
    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param options `ImportPlan.estimate`.
     *
     * @returns The estimate
     */
    static async estimate(...args: unknown[]): Promise<ImportEstimate> {
        const options: ImportPlanEstimateOptions =
            args.length === 1 && isImportPlanEstimateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ plan: args[0] } as ImportPlanEstimateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), plan: args[0] } as ImportPlanEstimateOptions)
            : (() => {
                  throw new TypeError(`estimate: unsupported arguments`);
              })();
        return new ImportPlanAPI(this.configuration).estimate(options);
    }

    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     *
     * @returns The storyboard
     */
    static async fromAeProject(project: AeProject): Promise<Storyboard>;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     *
     * @returns The storyboard
     */
    static async fromAeProject(project: AeProject, options: AeStoryboardOptions | null): Promise<Storyboard>;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     *
     * @returns The storyboard
     */
    static async fromAeProject(project: AeProject, options: AeStoryboardOptions | null, generate: GenerateOptions | null): Promise<Storyboard>;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard
     */
    static async fromAeProject(options: ImportPlanFromAeProjectOptions): Promise<Storyboard>;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard
     */
    static async fromAeProject(...args: unknown[]): Promise<Storyboard> {
        const options: ImportPlanFromAeProjectOptions =
            args.length === 1 && isImportPlanFromAeProjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ project: args[0] } as ImportPlanFromAeProjectOptions)
            : args.length === 2
            ? ({ project: args[0], options: args[1] } as ImportPlanFromAeProjectOptions)
            : args.length === 3
            ? ({ project: args[0], options: args[1], generate: args[2] } as ImportPlanFromAeProjectOptions)
            : (() => {
                  throw new TypeError(`fromAeProject: unsupported arguments`);
              })();
        return new ImportPlanAPI(this.configuration).fromAeProject(options);
    }
}
