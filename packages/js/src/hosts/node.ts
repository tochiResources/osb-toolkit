// Installs the Node filesystem host.
import { NodeIO } from '@tochii/osb-sdk-wasm/node';

import { registerIOHost } from '../generated/bridge';

registerIOHost('node', () => new NodeIO());
