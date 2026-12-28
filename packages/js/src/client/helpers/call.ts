import { Helpers as GeneratedHelpers } from '../../generated/client/libraries/Helpers';

/** Calls one shared motion-graphics helper through the stateless Helpers class. */
export function callHelper<T = unknown>(name: string, input?: unknown): T {
    return GeneratedHelpers.call(name, input ?? {}) as T;
}
