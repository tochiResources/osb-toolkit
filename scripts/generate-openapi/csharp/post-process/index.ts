import { existsSync, readdirSync, readFileSync, writeFileSync } from 'node:fs';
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
      schemas: Record<
        string,
        {
          properties?: Record<string, { readOnly?: boolean }>;
          allOf?: Array<{ $ref?: string; properties?: Record<string, { readOnly?: boolean }> }>;
        }
      >;
    };
  };
  const collectReadOnly = (schemaName: string, seen = new Set<string>()): string[] => {
    if (seen.has(schemaName)) return [];
    seen.add(schemaName);
    const schema = spec.components.schemas[schemaName];
    if (!schema) return [];
    const direct = Object.entries(schema.properties ?? {})
      .filter(([, property]) => property.readOnly)
      .map(([name]) => name);
    const inherited = (schema.allOf ?? []).flatMap(part => {
      if (part.properties) {
        return Object.entries(part.properties)
          .filter(([, property]) => property.readOnly)
          .map(([name]) => name);
      }
      const ref = part.$ref?.split('/').pop();
      return ref ? collectReadOnly(ref, seen) : [];
    });
    return [...new Set([...direct, ...inherited])];
  };
  for (const schemaName of Object.keys(spec.components.schemas)) {
    const readOnly = collectReadOnly(schemaName);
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

/** Adds base classes for allOf Info/State models and removes duplicated inherited members. */
export function addAllOfModelInheritance(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          allOf?: Array<{ $ref?: string; properties?: Record<string, unknown> }>;
          properties?: Record<string, unknown>;
        }
      >;
    };
  };
  const schemas = spec.components.schemas;
  const collect = (name: string, seen = new Set<string>()): string[] => {
    if (seen.has(name)) return [];
    seen.add(name);
    const schema = schemas[name];
    if (!schema) return [];
    const properties = new Set(Object.keys(schema.properties ?? {}).map(pascal));
    for (const part of schema.allOf ?? []) {
      for (const property of Object.keys(part.properties ?? {}).map(pascal))
        properties.add(property);
      const ref = part.$ref?.split('/').pop();
      if (!ref) continue;
      for (const property of collect(ref, seen)) properties.add(property);
    }
    return [...properties];
  };
  for (const [name, schema] of Object.entries(schemas)) {
    if (!/(?:Info|State)$/.test(name) || !schema.allOf) continue;
    const ref = schema.allOf.find(part => part.$ref)?.$ref;
    if (!ref) continue;
    const parent = ref.split('/').pop()!;
    const path = join(modelDir, `${name}.cs`);
    if (!existsSync(path)) continue;
    const inherited = new Set(collect(parent));
    const original = readFileSync(path, 'utf8');
    const lines = original.split(/\r?\n/);
    const out: string[] = [];
    let changed = false;
    let constructorSeen = false;
    for (let index = 0; index < lines.length; index++) {
      const line = lines[index]!;
      if (line === `    public partial class ${name} : IValidatableObject`) {
        out.push(`    public partial class ${name} : ${parent}, IValidatableObject`);
        changed = true;
        continue;
      }
      if (line === '        public virtual string ToJson()') {
        out.push('        public override string ToJson()');
        changed = true;
        continue;
      }
      const inheritedParamDoc = /^        \/\/\/ <param name="(\w+)">/.exec(line);
      if (inheritedParamDoc && inherited.has(pascal(inheritedParamDoc[1]!))) {
        changed = true;
        continue;
      }
      const ctor = line.match(new RegExp('^        public ' + name + '\\((.*)\\)$'));
      if (ctor && !constructorSeen && line.includes('= default')) {
        constructorSeen = true;
        const params = splitParams(ctor[1]!).filter(param => {
          const paramName = param.split('=')[0]!.trim().split(/\s+/).pop() ?? '';
          return !inherited.has(pascal(paramName));
        });
        if (params.length === 0) {
          // Drop a parameterless public constructor; the protected JsonConstructor remains.
          while (out.length > 0 && out[out.length - 1]!.startsWith('        ///')) out.pop();
          let cursor = index + 1;
          let depth = 0;
          let started = false;
          for (; cursor < lines.length; cursor++) {
            for (const ch of lines[cursor]!) {
              if (ch === '{') {
                depth++;
                started = true;
              } else if (ch === '}') depth--;
            }
            if (started && depth === 0) break;
          }
          index = cursor;
          changed = true;
          continue;
        }
        out.push('        public ' + name + '(' + params.join(', ') + ')');
        changed = true;
        continue;
      }
      if (
        constructorSeen &&
        /^            \/\/ to ensure "\w+" is required \(not null\)$/.test(line)
      ) {
        const requiredProperty = /^            \/\/ to ensure "(\w+)" is required/.exec(line)?.[1];
        if (requiredProperty && inherited.has(pascal(requiredProperty))) {
          let cursor = index + 1;
          let depth = 0;
          let started = false;
          for (; cursor < lines.length; cursor++) {
            for (const ch of lines[cursor]!) {
              if (ch === '{') {
                depth++;
                started = true;
              } else if (ch === '}') depth--;
            }
            if (started && depth === 0) break;
          }
          index = cursor;
          changed = true;
          continue;
        }
      }
      if (constructorSeen && /^            this\.(\w+) = \w+;$/.test(line)) {
        const property = /^            this\.(\w+) = \w+;$/.exec(line)![1]!;
        if (inherited.has(property)) {
          changed = true;
          continue;
        }
      }
      const dataMember = /^        \[DataMember\(Name = "([^"]+)"/.exec(line);
      if (dataMember) {
        const property = pascal(dataMember[1]!);
        if (inherited.has(property)) {
          // Remove the property's doc comment from the output.
          while (out.length > 0 && out[out.length - 1]!.startsWith('        ///')) {
            out.pop();
          }
          // Skip the attribute, property declaration, and attached ShouldSerialize method.
          let cursor = index + 1;
          while (cursor < lines.length && !/^        public\s/.test(lines[cursor]!)) cursor++;
          cursor++;
          if (
            cursor < lines.length &&
            lines[cursor]!.trim() === '' &&
            cursor + 1 < lines.length &&
            lines[cursor + 1]!.startsWith('        /// <summary>')
          ) {
            cursor++;
          }
          // skip a ShouldSerialize<Prop>() method if it follows
          let lookahead = cursor;
          while (
            lookahead < lines.length &&
            (lines[lookahead]!.startsWith('        ///') ||
              lines[lookahead]!.startsWith('        //'))
          )
            lookahead++;
          if (
            lookahead < lines.length &&
            lines[lookahead]!.includes(`ShouldSerialize${property}()`)
          ) {
            let braceCandidate = lookahead;
            while (braceCandidate < lines.length && !lines[braceCandidate]!.includes('{'))
              braceCandidate++;
            let depth = 0;
            for (let end = braceCandidate; end < lines.length; end++) {
              for (const ch of lines[end]!) {
                if (ch === '{') depth++;
                else if (ch === '}') depth--;
              }
              if (depth === 0 && end >= braceCandidate) {
                cursor = end + 1;
                break;
              }
            }
          }
          index = cursor - 1;
          changed = true;
          continue;
        }
      }
      out.push(line);
    }
    if (changed) writeFileSync(path, out.join('\n'), 'utf8');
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
