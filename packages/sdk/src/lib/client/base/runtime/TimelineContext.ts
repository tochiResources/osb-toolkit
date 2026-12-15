import type { Configuration } from '../../../runtime';
import type { TimelineContextAPI } from '../../../api/TimelineContextAPI';
import type { Beatmap } from '../../../models/Beatmap';
import type { Mapset } from '../../../models/Mapset';
import type { OptionalBeatmapResult } from '../../../models/OptionalBeatmapResult';
import type { Scene } from '../../../models/Scene';
import type { SceneCameraValue } from '../../../models/SceneCameraValue';
import type { TimelineContext as TimelineContextModel } from '../../../models/TimelineContext';
import type { TimelineContextInfo } from '../../../models/TimelineContextInfo';
import type { TimelineContextAddCameraOptions, TimelineContextAddSceneOptions, TimelineContextAssignDifficultyOptions, TimelineContextAssignMapsetOptions, TimelineContextCreateOptions, TimelineContextOptions, TimelineContextSelectDifficultyOptions, TimelineContextSelectMapsetOptions, TimelineContextTimeOptions } from '../../options';
import { isTimelineContextAddCameraOptions, isTimelineContextAddSceneOptions, isTimelineContextAssignDifficultyOptions, isTimelineContextAssignMapsetOptions, isTimelineContextCreateOptions, isTimelineContextOptions, isTimelineContextSelectDifficultyOptions, isTimelineContextSelectMapsetOptions, isTimelineContextTimeOptions } from '../../options';

/**
 * The stateless osbClient `TimelineContext` base client.
 */
export class TimelineContext {
    /** The stateless native bridge configuration resolved by the `TimelineContext` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `TimelineContext` must be bound to a stateless native bridge.');
    }

    /** The generated `TimelineContext` API client bound to the stateless native bridge. */
    protected static get api(): TimelineContextAPI {
        throw new Error('osbClient `TimelineContext` must be bound to a stateless native bridge.');
    }

    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param timeline The timeline to inspect.
     *
     * @returns The active beatmap selected by the timeline context
     */
    static async activeBeatmap(timeline: TimelineContextModel): Promise<OptionalBeatmapResult>;
    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param options A timeline inspection request.
     *
     * @returns The active beatmap selected by the timeline context
     */
    static async activeBeatmap(options: TimelineContextOptions): Promise<OptionalBeatmapResult>;
    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param options A timeline inspection request.
     *
     * @returns The active beatmap selected by the timeline context
     */
    static async activeBeatmap(optionsOrTimeline?: TimelineContextOptions | TimelineContextModel): Promise<OptionalBeatmapResult> {
        const options: TimelineContextOptions = isTimelineContextOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineContextOptions);
        return this.api.activeBeatmap(options);
    }

    /**
     * Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
     *
     * @param camera The camera to add.
     * @param timeline The timeline to update.
     *
     * @returns The timeline with the camera added
     */
    static async addCamera(camera: SceneCameraValue, timeline: TimelineContextModel): Promise<TimelineContextModel>;
    /**
     * Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `TimelineContext.addCamera` with its payload fields.
     *
     * @returns The timeline with the camera added
     */
    static async addCamera(options: TimelineContextAddCameraOptions): Promise<TimelineContextModel>;
    /**
     * Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `TimelineContext.addCamera` with its payload fields.
     *
     * @returns The timeline with the camera added
     */
    static async addCamera(optionsOrCamera?: TimelineContextAddCameraOptions | SceneCameraValue, timeline?: TimelineContextModel): Promise<TimelineContextModel> {
        const options: TimelineContextAddCameraOptions = isTimelineContextAddCameraOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, timeline: timeline } as TimelineContextAddCameraOptions);
        return this.api.addCamera(options);
    }

    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param scene The scene to add.
     * @param timeline The timeline to update.
     *
     * @returns The timeline with the scene added
     */
    static async addScene(scene: Scene, timeline: TimelineContextModel): Promise<TimelineContextModel>;
    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param options Wire request for `TimelineContext.addScene` with its payload fields.
     *
     * @returns The timeline with the scene added
     */
    static async addScene(options: TimelineContextAddSceneOptions): Promise<TimelineContextModel>;
    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param options Wire request for `TimelineContext.addScene` with its payload fields.
     *
     * @returns The timeline with the scene added
     */
    static async addScene(optionsOrScene?: TimelineContextAddSceneOptions | Scene, timeline?: TimelineContextModel): Promise<TimelineContextModel> {
        const options: TimelineContextAddSceneOptions = isTimelineContextAddSceneOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, timeline: timeline } as TimelineContextAddSceneOptions);
        return this.api.addScene(options);
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param timeline The timeline to update.
     *
     * @returns The timeline with the difficulty assigned
     */
    static async assignDifficulty(beatmap: Beatmap, timeline: TimelineContextModel): Promise<TimelineContextModel>;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param timeline The timeline to update.
     * @param mapset The target mapset name (defaults to the active mapset).
     *
     * @returns The timeline with the difficulty assigned
     */
    static async assignDifficulty(beatmap: Beatmap, timeline: TimelineContextModel, mapset: string | null): Promise<TimelineContextModel>;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param timeline The timeline to update.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to select the newly assigned difficulty (default `true`).
     *
     * @returns The timeline with the difficulty assigned
     */
    static async assignDifficulty(beatmap: Beatmap, timeline: TimelineContextModel, mapset: string | null, select: boolean | null): Promise<TimelineContextModel>;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty assigned
     */
    static async assignDifficulty(options: TimelineContextAssignDifficultyOptions): Promise<TimelineContextModel>;
    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty assigned
     */
    static async assignDifficulty(optionsOrBeatmap?: TimelineContextAssignDifficultyOptions | Beatmap, timeline?: TimelineContextModel, mapset?: string | null, select?: boolean | null): Promise<TimelineContextModel> {
        const options: TimelineContextAssignDifficultyOptions = isTimelineContextAssignDifficultyOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, timeline: timeline, mapset: mapset, select: select } as TimelineContextAssignDifficultyOptions);
        return this.api.assignDifficulty(options);
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param mapset The mapset to assign (replaces a same-named mapset).
     * @param timeline The timeline to update.
     *
     * @returns The timeline with the mapset assigned
     */
    static async assignMapset(mapset: Mapset, timeline: TimelineContextModel): Promise<TimelineContextModel>;
    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param mapset The mapset to assign (replaces a same-named mapset).
     * @param timeline The timeline to update.
     * @param select Whether to select the newly assigned mapset (default `true`).
     *
     * @returns The timeline with the mapset assigned
     */
    static async assignMapset(mapset: Mapset, timeline: TimelineContextModel, select: boolean | null): Promise<TimelineContextModel>;
    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignMapset` with its payload fields.
     *
     * @returns The timeline with the mapset assigned
     */
    static async assignMapset(options: TimelineContextAssignMapsetOptions): Promise<TimelineContextModel>;
    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignMapset` with its payload fields.
     *
     * @returns The timeline with the mapset assigned
     */
    static async assignMapset(optionsOrMapset?: TimelineContextAssignMapsetOptions | Mapset, timeline?: TimelineContextModel, select?: boolean | null): Promise<TimelineContextModel> {
        const options: TimelineContextAssignMapsetOptions = isTimelineContextAssignMapsetOptions(optionsOrMapset)
            ? optionsOrMapset
            : ({ mapset: optionsOrMapset, timeline: timeline, select: select } as TimelineContextAssignMapsetOptions);
        return this.api.assignMapset(options);
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     *
     * @returns The timeline context information
     */
    static async contextInfo(timeline: TimelineContextModel): Promise<TimelineContextInfo>;
    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @returns The timeline context information
     */
    static async contextInfo(timeline: TimelineContextModel, time: number | null): Promise<TimelineContextInfo>;
    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param options A timeline context info query at a time.
     *
     * @returns The timeline context information
     */
    static async contextInfo(options: TimelineContextTimeOptions): Promise<TimelineContextInfo>;
    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param options A timeline context info query at a time.
     *
     * @returns The timeline context information
     */
    static async contextInfo(optionsOrTimeline?: TimelineContextTimeOptions | TimelineContextModel, time?: number | null): Promise<TimelineContextInfo> {
        const options: TimelineContextTimeOptions = isTimelineContextTimeOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline, time: time } as TimelineContextTimeOptions);
        return this.api.contextInfo(options);
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @returns The new timeline context
     */
    static async create(): Promise<TimelineContextModel>;
    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     *
     * @returns The new timeline context
     */
    static async create(endTime: number | null): Promise<TimelineContextModel>;
    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param index The timeline's selection index.
     *
     * @returns The new timeline context
     */
    static async create(endTime: number | null, index: number | null): Promise<TimelineContextModel>;
    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param index The timeline's selection index.
     * @param name An optional label for the timeline.
     *
     * @returns The new timeline context
     */
    static async create(endTime: number | null, index: number | null, name: string | null): Promise<TimelineContextModel>;
    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param index The timeline's selection index.
     * @param name An optional label for the timeline.
     * @param startTime The timeline's start time in milliseconds.
     *
     * @returns The new timeline context
     */
    static async create(endTime: number | null, index: number | null, name: string | null, startTime: number | null): Promise<TimelineContextModel>;
    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param options Wire request for `TimelineContext.create` with its payload fields.
     *
     * @returns The new timeline context
     */
    static async create(options: TimelineContextCreateOptions): Promise<TimelineContextModel>;
    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param options Wire request for `TimelineContext.create` with its payload fields.
     *
     * @returns The new timeline context
     */
    static async create(optionsOrEndTime?: TimelineContextCreateOptions | number | null, index?: number | null, name?: string | null, startTime?: number | null): Promise<TimelineContextModel> {
        const options: TimelineContextCreateOptions = isTimelineContextCreateOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, index: index, name: name, startTime: startTime } as TimelineContextCreateOptions);
        return this.api.create(options);
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param timeline The timeline to update.
     *
     * @returns The timeline with the difficulty selected
     */
    static async selectDifficulty(difficulty: string, timeline: TimelineContextModel): Promise<TimelineContextModel>;
    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param timeline The timeline to update.
     * @param mapset The mapset name (defaults to the active mapset).
     *
     * @returns The timeline with the difficulty selected
     */
    static async selectDifficulty(difficulty: string, timeline: TimelineContextModel, mapset: string | null): Promise<TimelineContextModel>;
    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param options Wire request for `TimelineContext.selectDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty selected
     */
    static async selectDifficulty(options: TimelineContextSelectDifficultyOptions): Promise<TimelineContextModel>;
    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param options Wire request for `TimelineContext.selectDifficulty` with its payload fields.
     *
     * @returns The timeline with the difficulty selected
     */
    static async selectDifficulty(optionsOrDifficulty?: TimelineContextSelectDifficultyOptions | string, timeline?: TimelineContextModel, mapset?: string | null): Promise<TimelineContextModel> {
        const options: TimelineContextSelectDifficultyOptions = isTimelineContextSelectDifficultyOptions(optionsOrDifficulty)
            ? optionsOrDifficulty
            : ({ difficulty: optionsOrDifficulty, timeline: timeline, mapset: mapset } as TimelineContextSelectDifficultyOptions);
        return this.api.selectDifficulty(options);
    }

    /**
     * Switch a timeline's active mapset by name.
     *
     * @param name The mapset name to activate.
     * @param timeline The timeline to update.
     *
     * @returns The timeline with the mapset selected
     */
    static async selectMapset(name: string, timeline: TimelineContextModel): Promise<TimelineContextModel>;
    /**
     * Switch a timeline's active mapset by name.
     *
     * @param options Wire request for `TimelineContext.selectMapset` with its payload fields.
     *
     * @returns The timeline with the mapset selected
     */
    static async selectMapset(options: TimelineContextSelectMapsetOptions): Promise<TimelineContextModel>;
    /**
     * Switch a timeline's active mapset by name.
     *
     * @param options Wire request for `TimelineContext.selectMapset` with its payload fields.
     *
     * @returns The timeline with the mapset selected
     */
    static async selectMapset(optionsOrName?: TimelineContextSelectMapsetOptions | string, timeline?: TimelineContextModel): Promise<TimelineContextModel> {
        const options: TimelineContextSelectMapsetOptions = isTimelineContextSelectMapsetOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, timeline: timeline } as TimelineContextSelectMapsetOptions);
        return this.api.selectMapset(options);
    }
}
