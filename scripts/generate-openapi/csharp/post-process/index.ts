import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectCSharpTransport } from './accessors';
export { emitCSharpClient } from '../../osb_client';
export { extendCSharpErrors } from './errors';

/** Rewrites the generated cubic-bezier constructor to positional `(x1, y1, x2, y2, amplify?)`. */
export function addCubicBezierConstructor(modelDir: string): void {
  const path = join(modelDir, 'CubicBezierEasing.cs');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  text = text.replace(
    '        protected CubicBezierEasing() { }',
    '        public CubicBezierEasing() { }'
  );
  const marker =
    '        public CubicBezierEasing(double? amplify = default, double x1 = default, double x2 = default, double y1 = default, double y2 = default)';
  if (!text.includes(marker)) return;
  text = text.replace(
    marker,
    '        public CubicBezierEasing(double x1, double y1, double x2, double y2, double? amplify = null)'
  );
  text = text.replace(
    `            this.X1 = x1;
            this.X2 = x2;
            this.Y1 = y1;
            this.Y2 = y2;
            this.Amplify = amplify;`,
    `            this.X1 = x1;
            this.Y1 = y1;
            this.X2 = x2;
            this.Y2 = y2;
            this.Amplify = amplify;`
  );
  writeFileSync(path, text, 'utf8');
}
