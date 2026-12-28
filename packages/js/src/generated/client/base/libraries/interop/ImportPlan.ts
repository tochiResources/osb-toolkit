import type { Configuration } from '../../../../runtime';
import { ImportPlanAPI } from '../../../../api/interop/ImportPlanAPI';
import type { AeBakeResult } from '../../../../models/api/interop/AeBakeResult';
import type { AeProject } from '../../../../models/interop/AeProject';
import type { AeStoryboardOptions } from '../../../../models/interop/AeStoryboardOptions';
import type { GenerateOptions } from '../../../../models/storyboard/GenerateOptions';
import type { ImportEstimate } from '../../../../models/interop/ImportEstimate';
import type { ImportPlan as ImportPlanModel } from '../../../../models/interop/ImportPlan';
import type { ImportPlanOptions } from '../../../../models/interop/ImportPlanOptions';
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
     * @returns The storyboard and bake report
     */
    static bakeAeProject(): AeBakeResult;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     *
     * @returns The storyboard and bake report
     */
    static bakeAeProject(project: AeProject | null): AeBakeResult;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     * @param options The baking options.
     *
     * @returns The storyboard and bake report
     */
    static bakeAeProject(project: AeProject | null, options: AeStoryboardOptions | null): AeBakeResult;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     *
     * @returns The storyboard and bake report
     */
    static bakeAeProject(project: AeProject | null, options: AeStoryboardOptions | null, generate: GenerateOptions | null): AeBakeResult;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     * @param moreOptions The remaining options (`exportSettings`, `snapshot`).
     *
     * @returns The storyboard and bake report
     */
    static bakeAeProject(project: AeProject | null, options: AeStoryboardOptions | null, generate: GenerateOptions | null, moreOptions?: Omit<ImportPlanFromAeProjectOptions, 'project' | 'options' | 'generate'>): AeBakeResult;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard and bake report
     */
    static bakeAeProject(options: ImportPlanFromAeProjectOptions): AeBakeResult;
    /**
     * Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard and bake report
     */
    static bakeAeProject(...args: unknown[]): AeBakeResult {
        const options: ImportPlanFromAeProjectOptions =
            args.length === 1 && isImportPlanFromAeProjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ImportPlanFromAeProjectOptions)
            : args.length === 1
            ? ({ project: args[0] } as ImportPlanFromAeProjectOptions)
            : args.length === 2
            ? ({ project: args[0], options: args[1] } as ImportPlanFromAeProjectOptions)
            : args.length === 3
            ? ({ project: args[0], options: args[1], generate: args[2] } as ImportPlanFromAeProjectOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), project: args[0], options: args[1], generate: args[2] } as ImportPlanFromAeProjectOptions)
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
    static baseName(mapset: string): string;
    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param mapset The mapset folder name (e.g. `37292 Chata - Remind`).
     * @param options The remaining options (`artist`, `title`).
     *
     * @returns The base name
     */
    static baseName(mapset: string, options?: Omit<ImportPlanBaseNameOptions, 'mapset'>): string;
    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param options `ImportPlan.baseName`.
     *
     * @returns The base name
     */
    static baseName(options: ImportPlanBaseNameOptions): string;
    /**
     * The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.
     *
     * @param options `ImportPlan.baseName`.
     *
     * @returns The base name
     */
    static baseName(...args: unknown[]): string {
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
        return new ImportPlanAPI(this.configuration).baseName(options).value;
    }

    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @returns The import plan
     */
    static create(): ImportPlanModel;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.
     *
     * @returns The import plan
     */
    static create(storyboard: Storyboard | null): ImportPlanModel;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.
     * @param options The plan options.
     *
     * @returns The import plan
     */
    static create(storyboard: Storyboard | null, options: ImportPlanOptions | null): ImportPlanModel;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param storyboard The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call.
     * @param options The plan options.
     * @param moreOptions The remaining options (`text`).
     *
     * @returns The import plan
     */
    static create(storyboard: Storyboard | null, options: ImportPlanOptions | null, moreOptions?: Omit<ImportPlanCreateOptions, 'storyboard' | 'options'>): ImportPlanModel;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param options `ImportPlan.create`.
     *
     * @returns The import plan
     */
    static create(options: ImportPlanCreateOptions): ImportPlanModel;
    /**
     * Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.
     *
     * @param options `ImportPlan.create`.
     *
     * @returns The import plan
     */
    static create(...args: unknown[]): ImportPlanModel {
        const options: ImportPlanCreateOptions =
            args.length === 1 && isImportPlanCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ImportPlanCreateOptions)
            : args.length === 1
            ? ({ storyboard: args[0] } as ImportPlanCreateOptions)
            : args.length === 2
            ? ({ storyboard: args[0], options: args[1] } as ImportPlanCreateOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), storyboard: args[0], options: args[1] } as ImportPlanCreateOptions)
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
    static estimate(plan: ImportPlanModel): ImportEstimate;
    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param plan The plan to estimate.
     * @param options The remaining options (`maxLayersPerComp`).
     *
     * @returns The estimate
     */
    static estimate(plan: ImportPlanModel, options?: Omit<ImportPlanEstimateOptions, 'plan'>): ImportEstimate;
    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param options `ImportPlan.estimate`.
     *
     * @returns The estimate
     */
    static estimate(options: ImportPlanEstimateOptions): ImportEstimate;
    /**
     * Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.
     *
     * @param options `ImportPlan.estimate`.
     *
     * @returns The estimate
     */
    static estimate(...args: unknown[]): ImportEstimate {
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
     * @returns The storyboard
     */
    static fromAeProject(): Storyboard;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     *
     * @returns The storyboard
     */
    static fromAeProject(project: AeProject | null): Storyboard;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     * @param options The baking options.
     *
     * @returns The storyboard
     */
    static fromAeProject(project: AeProject | null, options: AeStoryboardOptions | null): Storyboard;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     *
     * @returns The storyboard
     */
    static fromAeProject(project: AeProject | null, options: AeStoryboardOptions | null, generate: GenerateOptions | null): Storyboard;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param project The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call.
     * @param options The baking options.
     * @param generate Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.
     * @param moreOptions The remaining options (`exportSettings`, `snapshot`).
     *
     * @returns The storyboard
     */
    static fromAeProject(project: AeProject | null, options: AeStoryboardOptions | null, generate: GenerateOptions | null, moreOptions?: Omit<ImportPlanFromAeProjectOptions, 'project' | 'options' | 'generate'>): Storyboard;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard
     */
    static fromAeProject(options: ImportPlanFromAeProjectOptions): Storyboard;
    /**
     * Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).
     *
     * @param options `ImportPlan.fromAeProject`.
     *
     * @returns The storyboard
     */
    static fromAeProject(...args: unknown[]): Storyboard {
        const options: ImportPlanFromAeProjectOptions =
            args.length === 1 && isImportPlanFromAeProjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ImportPlanFromAeProjectOptions)
            : args.length === 1
            ? ({ project: args[0] } as ImportPlanFromAeProjectOptions)
            : args.length === 2
            ? ({ project: args[0], options: args[1] } as ImportPlanFromAeProjectOptions)
            : args.length === 3
            ? ({ project: args[0], options: args[1], generate: args[2] } as ImportPlanFromAeProjectOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), project: args[0], options: args[1], generate: args[2] } as ImportPlanFromAeProjectOptions)
            : (() => {
                  throw new TypeError(`fromAeProject: unsupported arguments`);
              })();
        return new ImportPlanAPI(this.configuration).fromAeProject(options);
    }
}
