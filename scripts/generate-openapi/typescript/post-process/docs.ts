import { readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

function jsDoc(summary: string): string {
  return `/**\n * ${summary}\n */\n`;
}

function docStartAbove(lines: string[]): number {
  for (let index = lines.length - 1; index >= 0; index--) {
    const line = lines[index].trim();
    if (!line) continue;
    if (!line.endsWith('*/')) return -1;
    let start = index;
    while (start >= 0 && !lines[start].includes('/**')) start--;
    return start;
  }
  return -1;
}

function hasDocAbove(lines: string[]): boolean {
  return docStartAbove(lines) >= 0;
}

function isEmptyDocAt(lines: string[], start: number): boolean {
  const content = lines
    .slice(start)
    .join('\n')
    .replace(/\/\*\*|\*\//g, '')
    .replace(/\*/g, '')
    .replace(/@export/g, '')
    .replace(/@interface\s+\w+/g, '')
    .replace(/\s+/g, '');
  return content.length === 0;
}

/** Adds JSDoc summaries to the exported helpers in the generated models. */
export function documentTypeScriptModels(modelsDir: string): void {
  for (const file of readdirSync(modelsDir)) {
    if (!file.endsWith('.ts') || file === 'index.ts') continue;
    const path = join(modelsDir, file);
    const lines = readFileSync(path, 'utf8').split('\n');
    const out: string[] = [];
    let inInterface = false;
    for (const line of lines) {
      const fn = line.match(/^export function (\w+)/);
      const typeAlias = line.match(/^export type (\w+) =/);
      const constDecl = line.match(/^export const (\w+) =/);
      const iface = line.match(/^export interface (\w+)/);
      if (inInterface && /^    [A-Za-z_]\w*\??:/.test(line)) {
        const existing = docStartAbove(out);
        if (existing >= 0 && isEmptyDocAt(out, existing)) {
          out.splice(existing);
        }
        if (docStartAbove(out) < 0) {
          const property = line.match(/^    ([A-Za-z_]\w*)\??:/)![1];
          out.push(
            ...jsDoc(`The \`${property}\` property.`)
              .trimEnd()
              .split('\n')
              .map(line => `    ${line}`)
          );
        }
      }
      if (iface) inInterface = true;
      if (inInterface && line === '}') inInterface = false;
      if (fn && !hasDocAbove(out)) {
        const name = fn[1];
        let summary = `The \`${name}\` model helper.`;
        if (name.startsWith('instanceOf')) {
          summary = `Type guard that checks whether \`value\` matches \`${name.slice('instanceOf'.length)}\`.`;
        } else if (name.endsWith('FromJSONTyped')) {
          summary = `Decodes JSON data into \`${name.slice(0, -'FromJSONTyped'.length)}\`, optionally ignoring discriminators.`;
        } else if (name.endsWith('FromJSON')) {
          summary = `Decodes JSON data into \`${name.slice(0, -'FromJSON'.length)}\`.`;
        } else if (name.endsWith('ToJSONTyped')) {
          summary = `Encodes \`${name.slice(0, -'ToJSONTyped'.length)}\` as JSON-compatible data, optionally ignoring discriminators.`;
        } else if (name.endsWith('ToJSON')) {
          summary = `Encodes \`${name.slice(0, -'ToJSON'.length)}\` as JSON-compatible data.`;
        }
        out.push(...jsDoc(summary).trimEnd().split('\n'));
      } else if (typeAlias && !hasDocAbove(out)) {
        out.push(...jsDoc(`The \`${typeAlias[1]}\` string enum alias.`).trimEnd().split('\n'));
      } else if (constDecl && !hasDocAbove(out)) {
        out.push(...jsDoc(`The \`${constDecl[1]}\` enum values.`).trimEnd().split('\n'));
      } else if (iface && !hasDocAbove(out)) {
        out.push(...jsDoc(`The \`${iface[1]}\` model.`).trimEnd().split('\n'));
      }
      out.push(line);
    }
    let text = out.join('\n');
    if (
      path.endsWith('CubicBezierEasing.ts') &&
      !text.includes('export function CubicBezierEasing(')
    ) {
      text += `
/**
 * Creates a \`CubicBezierEasing\` from its control points and optional intensity.
 */
export function CubicBezierEasing(
    x1: number,
    y1: number,
    x2: number,
    y2: number,
    intensity?: number | null
): CubicBezierEasing {
    return { x1, y1, x2, y2, intensity: intensity ?? 2 };
}
`;
    }
    if (/[\\/]Easing\.ts$/.test(path) && !text.includes('export function Easing(')) {
      text += `
/**
 * Creates an \`Easing\` wrapper from a named easing and optional intensity.
 */
export function Easing(value: OsbEasing, intensity?: number | null): Easing {
    return { value, intensity: intensity ?? 1 };
}
`;
    }
    writeFileSync(path, text, 'utf8');
  }
}
