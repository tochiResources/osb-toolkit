import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Layer2dAPI } from '../../../../api/storyboard/Layer2dAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { GameplayOptions } from '../../../../models/media/GameplayOptions';
import type { Layer2d as Layer2dModel } from '../../../../models/storyboard/Layer2d';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { ReplayMode } from '../../../../models/media/ReplayMode';
import type { TextStyle } from '../../../../models/text/TextStyle';
import type { TextUnit } from '../../../../models/text/TextUnit';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Animation2d } from '../../../runtime/storyboard/Animation2d';
import type { Line2d } from '../../../runtime/storyboard/Line2d';
import type { Mesh2d } from '../../../runtime/storyboard/Mesh2d';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Sprite2d } from '../../../runtime/storyboard/Sprite2d';
import type { Triangle2d } from '../../../runtime/storyboard/Triangle2d';
import type { Layer2dAutopilotCursorCreateOptions, Layer2dHitobjectsCreateOptions, Layer2dLineCreateOptions, Layer2dMeshCreateOptions, Layer2dObjectOptions, Layer2dSpinnerCreateOptions, Layer2dSpriteCreateOptions, Layer2dTextCreateOptions, Layer2dTriangleCreateOptions } from '../../../options';
import { isLayer2dAutopilotCursorCreateOptions, isLayer2dHitobjectsCreateOptions, isLayer2dLineCreateOptions, isLayer2dMeshCreateOptions, isLayer2dObjectOptions, isLayer2dSpinnerCreateOptions, isLayer2dSpriteCreateOptions, isLayer2dTextCreateOptions, isLayer2dTriangleCreateOptions } from '../../../options';

/**
 * The abstract osbClient `Layer2d` base client.
 */
export abstract class Layer2d implements Disposable {
    /** Creates a new `Layer2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: Layer2dModel
    ) {}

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
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    createAnimation(texturePath: string): Animation2d;
    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     *
     * @returns Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    createAnimation(texturePath: string, origin: OsbOrigin | null): Animation2d;
    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    createAnimation(texturePath: string, origin: OsbOrigin | null, name: string | null): Animation2d;
    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     * @param options The remaining options (`additive`, `dofDisabled`, `dofLevel`, `dofSprites`, `frameDelay`, `frames`, `lodDisabled`, `lodLevel`, `lodSprites`, `loopType`).
     *
     * @returns Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    createAnimation(texturePath: string, origin: OsbOrigin | null, name: string | null, options?: Omit<Layer2dSpriteCreateOptions, 'texturePath' | 'origin' | 'name'>): Animation2d;
    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D sprite or animation on a layer.
     *
     * @returns Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    createAnimation(options: Layer2dSpriteCreateOptions): Animation2d;
    /**
     * Create a 2D animation on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D sprite or animation on a layer.
     *
     * @returns Create a 2D animation on the layer; the layer is assigned from this layer.
     */
    createAnimation(...args: unknown[]): Animation2d {
        const options: Layer2dSpriteCreateOptions =
            args.length === 1 && isLayer2dSpriteCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer2dSpriteCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], origin: args[1] } as Layer2dSpriteCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], origin: args[1], name: args[2] } as Layer2dSpriteCreateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), texturePath: args[0], origin: args[1], name: args[2] } as Layer2dSpriteCreateOptions)
            : (() => {
                  throw new TypeError(`createAnimation: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createAnimation({ ...options, layer: this.value } as Parameters<Layer2dAPI['createAnimation']>[0]));
        return this.createValueClient('Animation2d', value) as Animation2d;
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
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
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(options: Layer2dAutopilotCursorCreateOptions): Node2d;
    /**
     * Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayCursor2d(...args: unknown[]): Node2d {
        const options: Layer2dAutopilotCursorCreateOptions =
            args.length === 1 && isLayer2dAutopilotCursorCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], replayPath: args[1] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 7
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5], directory: args[6] } as Layer2dAutopilotCursorCreateOptions)
            : args.length === 8
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5], directory: args[6], name: args[7] } as Layer2dAutopilotCursorCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplayCursor2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createGameplayCursor2d({ ...options, layer: this.value } as Parameters<Layer2dAPI['createGameplayCursor2d']>[0]));
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(beatmap: Beatmap | null): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's hit objects on a 2D layer as one node of sprite children.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(options: Layer2dHitobjectsCreateOptions): Node2d;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's hit objects on a 2D layer as one node of sprite children.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplayHitobjects2d(...args: unknown[]): Node2d {
        const options: Layer2dHitobjectsCreateOptions =
            args.length === 1 && isLayer2dHitobjectsCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dHitobjectsCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as Layer2dHitobjectsCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], gameplay: args[1] } as Layer2dHitobjectsCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2] } as Layer2dHitobjectsCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3] } as Layer2dHitobjectsCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4] } as Layer2dHitobjectsCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4], name: args[5] } as Layer2dHitobjectsCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplayHitobjects2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createGameplayHitobjects2d({ ...options, layer: this.value } as Parameters<Layer2dAPI['createGameplayHitobjects2d']>[0]));
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(beatmap: Beatmap | null): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's spinners on a 2D layer as one node of sprite children.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(options: Layer2dSpinnerCreateOptions): Node2d;
    /**
     * Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's spinners on a 2D layer as one node of sprite children.
     *
     * @returns Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    createGameplaySpinners2d(...args: unknown[]): Node2d {
        const options: Layer2dSpinnerCreateOptions =
            args.length === 1 && isLayer2dSpinnerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dSpinnerCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as Layer2dSpinnerCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], gameplay: args[1] } as Layer2dSpinnerCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2] } as Layer2dSpinnerCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3] } as Layer2dSpinnerCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4] } as Layer2dSpinnerCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4], name: args[5] } as Layer2dSpinnerCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplaySpinners2d: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createGameplaySpinners2d({ ...options, layer: this.value } as Parameters<Layer2dAPI['createGameplaySpinners2d']>[0]));
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     *
     * @returns Create a 2D line on the layer; the layer is assigned from this layer.
     */
    createLine(texturePath: string): Line2d;
    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 2D line on the layer; the layer is assigned from this layer.
     */
    createLine(texturePath: string, bitmapSize: number[] | null): Line2d;
    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns Create a 2D line on the layer; the layer is assigned from this layer.
     */
    createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Line2d;
    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @returns Create a 2D line on the layer; the layer is assigned from this layer.
     */
    createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Line2d;
    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D line on a layer.
     *
     * @returns Create a 2D line on the layer; the layer is assigned from this layer.
     */
    createLine(options: Layer2dLineCreateOptions): Line2d;
    /**
     * Create a 2D line on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D line on a layer.
     *
     * @returns Create a 2D line on the layer; the layer is assigned from this layer.
     */
    createLine(...args: unknown[]): Line2d {
        const options: Layer2dLineCreateOptions =
            args.length === 1 && isLayer2dLineCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer2dLineCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], bitmapSize: args[1] } as Layer2dLineCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2] } as Layer2dLineCreateOptions)
            : args.length === 4
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2], name: args[3] } as Layer2dLineCreateOptions)
            : (() => {
                  throw new TypeError(`createLine: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createLine({ ...options, layer: this.value } as Parameters<Layer2dAPI['createLine']>[0]));
        return this.createValueClient('Line2d', value) as Line2d;
    }

    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(): Mesh2d;
    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(texturePath: string | null): Mesh2d;
    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     * @param origin The texture anchor origin.
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(texturePath: string | null, origin: OsbOrigin | null): Mesh2d;
    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     * @param origin The texture anchor origin.
     * @param name A label for debugging.
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(texturePath: string | null, origin: OsbOrigin | null, name: string | null): Mesh2d;
    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The default texture path.
     * @param origin The texture anchor origin.
     * @param name A label for debugging.
     * @param options The remaining options (`bitmapSize`).
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(texturePath: string | null, origin: OsbOrigin | null, name: string | null, options?: Omit<Layer2dMeshCreateOptions, 'texturePath' | 'origin' | 'name'>): Mesh2d;
    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D mesh on a layer.
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(options: Layer2dMeshCreateOptions): Mesh2d;
    /**
     * Create a 2D mesh on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D mesh on a layer.
     *
     * @returns Create a 2D mesh on the layer; the layer is assigned from this layer.
     */
    createMesh(...args: unknown[]): Mesh2d {
        const options: Layer2dMeshCreateOptions =
            args.length === 1 && isLayer2dMeshCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dMeshCreateOptions)
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer2dMeshCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], origin: args[1] } as Layer2dMeshCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], origin: args[1], name: args[2] } as Layer2dMeshCreateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), texturePath: args[0], origin: args[1], name: args[2] } as Layer2dMeshCreateOptions)
            : (() => {
                  throw new TypeError(`createMesh: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createMesh({ ...options, layer: this.value } as Parameters<Layer2dAPI['createMesh']>[0]));
        return this.createValueClient('Mesh2d', value) as Mesh2d;
    }

    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    createSprite(texturePath: string): Sprite2d;
    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     *
     * @returns Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    createSprite(texturePath: string, origin: OsbOrigin | null): Sprite2d;
    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    createSprite(texturePath: string, origin: OsbOrigin | null, name: string | null): Sprite2d;
    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 2D anchor origin.
     * @param name An optional sprite node name for generator lookups.
     * @param options The remaining options (`additive`, `dofDisabled`, `dofLevel`, `dofSprites`, `frameDelay`, `frames`, `lodDisabled`, `lodLevel`, `lodSprites`, `loopType`).
     *
     * @returns Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    createSprite(texturePath: string, origin: OsbOrigin | null, name: string | null, options?: Omit<Layer2dSpriteCreateOptions, 'texturePath' | 'origin' | 'name'>): Sprite2d;
    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D sprite or animation on a layer.
     *
     * @returns Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    createSprite(options: Layer2dSpriteCreateOptions): Sprite2d;
    /**
     * Create a 2D sprite on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D sprite or animation on a layer.
     *
     * @returns Create a 2D sprite on the layer; the layer is assigned from this layer.
     */
    createSprite(...args: unknown[]): Sprite2d {
        const options: Layer2dSpriteCreateOptions =
            args.length === 1 && isLayer2dSpriteCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer2dSpriteCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], origin: args[1] } as Layer2dSpriteCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], origin: args[1], name: args[2] } as Layer2dSpriteCreateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), texturePath: args[0], origin: args[1], name: args[2] } as Layer2dSpriteCreateOptions)
            : (() => {
                  throw new TypeError(`createSprite: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createSprite({ ...options, layer: this.value } as Parameters<Layer2dAPI['createSprite']>[0]));
        return this.createValueClient('Sprite2d', value) as Sprite2d;
    }

    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(text: string): Node2d;
    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(text: string, position: Vector2): Node2d;
    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(text: string, position: Vector2, unit: TextUnit): Node2d;
    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle): Node2d;
    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     * @param options The remaining options (`anchor`, `directory`, `name`).
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle, options?: Omit<Layer2dTextCreateOptions, 'text' | 'position' | 'unit' | 'style'>): Node2d;
    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param options Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(options: Layer2dTextCreateOptions): Node2d;
    /**
     * Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param options Create a text on a 2D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order.
     *
     * @returns Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    createText(...args: unknown[]): Node2d {
        const options: Layer2dTextCreateOptions =
            args.length === 1 && isLayer2dTextCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as Layer2dTextCreateOptions)
            : args.length === 2
            ? ({ text: args[0], position: args[1] } as Layer2dTextCreateOptions)
            : args.length === 3
            ? ({ text: args[0], position: args[1], unit: args[2] } as Layer2dTextCreateOptions)
            : args.length === 4
            ? ({ text: args[0], position: args[1], unit: args[2], style: args[3] } as Layer2dTextCreateOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), text: args[0], position: args[1], unit: args[2], style: args[3] } as Layer2dTextCreateOptions)
            : (() => {
                  throw new TypeError(`createText: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createText({ ...options, layer: this.value } as Parameters<Layer2dAPI['createText']>[0]));
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    createTriangle(texturePath: string): Triangle2d;
    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    createTriangle(texturePath: string, bitmapSize: number[] | null): Triangle2d;
    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Triangle2d;
    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Triangle2d;
    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D triangle on a layer.
     *
     * @returns Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    createTriangle(options: Layer2dTriangleCreateOptions): Triangle2d;
    /**
     * Create a 2D triangle on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 2D triangle on a layer.
     *
     * @returns Create a 2D triangle on the layer; the layer is assigned from this layer.
     */
    createTriangle(...args: unknown[]): Triangle2d {
        const options: Layer2dTriangleCreateOptions =
            args.length === 1 && isLayer2dTriangleCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer2dTriangleCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], bitmapSize: args[1] } as Layer2dTriangleCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2] } as Layer2dTriangleCreateOptions)
            : args.length === 4
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2], name: args[3] } as Layer2dTriangleCreateOptions)
            : (() => {
                  throw new TypeError(`createTriangle: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).createTriangle({ ...options, layer: this.value } as Parameters<Layer2dAPI['createTriangle']>[0]));
        return this.createValueClient('Triangle2d', value) as Triangle2d;
    }

    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @returns Look up a 2D animation created on the layer by index or name.
     */
    getAnimation(): Animation2d;
    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 2D animation created on the layer by index or name.
     */
    getAnimation(index: number | null): Animation2d;
    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 2D animation created on the layer by index or name.
     */
    getAnimation(index: number | null, options?: Omit<Layer2dObjectOptions, 'index'>): Animation2d;
    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D animation created on the layer by index or name.
     */
    getAnimation(options: Layer2dObjectOptions): Animation2d;
    /**
     * Look up a 2D animation created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D animation created on the layer by index or name.
     */
    getAnimation(...args: unknown[]): Animation2d {
        const options: Layer2dObjectOptions =
            args.length === 1 && isLayer2dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer2dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer2dObjectOptions)
            : (() => {
                  throw new TypeError(`getAnimation: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).getAnimation({ ...options, layer: this.value } as Parameters<Layer2dAPI['getAnimation']>[0]));
        return this.createValueClient('Animation2d', value) as Animation2d;
    }

    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @returns Look up a 2D line created on the layer by index or name.
     */
    getLine(): Line2d;
    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 2D line created on the layer by index or name.
     */
    getLine(index: number | null): Line2d;
    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 2D line created on the layer by index or name.
     */
    getLine(index: number | null, options?: Omit<Layer2dObjectOptions, 'index'>): Line2d;
    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D line created on the layer by index or name.
     */
    getLine(options: Layer2dObjectOptions): Line2d;
    /**
     * Look up a 2D line created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D line created on the layer by index or name.
     */
    getLine(...args: unknown[]): Line2d {
        const options: Layer2dObjectOptions =
            args.length === 1 && isLayer2dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer2dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer2dObjectOptions)
            : (() => {
                  throw new TypeError(`getLine: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).getLine({ ...options, layer: this.value } as Parameters<Layer2dAPI['getLine']>[0]));
        return this.createValueClient('Line2d', value) as Line2d;
    }

    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @returns Look up a 2D mesh created on the layer by index or name.
     */
    getMesh(): Mesh2d;
    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 2D mesh created on the layer by index or name.
     */
    getMesh(index: number | null): Mesh2d;
    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 2D mesh created on the layer by index or name.
     */
    getMesh(index: number | null, options?: Omit<Layer2dObjectOptions, 'index'>): Mesh2d;
    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D mesh created on the layer by index or name.
     */
    getMesh(options: Layer2dObjectOptions): Mesh2d;
    /**
     * Look up a 2D mesh created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D mesh created on the layer by index or name.
     */
    getMesh(...args: unknown[]): Mesh2d {
        const options: Layer2dObjectOptions =
            args.length === 1 && isLayer2dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer2dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer2dObjectOptions)
            : (() => {
                  throw new TypeError(`getMesh: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).getMesh({ ...options, layer: this.value } as Parameters<Layer2dAPI['getMesh']>[0]));
        return this.createValueClient('Mesh2d', value) as Mesh2d;
    }

    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @returns Look up a 2D sprite created on the layer by index or name.
     */
    getSprite(): Sprite2d;
    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 2D sprite created on the layer by index or name.
     */
    getSprite(index: number | null): Sprite2d;
    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 2D sprite created on the layer by index or name.
     */
    getSprite(index: number | null, options?: Omit<Layer2dObjectOptions, 'index'>): Sprite2d;
    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D sprite created on the layer by index or name.
     */
    getSprite(options: Layer2dObjectOptions): Sprite2d;
    /**
     * Look up a 2D sprite created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D sprite created on the layer by index or name.
     */
    getSprite(...args: unknown[]): Sprite2d {
        const options: Layer2dObjectOptions =
            args.length === 1 && isLayer2dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer2dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer2dObjectOptions)
            : (() => {
                  throw new TypeError(`getSprite: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).getSprite({ ...options, layer: this.value } as Parameters<Layer2dAPI['getSprite']>[0]));
        return this.createValueClient('Sprite2d', value) as Sprite2d;
    }

    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @returns Look up a 2D triangle created on the layer by index or name.
     */
    getTriangle(): Triangle2d;
    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 2D triangle created on the layer by index or name.
     */
    getTriangle(index: number | null): Triangle2d;
    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 2D triangle created on the layer by index or name.
     */
    getTriangle(index: number | null, options?: Omit<Layer2dObjectOptions, 'index'>): Triangle2d;
    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D triangle created on the layer by index or name.
     */
    getTriangle(options: Layer2dObjectOptions): Triangle2d;
    /**
     * Look up a 2D triangle created on the layer by index or name.
     *
     * @param options Look up a 2D object created on a layer by index or name.
     *
     * @returns Look up a 2D triangle created on the layer by index or name.
     */
    getTriangle(...args: unknown[]): Triangle2d {
        const options: Layer2dObjectOptions =
            args.length === 1 && isLayer2dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer2dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer2dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer2dObjectOptions)
            : (() => {
                  throw new TypeError(`getTriangle: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Layer2dAPI(this.configuration).getTriangle({ ...options, layer: this.value } as Parameters<Layer2dAPI['getTriangle']>[0]));
        return this.createValueClient('Triangle2d', value) as Triangle2d;
    }
}
