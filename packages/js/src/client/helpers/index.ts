import type { StoryboardCommand } from '../../generated';
import { Helpers as GeneratedHelpers } from '../../generated/client/libraries/Helpers';
import { callHelper } from './call';
import { ColorHelpers } from './color';
import { CommandHelpers } from './command';
import { EasingHelpers } from './easing';
import { KeyframeHelpers } from './keyframe';
import { OriginHelpers } from './origin';
import { Scene2dHelpers } from './scene2d';
import { Scene3dHelpers } from './scene3d';
import { TimelineHelpers } from './timeline';

export * from './color';
export * from './command';
export * from './easing';
export * from './keyframe';
export * from './origin';
export * from './scene2d';
export * from './scene3d';
export * from './timeline';
export * from './types';

/**
 * The shared motion-graphics helper surface: one stateless class with
 * namespaced helper classes, mirroring the other stateless SDK clients.
 */
export abstract class Helpers {
    /** Calls any helper by name (`keyframe.*`, `scene3d.*`, `command.*`, `origin.*`, `color.*`, `scene2d.*`). */
    static call<T = unknown>(name: string, input?: unknown): T {
        return callHelper<T>(name, input);
    }

    /** Dispatches a command helper through the generated stateless `Helpers` client. */
    static commands(name: string, input: unknown = {}): StoryboardCommand[] {
        return GeneratedHelpers.commands(name, input);
    }

    /** Dispatches a keyframe helper through the generated stateless `Helpers` client. */
    static keyframes(name: string, input: unknown = {}): unknown {
        return GeneratedHelpers.keyframes(name, input);
    }

    static readonly keyframe = KeyframeHelpers;
    static readonly command = CommandHelpers;
    static readonly origin = OriginHelpers;
    static readonly easing = EasingHelpers;
    static readonly timeline = TimelineHelpers;
    static readonly color = ColorHelpers;
    static readonly scene2d = Scene2dHelpers;
    static readonly scene3d = Scene3dHelpers;
}
