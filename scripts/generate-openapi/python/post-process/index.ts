import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectPythonTransport } from './accessors';
export { emitPythonClient } from '../../osb_client';

/** The command endpoint is a scalar, vector or color; pydantic must accept any. */
export function relaxCommandValues(modelsDir: string): void {
  const path = join(modelsDir, 'command_request.py');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  text = text
    .replace('end: Optional[Dict[str, Any]]', 'end: Optional[Any]')
    .replace('start: Optional[Dict[str, Any]]', 'start: Optional[Any]');
  writeFileSync(path, text, 'utf8');
}
