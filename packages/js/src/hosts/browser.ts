// Installs the browser host, which is also the in-memory host behind
// `filesystem: 'memory'`.
import { BrowserIO } from '@tochii/osb-sdk-wasm/browser';

import { registerIOHost } from '../generated/bridge';

registerIOHost('browser', () => new BrowserIO());
