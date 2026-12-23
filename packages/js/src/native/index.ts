// `@tochii/osb-sdk-js/native` - the SDK over the synchronous Node-API FFI
// bridge (`osb-native-js`, backed by the Rust `osb-sdk`). This entry requires
// the platform native addon; there is no WASM/browser fallback.
import { requireNativeAddon } from '../native';
import './mode';
import '../hosts/native';

requireNativeAddon();

export * from '../client';
