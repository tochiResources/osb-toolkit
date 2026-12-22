import {
  cpSync,
  existsSync,
  mkdtempSync,
  readdirSync,
  readFileSync,
  rmSync,
  statSync,
  writeFileSync,
} from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { specPath, runGenerator, targets, templateDir } from '../shared';
import {
  addCubicBezierConstructors,
  addEasingConstructors,
  addRequiredModelConstructors,
  fixJavaMathConstructors,
  emitJavaClient,
} from './post-process';

type SchemaShape = {
  allOf?: { $ref?: string; properties?: Record<string, unknown> }[];
  properties?: Record<string, unknown>;
};

/** Collects a schema's own and allOf-inherited property names. */
function collectSchemaProperties(
  schemas: Record<string, SchemaShape>,
  name: string,
  seen = new Set<string>()
): string[] {
  if (seen.has(name)) return [];
  seen.add(name);
  const schema = schemas[name];
  if (!schema) return [];
  const properties = new Set<string>();
  for (const key of Object.keys(schema.properties ?? {})) properties.add(key);
  for (const part of schema.allOf ?? []) {
    for (const key of Object.keys(part.properties ?? {})) properties.add(key);
    if (part.$ref) {
      const base = part.$ref.split('/').pop()!;
      for (const key of collectSchemaProperties(schemas, base, seen)) properties.add(key);
    }
  }
  return [...properties];
}

/** Removes a generated public method (and its attached javadoc/annotations) by name. */
function removePublicMethod(text: string, methodName: string): string {
  const needle = new RegExp(`\\bpublic\\s+[^\\n{]*\\b${methodName}\\s*\\(`);
  for (;;) {
    const match = needle.exec(text);
    if (!match) return text;
    let start = text.lastIndexOf('\n', match.index - 1) + 1;
    while (start > 0) {
      const prevEnd = start - 1;
      const prevStart = text.lastIndexOf('\n', prevEnd - 1) + 1;
      const prevLine = text.slice(prevStart, prevEnd).trim();
      if (
        prevLine.startsWith('@') ||
        prevLine.startsWith('*') ||
        prevLine.startsWith('/**') ||
        prevLine.startsWith('*/')
      ) {
        start = prevStart;
        continue;
      }
      break;
    }
    const open = text.indexOf('{', match.index + match[0].length);
    if (open < 0) return text;
    let depth = 0;
    let end = -1;
    for (let i = open; i < text.length; i++) {
      const ch = text[i];
      if (ch === '{') depth++;
      else if (ch === '}') {
        depth--;
        if (depth === 0) {
          end = i + 1;
          break;
        }
      }
    }
    if (end < 0) return text;
    while (end < text.length && text[end] === '\r') end++;
    if (text[end] === '\n') end++;
    text = text.slice(0, start) + text.slice(end);
  }
}

/** Adds a setter for a readOnly inherited field to the class that declares it. */
function ensureDeclaringSetter(
  modelDir: string,
  declaringClass: string,
  field: string,
  getterName: string
): string {
  const file = join(modelDir, `${declaringClass}.java`);
  const text = readFileSync(file, 'utf8');
  const fieldMatch = new RegExp(`private\\s+([^;=]+?)\\s+${field}\\s*(?:=[^;]+)?;`).exec(text);
  const setterName = `set${getterName.slice(3)}`;
  if (!fieldMatch || new RegExp(`\\b${setterName}\\s*\\(`).test(text)) {
    return setterName;
  }
  const type = fieldMatch[1]!.trim();
  const marker = '  @Override\n  public boolean equals(Object o) {';
  const setter = `  public void ${setterName}(${type} ${field}) {\n    this.${field} = ${field};\n  }\n\n`;
  const replaced = text.includes(marker) ? text.replace(marker, setter + marker) : text;
  if (replaced !== text) writeFileSync(file, replaced, 'utf8');
  return setterName;
}

/** Walks allOf parents to find the schema that declares a property. */
function declaringSchema(
  schemas: Record<string, SchemaShape>,
  name: string,
  jsonName: string
): string {
  const schema = schemas[name];
  if (schema && (schema.properties ?? {})[jsonName] !== undefined) return name;
  for (const part of schema?.allOf ?? []) {
    if (!part.$ref) continue;
    const base = part.$ref.split('/').pop()!;
    return declaringSchema(schemas, base, jsonName);
  }
  return name;
}

/** Removes flattened fields duplicated from an extended base model and delegates to super accessors. */
function pruneInheritedModelFields(
  modelDir: string,
  className: string,
  schemas: Record<string, SchemaShape>,
  inheritedJson: Set<string>
): void {
  const file = join(modelDir, `${className}.java`);
  const original = readFileSync(file, 'utf8');
  const lines = original.split(/\r?\n/);
  const serializedConstants = new Map<string, string>();
  for (const line of lines) {
    const match = line.match(/SERIALIZED_NAME_(\w+)\s*=\s*"([^"]+)"/);
    if (match) serializedConstants.set(match[1]!, match[2]!);
  }
  const removed: { field: string; jsonName: string; getterName: string; setterName?: string }[] =
    [];
  const noConstants = lines.filter(line => {
    const constMatch = line.match(/SERIALIZED_NAME_(\w+)\s*=\s*"([^"]+)"/);
    if (!constMatch) return true;
    return !inheritedJson.has(constMatch[2]!);
  });
  const kept: string[] = [];
  for (let index = 0; index < noConstants.length; index++) {
    const line = noConstants[index]!;
    const annotation = line.match(/@SerializedName\(SERIALIZED_NAME_(\w+)\)/);
    if (!annotation) {
      kept.push(line);
      continue;
    }
    const jsonName = serializedConstants.get(annotation[1]!);
    if (!jsonName || !inheritedJson.has(jsonName)) {
      kept.push(line);
      continue;
    }
    let fieldName: string | undefined;
    let end = index + 1;
    for (; end < noConstants.length; end++) {
      const candidate = noConstants[end]!;
      const field = candidate.match(/^\s*private\s+[^;=]+?\s+(\w+)\s*(?:=[^;]+)?;/);
      if (field) {
        fieldName = field[1];
        break;
      }
      if (!/^\s*@/.test(candidate)) break;
    }
    if (!fieldName) {
      kept.push(line);
      continue;
    }
    const getterRegex = new RegExp(
      `public\\s+[\\w<>, ?\\[\\]]+\\s+(\\w+)\\(\\)\\s*\\{\\s*return\\s+${fieldName};\\s*\\}`
    );
    const getterName =
      original.match(getterRegex)?.[1] ??
      `get${fieldName.charAt(0).toUpperCase()}${fieldName.slice(1)}`;
    const setterRegex = new RegExp(
      `public\\s+void\\s+(\\w+)\\([^)]*\\)\\s*\\{[^}]*this\\.${fieldName}\\s*=[^=]`
    );
    const setterName = original.match(setterRegex)?.[1];
    removed.push({ field: fieldName, jsonName, getterName, setterName });
    index = end;
  }
  if (removed.length === 0) return;
  let text = kept.join('\n');
  for (const { field, jsonName, getterName, setterName: foundSetter } of removed) {
    const addRegex = new RegExp(
      `public\\s+${className}\\s+(\\w+)\\([^)]*\\)\\s*\\{[^}]*this\\.${field}(?:\\.add|\\s*=\\s*new\\s+ArrayList)`
    );
    const addName = text.match(addRegex)?.[1];
    const methods = new Set<string>([
      field,
      getterName,
      ...(foundSetter ? [foundSetter] : []),
      ...(addName ? [addName] : []),
    ]);
    for (const methodName of methods) text = removePublicMethod(text, methodName);
    const declaring = declaringSchema(schemas, className, jsonName);
    const setterName = foundSetter ?? ensureDeclaringSetter(modelDir, declaring, field, getterName);
    text = text.replace(
      new RegExp(`this\\.${field}\\s*=(?!=)\\s*([^;]+);`, 'g'),
      `super.${setterName}($1);`
    );
    text = text.replace(new RegExp(`this\\.${field}\\b`, 'g'), `super.${getterName}()`);
    text = text.replace(
      new RegExp(`\\b([A-Za-z_][A-Za-z0-9_]*)\\.${field}\\b`, 'g'),
      `$1.${getterName}()`
    );
    text = text.replace(new RegExp(`return ${field};`, 'g'), `return super.${getterName}();`);
    text = text.replace(
      new RegExp(`toIndentedString\\(${field}\\)`, 'g'),
      `toIndentedString(super.${getterName}())`
    );
    text = text
      .split('\n')
      .map(line =>
        line.includes('Objects.hash(')
          ? line.replace(new RegExp(`\\b${field}\\b`, 'g'), `super.${getterName}()`)
          : line
      )
      .join('\n');
  }
  writeFileSync(file, text, 'utf8');
}
/** Adds base classes for allOf Info/State schemas and removes duplicated inherited fields. */
function addAllOfModelInheritance(modelDir: string): void {
  const spec = JSON.parse(readFileSync(specPath, 'utf8')) as {
    components: { schemas: Record<string, SchemaShape> };
  };
  for (const [name, schema] of Object.entries(spec.components.schemas)) {
    if (!/(?:Info|State)$/.test(name) || !schema.allOf) continue;
    const ref = schema.allOf.find(part => part.$ref)?.$ref;
    if (!ref) continue;
    const base = ref.split('/').pop()!;
    const file = join(modelDir, `${name}.java`);
    if (!existsSync(file)) continue;
    const text = readFileSync(file, 'utf8');
    const replaced = text.replace(
      new RegExp(`public class ${name}(?=[\\s{])`),
      `public class ${name} extends ${base}`
    );
    if (replaced !== text) writeFileSync(file, replaced, 'utf8');
    pruneInheritedModelFields(
      modelDir,
      name,
      spec.components.schemas,
      new Set(collectSchemaProperties(spec.components.schemas, base))
    );
  }
}

/** Restricts generated model adapters to their exact class so subclass adapters are not shadowed. */
function restrictModelTypeAdapters(modelDir: string): void {
  for (const entry of readdirSync(modelDir)) {
    if (!entry.endsWith('.java')) continue;
    const file = join(modelDir, entry);
    const text = readFileSync(file, 'utf8');
    const replaced = text.replace(
      /if \(!([A-Za-z0-9_]+)\.class\.isAssignableFrom\(type\.getRawType\(\)\)\)/g,
      'if (type.getRawType() != $1.class)'
    );
    if (replaced !== text) writeFileSync(file, replaced, 'utf8');
  }
}

/** Generates the Java SDK (models + one API class per tag + supporting files). */
const JAVA_MATH_MODELS = [
  'Vector2',
  'Vector3',
  'Vector4',
  'Box2',
  'Quaternion',
  'Color4',
  'Matrix4',
];

/** Annotates the temporary generation spec for the custom templates. */
function annotateJavaSpec(document: any): void {
  for (const name of JAVA_MATH_MODELS) {
    const schema = document.components?.schemas?.[name];
    if (schema) schema[`x-osbtk-java-math-${name.toLowerCase()}`] = true;
  }
  const commandValue = document.components?.schemas?.CommandValue;
  if (commandValue) commandValue['x-osbtk-java-command-factories'] = true;
}

export function generateJava(): void {
  const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-java-'));
  try {
    runGenerator({
      out,
      generator: 'java',
      templateDir: templateDir('java'),
      transformSpec: annotateJavaSpec,
      globalProperty: 'models,apis,supportingFiles',
      additionalProperties:
        'groupId=moe.tochi,artifactId=osbtk-sdk,invokerPackage=moe.tochi.osbtk,apiPackage=moe.tochi.osbtk.api,modelPackage=moe.tochi.osbtk.model,library=okhttp-gson,hideGenerationTimestamp=true,apiNameSuffix=API,removeOperationIdPrefix=true,removeOperationIdPrefixDelimiter=.',
    });

    // The hand-written `osbTK.java`/`Runtime.java`/`bridge/**` stay; the
    // generated `api`/`model` trees are replaced (stale files removed) and
    // the generated supporting files are copied over.
    const generated = join(out, 'src', 'main', 'java', 'moe', 'tochi', 'osbtk');
    const target = join(targets.java, 'moe', 'tochi', 'osbtk');
    for (const entry of readdirSync(generated)) {
      const from = join(generated, entry);
      const to = join(target, entry);
      // Replace the generated `api`/`model` trees so renamed classes never
      // leave stale files behind; copy the rest (supporting files, `auth/`)
      // over the existing tree.
      if (entry === 'api' || entry === 'model') {
        rmSync(to, { recursive: true, force: true });
        cpSync(from, to, { recursive: true });
      } else if (statSync(from).isDirectory()) {
        cpSync(from, to, { recursive: true, force: true });
      } else if (entry.endsWith('.java')) {
        cpSync(from, to, { force: true });
      }
    }
    const apiDir = join(targets.java, 'moe', 'tochi', 'osbtk', 'api');
    const ioApi = join(apiDir, 'IoAPI.java');
    if (existsSync(ioApi)) {
      const text = readFileSync(ioApi, 'utf8').replaceAll('IoAPI', 'IOAPI');
      rmSync(ioApi, { force: true });
      writeFileSync(join(apiDir, 'IOAPI.java'), text, 'utf8');
    }
    addCubicBezierConstructors(join(targets.java, 'moe', 'tochi', 'osbtk', 'model'));
    addEasingConstructors(join(targets.java, 'moe', 'tochi', 'osbtk', 'model'));
    addRequiredModelConstructors(join(targets.java, 'moe', 'tochi', 'osbtk', 'model'));
    fixJavaMathConstructors(join(targets.java, 'moe', 'tochi', 'osbtk', 'model'));
    addAllOfModelInheritance(join(targets.java, 'moe', 'tochi', 'osbtk', 'model'));
    restrictModelTypeAdapters(join(targets.java, 'moe', 'tochi', 'osbtk', 'model'));
    emitJavaClient();
    console.log(`openapi: generated Java SDK into ${targets.java}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
