// `@tochii/osb-sdk-js/compat` - the SDK on the WebAssembly 1.0 build of the
// runtime, for engines older than Node 17 such as Adobe CEP 10 and 11 panels.
// Both IO hosts are installed, as in the main entry point.
import '@tochii/osb-sdk-wasm/compat';
import '../hosts/node';
import '../hosts/browser';

export * from '../api';
