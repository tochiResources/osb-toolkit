import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { WorldAPI } from '../../../../api/scene/WorldAPI';
import { StoryboardObjectGenerator as StoryboardObjectGeneratorBase } from '../storyboard/StoryboardObjectGenerator';
import type { ActiveItemResult } from '../../../../models/api/timeline/ActiveItemResult';
import type { BakeOptions } from '../../../../models/scene/BakeOptions';
import type { Scene } from '../../../../models/scene/Scene';
import type { SceneCameraValue } from '../../../../models/scene/SceneCameraValue';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { World as WorldModel } from '../../../../models/scene/World';
import type { WorldSpaceResult } from '../../../../models/api/scene/WorldSpaceResult';
import type { World as WorldRuntime } from '../../../runtime/scene/World';
import type { WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldGenerateOptions, WorldTimeOptions } from '../../../options';
import { isWorldAddCameraOptions, isWorldAddSceneOptions, isWorldAddTimelineOptions, isWorldGenerateOptions, isWorldTimeOptions } from '../../../options';

/**
 * The abstract osbClient `World` base client.
 */
export abstract class World extends StoryboardObjectGeneratorBase implements Disposable {
    /** Creates a new `World` base client. */
    constructor(
        configuration: Configuration,
        value: WorldModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: WorldModel;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @returns The active world camera selection
     */
    activeCamera(): ActiveItemResult;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world camera selection
     */
    activeCamera(time: number | null): ActiveItemResult;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    activeCamera(options: WorldTimeOptions): ActiveItemResult;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    activeCamera(...args: unknown[]): ActiveItemResult {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeCamera: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).activeCamera({ ...options, world: this.value } as Parameters<WorldAPI['activeCamera']>[0]));
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @returns The active world scene selection
     */
    activeScene(): ActiveItemResult;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world scene selection
     */
    activeScene(time: number | null): ActiveItemResult;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    activeScene(options: WorldTimeOptions): ActiveItemResult;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    activeScene(...args: unknown[]): ActiveItemResult {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeScene: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).activeScene({ ...options, world: this.value } as Parameters<WorldAPI['activeScene']>[0]));
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @returns The active world timeline selection
     */
    activeTimeline(): ActiveItemResult;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world timeline selection
     */
    activeTimeline(time: number | null): ActiveItemResult;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    activeTimeline(options: WorldTimeOptions): ActiveItemResult;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    activeTimeline(...args: unknown[]): ActiveItemResult {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeTimeline: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).activeTimeline({ ...options, world: this.value } as Parameters<WorldAPI['activeTimeline']>[0]));
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and control their own clipping, depth-of-field and LOD.
     *
     * @param camera The camera to add.
     *
     * @returns The world with the camera added
     */
    addCamera(camera: SceneCameraValue): WorldRuntime;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and control their own clipping, depth-of-field and LOD.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    addCamera(options: WorldAddCameraOptions): WorldRuntime;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and control their own clipping, depth-of-field and LOD.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    addCamera(...args: unknown[]): WorldRuntime {
        const options: WorldAddCameraOptions =
            args.length === 1 && isWorldAddCameraOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ camera: args[0] } as WorldAddCameraOptions)
            : (() => {
                  throw new TypeError(`addCamera: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).addCamera({ ...options, world: this.value } as Parameters<WorldAPI['addCamera']>[0]));
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param scene The scene to add.
     *
     * @returns The world with the scene added
     */
    addScene(scene: Scene): WorldRuntime;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    addScene(options: WorldAddSceneOptions): WorldRuntime;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    addScene(...args: unknown[]): WorldRuntime {
        const options: WorldAddSceneOptions =
            args.length === 1 && isWorldAddSceneOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scene: args[0] } as WorldAddSceneOptions)
            : (() => {
                  throw new TypeError(`addScene: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).addScene({ ...options, world: this.value } as Parameters<WorldAPI['addScene']>[0]));
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param timeline The timeline to add.
     *
     * @returns The world with the timeline added
     */
    addTimeline(timeline: TimelineContext): WorldRuntime;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    addTimeline(options: WorldAddTimelineOptions): WorldRuntime;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    addTimeline(...args: unknown[]): WorldRuntime {
        const options: WorldAddTimelineOptions =
            args.length === 1 && isWorldAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as WorldAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).addTimeline({ ...options, world: this.value } as Parameters<WorldAPI['addTimeline']>[0]));
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @returns The baked storyboard model
     */
    generate(): Storyboard;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options The bake options.
     *
     * @returns The baked storyboard model
     */
    generate(options: BakeOptions): Storyboard;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    generate(options: WorldGenerateOptions): Storyboard;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    generate(...args: unknown[]): Storyboard {
        const options: WorldGenerateOptions =
            args.length === 1 && isWorldGenerateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldGenerateOptions)
            : args.length === 1
            ? ({ options: args[0] } as WorldGenerateOptions)
            : (() => {
                  throw new TypeError(`generate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new WorldAPI(this.configuration).generate({ ...options, world: this.value } as Parameters<WorldAPI['generate']>[0]));
    }

    /**
     * Resolve the world's initial space scale, size and transform matrices.
     *
     * @returns The resolved world space
     */
    space(): WorldSpaceResult {
        return new WorldAPI(this.configuration).space({ world: this.value } as Parameters<WorldAPI['space']>[0]);
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @returns The world's keyframed span
     */
    timeRange(): TimeRangeResult {
        return new WorldAPI(this.configuration).timeRange({ world: this.value } as Parameters<WorldAPI['timeRange']>[0]);
    }
}
