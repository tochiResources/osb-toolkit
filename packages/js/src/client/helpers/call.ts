import { Helpers as GeneratedHelpers } from '../../generated/client/libraries/core/Helpers';

/** Calls one shared motion-graphics helper through the stateless Helpers class. */
export async function callHelper<T = unknown>(name: string, input?: unknown): Promise<T> {
  return (await GeneratedHelpers.call(name, input ?? {})) as T;
}
