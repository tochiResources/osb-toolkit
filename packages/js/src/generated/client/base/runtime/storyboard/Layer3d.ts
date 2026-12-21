import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Layer3dAPI } from '../../../../api/storyboard/Layer3dAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { GameplayOptions } from '../../../../models/media/GameplayOptions';
import type { Layer3d as Layer3dModel } from '../../../../models/storyboard/Layer3d';
import type { ReplayMode } from '../../../../models/media/ReplayMode';
import type { TextStyle } from '../../../../models/text/TextStyle';
import type { TextUnit } from '../../../../models/text/TextUnit';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Animation3d } from '../../../runtime/storyboard/Animation3d';
import type { Line3d } from '../../../runtime/storyboard/Line3d';
import type { Mesh3d } from '../../../runtime/storyboard/Mesh3d';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Sprite3d } from '../../../runtime/storyboard/Sprite3d';
import type { Triangle3d } from '../../../runtime/storyboard/Triangle3d';
import type { Layer3dAutopilotCursorCreateOptions, Layer3dHitobjectsCreateOptions, Layer3dLineCreateOptions, Layer3dLineExCreateOptions, Layer3dMeshCreateOptions, Layer3dObjectOptions, Layer3dSpinnerCreateOptions, Layer3dSpriteCreateOptions, Layer3dTextCreateOptions, Layer3dTriangleCreateOptions } from '../../../options';
import { isLayer3dAutopilotCursorCreateOptions, isLayer3dHitobjectsCreateOptions, isLayer3dLineCreateOptions, isLayer3dLineExCreateOptions, isLayer3dMeshCreateOptions, isLayer3dObjectOptions, isLayer3dSpinnerCreateOptions, isLayer3dSpriteCreateOptions, isLayer3dTextCreateOptions, isLayer3dTriangleCreateOptions } from '../../../options';

/**
 * The abstract osbClient `Layer3d` base client.
 */
export abstract class Layer3d implements Disposable {
    /** Creates a new `Layer3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: Layer3dModel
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
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    async createAnimation(texturePath: string): Promise<Animation3d>;
    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    async createAnimation(texturePath: string, origin: number | null): Promise<Animation3d>;
    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    async createAnimation(texturePath: string, origin: number | null, name: string | null): Promise<Animation3d>;
    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     * @param options The remaining options (`additive`, `dofDisabled`, `dofLevel`, `dofSprites`, `frameDelay`, `frames`, `lodDisabled`, `lodLevel`, `lodSprites`, `loopType`).
     *
     * @returns Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    async createAnimation(texturePath: string, origin: number | null, name: string | null, options?: Omit<Layer3dSpriteCreateOptions, 'texturePath' | 'origin' | 'name'>): Promise<Animation3d>;
    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D sprite or animation on a layer.
     *
     * @returns Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    async createAnimation(options: Layer3dSpriteCreateOptions): Promise<Animation3d>;
    /**
     * Create a 3D animation on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D sprite or animation on a layer.
     *
     * @returns Create a 3D animation on the layer; the layer is assigned from this layer.
     */
    async createAnimation(...args: unknown[]): Promise<Animation3d> {
        const options: Layer3dSpriteCreateOptions =
            args.length === 1 && isLayer3dSpriteCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer3dSpriteCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], origin: args[1] } as Layer3dSpriteCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], origin: args[1], name: args[2] } as Layer3dSpriteCreateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), texturePath: args[0], origin: args[1], name: args[2] } as Layer3dSpriteCreateOptions)
            : (() => {
                  throw new TypeError(`createAnimation: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createAnimation({ ...options, layer: this.value } as Parameters<Layer3dAPI['createAnimation']>[0]);
        return this.createValueClient('Animation3d', value) as Animation3d;
    }

    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param replayPath An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
     * @param replayMode How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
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
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(beatmap: Beatmap | null, replayPath: string | null, replayMode: ReplayMode | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(options: Layer3dAutopilotCursorCreateOptions): Promise<Node3d>;
    /**
     * Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
     *
     * @returns Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayCursor3d(...args: unknown[]): Promise<Node3d> {
        const options: Layer3dAutopilotCursorCreateOptions =
            args.length === 1 && isLayer3dAutopilotCursorCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], replayPath: args[1] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 7
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5], directory: args[6] } as Layer3dAutopilotCursorCreateOptions)
            : args.length === 8
            ? ({ beatmap: args[0], replayPath: args[1], replayMode: args[2], gameplay: args[3], mods: args[4], skinPath: args[5], directory: args[6], name: args[7] } as Layer3dAutopilotCursorCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplayCursor3d: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createGameplayCursor3d({ ...options, layer: this.value } as Parameters<Layer3dAPI['createGameplayCursor3d']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(beatmap: Beatmap | null): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's hit objects on a 3D layer as one node of sprite children.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(options: Layer3dHitobjectsCreateOptions): Promise<Node3d>;
    /**
     * Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's hit objects on a 3D layer as one node of sprite children.
     *
     * @returns Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplayHitobjects3d(...args: unknown[]): Promise<Node3d> {
        const options: Layer3dHitobjectsCreateOptions =
            args.length === 1 && isLayer3dHitobjectsCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dHitobjectsCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as Layer3dHitobjectsCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], gameplay: args[1] } as Layer3dHitobjectsCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2] } as Layer3dHitobjectsCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3] } as Layer3dHitobjectsCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4] } as Layer3dHitobjectsCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4], name: args[5] } as Layer3dHitobjectsCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplayHitobjects3d: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createGameplayHitobjects3d({ ...options, layer: this.value } as Parameters<Layer3dAPI['createGameplayHitobjects3d']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(beatmap: Beatmap | null): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param beatmap The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
     * @param gameplay Gameplay appearance options shared with `Media.exportStoryboardVideo`.
     * @param mods Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations.
     * @param skinPath A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
     * @param directory The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
     * @param name An optional group/node label for `Layer2d`/`Layer3d` operations.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(beatmap: Beatmap | null, gameplay: GameplayOptions | null, mods: string[] | null, skinPath: string | null, directory: string, name: string | null): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's spinners on a 3D layer as one node of sprite children.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(options: Layer3dSpinnerCreateOptions): Promise<Node3d>;
    /**
     * Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     *
     * @param options Create the beatmap's spinners on a 3D layer as one node of sprite children.
     *
     * @returns Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.
     */
    async createGameplaySpinners3d(...args: unknown[]): Promise<Node3d> {
        const options: Layer3dSpinnerCreateOptions =
            args.length === 1 && isLayer3dSpinnerCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dSpinnerCreateOptions)
            : args.length === 1
            ? ({ beatmap: args[0] } as Layer3dSpinnerCreateOptions)
            : args.length === 2
            ? ({ beatmap: args[0], gameplay: args[1] } as Layer3dSpinnerCreateOptions)
            : args.length === 3
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2] } as Layer3dSpinnerCreateOptions)
            : args.length === 4
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3] } as Layer3dSpinnerCreateOptions)
            : args.length === 5
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4] } as Layer3dSpinnerCreateOptions)
            : args.length === 6
            ? ({ beatmap: args[0], gameplay: args[1], mods: args[2], skinPath: args[3], directory: args[4], name: args[5] } as Layer3dSpinnerCreateOptions)
            : (() => {
                  throw new TypeError(`createGameplaySpinners3d: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createGameplaySpinners3d({ ...options, layer: this.value } as Parameters<Layer3dAPI['createGameplaySpinners3d']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     *
     * @returns Create a 3D line on the layer; the layer is assigned from this layer.
     */
    async createLine(texturePath: string): Promise<Line3d>;
    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 3D line on the layer; the layer is assigned from this layer.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Line3d>;
    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns Create a 3D line on the layer; the layer is assigned from this layer.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Line3d>;
    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     * @param name An optional line node name for generator lookups.
     *
     * @returns Create a 3D line on the layer; the layer is assigned from this layer.
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null, name: string | null): Promise<Line3d>;
    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D line on a layer.
     *
     * @returns Create a 3D line on the layer; the layer is assigned from this layer.
     */
    async createLine(options: Layer3dLineCreateOptions): Promise<Line3d>;
    /**
     * Create a 3D line on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D line on a layer.
     *
     * @returns Create a 3D line on the layer; the layer is assigned from this layer.
     */
    async createLine(...args: unknown[]): Promise<Line3d> {
        const options: Layer3dLineCreateOptions =
            args.length === 1 && isLayer3dLineCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer3dLineCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], bitmapSize: args[1] } as Layer3dLineCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2] } as Layer3dLineCreateOptions)
            : args.length === 4
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2], name: args[3] } as Layer3dLineCreateOptions)
            : (() => {
                  throw new TypeError(`createLine: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createLine({ ...options, layer: this.value } as Parameters<Layer3dAPI['createLine']>[0]);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(texturePath: string): Promise<Line3d>;
    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(texturePath: string, edgeSprite: string | null): Promise<Line3d>;
    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     * @param capSprite Optional cap texture path.
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(texturePath: string, edgeSprite: string | null, capSprite: string | null): Promise<Line3d>;
    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     * @param capSprite Optional cap texture path.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(texturePath: string, edgeSprite: string | null, capSprite: string | null, origin: number | null): Promise<Line3d>;
    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The body texture path.
     * @param edgeSprite Optional edge texture path.
     * @param capSprite Optional cap texture path.
     * @param origin The line anchor origin id (`0..8`).
     * @param options The remaining options (`bitmapSize`, `capOverlap`, `edgeOverlap`, `enableEndCap`, `enableStartCap`, `endThickness`, `orientedCaps`, `startThickness`).
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(texturePath: string, edgeSprite: string | null, capSprite: string | null, origin: number | null, options?: Omit<Layer3dLineExCreateOptions, 'texturePath' | 'edgeSprite' | 'capSprite' | 'origin'>): Promise<Line3d>;
    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param options Create an extended 3D line (edge/cap sprites) on a layer.
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(options: Layer3dLineExCreateOptions): Promise<Line3d>;
    /**
     * Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     *
     * @param options Create an extended 3D line (edge/cap sprites) on a layer.
     *
     * @returns Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.
     */
    async createLineEx(...args: unknown[]): Promise<Line3d> {
        const options: Layer3dLineExCreateOptions =
            args.length === 1 && isLayer3dLineExCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer3dLineExCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], edgeSprite: args[1] } as Layer3dLineExCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], edgeSprite: args[1], capSprite: args[2] } as Layer3dLineExCreateOptions)
            : args.length === 4
            ? ({ texturePath: args[0], edgeSprite: args[1], capSprite: args[2], origin: args[3] } as Layer3dLineExCreateOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), texturePath: args[0], edgeSprite: args[1], capSprite: args[2], origin: args[3] } as Layer3dLineExCreateOptions)
            : (() => {
                  throw new TypeError(`createLineEx: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createLineEx({ ...options, layer: this.value } as Parameters<Layer3dAPI['createLineEx']>[0]);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @returns Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    async createMesh(): Promise<Mesh3d>;
    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @param name A label for debugging.
     *
     * @returns Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    async createMesh(name: string | null): Promise<Mesh3d>;
    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D mesh on a layer.
     *
     * @returns Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    async createMesh(options: Layer3dMeshCreateOptions): Promise<Mesh3d>;
    /**
     * Create a 3D mesh on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D mesh on a layer.
     *
     * @returns Create a 3D mesh on the layer; the layer is assigned from this layer.
     */
    async createMesh(...args: unknown[]): Promise<Mesh3d> {
        const options: Layer3dMeshCreateOptions =
            args.length === 1 && isLayer3dMeshCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dMeshCreateOptions)
            : args.length === 1
            ? ({ name: args[0] } as Layer3dMeshCreateOptions)
            : (() => {
                  throw new TypeError(`createMesh: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createMesh({ ...options, layer: this.value } as Parameters<Layer3dAPI['createMesh']>[0]);
        return this.createValueClient('Mesh3d', value) as Mesh3d;
    }

    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    async createSprite(texturePath: string): Promise<Sprite3d>;
    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    async createSprite(texturePath: string, origin: number | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    async createSprite(texturePath: string, origin: number | null, name: string | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The sprite texture path.
     * @param origin The 3D anchor origin id (`0..8`).
     * @param name An optional sprite node name for generator lookups.
     * @param options The remaining options (`additive`, `dofDisabled`, `dofLevel`, `dofSprites`, `frameDelay`, `frames`, `lodDisabled`, `lodLevel`, `lodSprites`, `loopType`).
     *
     * @returns Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    async createSprite(texturePath: string, origin: number | null, name: string | null, options?: Omit<Layer3dSpriteCreateOptions, 'texturePath' | 'origin' | 'name'>): Promise<Sprite3d>;
    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D sprite or animation on a layer.
     *
     * @returns Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    async createSprite(options: Layer3dSpriteCreateOptions): Promise<Sprite3d>;
    /**
     * Create a 3D sprite on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D sprite or animation on a layer.
     *
     * @returns Create a 3D sprite on the layer; the layer is assigned from this layer.
     */
    async createSprite(...args: unknown[]): Promise<Sprite3d> {
        const options: Layer3dSpriteCreateOptions =
            args.length === 1 && isLayer3dSpriteCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer3dSpriteCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], origin: args[1] } as Layer3dSpriteCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], origin: args[1], name: args[2] } as Layer3dSpriteCreateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), texturePath: args[0], origin: args[1], name: args[2] } as Layer3dSpriteCreateOptions)
            : (() => {
                  throw new TypeError(`createSprite: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createSprite({ ...options, layer: this.value } as Parameters<Layer3dAPI['createSprite']>[0]);
        return this.createValueClient('Sprite3d', value) as Sprite3d;
    }

    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(text: string): Promise<Node3d>;
    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(text: string, position: Vector3): Promise<Node3d>;
    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(text: string, position: Vector3, unit: TextUnit): Promise<Node3d>;
    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(text: string, position: Vector3, unit: TextUnit, style: TextStyle): Promise<Node3d>;
    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param text The text to render.
     * @param position Where the text's anchor is placed.
     * @param unit Which units become separate sprites.
     * @param style The text style.
     * @param options The remaining options (`anchor`, `directory`, `name`).
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(text: string, position: Vector3, unit: TextUnit, style: TextStyle, options?: Omit<Layer3dTextCreateOptions, 'text' | 'position' | 'unit' | 'style'>): Promise<Node3d>;
    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param options Create a text on a 3D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order, laid out on the node's XY plane.
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(options: Layer3dTextCreateOptions): Promise<Node3d>;
    /**
     * Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     *
     * @param options Create a text on a 3D layer: a parent node at `position` holding one centred sprite child per letter, word, sentence, line or paragraph, in reading order, laid out on the node's XY plane.
     *
     * @returns Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.
     */
    async createText(...args: unknown[]): Promise<Node3d> {
        const options: Layer3dTextCreateOptions =
            args.length === 1 && isLayer3dTextCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as Layer3dTextCreateOptions)
            : args.length === 2
            ? ({ text: args[0], position: args[1] } as Layer3dTextCreateOptions)
            : args.length === 3
            ? ({ text: args[0], position: args[1], unit: args[2] } as Layer3dTextCreateOptions)
            : args.length === 4
            ? ({ text: args[0], position: args[1], unit: args[2], style: args[3] } as Layer3dTextCreateOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), text: args[0], position: args[1], unit: args[2], style: args[3] } as Layer3dTextCreateOptions)
            : (() => {
                  throw new TypeError(`createText: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createText({ ...options, layer: this.value } as Parameters<Layer3dAPI['createText']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    async createTriangle(texturePath: string): Promise<Triangle3d>;
    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Triangle3d>;
    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Triangle3d>;
    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null, name: string | null): Promise<Triangle3d>;
    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D triangle on a layer.
     *
     * @returns Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    async createTriangle(options: Layer3dTriangleCreateOptions): Promise<Triangle3d>;
    /**
     * Create a 3D triangle on the layer; the layer is assigned from this layer.
     *
     * @param options Create a 3D triangle on a layer.
     *
     * @returns Create a 3D triangle on the layer; the layer is assigned from this layer.
     */
    async createTriangle(...args: unknown[]): Promise<Triangle3d> {
        const options: Layer3dTriangleCreateOptions =
            args.length === 1 && isLayer3dTriangleCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ texturePath: args[0] } as Layer3dTriangleCreateOptions)
            : args.length === 2
            ? ({ texturePath: args[0], bitmapSize: args[1] } as Layer3dTriangleCreateOptions)
            : args.length === 3
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2] } as Layer3dTriangleCreateOptions)
            : args.length === 4
            ? ({ texturePath: args[0], bitmapSize: args[1], origin: args[2], name: args[3] } as Layer3dTriangleCreateOptions)
            : (() => {
                  throw new TypeError(`createTriangle: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).createTriangle({ ...options, layer: this.value } as Parameters<Layer3dAPI['createTriangle']>[0]);
        return this.createValueClient('Triangle3d', value) as Triangle3d;
    }

    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @returns Look up a 3D animation created on the layer by index or name.
     */
    async getAnimation(): Promise<Animation3d>;
    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 3D animation created on the layer by index or name.
     */
    async getAnimation(index: number | null): Promise<Animation3d>;
    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 3D animation created on the layer by index or name.
     */
    async getAnimation(index: number | null, options?: Omit<Layer3dObjectOptions, 'index'>): Promise<Animation3d>;
    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D animation created on the layer by index or name.
     */
    async getAnimation(options: Layer3dObjectOptions): Promise<Animation3d>;
    /**
     * Look up a 3D animation created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D animation created on the layer by index or name.
     */
    async getAnimation(...args: unknown[]): Promise<Animation3d> {
        const options: Layer3dObjectOptions =
            args.length === 1 && isLayer3dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer3dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer3dObjectOptions)
            : (() => {
                  throw new TypeError(`getAnimation: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).getAnimation({ ...options, layer: this.value } as Parameters<Layer3dAPI['getAnimation']>[0]);
        return this.createValueClient('Animation3d', value) as Animation3d;
    }

    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @returns Look up a 3D line created on the layer by index or name.
     */
    async getLine(): Promise<Line3d>;
    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 3D line created on the layer by index or name.
     */
    async getLine(index: number | null): Promise<Line3d>;
    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 3D line created on the layer by index or name.
     */
    async getLine(index: number | null, options?: Omit<Layer3dObjectOptions, 'index'>): Promise<Line3d>;
    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D line created on the layer by index or name.
     */
    async getLine(options: Layer3dObjectOptions): Promise<Line3d>;
    /**
     * Look up a 3D line created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D line created on the layer by index or name.
     */
    async getLine(...args: unknown[]): Promise<Line3d> {
        const options: Layer3dObjectOptions =
            args.length === 1 && isLayer3dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer3dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer3dObjectOptions)
            : (() => {
                  throw new TypeError(`getLine: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).getLine({ ...options, layer: this.value } as Parameters<Layer3dAPI['getLine']>[0]);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @returns Look up a 3D mesh created on the layer by index or name.
     */
    async getMesh(): Promise<Mesh3d>;
    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 3D mesh created on the layer by index or name.
     */
    async getMesh(index: number | null): Promise<Mesh3d>;
    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 3D mesh created on the layer by index or name.
     */
    async getMesh(index: number | null, options?: Omit<Layer3dObjectOptions, 'index'>): Promise<Mesh3d>;
    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D mesh created on the layer by index or name.
     */
    async getMesh(options: Layer3dObjectOptions): Promise<Mesh3d>;
    /**
     * Look up a 3D mesh created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D mesh created on the layer by index or name.
     */
    async getMesh(...args: unknown[]): Promise<Mesh3d> {
        const options: Layer3dObjectOptions =
            args.length === 1 && isLayer3dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer3dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer3dObjectOptions)
            : (() => {
                  throw new TypeError(`getMesh: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).getMesh({ ...options, layer: this.value } as Parameters<Layer3dAPI['getMesh']>[0]);
        return this.createValueClient('Mesh3d', value) as Mesh3d;
    }

    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @returns Look up a 3D sprite created on the layer by index or name.
     */
    async getSprite(): Promise<Sprite3d>;
    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 3D sprite created on the layer by index or name.
     */
    async getSprite(index: number | null): Promise<Sprite3d>;
    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 3D sprite created on the layer by index or name.
     */
    async getSprite(index: number | null, options?: Omit<Layer3dObjectOptions, 'index'>): Promise<Sprite3d>;
    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D sprite created on the layer by index or name.
     */
    async getSprite(options: Layer3dObjectOptions): Promise<Sprite3d>;
    /**
     * Look up a 3D sprite created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D sprite created on the layer by index or name.
     */
    async getSprite(...args: unknown[]): Promise<Sprite3d> {
        const options: Layer3dObjectOptions =
            args.length === 1 && isLayer3dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer3dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer3dObjectOptions)
            : (() => {
                  throw new TypeError(`getSprite: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).getSprite({ ...options, layer: this.value } as Parameters<Layer3dAPI['getSprite']>[0]);
        return this.createValueClient('Sprite3d', value) as Sprite3d;
    }

    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @returns Look up a 3D triangle created on the layer by index or name.
     */
    async getTriangle(): Promise<Triangle3d>;
    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     *
     * @returns Look up a 3D triangle created on the layer by index or name.
     */
    async getTriangle(index: number | null): Promise<Triangle3d>;
    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param index The object index among the layer's objects of the requested kind.
     * @param options The remaining options (`name`).
     *
     * @returns Look up a 3D triangle created on the layer by index or name.
     */
    async getTriangle(index: number | null, options?: Omit<Layer3dObjectOptions, 'index'>): Promise<Triangle3d>;
    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D triangle created on the layer by index or name.
     */
    async getTriangle(options: Layer3dObjectOptions): Promise<Triangle3d>;
    /**
     * Look up a 3D triangle created on the layer by index or name.
     *
     * @param options Look up a 3D object created on a layer by index or name.
     *
     * @returns Look up a 3D triangle created on the layer by index or name.
     */
    async getTriangle(...args: unknown[]): Promise<Triangle3d> {
        const options: Layer3dObjectOptions =
            args.length === 1 && isLayer3dObjectOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Layer3dObjectOptions)
            : args.length === 1
            ? ({ index: args[0] } as Layer3dObjectOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as Layer3dObjectOptions)
            : (() => {
                  throw new TypeError(`getTriangle: unsupported arguments`);
              })();
        const value = await new Layer3dAPI(this.configuration).getTriangle({ ...options, layer: this.value } as Parameters<Layer3dAPI['getTriangle']>[0]);
        return this.createValueClient('Triangle3d', value) as Triangle3d;
    }
}
