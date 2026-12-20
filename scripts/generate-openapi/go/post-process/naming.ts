import { readdirSync, readFileSync, renameSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { specPath } from '../../shared';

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

/** Fixes the generated cubic-bezier constructor to `(x1, y1, x2, y2, intensity?)`. */
export function fixGoCubicBezierConstructor(dir: string): void {
  const path = join(dir, 'model_cubic_bezier_easing.go');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  const ctor = /func NewCubicBezierEasing\([^)]*\) \*CubicBezierEasing \{[\s\S]*?\n\}/;
  if (ctor.test(text)) {
    text = text.replace(
      ctor,
      `func NewCubicBezierEasing(x1 float64, y1 float64, x2 float64, y2 float64, intensity ...float64) *CubicBezierEasing {
	this := CubicBezierEasing{}
	value := 1.0
	if len(intensity) > 0 {
		value = intensity[0]
	}
	this.Intensity = &value
	this.X1 = x1
	this.Y1 = y1
	this.X2 = x2
	this.Y2 = y2
	return &this
}`
    );
  }
  writeFileSync(path, text, 'utf8');
  const easingPath = join(dir, 'model_easing.go');
  let easingText: string;
  try {
    easingText = readFileSync(easingPath, 'utf8');
  } catch {
    return;
  }
  const easingCtor = /func NewEasing\([^)]*\) \*Easing \{[\s\S]*?\n\}/;
  if (easingCtor.test(easingText)) {
    easingText = easingText.replace(
      easingCtor,
      `func NewEasing(value OsbEasing, intensity ...float64) *Easing {
	this := Easing{}
	amount := 1.0
	if len(intensity) > 0 {
		amount = intensity[0]
	}
	this.Intensity = &amount
	this.Value = value
	return &this
}`
    );
    writeFileSync(easingPath, easingText, 'utf8');
  }
  const valuePath = join(dir, 'model_easing_value.go');
  let valueText: string;
  try {
    valueText = readFileSync(valuePath, 'utf8');
  } catch {
    return;
  }
  if (!valueText.includes('func OsbEasingValue(')) {
    valueText += `

// OsbEasingValue wraps a named easing in an EasingValue pointer.
func OsbEasingValue(value OsbEasing) *EasingValue {
	return &EasingValue{OsbEasing: &value}
}

// NamedEasingValue wraps a named easing with intensity in an EasingValue pointer.
func NamedEasingValue(value OsbEasing, intensity ...float64) *EasingValue {
	return &EasingValue{Easing: NewEasing(value, intensity...)}
}

// CubicBezierEasingValue wraps a cubic-bezier easing in an EasingValue pointer.
func CubicBezierEasingValue(x1, y1, x2, y2 float64, intensity ...float64) *EasingValue {
	return &EasingValue{CubicBezierEasing: NewCubicBezierEasing(x1, y1, x2, y2, intensity...)}
}
`;
    writeFileSync(valuePath, valueText, 'utf8');
  }
}

/** Removes invalid Go object-literal default assignments emitted for model defaults. */
export function fixGoObjectDefaults(dir: string): void {
  for (const file of readdirSync(dir)) {
    if (!file.endsWith('.go') || file.endsWith('_test.go')) continue;
    const path = join(dir, file);
    const text = readFileSync(path, 'utf8');
    if (!text.includes(' = {')) continue;
    const removed = new Set<string>();
    let fixed = text.replace(/^\tvar (\w+) [\w.*]+ = \{.*\}$\n/gm, (_match, name: string) => {
      removed.add(name);
      return '';
    });
    for (const name of removed) {
      fixed = fixed.replace(new RegExp(`^\\tthis\\.\\w+ = &${name}$\\n`, 'gm'), '');
    }
    if (fixed !== text) writeFileSync(path, fixed, 'utf8');
  }
}

function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

function snake(name: string): string {
  return name
    .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
    .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
    .toLowerCase();
}

/** Removes generated mutators/serialization/constructor requirements for read-only model fields. */
export function makeGoReadOnlyFieldsReadOnly(dir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<string, { properties?: Record<string, { readOnly?: boolean }> }>;
    };
  };
  for (const [schemaName, schema] of Object.entries(spec.components.schemas)) {
    const readOnly = Object.entries(schema.properties ?? {})
      .filter(([, property]) => property.readOnly)
      .map(([name]) => name);
    if (readOnly.length === 0) continue;
    const path = join(dir, `model_${snake(schemaName)}.go`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    for (const property of readOnly) {
      const field = pascal(property);
      // Remove the constructor parameter and assignment.
      text = text.replace(
        new RegExp(`(func New${schemaName}\\()([^)]*)(\\) \\*${schemaName} \\{)`),
        (_match, head: string, params: string, tail: string) => {
          const kept = params
            .split(',')
            .map(param => param.trim())
            .filter(Boolean)
            .filter(param => param.split(/\s+/)[0] !== property);
          return `${head}${kept.join(', ')}${tail}`;
        }
      );
      text = text.replace(new RegExp(`^\\s*this\\.${field} = ${property}\\s*$`, 'gm'), '');
      // Remove the setter method and its comment block.
      text = text.replace(
        new RegExp(
          `\\n(//[^\\n]*\\n)*// Set${field}[^\\n]*\\nfunc \\(o \\*${schemaName}\\) Set${field}\\(v [^)]*\\) \\{\\n[\\s\\S]*?\\n\\}\\n`,
          'g'
        ),
        '\n'
      );
      // Remove the field from required-property validation and request serialization.
      text = text.replace(new RegExp(`^\\s*"${property}",\\s*$`, 'gm'), '');
      text = text.replace(new RegExp(`^\\s*toSerialize\\["${property}"\\] = [^\\n]+\\n`, 'gm'), '');
      text = text.replace(new RegExp(`^\\s*case "${property}", "${property}":\\s*$`, 'gm'), '');
    }
    writeFileSync(path, text, 'utf8');
  }
}
