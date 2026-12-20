import type { Configuration } from '../../../../runtime';
import { OsuPlayfieldAPI } from '../../../../api/storyboarding/OsuPlayfieldAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { Box2 } from '../../../../models/core/Box2';
import type { Vector2 } from '../../../../models/core/Vector2';
import { Box2FromJSON } from '../../../../models/core/Box2';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { Vector2FromJSON } from '../../../../models/core/Vector2';

/**
 * The stateless osbClient `OsuPlayfield` base client.
 */
export abstract class OsuPlayfield {
    /** The stateless native bridge configuration resolved by the `OsuPlayfield` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `OsuPlayfield` must be bound to a stateless native bridge.');
    }

    /** The generated `OsuPlayfield` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `OsuPlayfield` must be bound to a stateless native bridge.');
    }

    /**
     * The compact playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    static readonly Bottom: Vector2 = { x: 320, y: 480 };

    /**
     * The compact playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    static readonly BottomCentre: Vector2 = { x: 320, y: 480 };

    /**
     * The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    static readonly BottomCentreWidescreen: Vector2 = { x: 320, y: 480 };

    /**
     * The compact playfield bottom-left origin in storyboard pixels (0, 480).
     */
    static readonly BottomLeft: Vector2 = { x: 0, y: 480 };

    /**
     * The widescreen playfield bottom-left origin in storyboard pixels (-107, 480).
     */
    static readonly BottomLeftWidescreen: Vector2 = { x: -107, y: 480 };

    /**
     * The compact playfield bottom-right origin in storyboard pixels (640, 480).
     */
    static readonly BottomRight: Vector2 = { x: 640, y: 480 };

    /**
     * The widescreen playfield bottom-right origin in storyboard pixels (747, 480).
     */
    static readonly BottomRightWidescreen: Vector2 = { x: 747, y: 480 };

    /**
     * The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    static readonly BottomWidescreen: Vector2 = { x: 320, y: 480 };

    /**
     * The storyboard centre origin (320, 240).
     */
    static readonly Centre: Vector2 = { x: 320, y: 240 };

    /**
     * The compact playfield centre-left origin in storyboard pixels (0, 240).
     */
    static readonly CentreLeft: Vector2 = { x: 0, y: 240 };

    /**
     * The widescreen playfield centre-left origin in storyboard pixels (-107, 240).
     */
    static readonly CentreLeftWidescreen: Vector2 = { x: -107, y: 240 };

    /**
     * The compact playfield centre-right origin in storyboard pixels (640, 240).
     */
    static readonly CentreRight: Vector2 = { x: 640, y: 240 };

    /**
     * The widescreen playfield centre-right origin in storyboard pixels (747, 240).
     */
    static readonly CentreRightWidescreen: Vector2 = { x: 747, y: 240 };

    /**
     * The widescreen storyboard centre origin (320, 240).
     */
    static readonly CentreWidescreen: Vector2 = { x: 320, y: 240 };

    /**
     * The osu! playfield height in osu! pixels (384).
     */
    static readonly Height: number = 384;

    /**
     * The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
     */
    static readonly HitobjectStackingOffset: number = 6.4;

    /**
     * The base hit-object radius before circle-size scaling (64).
     */
    static readonly ObjectRadius: number = 64;

    /**
     * The osu! playfield (editor grid) centre in playfield coordinates (256, 192).
     */
    static readonly PlayfieldCentre: Vector2 = { x: 256, y: 192 };

    /**
     * The osu! playfield (editor grid) size in osu! pixels (512x384).
     */
    static readonly Size: Vector2 = { x: 512, y: 384 };

    /**
     * The compact storyboard bounds (0, 0) to (640, 480).
     */
    static readonly StoryboardBounds: Box2 = { min: { x: 0, y: 0 }, max: { x: 640, y: 480 } };

    /**
     * The offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
     */
    static readonly StoryboardOffset: Vector2 = { x: 64, y: 56 };

    /**
     * The compact storyboard canvas size (640x480).
     */
    static readonly StoryboardSize: Vector2 = { x: 640, y: 480 };

    /**
     * The widescreen storyboard bounds (-107, 0) to (747, 480).
     */
    static readonly StoryboardWidescreenBounds: Box2 = { min: { x: -107, y: 0 }, max: { x: 747, y: 480 } };

    /**
     * The widescreen storyboard canvas size (854x480).
     */
    static readonly StoryboardWidescreenSize: Vector2 = { x: 854, y: 480 };

    /**
     * The compact playfield top-centre origin in storyboard pixels (320, 0).
     */
    static readonly TopCentre: Vector2 = { x: 320, y: 0 };

    /**
     * The widescreen playfield top-centre origin in storyboard pixels (320, 0).
     */
    static readonly TopCentreWidescreen: Vector2 = { x: 320, y: 0 };

    /**
     * The compact playfield top-left origin in storyboard pixels (0, 0).
     */
    static readonly TopLeft: Vector2 = { x: 0, y: 0 };

    /**
     * The widescreen playfield top-left origin in storyboard pixels (-107, 0).
     */
    static readonly TopLeftWidescreen: Vector2 = { x: -107, y: 0 };

    /**
     * The compact playfield top-right origin in storyboard pixels (640, 0).
     */
    static readonly TopRight: Vector2 = { x: 640, y: 0 };

    /**
     * The widescreen playfield top-right origin in storyboard pixels (747, 0).
     */
    static readonly TopRightWidescreen: Vector2 = { x: 747, y: 0 };

    /**
     * The osu! playfield width in osu! pixels (512).
     */
    static readonly Width: number = 512;

    /**
     * Return the storyboard centre (320, 240).
     *
     * @returns The storyboard centre (320, 240)
     */
    static async getCentre(): Promise<Vector2> {
        return new OsuPlayfieldAPI(this.configuration).getCentre();
    }

    /**
     * Return the storyboard centre (320, 240).
     *
     * Synchronous variant of `getCentre`.
     *
     * @returns The storyboard centre (320, 240)
     */
    static getCentreSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getCentre', {}, Vector2FromJSON);
    }

    /**
     * Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
     *
     * @returns The base hit-object stacking offset (6.4)
     */
    static async getHitobjectStackingOffset(): Promise<number> {
        return (await new OsuPlayfieldAPI(this.configuration).getHitobjectStackingOffset()).value;
    }

    /**
     * Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
     *
     * Synchronous variant of `getHitobjectStackingOffset`.
     *
     * @returns The base hit-object stacking offset (6.4)
     */
    static getHitobjectStackingOffsetSync(): number {
        return (syncBridgeCall(this.configuration, 'OsuPlayfield.getHitobjectStackingOffset', {}, ScalarResultFromJSON)).value;
    }

    /**
     * Return the base osu! hit-object radius before circle-size scaling (64).
     *
     * @returns The base hit-object radius (64)
     */
    static async getObjectRadius(): Promise<number> {
        return (await new OsuPlayfieldAPI(this.configuration).getObjectRadius()).value;
    }

    /**
     * Return the base osu! hit-object radius before circle-size scaling (64).
     *
     * Synchronous variant of `getObjectRadius`.
     *
     * @returns The base hit-object radius (64)
     */
    static getObjectRadiusSync(): number {
        return (syncBridgeCall(this.configuration, 'OsuPlayfield.getObjectRadius', {}, ScalarResultFromJSON)).value;
    }

    /**
     * Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
     *
     * @returns The osu! playfield centre in playfield coordinates (256, 192)
     */
    static async getPlayfieldCentre(): Promise<Vector2> {
        return new OsuPlayfieldAPI(this.configuration).getPlayfieldCentre();
    }

    /**
     * Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
     *
     * Synchronous variant of `getPlayfieldCentre`.
     *
     * @returns The osu! playfield centre in playfield coordinates (256, 192)
     */
    static getPlayfieldCentreSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getPlayfieldCentre', {}, Vector2FromJSON);
    }

    /**
     * Return the osu! playfield (editor grid) size in osu! pixels (512x384).
     *
     * @returns The osu! playfield size (512x384)
     */
    static async getSize(): Promise<Vector2> {
        return new OsuPlayfieldAPI(this.configuration).getSize();
    }

    /**
     * Return the osu! playfield (editor grid) size in osu! pixels (512x384).
     *
     * Synchronous variant of `getSize`.
     *
     * @returns The osu! playfield size (512x384)
     */
    static getSizeSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getSize', {}, Vector2FromJSON);
    }

    /**
     * Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
     *
     * @returns The compact storyboard bounds
     */
    static async getStoryboardBounds(): Promise<Box2> {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardBounds();
    }

    /**
     * Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
     *
     * Synchronous variant of `getStoryboardBounds`.
     *
     * @returns The compact storyboard bounds
     */
    static getStoryboardBoundsSync(): Box2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getStoryboardBounds', {}, Box2FromJSON);
    }

    /**
     * Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
     *
     * @returns The playfield-to-storyboard offset (64, 56)
     */
    static async getStoryboardOffset(): Promise<Vector2> {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardOffset();
    }

    /**
     * Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
     *
     * Synchronous variant of `getStoryboardOffset`.
     *
     * @returns The playfield-to-storyboard offset (64, 56)
     */
    static getStoryboardOffsetSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getStoryboardOffset', {}, Vector2FromJSON);
    }

    /**
     * Return the compact storyboard canvas size used for playfield conversion (640x480).
     *
     * @returns The compact storyboard size (640x480)
     */
    static async getStoryboardSize(): Promise<Vector2> {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardSize();
    }

    /**
     * Return the compact storyboard canvas size used for playfield conversion (640x480).
     *
     * Synchronous variant of `getStoryboardSize`.
     *
     * @returns The compact storyboard size (640x480)
     */
    static getStoryboardSizeSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getStoryboardSize', {}, Vector2FromJSON);
    }

    /**
     * Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
     *
     * @returns The widescreen storyboard bounds
     */
    static async getStoryboardWidescreenBounds(): Promise<Box2> {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardWidescreenBounds();
    }

    /**
     * Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
     *
     * Synchronous variant of `getStoryboardWidescreenBounds`.
     *
     * @returns The widescreen storyboard bounds
     */
    static getStoryboardWidescreenBoundsSync(): Box2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getStoryboardWidescreenBounds', {}, Box2FromJSON);
    }

    /**
     * Return the widescreen storyboard canvas size (854x480).
     *
     * @returns The widescreen storyboard size (854x480)
     */
    static async getStoryboardWidescreenSize(): Promise<Vector2> {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardWidescreenSize();
    }

    /**
     * Return the widescreen storyboard canvas size (854x480).
     *
     * Synchronous variant of `getStoryboardWidescreenSize`.
     *
     * @returns The widescreen storyboard size (854x480)
     */
    static getStoryboardWidescreenSizeSync(): Vector2 {
        return syncBridgeCall(this.configuration, 'OsuPlayfield.getStoryboardWidescreenSize', {}, Vector2FromJSON);
    }
}
