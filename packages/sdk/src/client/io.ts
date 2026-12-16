import type { IO } from '@tochii/osb-toolkit-native/node/io';

import { resolveIO } from '../lib/bridge';

export type {
  BytesWriteResult,
  IO,
  IOFileHost,
  TextWriteResult,
} from '@tochii/osb-toolkit-native/node/io';

/** Builds the file-operations client over the current context's WASM host. */
export function createIO(): IO {
  return resolveIO();
}
