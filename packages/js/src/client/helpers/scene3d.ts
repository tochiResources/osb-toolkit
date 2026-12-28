import type { Storyboard } from '../../generated';
import { callHelper } from './call';
import type { Axis, Channel } from './types';

/** The strictly 3D constructors and the 3D world / unified storyboard bake. */
export abstract class Scene3dHelpers {
    /**
     * A circular orbit position channel.
     */

    static orbit(
        options: {
            center?: number[];
            radius?: number;
            radiusX?: number;
            radiusY?: number;
            startAngle?: number;
            sweep?: number;
            count?: number;
        } = {}
    ): Channel {
        return callHelper('scene3d.orbit', options);
    }

    /**
     * A 2D circular orbit (`z = 0`).
     */

    static orbit2d(
        options: {
            center?: [number, number];
            radius?: number;
            radiusX?: number;
            radiusY?: number;
            startAngle?: number;
            sweep?: number;
            count?: number;
        } = {}
    ): Channel {
        return callHelper('scene3d.orbit', options);
    }

    /**
     * A procedural spin about an axis.
     */

    static spin(
        options: {
            axis?: Axis;
            turns?: number;
            duration?: number;
            count?: number;
        } = {}
    ): Channel {
        return callHelper('scene3d.spin', options);
    }

    /**
     * Independent spins about X, Y and Z.
     */

    static tumble(options: { turns?: number[]; duration?: number; count?: number } = {}): Channel {
        return callHelper('scene3d.tumble', options);
    }

    /**
     * A position channel sampled along a polyline.
     */

    static pathFollow(
        points: number[][],
        options: { count?: number; byArcLength?: boolean } = {}
    ): Channel {
        return callHelper('scene3d.pathFollow', { points, ...options });
    }

    /**
     *
     * Bakes a 3D world (`{ nodes, camera, options }`) into a full storyboard
     * model; `options2d` controls the embedding of any 2D subtrees.
     */

    static bakeWorld(world: unknown, options2d: unknown = {}): Storyboard {
        return callHelper('scene3d.bakeWorld', { world, options2d });
    }

    /**
     *
     * Bakes a set of 2D and 3D worlds (`{ worlds2d, worlds3d, options, options2d }`)
     * into one storyboard model.
     */

    static bakeScene(input: unknown): Storyboard {
        return callHelper('scene3d.bakeScene', input);
    }

    /**
     *
     * Re-eases every node and camera channel in a plain 3D scene, returning the
     * updated scene value.
     */

    static applyEasing(
        scene: unknown,
        options: { easing?: string; samples?: number } = {}
    ): unknown {
        return callHelper('scene3d.applyEasing', { scene, ...options });
    }

    /**
     * Re-eases every channel following a cubic-bezier curve.
     */

    static applyBezier(
        scene: unknown,
        options: { x1?: number; y1?: number; x2?: number; y2?: number; samples?: number } = {}
    ): unknown {
        return callHelper('scene3d.applyBezier', { scene, ...options });
    }

    /**
     * Scales a whole 3D scene in time about `anchor`.
     */

    static retime(scene: unknown, options: { factor?: number; anchor?: number } = {}): unknown {
        return callHelper('scene3d.retime', { scene, ...options });
    }

    /**
     * The Euler rotation that points an object's local `+Z` at `target`.
     */

    static lookAt(eye: number[], target: number[], options: { up?: number[] } = {}): number[] {
        return callHelper('scene3d.lookAt', { eye, target, ...options });
    }

    /**
     * A `lookAt` rotation channel (one Euler key per position key).
     */

    static lookAtChannel(
        positions: Channel,
        target: number[],
        options: { up?: number[] } = {}
    ): Channel {
        return callHelper('scene3d.lookAtChannel', { positions, target, ...options });
    }

    /**
     * The Euler rotation that turns `position` towards `camera`.
     */

    static billboard(
        position: number[],
        camera: number[],
        options: { up?: number[] } = {}
    ): number[] {
        return callHelper('scene3d.billboard', { position, camera, ...options });
    }

    /**
     * A `billboard` rotation channel sampled at `positions`.
     */

    static billboardChannel(
        positions: Channel,
        camera: Channel,
        options: { up?: number[] } = {}
    ): Channel {
        return callHelper('scene3d.billboardChannel', { positions, camera, ...options });
    }

    /**
     * `count` copies of `channel`, each lagging by `spacing` ms.
     */

    static trail(channel: Channel, options: { count?: number; spacing?: number } = {}): Channel[] {
        return callHelper('scene3d.trail', { channel, ...options });
    }

    /**
     * Lays `text` out against a bitmap glyph atlas, returning `{ glyphs }`.
     */

    static text(text: string, atlas: unknown, options: unknown = {}): unknown {
        return callHelper('scene3d.text', { text, atlas, options });
    }
}

/** Builds the strictly 3D constructor + world-bake client. */
