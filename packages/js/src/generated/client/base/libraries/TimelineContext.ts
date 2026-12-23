import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { TimelineContextAPI } from '../../../api/timeline/TimelineContextAPI';
import type { Beatmap } from '../../../models/beatmap/Beatmap';
import type { Mapset } from '../../../models/timeline/Mapset';
import type { OptionalBeatmapResult } from '../../../models/api/beatmap/OptionalBeatmapResult';
import type { Scene } from '../../../models/scene/Scene';
import type { TimelineContext as TimelineContextModel } from '../../../models/timeline/TimelineContext';
import type { TimelineContextInfo } from '../../../models/timeline/TimelineContextInfo';
import type { TimelineContextAddSceneOptions, TimelineContextAssignDifficultyOptions, TimelineContextAssignMapsetOptions, TimelineContextCreateOptions, TimelineContextOptions, TimelineContextSelectDifficultyOptions, TimelineContextSelectMapsetOptions, TimelineContextTimeOptions } from '../../options';
import { isTimelineContextAddSceneOptions, isTimelineContextAssignDifficultyOptions, isTimelineContextAssignMapsetOptions, isTimelineContextCreateOptions, isTimelineContextOptions, isTimelineContextSelectDifficultyOptions, isTimelineContextSelectMapsetOptions, isTimelineContextTimeOptions } from '../../options';

/**
 * The stateless osbClient `TimelineContext` base client.
 */
export abstract class TimelineContext {
    /** The stateless native bridge configuration resolved by the `TimelineContext` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `TimelineContext` must be bound to a stateless native bridge.');
    }

    /** The generated `TimelineContext` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `TimelineContext` must be bound to a stateless native bridge.');
    }

    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param timeline The timeline to inspect.
     *
     * @returns The active beatmap selected by the timeline context
     */
    static activeBeatmap(timeline: TimelineContextModel): OptionalBeatmapResult;
    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param options A timeline inspection request.
     *
     * @returns The active beatmap selected by the timeline context
     */
    static activeBeatmap(options: TimelineContextOptions): OptionalBeatmapResult;
    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param options A timeline inspection request.
     *
     * @returns The active beatmap selected by the timeline context
     */
    static activeBeatmap(...args: unknown[]): OptionalBeatmapResult {
        const options: TimelineContextOptions =
            args.length === 1 && isTimelineContextOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineContextOptions)
            : (() => {
                  throw new TypeError(`activeBeatmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).activeBeatmap(options));
    }

    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param timeline The timeline to update.
     * @param scene The scene to add.
     *
     * @returns The timeline with the scene added
     */
    static addScene(timeline: TimelineContextModel, scene: Scene): TimelineContextModel;
    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param options Wire request for `TimelineContext.addScene` with its payload fields.
     *
     * @returns The timeline with the scene added
     */
    static addScene(options: TimelineContextAddSceneOptions): TimelineContextModel;
    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param options Wire request for `TimelineContext.addScene` with its payload fields.
     *
     * @returns The timeline with the scene added
     */
    static addScene(...args: unknown[]): TimelineContextModel {
        const options: TimelineContextAddSceneOptions =
            args.length === 1 && isTimelineContextAddSceneOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], scene: args[1] } as TimelineContextAddSceneOptions)
            : (() => {
                  throw new TypeError(`addScene: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).addScene(options));
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     *
     * @returns The timeline with the difficulty assigned
     */
    static assignDifficulty(timeline: TimelineContextModel, beatmap: Beatmap): TimelineContextModel;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param options The remaining options (`mapset`, `select`).
     *
     * @returns The timeline with the difficulty assigned
     */
    static assignDifficulty(timeline: TimelineContextModel, beatmap: Beatmap, options?: Omit<TimelineContextAssignDifficultyOptions, 'timeline' | 'beatmap'>): TimelineContextModel;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty assigned
     */
    static assignDifficulty(options: TimelineContextAssignDifficultyOptions): TimelineContextModel;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty assigned
     */
    static assignDifficulty(...args: unknown[]): TimelineContextModel {
        const options: TimelineContextAssignDifficultyOptions =
            args.length === 1 && isTimelineContextAssignDifficultyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], beatmap: args[1] } as TimelineContextAssignDifficultyOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), timeline: args[0], beatmap: args[1] } as TimelineContextAssignDifficultyOptions)
            : (() => {
                  throw new TypeError(`assignDifficulty: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).assignDifficulty(options));
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param mapset The mapset to assign (replaces a same-named mapset).
     *
     * @returns The timeline with the mapset assigned
     */
    static assignMapset(timeline: TimelineContextModel, mapset: Mapset): TimelineContextModel;
    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param mapset The mapset to assign (replaces a same-named mapset).
     * @param options The remaining options (`select`).
     *
     * @returns The timeline with the mapset assigned
     */
    static assignMapset(timeline: TimelineContextModel, mapset: Mapset, options?: Omit<TimelineContextAssignMapsetOptions, 'timeline' | 'mapset'>): TimelineContextModel;
    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignMapset` with its payload fields.
     *
     * @returns The timeline with the mapset assigned
     */
    static assignMapset(options: TimelineContextAssignMapsetOptions): TimelineContextModel;
    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignMapset` with its payload fields.
     *
     * @returns The timeline with the mapset assigned
     */
    static assignMapset(...args: unknown[]): TimelineContextModel {
        const options: TimelineContextAssignMapsetOptions =
            args.length === 1 && isTimelineContextAssignMapsetOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], mapset: args[1] } as TimelineContextAssignMapsetOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), timeline: args[0], mapset: args[1] } as TimelineContextAssignMapsetOptions)
            : (() => {
                  throw new TypeError(`assignMapset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).assignMapset(options));
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     *
     * @returns The timeline context information
     */
    static contextInfo(timeline: TimelineContextModel): TimelineContextInfo;
    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     * @param options The remaining options (`time`).
     *
     * @returns The timeline context information
     */
    static contextInfo(timeline: TimelineContextModel, options?: Omit<TimelineContextTimeOptions, 'timeline'>): TimelineContextInfo;
    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param options A timeline context info query at a time.
     *
     * @returns The timeline context information
     */
    static contextInfo(options: TimelineContextTimeOptions): TimelineContextInfo;
    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param options A timeline context info query at a time.
     *
     * @returns The timeline context information
     */
    static contextInfo(...args: unknown[]): TimelineContextInfo {
        const options: TimelineContextTimeOptions =
            args.length === 1 && isTimelineContextTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineContextTimeOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), timeline: args[0] } as TimelineContextTimeOptions)
            : (() => {
                  throw new TypeError(`contextInfo: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).contextInfo(options));
    }

    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @returns The new timeline context
     */
    static create(): TimelineContextModel;
    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     *
     * @returns The new timeline context
     */
    static create(endTime: number | null): TimelineContextModel;
    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param options The remaining options (`index`, `name`, `startTime`).
     *
     * @returns The new timeline context
     */
    static create(endTime: number | null, options?: Omit<TimelineContextCreateOptions, 'endTime'>): TimelineContextModel;
    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param options Wire request for `TimelineContext.create` with its payload fields.
     *
     * @returns The new timeline context
     */
    static create(options: TimelineContextCreateOptions): TimelineContextModel;
    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param options Wire request for `TimelineContext.create` with its payload fields.
     *
     * @returns The new timeline context
     */
    static create(...args: unknown[]): TimelineContextModel {
        const options: TimelineContextCreateOptions =
            args.length === 1 && isTimelineContextCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as TimelineContextCreateOptions)
            : args.length === 1
            ? ({ endTime: args[0] } as TimelineContextCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), endTime: args[0] } as TimelineContextCreateOptions)
            : (() => {
                  throw new TypeError(`create: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).create(options));
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param timeline The timeline to update.
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     *
     * @returns The timeline with the difficulty selected
     */
    static selectDifficulty(timeline: TimelineContextModel, difficulty: string): TimelineContextModel;
    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param timeline The timeline to update.
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param options The remaining options (`mapset`).
     *
     * @returns The timeline with the difficulty selected
     */
    static selectDifficulty(timeline: TimelineContextModel, difficulty: string, options?: Omit<TimelineContextSelectDifficultyOptions, 'timeline' | 'difficulty'>): TimelineContextModel;
    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param options Wire request for `TimelineContext.selectDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty selected
     */
    static selectDifficulty(options: TimelineContextSelectDifficultyOptions): TimelineContextModel;
    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param options Wire request for `TimelineContext.selectDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty selected
     */
    static selectDifficulty(...args: unknown[]): TimelineContextModel {
        const options: TimelineContextSelectDifficultyOptions =
            args.length === 1 && isTimelineContextSelectDifficultyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], difficulty: args[1] } as TimelineContextSelectDifficultyOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), timeline: args[0], difficulty: args[1] } as TimelineContextSelectDifficultyOptions)
            : (() => {
                  throw new TypeError(`selectDifficulty: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).selectDifficulty(options));
    }

    /**
     * Switch a timeline's active mapset by name.
     *
     * @param timeline The timeline to update.
     * @param name The mapset name to activate.
     *
     * @returns The timeline with the mapset selected
     */
    static selectMapset(timeline: TimelineContextModel, name: string): TimelineContextModel;
    /**
     * Switch a timeline's active mapset by name.
     *
     * @param options Wire request for `TimelineContext.selectMapset` with its payload fields.
     *
     * @returns The timeline with the mapset selected
     */
    static selectMapset(options: TimelineContextSelectMapsetOptions): TimelineContextModel;
    /**
     * Switch a timeline's active mapset by name.
     *
     * @param options Wire request for `TimelineContext.selectMapset` with its payload fields.
     *
     * @returns The timeline with the mapset selected
     */
    static selectMapset(...args: unknown[]): TimelineContextModel {
        const options: TimelineContextSelectMapsetOptions =
            args.length === 1 && isTimelineContextSelectMapsetOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], name: args[1] } as TimelineContextSelectMapsetOptions)
            : (() => {
                  throw new TypeError(`selectMapset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineContextAPI(this.configuration).selectMapset(options));
    }
}
