/**
 * The SDK's single hand-written seam: it intercepts the generated OpenAPI
 * clients' transport and routes it to the native JSON bridge instead of the
 * network. The transport helpers live in `generated/bridge` so generated client
 * supersets can share them without a module cycle.
 */

export {
    bridgeFetch,
    nativeConfiguration,
    nativeFetch,
    runtimeConfiguration,
    runtimeFetch,
    type BridgeExec,
} from './generated/bridge';
