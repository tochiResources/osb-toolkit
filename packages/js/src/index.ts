// `@tochii/osb-sdk-js` - the package entry point, with both IO hosts installed.
// `@tochii/osb-sdk-js/node` and `/browser` are separate entry points
// that this one never imports.
import './hosts/node';
import './hosts/browser';

export * from './client';
