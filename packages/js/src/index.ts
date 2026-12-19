// `@tochii/osb-sdk-js` - the package entry point, with both IO hosts installed.
// `@tochii/osb-sdk-js/node`, `/browser` and `/compat` are separate entry points
// that this one never imports.
import './hosts/node';
import './hosts/browser';

export * from './api';
