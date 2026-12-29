// `@tochii/osb-sdk-js/native` - the SDK over the synchronous Node-API FFI
// bridge (the shared `osb-native` library every native SDK loads). This entry
// requires the platform native library; there is no WASM/browser fallback.
import { requireNativeAddon } from '../native';
import './mode';
import '../hosts/native';

requireNativeAddon();

export * from '../client';
