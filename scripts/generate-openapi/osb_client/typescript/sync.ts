import type { Contract, Operation } from '../shared';
import { requestModelGenerated } from '../shared';

/** Operations whose JavaScript host implementation is inherently asynchronous. */
export const asyncOnlyOperations = new Set(['Media.info', 'Media.exportStoryboardVideo']);

/** Whether a generated client operation has a synchronous native-bridge variant. */
export function canGenerateSync(op: Operation): boolean {
  return !asyncOnlyOperations.has(`${op.tag}.${op.name}`);
}

/** The public name of an operation's synchronous variant. */
export function syncName(name: string): string {
  return `${name}Sync`;
}

/** The serialized request body passed to the native bridge for a sync call. */
export function syncPayloadExpression(
  contract: Contract | undefined,
  op: Operation,
  call: string
): string {
  const expression = call.trim() === '' ? '{}' : call;
  if (op.body && contract && requestModelGenerated(contract, op.body)) {
    return `${op.body}ToJSON(${expression})`;
  }
  return '{}';
}

/** The synchronous bridge invocation expression for one generated operation. */
export function syncCallExpression(
  tag: string,
  op: Operation,
  contract: Contract | undefined,
  call: string
): string {
  const payload = syncPayloadExpression(contract, op, call);
  const fromJSON = op.result ? `${op.result}FromJSON` : '(value: unknown) => value';
  return `syncBridgeCall(this.configuration, '${tag}.${op.name}', ${payload}, ${fromJSON})`;
}
