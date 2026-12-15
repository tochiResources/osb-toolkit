import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectPythonTransport } from './accessors';
export { emitPythonClient } from '../../osb_client';

/** The command endpoint is a scalar, vector or color; pydantic must accept any. */
export function relaxCommandValues(modelsDir: string): void {
  for (const file of ['command_request.py', 'group_command_request.py']) {
    const path = join(modelsDir, file);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    text = text
      .replace('end: Optional[Dict[str, Any]]', 'end: Optional[Any]')
      .replace('start: Optional[Dict[str, Any]]', 'start: Optional[Any]');
    writeFileSync(path, text, 'utf8');
  }
}

/** Adds a positional `CubicBezierEasing(x1, y1, x2, y2, amplify?)` constructor. */
export function addCubicBezierConstructor(modelsDir: string): void {
  const path = join(modelsDir, 'cubic_bezier_easing.py');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('def __init__(self, x1:')) return;
  const marker = '    def to_str(self) -> str:';
  if (!text.includes(marker)) return;
  const constructor = `    def __init__(
        self,
        x1: Optional[float] = None,
        y1: Optional[float] = None,
        x2: Optional[float] = None,
        y2: Optional[float] = None,
        amplify: Optional[float] = None,
        **data: Any,
    ) -> None:
        if x1 is not None:
            data.update({"x1": x1, "y1": y1, "x2": x2, "y2": y2, "amplify": amplify})
        super().__init__(**data)

`;
  text = text.replace(marker, constructor + marker, 1);
  writeFileSync(path, text, 'utf8');
}
