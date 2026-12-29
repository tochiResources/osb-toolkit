import type { Configuration } from '../../../../runtime';
import { OsuPlayfieldAPI } from '../../../../api/storyboarding/OsuPlayfieldAPI';
import type { Box2 } from '../../../../models/core/Box2';
import type { HitObject } from '../../../../models/beatmap/HitObject';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { HitObjectPositionOptions } from '../../../options';
import { isHitObjectPositionOptions } from '../../../options';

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
    static getCentre(): Vector2 {
        return new OsuPlayfieldAPI(this.configuration).getCentre();
    }

    /**
     * Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
     *
     * @returns The base hit-object stacking offset (6.4)
     */
    static getHitobjectStackingOffset(): number {
        return new OsuPlayfieldAPI(this.configuration).getHitobjectStackingOffset().value;
    }

    /**
     * Return the base osu! hit-object radius before circle-size scaling (64).
     *
     * @returns The base hit-object radius (64)
     */
    static getObjectRadius(): number {
        return new OsuPlayfieldAPI(this.configuration).getObjectRadius().value;
    }

    /**
     * Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
     *
     * @returns The osu! playfield centre in playfield coordinates (256, 192)
     */
    static getPlayfieldCentre(): Vector2 {
        return new OsuPlayfieldAPI(this.configuration).getPlayfieldCentre();
    }

    /**
     * Return the osu! playfield (editor grid) size in osu! pixels (512x384).
     *
     * @returns The osu! playfield size (512x384)
     */
    static getSize(): Vector2 {
        return new OsuPlayfieldAPI(this.configuration).getSize();
    }

    /**
     * Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
     *
     * @returns The compact storyboard bounds
     */
    static getStoryboardBounds(): Box2 {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardBounds();
    }

    /**
     * Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
     *
     * @returns The playfield-to-storyboard offset (64, 56)
     */
    static getStoryboardOffset(): Vector2 {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardOffset();
    }

    /**
     * Return the compact storyboard canvas size used for playfield conversion (640x480).
     *
     * @returns The compact storyboard size (640x480)
     */
    static getStoryboardSize(): Vector2 {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardSize();
    }

    /**
     * Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
     *
     * @returns The widescreen storyboard bounds
     */
    static getStoryboardWidescreenBounds(): Box2 {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardWidescreenBounds();
    }

    /**
     * Return the widescreen storyboard canvas size (854x480).
     *
     * @returns The widescreen storyboard size (854x480)
     */
    static getStoryboardWidescreenSize(): Vector2 {
        return new OsuPlayfieldAPI(this.configuration).getStoryboardWidescreenSize();
    }

    /**
     * Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
     *
     * @param hitObject The hit object to sample (only this object is sent, not its beatmap).
     * @param time The query time in milliseconds.
     *
     * @returns The hit object's position
     */
    static hitObjectPositionAt(hitObject: HitObject, time: number): Vector2;
    /**
     * Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
     *
     * @param options A position query against one hit object.
     *
     * @returns The hit object's position
     */
    static hitObjectPositionAt(options: HitObjectPositionOptions): Vector2;
    /**
     * Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
     *
     * @param options A position query against one hit object.
     *
     * @returns The hit object's position
     */
    static hitObjectPositionAt(...args: unknown[]): Vector2 {
        const options: HitObjectPositionOptions =
            args.length === 1 && isHitObjectPositionOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ hitObject: args[0], time: args[1] } as HitObjectPositionOptions)
            : (() => {
                  throw new TypeError(`hitObjectPositionAt: unsupported arguments`);
              })();
        return new OsuPlayfieldAPI(this.configuration).hitObjectPositionAt(options);
    }
}
