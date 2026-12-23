import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { LayerAPI } from '../../../../api/storyboard/LayerAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { GameplayOptions } from '../../../../models/media/GameplayOptions';
import type { GroupIndexesResult } from '../../../../models/api/storyboard/GroupIndexesResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbLoopType } from '../../../../models/core/OsbLoopType';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { ReplayMode } from '../../../../models/media/ReplayMode';
import type { SamplesResult } from '../../../../models/api/storyboard/SamplesResult';
import type { SpritesResult } from '../../../../models/api/storyboard/SpritesResult';
import type { TextStyle } from '../../../../models/text/TextStyle';
import type { TextUnit } from '../../../../models/text/TextUnit';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Animation } from '../../../runtime/storyboard/Animation';
import type { Group } from '../../../runtime/storyboard/Group';
import type { Sample } from '../../../runtime/storyboard/Sample';
import type { Sprite } from '../../../runtime/storyboard/Sprite';
import type { CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupChangePositionOptions, GroupReverseDepthOptions, LayerAutopilotCursorCreateOptions, LayerConfigureOptions, LayerHitobjectsCreateOptions, LayerObjectOptions, LayerSpinnerCreateOptions, LayerTextCreateOptions } from '../../../options';
import { isCreateAnimationOptions, isCreateSampleOptions, isCreateSpriteOptions, isGroupAddIndexOptions, isGroupChangePositionOptions, isGroupReverseDepthOptions, isLayerAutopilotCursorCreateOptions, isLayerHitobjectsCreateOptions, isLayerObjectOptions, isLayerSpinnerCreateOptions, isLayerTextCreateOptions } from '../../../options';

/**
 * The abstract osbClient `Layer` base client.
 */
export abstract class Layer implements Disposable {
    /** Creates a new `Layer` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: LayerAPI,
        readonly handle: number
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates the public sprite client for a layer/sprite handle pair. */
    protected abstract createSpriteClient(layer: number, sprite: number): Sprite;

    /** Creates the public animation client for a layer/sprite handle pair. */
    protected abstract createAnimationClient(layer: number, sprite: number): Animation;

    /** Creates the public sample client for a layer/sample handle pair. */
    protected abstract createSampleClient(layer: number, sample: number): Sample;

    /** Creates the public group client for a child group handle. */
    protected abstract createGroupClient(handle: number): Group;

    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param index The index to record.
     *
     * @returns The depth index was recorded on the layer or group
     */
    addIndex(index: number): void;
    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the layer or group
     */
    addIndex(options: GroupAddIndexOptions): void;
    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the layer or group
     */
    addIndex(...args: unknown[]): void {
        const options: GroupAddIndexOptions =
            args.length === 1 && isGroupAddIndexOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as GroupAddIndexOptions)
            : (() => {
                  throw new TypeError(`addIndex: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.addIndex({ layer: this.handle, ...options }));
    }

    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     *
     * @returns The layer or group was moved to the requested osu! layer
     */
    changePosition(osbLayer: OsbLayer): void;
    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The layer or group was moved to the requested osu! layer
     */
    changePosition(options: GroupChangePositionOptions): void;
    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The layer or group was moved to the requested osu! layer
     */
    changePosition(...args: unknown[]): void {
        const options: GroupChangePositionOptions =
            args.length === 1 && isGroupChangePositionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ osbLayer: args[0] } as GroupChangePositionOptions)
            : (() => {
                  throw new TypeError(`changePosition: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.changePosition({ layer: this.handle, ...options }));
    }

    /**
     * Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).
     *
     * @returns The layer configuration was updated
     */
    configure(options: LayerConfigureOptions): void {
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configure({ layer: this.handle, ...options }));
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle on the layer or group
     */
    createAnimation(layer: Layer | OsbLayer | string, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle on the layer or group
     */
    createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name.
     *
     * @returns The new animation handle on the layer or group
     */
    createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Layer | OsbLayer | string | null): Animation;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle on the layer or group
     */
    createAnimation(options: CreateAnimationOptions): Animation;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle on the layer or group
     */
    createAnimation(optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: Layer | OsbLayer | string | Vector2 | null): Animation {
        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createAnimation((() => {
            const layerValue = (options as CreateAnimationOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateAnimationOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<LayerAPI['createAnimation']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<LayerAPI['createAnimation']>[0];
        })()));
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param options Create an autopilot/replay cursor on a layer.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(options: LayerAutopilotCursorCreateOptions): Group;
    /**
     * Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.
     *
     * @param options Create an autopilot/replay cursor on a layer.
     *
     * @returns The group holding the cursor's sprites and commands
     */
    createGameplayCursor(...args: unknown[]): Group {
        const options: LayerAutopilotCursorCreateOptions =
            args.length === 1 && isLayerAutopilotCursorCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerAutopilotCursorCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as LayerAutopilotCursorCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], replayPath: args[1] } as LayerAutopilotCursorCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2] } as LayerAutopilotCursorCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3] } as LayerAutopilotCursorCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4] } as LayerAutopilotCursorCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5] } as LayerAutopilotCursorCreateOptions)
            : args.length === 7
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5], directory: args[6] } as LayerAutopilotCursorCreateOptions)
            : args.length === 8
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5], directory: args[6], name: args[7] } as LayerAutopilotCursorCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplayCursor: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createGameplayCursor({ layer: this.handle, ...options }));
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(beatmap: Beatmap | null): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(beatmap: Beatmap | null, gameplay: GameplayOptions | null): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param options Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(options: LayerHitobjectsCreateOptions): Group;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param options Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
     *
     * @returns The group holding the gameplay's sprites and commands
     */
    createGameplayHitobjects(...args: unknown[]): Group {
        const options: LayerHitobjectsCreateOptions =
            args.length === 1 && isLayerHitobjectsCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerHitobjectsCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as LayerHitobjectsCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], gameplay: args[1] } as LayerHitobjectsCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2] } as LayerHitobjectsCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3] } as LayerHitobjectsCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4] } as LayerHitobjectsCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4], name: args[5] } as LayerHitobjectsCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplayHitobjects: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createGameplayHitobjects({ layer: this.handle, ...options }));
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(beatmap: Beatmap | null): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(beatmap: Beatmap | null, gameplay: GameplayOptions | null): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param options Create the beatmap's spinners on a layer.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(options: LayerSpinnerCreateOptions): Group;
    /**
     * Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.
     *
     * @param options Create the beatmap's spinners on a layer.
     *
     * @returns The group holding the spinner sprites and commands
     */
    createGameplaySpinners(...args: unknown[]): Group {
        const options: LayerSpinnerCreateOptions =
            args.length === 1 && isLayerSpinnerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as LayerSpinnerCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as LayerSpinnerCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], gameplay: args[1] } as LayerSpinnerCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2] } as LayerSpinnerCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3] } as LayerSpinnerCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4] } as LayerSpinnerCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4], name: args[5] } as LayerSpinnerCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplaySpinners: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createGameplaySpinners({ layer: this.handle, ...options }));
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create a nested child group under this layer or group and return its handle.
     *
     * @returns The created group handle inside the parent group
     */
    createGroup(): Group {
        const handle = this.api.createGroup({ layer: this.handle });
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(layer: Layer | OsbLayer | string, path: string, time: number): Sample;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (0..=100).
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(layer: Layer | OsbLayer | string, path: string, time: number, volume: number | null): Sample;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(path: string, time: number): Sample;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(path: string, time: number, volume: number | null): Sample;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): Sample;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(options: CreateSampleOptions): Sample;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle on the layer or group
     */
    createSample(optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: Layer | OsbLayer | string | number | null): Sample {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSample((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<LayerAPI['createSample']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<LayerAPI['createSample']>[0];
        })()));
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin): Sprite;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite default.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin, position: Vector2 | null): Sprite;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(path: string, origin: OsbOrigin): Sprite;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(path: string, origin: OsbOrigin, position: Vector2 | null): Sprite;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: Layer | OsbLayer | string | null): Sprite;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(options: CreateSpriteOptions): Sprite;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle on the layer or group
     */
    createSprite(optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: Layer | OsbLayer | string | Vector2 | null): Sprite {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSprite((() => {
            const layerValue = (options as CreateSpriteOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSpriteOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<LayerAPI['createSprite']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<LayerAPI['createSprite']>[0];
        })()));
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string): Group;
    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string, position: Vector2): Group;
    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string, position: Vector2, unit: TextUnit): Group;
    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle): Group;
    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     * @param options The remaining options (`anchor`, `directory`).
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle, options?: Omit<LayerTextCreateOptions, 'text' | 'position' | 'unit' | 'style'>): Group;
    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(options: LayerTextCreateOptions): Group;
    /**
     * Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(...args: unknown[]): Group {
        const options: LayerTextCreateOptions =
            args.length === 1 && isLayerTextCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as LayerTextCreateOptions)
            : args.length === 2
            ? ({ text: args[0], position: args[1] } as LayerTextCreateOptions)
            : args.length === 3
            ? ({ text: args[0], position: args[1], unit: args[2] } as LayerTextCreateOptions)
            : args.length === 4
            ? ({ text: args[0], position: args[1], unit: args[2], style: args[3] } as LayerTextCreateOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), text: args[0], position: args[1], unit: args[2], style: args[3] } as LayerTextCreateOptions)
            : (() => {
                  throw new TypeError(`createText: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createText({ layer: this.handle, ...options }));
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
     *
     * @returns The remaining top-level layer count
     */
    discard(): number {
        return this.api.discard({ layer: this.handle }).layerCount;
    }

    /**
     * Exclude a sprite from storyboard output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @returns Whether the sprite was discarded
     */
    discardSprite(sprite: number): boolean {
        return this.api.discardSprite({ layer: this.handle, sprite }).value;
    }

    /**
     * Flush zero-duration sprites from the layer or group and return the removed count.
     *
     * @returns The number of sprites removed
     */
    flush(): number {
        return this.api.flush({ layer: this.handle }).removed;
    }

    /**
     * Look up a animation on the layer by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The animation handle
     */
    getAnimation(index: number): Animation;
    /**
     * Look up a animation on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    getAnimation(options: LayerObjectOptions): Animation;
    /**
     * Look up a animation on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    getAnimation(...args: unknown[]): Animation {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getAnimation: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getAnimation({ layer: this.handle, ...options }));
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Look up a sample on the layer by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sample handle
     */
    getSample(index: number): Sample;
    /**
     * Look up a sample on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    getSample(options: LayerObjectOptions): Sample;
    /**
     * Look up a sample on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    getSample(...args: unknown[]): Sample {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSample: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getSample({ layer: this.handle, ...options }));
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Look up a sprite (animations excluded) on the layer by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sprite handle
     */
    getSprite(index: number): Sprite;
    /**
     * Look up a sprite (animations excluded) on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    getSprite(options: LayerObjectOptions): Sprite;
    /**
     * Look up a sprite (animations excluded) on the layer by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    getSprite(...args: unknown[]): Sprite {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSprite: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getSprite({ layer: this.handle, ...options }));
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Return the layer or group's recorded depth indexes with their lowest and highest bounds.
     *
     * @returns The layer or group's indexes and bounds
     */
    indexes(): GroupIndexesResult {
        return this.api.indexes({ layer: this.handle });
    }

    /**
     * Move the layer or group first among its siblings so it draws below them.
     *
     * @returns The layer or group was moved to draw below its siblings
     */
    moveToBottom(): void {
        this.api.moveToBottom({ layer: this.handle });
    }

    /**
     * Move the layer or group last among its siblings so it draws above them.
     *
     * @returns The layer or group was moved to draw above its siblings
     */
    moveToTop(): void {
        this.api.moveToTop({ layer: this.handle });
    }

    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     *
     * @returns The layer or group reverse-depth flag was updated
     */
    reverseDepth(value: boolean): void;
    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The layer or group reverse-depth flag was updated
     */
    reverseDepth(options: GroupReverseDepthOptions): void;
    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The layer or group reverse-depth flag was updated
     */
    reverseDepth(...args: unknown[]): void {
        const options: GroupReverseDepthOptions =
            args.length === 1 && isGroupReverseDepthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as GroupReverseDepthOptions)
            : (() => {
                  throw new TypeError(`reverseDepth: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.reverseDepth({ layer: this.handle, ...options }));
    }

    /**
     * Return the sound samples attached to the layer or group.
     *
     * @returns The layer or group's sound samples
     */
    samples(): SamplesResult {
        return this.api.samples({ layer: this.handle });
    }

    /**
     * Return the sprites attached to the layer or group.
     *
     * @returns The layer or group's sprites
     */
    sprites(): SpritesResult {
        return this.api.sprites({ layer: this.handle });
    }
}
