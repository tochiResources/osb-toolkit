// Installs the native FFI host used by `@tochii/osb-sdk-js/native`.
import { registerIOHost } from '../generated/bridge';
import { createNativeIO } from '../native/io';

registerIOHost('native', createNativeIO);
