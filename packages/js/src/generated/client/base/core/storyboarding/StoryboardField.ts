import type { Configuration } from '../../../../runtime';
import { StoryboardFieldAPI } from '../../../../api/storyboarding/StoryboardFieldAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { Box2 } from '../../../../models/core/Box2';
import type { Vector2 } from '../../../../models/core/Vector2';
import { Box2FromJSON } from '../../../../models/core/Box2';
import { Vector2FromJSON } from '../../../../models/core/Vector2';

/**
 * The stateless osbClient `StoryboardField` base client.
 */
export abstract class StoryboardField {
    /** The stateless native bridge configuration resolved by the `StoryboardField` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `StoryboardField` must be bound to a stateless native bridge.');
    }

    /** The generated `StoryboardField` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `StoryboardField` must be bound to a stateless native bridge.');
    }

    /**
     * The compact storyboard bounds (0, 0) to (640, 480).
     */
    static readonly BoundsCompact: Box2 = { min: { x: 0, y: 0 }, max: { x: 640, y: 480 } };

    /**
     * The widescreen storyboard bounds (-107, 0) to (747, 480).
     */
    static readonly BoundsWidescreen: Box2 = { min: { x: -107, y: 0 }, max: { x: 747, y: 480 } };

    /**
     * The storyboard canvas centre (320, 240).
     */
    static readonly Centre: Vector2 = { x: 320, y: 240 };

    /**
     * The storyboard height in pixels (480) for both aspect ratios.
     */
    static readonly Height: number = 480;

    /**
     * The horizontal widescreen margin on each side of the compact canvas (107).
     */
    static readonly OffsetWidescreen: number = 107;

    /**
     * The compact 4:3 storyboard canvas size (640x480), the default generator resolution.
     */
    static readonly SizeCompact: Vector2 = { x: 640, y: 480 };

    /**
     * The widescreen 16:9 storyboard canvas size (854x480).
     */
    static readonly SizeWidescreen: Vector2 = { x: 854, y: 480 };

    /**
     * The compact 4:3 storyboard width in pixels (640).
     */
    static readonly WidthCompact: number = 640;

    /**
     * The widescreen 16:9 storyboard width in pixels (854).
     */
    static readonly WidthWidescreen: number = 854;

    /**
     * Return the compact storyboard bounds (0, 0) to (640, 480).
     *
     * @returns The compact storyboard bounds
     */
    static async getBoundsCompact(): Promise<Box2> {
        return new StoryboardFieldAPI(this.configuration).getBoundsCompact();
    }

    /**
     * Return the compact storyboard bounds (0, 0) to (640, 480).
     *
     * Synchronous variant of `getBoundsCompact`.
     *
     * @returns The compact storyboard bounds
     */
    static getBoundsCompactSync(): Box2 {
        return syncBridgeCall(this.configuration, 'StoryboardField.getBoundsCompact', {}, Box2FromJSON);
    }

    /**
     * Return the widescreen storyboard bounds (-107, 0) to (747, 480).
     *
     * @returns The widescreen storyboard bounds
     */
    static async getBoundsWidescreen(): Promise<Box2> {
        return new StoryboardFieldAPI(this.configuration).getBoundsWidescreen();
    }

    /**
     * Return the widescreen storyboard bounds (-107, 0) to (747, 480).
     *
     * Synchronous variant of `getBoundsWidescreen`.
     *
     * @returns The widescreen storyboard bounds
     */
    static getBoundsWidescreenSync(): Box2 {
        return syncBridgeCall(this.configuration, 'StoryboardField.getBoundsWidescreen', {}, Box2FromJSON);
    }

    /**
     * Return the compact 4:3 storyboard canvas size (640x480).
     *
     * @returns The compact storyboard size (640x480)
     */
    static async getSizeCompact(): Promise<Vector2> {
        return new StoryboardFieldAPI(this.configuration).getSizeCompact();
    }

    /**
     * Return the compact 4:3 storyboard canvas size (640x480).
     *
     * Synchronous variant of `getSizeCompact`.
     *
     * @returns The compact storyboard size (640x480)
     */
    static getSizeCompactSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'StoryboardField.getSizeCompact', {}, Vector2FromJSON);
    }

    /**
     * Return the widescreen 16:9 storyboard canvas size (854x480).
     *
     * @returns The widescreen storyboard size (854x480)
     */
    static async getSizeWidescreen(): Promise<Vector2> {
        return new StoryboardFieldAPI(this.configuration).getSizeWidescreen();
    }

    /**
     * Return the widescreen 16:9 storyboard canvas size (854x480).
     *
     * Synchronous variant of `getSizeWidescreen`.
     *
     * @returns The widescreen storyboard size (854x480)
     */
    static getSizeWidescreenSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'StoryboardField.getSizeWidescreen', {}, Vector2FromJSON);
    }
}
