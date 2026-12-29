import { emitCppOsbClient } from '../osb_client';

/**
 * Writes the osb_client C++ header from the OpenAPI contract. The C++ SDK has no
 * OpenAPI generator stage of its own, so `emitCppOsbClient` is the source of truth
 * and `yarn openapi` owns the checked-in copy.
 */
export function generateCpp(): void {
    emitCppOsbClient();
}
