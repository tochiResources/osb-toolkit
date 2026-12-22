// `@tochii/osb-sdk-js/native` - the SDK over the synchronous Node-API FFI
// bridge (`osb-native-js`, backed by the Rust `osb-sdk`). The default IO
// context is native; when the addon is unavailable the WASM Node host keeps the
// real filesystem, and browser/memory contexts switch to the in-memory host.
import './mode';
import '../hosts/node';
import '../hosts/browser';
import '../hosts/native';

export * from '../client';
