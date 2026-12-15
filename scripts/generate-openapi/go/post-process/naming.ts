import { readdirSync, readFileSync, renameSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

/**
 * Renames the generated transport `APIClient` to `ClientAPI`, keeping the
 * plain `Client` name free for the hand-written bridge constructor.
 */
export function renameGoTransport(dir: string): void {
  for (const file of readdirSync(dir)) {
    if (!file.endsWith('.go') || file.endsWith('_test.go')) continue;
    const path = join(dir, file);
    const text = readFileSync(path, 'utf8');
    if (!text.includes('APIClient')) continue;
    writeFileSync(
      path,
      text.replace(/\bNewAPIClient\b/g, 'NewClientAPI').replace(/\bAPIClient\b/g, 'ClientAPI'),
      'utf8'
    );
  }
}

/**
 * Removes the generated `Api` prefix from the Go service/request symbols and
 * the `api_` filename prefix, and unexports the raw `<op>Execute` helpers.
 *
 * The generated API class itself keeps the `API` suffix (`CurveAPI`): the plain
 * `Curve`/`Audio`/`Layer` names are already taken by the package-level library
 * conveniences and the runtime facade. The service is freed
 * (`CurveAPIService` -> `CurveService`) and every generated/hand-written root
 * file that refers to it is rewritten in a second pass. The fluent operation
 * wrappers keep the generated `<Tag>API<Op>Request` name: dropping `API` would
 * collide with the request *schema* models (`Scene2dCreateNodeRequest`, ...).
 */
export function normalizeGoNames(dir: string): void {
  const renames: { cls: string; base: string }[] = [];
  for (const file of readdirSync(dir)) {
    if (!file.startsWith('api_') || !file.endsWith('.go')) continue;
    const path = join(dir, file);
    let text = readFileSync(path, 'utf8');
    const cls = text.match(/^type (\w+)Service service$/m)?.[1];
    if (cls) {
      const base = cls.replace(/API$/, '');
      renames.push({ cls, base });
      text = text.replace(/\bApi(\w+?)Request\b/g, `${cls}$1Request`);
      text = text.replace(new RegExp(`\\b${cls}Service\\b`, 'g'), `${base}Service`);
      text = text.replace(
        new RegExp(`func \\(a \\*${base}Service\\) (\\w+)Execute\\(`, 'g'),
        (_match, name: string) =>
          `func (a *${base}Service) ${name.charAt(0).toLowerCase()}${name.slice(1)}Execute(`
      );
      text = text.replace(/ApiService\.(\w+)Execute\(/g, (_match, name: string) => {
        const lowered = `${name.charAt(0).toLowerCase()}${name.slice(1)}`;
        return `ApiService.${lowered}Execute(`;
      });
    }
    writeFileSync(path, text, 'utf8');
    renameSync(path, join(dir, file.slice('api_'.length)));
  }

  // Rewrite the identifiers in every other root file (`client.go`, the kept
  // `sdk.go`, ...), so the renamed service/request types stay cohesive.
  for (const file of readdirSync(dir)) {
    if (!file.endsWith('.go')) continue;
    const path = join(dir, file);
    let text = readFileSync(path, 'utf8');
    const original = text;
    for (const { cls, base } of renames) {
      text = text.replace(new RegExp(`\\b${cls}Service\\b`, 'g'), `${base}Service`);
    }
    if (text !== original) writeFileSync(path, text, 'utf8');
  }
}

/** Fixes the generated cubic-bezier constructor to `(x1, y1, x2, y2)` and adds an amplified helper. */
export function fixGoCubicBezierConstructor(dir: string): void {
  const path = join(dir, 'model_cubic_bezier_easing.go');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  const old = `func NewCubicBezierEasing(x1 float64, x2 float64, y1 float64, y2 float64) *CubicBezierEasing {
	this := CubicBezierEasing{}
	this.X1 = x1
	this.X2 = x2
	this.Y1 = y1
	this.Y2 = y2
	return &this
}`;
  const fixed = `func NewCubicBezierEasing(x1 float64, y1 float64, x2 float64, y2 float64) *CubicBezierEasing {
	this := CubicBezierEasing{}
	this.X1 = x1
	this.Y1 = y1
	this.X2 = x2
	this.Y2 = y2
	return &this
}

// NewCubicBezierEasingWithAmplify instantiates a CubicBezierEasing with an amplification scalar.
func NewCubicBezierEasingWithAmplify(x1 float64, y1 float64, x2 float64, y2 float64, amplify float64) *CubicBezierEasing {
	this := NewCubicBezierEasing(x1, y1, x2, y2)
	this.SetAmplify(amplify)
	return this
}`;
  if (!text.includes(old)) return;
  text = text.replace(old, fixed, 1);
  writeFileSync(path, text, 'utf8');
}
