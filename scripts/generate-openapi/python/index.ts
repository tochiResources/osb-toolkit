import { cpSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { restructurePythonGenerated } from '../post-process/structure';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance } from '../spec-extensions';
import {
  addRequiredModelConstructors,
  coerceChildUnionFields,
  dedupeModelImports,
  defaultReadOnlyFields,
  emitPythonClient,
} from './post-process';

const PY_MATH_MODELS: Record<string, string> = {
  Vector2: 'x-osbtk-py-vector2',
  Vector3: 'x-osbtk-py-vector3',
  Vector4: 'x-osbtk-py-vector4',
  Box2: 'x-osbtk-py-box2',
  Quaternion: 'x-osbtk-py-quaternion',
  Color4: 'x-osbtk-py-color4',
  Matrix4: 'x-osbtk-py-matrix4',
};

/** Annotates the temporary generation spec for the custom templates. */
function annotatePythonSpec(document: any): void {
  annotateAllOfInheritance(document);
  for (const [name, schema] of Object.entries<any>(document.components?.schemas ?? {})) {
    if (!schema || typeof schema !== 'object') continue;
    const math = PY_MATH_MODELS[name];
    if (math) {
      schema[math] = true;
      if (name !== 'Box2') schema['x-osbtk-py-uses-math'] = true;
    }
    if (name === 'CubicBezierEasing') schema['x-osbtk-py-cubic-bezier'] = true;
    if (name === 'Easing') schema['x-osbtk-py-easing'] = true;
  }
}

/** Generates the Python SDK (models + `*_api` modules + supporting files). */
export function generatePython(): void {
  const out = mkdtempSync(join(tmpdir(), 'osbtk-ogen-py-'));
  try {
    runGenerator({
      out,
      generator: 'python',
      templateDir: templateDir('python'),
      transformSpec: annotatePythonSpec,
      globalProperty: 'models,apis,supportingFiles',
      additionalProperties:
        'packageName=osbtk,projectName=osbtk-sdk,library=urllib3,hideGenerationTimestamp=true,apiNameSuffix=API,removeOperationIdPrefix=true,removeOperationIdPrefixDelimiter=.',
    });

    // The hand-written `__init__.py` and `_native.py`/`bridge.py` stay; only
    // the generated modules are refreshed.
    const source = join(out, 'osbtk');
    for (const part of ['api', 'models']) {
      rmSync(join(targets.python, part), { recursive: true, force: true });
      cpSync(join(source, part), join(targets.python, part), { recursive: true });
    }
    for (const file of [
      'api_client.py',
      'api_response.py',
      'configuration.py',
      'exceptions.py',
      'rest.py',
      'py.typed',
    ]) {
      cpSync(join(source, file), join(targets.python, file));
    }
    coerceChildUnionFields(join(targets.python, 'models'));
    defaultReadOnlyFields(join(targets.python, 'models'));
    addRequiredModelConstructors(join(targets.python, 'models'));
    dedupeModelImports(join(targets.python, 'models'));
    restructurePythonGenerated(targets.python);
    emitPythonClient();
    console.log(`openapi: generated Python SDK into ${targets.python}`);
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}
