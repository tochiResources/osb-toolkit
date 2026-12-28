import type { OsbOrigin, Vector2, Vector3 } from '../../generated';
import { callHelper } from './call';

/** The shared origin/anchor helpers. */
export abstract class OriginHelpers {
    /**
     * The anchor offset for an enum origin, in texture pixels.
     */

    static originVector(origin: OsbOrigin, width: number, height: number): Vector2 {
        return callHelper('origin.getOriginVector', { origin, width, height });
    }

    /**
     * The effective pivot: the enum origin vector plus an explicit anchor offset.
     */

    static resolveAnchor(
        origin: OsbOrigin,
        anchor: Vector2,
        width: number,
        height: number
    ): Vector2 {
        return callHelper('origin.resolveAnchor', { origin, anchor, width, height });
    }

    /**
     * The 3D effective pivot: a `Vector3` anchor whose `z` anchors depth.
     */

    static resolveAnchor3d(
        origin: OsbOrigin,
        anchor: Vector3,
        width: number,
        height: number
    ): Vector3 {
        return callHelper('origin.resolveAnchor3d', { origin, anchor, width, height });
    }

    /**
     * Whether a rotated sprite's bounds intersect the screen.
     */

    static inScreenBounds(
        position: Vector2,
        size: Vector2,
        rotation: number,
        origin: Vector2
    ): boolean {
        return callHelper('origin.inScreenBounds', { position, size, rotation, origin });
    }
}

/** Builds the shared origin/anchor helper client. */
