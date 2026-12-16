import { readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

export { protectTransport as protectPythonTransport } from './accessors';
export { emitPythonClient } from '../../osb_client';

import { specPath } from '../../shared';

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
