import type { Color4, OsbOrigin, Storyboard, StoryboardCommand } from '../../generated';
import { callHelper } from './call';
import type { Axis, Channel } from './types';
/** A 2D transform: each field is an optional keyframe channel (omitted = identity). */
export interface Scene2dTransform {
    position?: Channel;
    scale?: Channel;
    rotation?: Channel;
    opacity?: Channel;
    color?: Channel;
    anchor?: Channel;
}

/** A sprite leaf in a 2D scene. */
export interface Scene2dSprite {
    texturePath: string;
    origin: OsbOrigin;
    additive?: boolean;
    transform?: Scene2dTransform;
    commands?: StoryboardCommand[];
}

/** A node in a 2D scene tree. */
export interface Scene2dNode {
    name?: string;
    transform?: Scene2dTransform;
    sprite?: Scene2dSprite;
    children?: Scene2dNode[];
    inheritsOpacity?: boolean;
    inheritsColor?: boolean;
    inheritsTransform?: boolean;
}

/** A 2D scene graph. */
export interface Scene2dGraph {
    root: Scene2dNode;
}

/** Options controlling a 2D scene resolution. */
export interface Scene2dOptions {
    startTime?: number;
    endTime?: number;
    timeStep?: number;
    tolerance2d?: number;
    tolerance1d?: number;
    decimals?: number;
    /** Resolve leaves concurrently (default `true`). */
    multithreaded?: boolean;
}

/** A sprite resolved from a 2D scene. */
export interface ResolvedSprite2d {
    texturePath: string;
    origin: OsbOrigin;
    additive: boolean;
    commands: StoryboardCommand[];
    timeRange: { start: number; end: number };
}

/**
 * The 2D scene graph: the 2D counterpart of the 3D scene tree. A node can
 * be controlled from the top (translate/scale/rotate/flatten/ease/retime) and the
 * whole set cascades; `resolve` samples the composed transforms into per-sprite
 * command sets.
 */
export abstract class Scene2dHelpers {
    /**
     * Calls any scene2d helper by name with a raw input object.
     */

    static call<T = unknown>(name: string, input?: unknown): T {
        return callHelper<T>(name, input);
    }

    /**
     * Resolves the scene into per-sprite command sets.
     */

    static resolve(scene: Scene2dGraph, options: Scene2dOptions = {}): ResolvedSprite2d[] {
        return callHelper('scene2d.resolve', { scene, options });
    }

    /**
     * Bakes the scene into a full storyboard model (per-node layers).
     */

    static bake(scene: Scene2dGraph, options: Scene2dOptions = {}): Storyboard {
        return callHelper('scene2d.bake', { scene, options });
    }

    /**
     * The scene's occupied `[start, end]` range, or `null`.
     */

    static timeRange(scene: Scene2dGraph): { start: number; end: number } | null {
        return callHelper('scene2d.timeRange', { scene });
    }

    /**
     * Translates the whole scene (children inherit).
     */

    static translate(scene: Scene2dGraph, delta: [number, number]): Scene2dGraph {
        return callHelper('scene2d.translate', { scene, delta });
    }

    /**
     * Scales the whole scene about its origin.
     */

    static scale(scene: Scene2dGraph, factor: number): Scene2dGraph {
        return callHelper('scene2d.scale', { scene, factor });
    }

    /**
     * Rotates the whole scene (radians).
     */

    static rotate(scene: Scene2dGraph, radians: number): Scene2dGraph {
        return callHelper('scene2d.rotate', { scene, radians });
    }

    /**
     * Sets a constant opacity on the root (children inherit).
     */

    static setOpacity(scene: Scene2dGraph, value: number): Scene2dGraph {
        return callHelper('scene2d.setOpacity', { scene, value });
    }

    /**
     * Sets a constant tint on the root (children inherit).
     */

    static setColor(scene: Scene2dGraph, c: Color4): Scene2dGraph {
        return callHelper('scene2d.setColor', { scene, color: c });
    }

    /**
     * Flattens the whole scene.
     */

    static flatten(
        scene: Scene2dGraph,
        options: { axis?: Axis; mode?: 'mean' | 'first' | 'last' | 'value'; value?: number } = {}
    ): Scene2dGraph {
        return callHelper('scene2d.flatten', { scene, ...options });
    }

    /**
     * Re-eases the whole scene.
     */

    static ease(
        scene: Scene2dGraph,
        options: { easing?: string; samples?: number } = {}
    ): Scene2dGraph {
        return callHelper('scene2d.ease', { scene, ...options });
    }

    /**
     * Shifts the whole scene in time.
     */

    static shift(scene: Scene2dGraph, delta: number): Scene2dGraph {
        return callHelper('scene2d.shift', { scene, delta });
    }

    /**
     * Scales the whole scene in time.
     */

    static scaleTime(scene: Scene2dGraph, factor: number, anchor: number = 0): Scene2dGraph {
        return callHelper('scene2d.scaleTime', { scene, factor, anchor });
    }

    /**
     * Reverses the whole scene in time.
     */

    static reverse(scene: Scene2dGraph, start: number = 0, end?: number): Scene2dGraph {
        return callHelper('scene2d.reverse', { scene, start, end });
    }
}

/** Builds the 2D scene graph client. */
