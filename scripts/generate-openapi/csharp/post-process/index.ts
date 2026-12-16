import { readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectCSharpTransport } from './accessors';
export { emitCSharpClient } from '../../osb_client';
export { extendCSharpErrors } from './errors';

import { specPath } from '../../shared';

function pascal(name: string): string {
  return name.charAt(0).toUpperCase() + name.slice(1);
}

function splitParams(text: string): string[] {
  const parts: string[] = [];
  let depth = 0;
  let start = 0;
  for (let index = 0; index < text.length; index++) {
    const char = text[index];
    if (char === '<' || char === '(' || char === '[') depth++;
    if (char === '>' || char === ')' || char === ']') depth--;
    if (char === ',' && depth === 0) {
      parts.push(text.slice(start, index).trim());
      start = index + 1;
    }
  }
  const tail = text.slice(start).trim();
  if (tail) parts.push(tail);
  return parts;
}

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

/** Relaxes read-only required fields so responses without them use their default. */
export function relaxCSharpReadOnlyFields(modelDir: string): void {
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
    const path = join(modelDir, `${schemaName}.cs`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    for (const property of readOnly) {
      text = text.replace(
        new RegExp(
          `\\[DataMember\\(Name = "${property}", IsRequired = true, EmitDefaultValue = true\\)\\]`
        ),
        `[DataMember(Name = "${property}", EmitDefaultValue = true)]`
      );
    }
    writeFileSync(path, text, 'utf8');
  }
}

/** Adds implicit conversions so the oneOf child wrappers accept their branch models directly. */
export function addChildUnionImplicitConversions(modelDir: string): void {
  const unions: Record<string, string[]> = {
    Node2dChild: ['StoryboardSprite', 'StoryboardLayer', 'Node2d'],
    Node3dChild: ['StoryboardSprite', 'StoryboardLayer', 'Node3d'],
  };
  for (const [union, branches] of Object.entries(unions)) {
    const path = join(modelDir, `${union}.cs`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    if (text.includes(`implicit operator ${union}(`)) continue;
    const marker =
      '        /// <summary>\n        /// Returns the string presentation of the object';
    if (!text.includes(marker)) continue;
    const operators = branches
      .map(
        branch =>
          `        /// <summary>\n        /// Converts a <see cref="${branch}" /> to a <see cref="${union}" />.\n        /// </summary>\n` +
          `        public static implicit operator ${union}(${branch} value) => new ${union}(value);\n`
      )
      .join('\n');
    text = text.replace(marker, `${operators}\n${marker}`);
    writeFileSync(path, text, 'utf8');
  }
}

/** Adds required-field positional constructor overloads to generated C# model classes. */
export function addRequiredModelConstructors(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        { required?: string[]; properties?: Record<string, { readOnly?: boolean }> }
      >;
    };
  };
  for (const file of readdirSync(modelDir).filter(file => file.endsWith('.cs'))) {
    const name = file.slice(0, -3);
    const schema = spec.components.schemas[name];
    const required = [...(schema?.required ?? [])]
      .filter(property => !schema?.properties?.[property]?.readOnly)
      .sort();
    if (required.length === 0) continue;
    const path = join(modelDir, file);
    const lines = readFileSync(path, 'utf8').split('\n');
    const types = new Map<string, string>();
    for (const line of lines) {
      const match = /^\s*public\s+(.+?)\s+([A-Z]\w*)\s*\{\s*get;\s*set;\s*\}\s*$/.exec(line);
      if (match) types.set(match[2]!, match[1]!.trim());
    }
    const properties = required.map(pascal);
    if (properties.some(property => !types.has(property))) continue;
    const signatureIndex = lines.findIndex(
      line => line.startsWith(`        public ${name}(`) && line.includes('= default')
    );
    if (signatureIndex < 0) continue;
    const signature = lines[signatureIndex]!;
    const open = signature.indexOf('(');
    const close = signature.lastIndexOf(')');
    const params = splitParams(signature.slice(open + 1, close));
    // Keep constructors that already expose positional required parameters.
    if (params.some(param => !param.includes('= default'))) continue;
    const existingTypes = params.map(param =>
      param
        .split('=')[0]!
        .trim()
        .replace(/\s+\w+$/, '')
    );
    const requiredTypes = properties.map(property => types.get(property)!);
    if (
      existingTypes.length === requiredTypes.length &&
      existingTypes.every((type, index) => type === requiredTypes[index])
    ) {
      continue;
    }
    let endIndex = signatureIndex;
    for (let index = signatureIndex; index < lines.length; index++) {
      if (lines[index] === '        }') {
        endIndex = index;
        break;
      }
    }
    const parameters = properties.map(property => `${types.get(property)!} ${property}`).join(', ');
    const assignments = properties.map(property => `            this.${property} = ${property};`);
    const block = [
      '',
      '        /// <summary>',
      `        /// Initializes a new instance of ${name} with its required fields.`,
      '        /// </summary>',
      ...properties.map(
        property => `        /// <param name="${property}">The ${property} value.</param>`
      ),
      `        public ${name}(${parameters})`,
      '        {',
      ...assignments,
      '        }',
    ];
    lines.splice(endIndex + 1, 0, ...block);
    writeFileSync(path, lines.join('\n'), 'utf8');
  }
}
