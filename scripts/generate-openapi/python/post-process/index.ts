import { existsSync, readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { emitPythonClient } from '../../osb_client';

import { specPath } from '../../shared';

/** Allows request models to accept raw branch models for oneOf child fields. */
export function coerceChildUnionFields(modelsDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          required?: string[];
          properties?: Record<string, any>;
          oneOf?: any[];
        }
      >;
    };
  };
  const snake = (name: string) =>
    name
      .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
      .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
      .toLowerCase();
  const refName = (schema: any): string | undefined => schema?.$ref?.split('/').pop();
  const unionBranches = (ref: string): string[] =>
    (spec.components.schemas[ref]?.oneOf ?? [])
      .map((part: any) => refName(part))
      .filter((name: string | undefined): name is string => Boolean(name));
  for (const [schemaName, schema] of Object.entries(spec.components.schemas)) {
    if (!schemaName.endsWith('Request')) continue;
    const unions: { field: string; union: string; branches: string[]; list: boolean }[] = [];
    for (const [property, definition] of Object.entries(schema.properties ?? {})) {
      const inner = definition?.oneOf?.find((part: any) => part.type !== 'null') ?? definition;
      let ref = refName(inner);
      let list = false;
      if (
        !ref &&
        (Array.isArray(inner?.type) ? inner.type.includes('array') : inner?.type === 'array')
      ) {
        ref = refName(inner.items);
        list = true;
      }
      if (!ref) continue;
      const branches = unionBranches(ref);
      if (branches.length === 0) continue;
      unions.push({ field: snake(property), union: ref, branches, list });
    }
    if (unions.length === 0) continue;
    const path = join(modelsDir, `${snake(schemaName)}.py`);
    let text: string;
    try {
      text = readFileSync(path, 'utf8');
    } catch {
      continue;
    }
    if (text.includes('coerce_child_union')) continue;
    for (const union of unions) {
      const needed = [union.union, ...union.branches];
      for (const type of needed) {
        const importLine = `from osbtk.models.${snake(type)} import ${type}`;
        if (!text.includes(importLine)) {
          text = `${text.replace(/\nclass /, `\n${importLine}\nclass `)}`;
        }
      }
    }
    if (/from pydantic import ([^\r\n]+)/.test(text)) {
      text = text.replace(/from pydantic import ([^\r\n]+)/, (match, imports) =>
        /\bfield_validator\b/.test(imports)
          ? match
          : `from pydantic import ${imports}, field_validator`
      );
    }
    const validators = unions
      .map(union => {
        if (union.list) {
          return `    @field_validator(${JSON.stringify(union.field)}, mode='before')
    @classmethod
    def _coerce_child_union_${union.field}(cls, value):
        if value is None:
            return value
        return [
            item
            if isinstance(item, ${union.union}) or not isinstance(item, (${union.branches.join(', ')}))
            else ${union.union}(item)
            for item in value
        ]
`;
        }
        return `    @field_validator(${JSON.stringify(union.field)}, mode='before')
    @classmethod
    def _coerce_child_union_${union.field}(cls, value):
        if value is None or isinstance(value, ${union.union}):
            return value
        if isinstance(value, (${union.branches.join(', ')})):
            return ${union.union}(value)
        return value
`;
      })
      .join('\n');
    const marker = /^    def (?:__init__|to_str)\(/m;
    if (!marker.test(text)) continue;
    text = text.replace(marker, `${validators}\n$&`);
    writeFileSync(path, text, 'utf8');
  }
}

function snake(name: string): string {
  return name
    .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
    .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
    .toLowerCase();
}

/** Gives read-only fields a default so request models can be constructed without them. */
export function defaultReadOnlyFields(modelsDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        {
          properties?: Record<string, { readOnly?: boolean; default?: unknown }>;
        }
      >;
    };
  };
  for (const file of readdirSync(modelsDir).filter(file => file.endsWith('.py'))) {
    const path = join(modelsDir, file);
    let text = readFileSync(path, 'utf8');
    const classMatch = /^class (\w+)\(BaseModel\):/m.exec(text);
    if (!classMatch) continue;
    const properties = spec.components.schemas[classMatch[1]!]?.properties ?? {};
    let changed = false;
    for (const [property, definition] of Object.entries(properties)) {
      if (!definition.readOnly) continue;
      const field = snake(property);
      const fallback =
        definition.default === undefined
          ? 'None'
          : typeof definition.default === 'string'
            ? JSON.stringify(definition.default)
            : String(definition.default);
      const pattern = new RegExp(`^(    ${field}: .+? = Field\\()(.+)(\\)\\s*)$`, 'm');
      const next = text.replace(pattern, (match, head, args, tail) =>
        args.includes('default=') ? match : `${head}default=${fallback}, ${args}${tail}`
      );
      if (next !== text) {
        text = next;
        changed = true;
      }
    }
    if (changed) writeFileSync(path, text, 'utf8');
  }
}

/** Removes duplicate model imports left by explicit allOf parent imports. */
export function dedupeModelImports(modelsDir: string): void {
  for (const file of readdirSync(modelsDir).filter(file => file.endsWith('.py'))) {
    const path = join(modelsDir, file);
    const text = readFileSync(path, 'utf8');
    const seen = new Set<string>();
    const lines = text.split('\n');
    const output: string[] = [];
    let changed = false;
    for (const line of lines) {
      if (line.startsWith('from ') && line.includes(' import ')) {
        if (seen.has(line)) {
          changed = true;
          continue;
        }
        seen.add(line);
      }
      output.push(line);
    }
    if (changed) writeFileSync(path, output.join('\n'), 'utf8');
  }
}

/** Adds positional required-field constructors to generated Python pydantic models. */
export function addRequiredModelConstructors(modelsDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: {
      schemas: Record<
        string,
        { required?: string[]; properties?: Record<string, { readOnly?: boolean }> }
      >;
    };
  };
  for (const file of readdirSync(modelsDir).filter(file => file.endsWith('.py'))) {
    let text = readFileSync(join(modelsDir, file), 'utf8');
    const classMatch = /^class (\w+)\(BaseModel\):/m.exec(text);
    if (!classMatch) continue;
    const name = classMatch[1]!;
    const schema = spec.components.schemas[name];
    const required = [...(schema?.required ?? [])]
      .filter(property => !schema?.properties?.[property]?.readOnly)
      .sort();
    if (required.length === 0 || text.includes('    def __init__(')) continue;
    const fields = new Map<string, { name: string; type: string }>();
    for (const match of text.matchAll(/^    ([A-Za-z_]\w*): (.+?) = Field\((.+)\)\s*$/gm)) {
      const [, fieldName, fieldType, fieldArgs] = match;
      const entry = { name: fieldName!, type: fieldType!.trim() };
      fields.set(fieldName!, entry);
      const alias = /alias=["']([^"']+)["']/.exec(fieldArgs!);
      if (alias) fields.set(alias[1]!, entry);
    }
    if (required.some(property => !fields.has(property))) continue;
    const selected = required.map(property => fields.get(property)!);
    const parameters = selected
      .map(field => `        ${field.name}: ${field.type} = _MODEL_FIELD_UNSET,`)
      .join('\n');
    const updates = selected
      .map(
        field =>
          `        if ${field.name} is not _MODEL_FIELD_UNSET:\n            data[${JSON.stringify(field.name)}] = ${field.name}`
      )
      .join('\n');
    const constructor = [
      '    def __init__(',
      '        self,',
      parameters,
      '        **data: Any,',
      '    ) -> None:',
      '        """Initializes the model with its required fields populated."""',
      updates,
      '        super().__init__(**data)',
      '',
      '',
    ].join('\n');
    const marker = '    def to_str(self) -> str:';
    const classMarker = `class ${name}(BaseModel):`;
    if (!text.includes(marker) || !text.includes(classMarker)) continue;
    text = text.replace(marker, constructor + marker);
    text = text.replace(classMarker, '_MODEL_FIELD_UNSET: Any = object()\n\n\n' + classMarker);
    writeFileSync(join(modelsDir, file), text, 'utf8');
  }
}

