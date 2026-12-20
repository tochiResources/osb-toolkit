import type { IOBufferSource } from '@tochii/osb-sdk-wasm/types';

/** Raw byte input accepted by the typed JS IO helpers (`number[]` is the legacy wire shape). */
export type IORawBytes = IOBufferSource | readonly number[];
