import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { AnimationAPI } from '../../../../api/storyboard/AnimationAPI';
import type { AnimationInfo } from '../../../../models/storyboard/AnimationInfo';
import type { AnimationState } from '../../../../models/storyboard/AnimationState';
import type { FrameIndexResult } from '../../../../models/api/media/FrameIndexResult';
import type { SpriteAPI } from '../../../../api/storyboard/SpriteAPI';
import { Sprite } from './Sprite';
import type { SpriteConfigureOptions, SpriteTimeOptions } from '../../../options';
import { isSpriteConfigureOptions, isSpriteTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Animation` base client.
 */
export abstract class Animation extends Sprite implements Disposable {
    /** Creates a new `Animation` base client. */
    private readonly animationApi: AnimationAPI;

    /** Creates a new `Animation` base client. */
    constructor(
        configuration: Configuration,
        api: AnimationAPI,
        sprites: SpriteAPI,
        layer: number,
        sprite: number
    ) {
        super(configuration, sprites, layer, sprite);
        this.animationApi = api;
    }

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.
     *
     * @returns The configured animation information
     */
    async configure(options: SpriteConfigureOptions): Promise<AnimationInfo> {
        return this.animationApi.configure({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Return the effective end time of the animation sprite in milliseconds.
     *
     * @returns The animation's effective end time in milliseconds
     */
    async endTime(): Promise<number> {
        return (await this.animationApi.endTime({ layer: this.layer, sprite: this.sprite })).value;
    }

    /**
     * Return the frame index active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The active animation frame
     */
    async frameAt(time: number): Promise<FrameIndexResult>;
    /**
     * Return the frame index active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The active animation frame
     */
    async frameAt(options: SpriteTimeOptions): Promise<FrameIndexResult>;
    /**
     * Return the frame index active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The active animation frame
     */
    async frameAt(...args: unknown[]): Promise<FrameIndexResult> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`frameAt: unsupported arguments`);
              })();
        return this.animationApi.frameAt({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Return the animation sprite's initial state and frame metadata.
     *
     * @returns The animation sprite's initial state and animation metadata
     */
    async info(): Promise<AnimationInfo> {
        return this.animationApi.info({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Return the duration of one complete animation loop in milliseconds.
     *
     * @returns The duration of one animation loop in milliseconds
     */
    async loopDuration(): Promise<number> {
        return (await this.animationApi.loopDuration({ layer: this.layer, sprite: this.sprite })).value;
    }

    /**
     * Sample the animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled animation sprite state
     */
    async stateAt(time: number): Promise<AnimationState>;
    /**
     * Sample the animation sprite's state at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled animation sprite state
     */
    async stateAt(options: SpriteTimeOptions): Promise<AnimationState>;
    /**
     * Sample the animation sprite's state at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled animation sprite state
     */
    async stateAt(...args: unknown[]): Promise<AnimationState> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return this.animationApi.stateAt({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The frame-numbered texture path at the time
     */
    async texturePathAt(time: number): Promise<string>;
    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The frame-numbered texture path at the time
     */
    async texturePathAt(options: SpriteTimeOptions): Promise<string>;
    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The frame-numbered texture path at the time
     */
    async texturePathAt(...args: unknown[]): Promise<string> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`texturePathAt: unsupported arguments`);
              })();
        return (await this.animationApi.texturePathAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }
}
