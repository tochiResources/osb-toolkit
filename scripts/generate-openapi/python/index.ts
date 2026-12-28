import { cpSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { modelSegments } from '../layout';
import { emitPythonClient } from '../osb_client';
import { placementPython } from '../placement';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance } from '../spec-extensions';

const PY_MATH_MODELS: Record<string, string> = {
    Vector2: 'x-osbtk-py-vector2',
    Vector3: 'x-osbtk-py-vector3',
    Vector4: 'x-osbtk-py-vector4',
    Box2: 'x-osbtk-py-box2',
    Quaternion: 'x-osbtk-py-quaternion',
    Color4: 'x-osbtk-py-color4',
    Matrix4: 'x-osbtk-py-matrix4',
};

function snake(name: string): string {
    return name
        .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
        .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
        .toLowerCase();
}

function pythonType(schema: any): string {
    if (!schema || typeof schema !== 'object') return 'Any';
    const ref = schema.$ref?.split('/').pop();
    if (ref) return ref;
    const part = schema.oneOf?.find((item: any) => item?.type !== 'null') ?? schema;
    if (part !== schema) return pythonType(part);
    const types = Array.isArray(part.type)
        ? part.type.filter((t: string) => t !== 'null')
        : [part.type];
    if (types.includes('array')) return `List[${pythonType(part.items ?? {})}]`;
    if (part.type === 'object' || part.additionalProperties) {
        return part.additionalProperties
            ? `Dict[str, ${pythonType(part.additionalProperties)}]`
            : 'Dict[str, Any]';
    }
    switch (types[0]) {
        case 'integer':
            return 'int';
        case 'number':
            return 'float';
        case 'boolean':
            return 'bool';
        case 'string':
            return 'str';
        default:
            return 'Any';
    }
}

/** Annotates the temporary generation spec for the custom templates. */
function annotatePythonSpec(document: any): void {
    annotateAllOfInheritance(document);
    const schemas = document.components?.schemas ?? {};

    const flatten = (
        schema: any,
        seen = new Set<string>()
    ): { properties: Record<string, any>; required: Set<string> } => {
        const properties: Record<string, any> = {};
        const required = new Set<string>();
        if (!schema || typeof schema !== 'object') return { properties, required };
        for (const part of schema.allOf ?? []) {
            const ref = part?.$ref?.split('/').pop();
            if (ref) {
                if (seen.has(ref)) continue;
                seen.add(ref);
                const inherited = flatten(schemas[ref], seen);
                Object.assign(properties, inherited.properties);
                for (const key of inherited.required) required.add(key);
            }
            for (const [key, value] of Object.entries<any>(part?.properties ?? {})) {
                properties[key] = value;
            }
            for (const key of part?.required ?? []) required.add(key);
        }
        for (const [key, value] of Object.entries<any>(schema.properties ?? {})) {
            properties[key] = value;
        }
        for (const key of schema.required ?? []) required.add(key);
        return { properties, required };
    };

    const stripRequiredReadOnly = (schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        if (Array.isArray(schema.required)) {
            const properties = schema.properties ?? {};
            schema.required = schema.required.filter(
                (property: string) => !properties[property]?.readOnly
            );
        }
        for (const part of schema.allOf ?? []) stripRequiredReadOnly(part);
        for (const part of schema.oneOf ?? []) stripRequiredReadOnly(part);
        for (const part of schema.anyOf ?? []) stripRequiredReadOnly(part);
        for (const definition of Object.values<any>(schema.properties ?? {})) {
            stripRequiredReadOnly(definition);
        }
        for (const definition of Object.values<any>(schema.items ?? {})) {
            if (definition && typeof definition === 'object') stripRequiredReadOnly(definition);
        }
    };
    stripRequiredReadOnly(document);
    for (const schema of Object.values<any>(schemas)) stripRequiredReadOnly(schema);

    const collectRefs = (schema: any, refs: Set<string>): void => {
        if (!schema || typeof schema !== 'object') return;
        const ref = schema.$ref?.split('/').pop();
        if (ref) refs.add(ref);
        for (const key of ['properties', 'items', 'additionalProperties']) {
            const value = schema[key];
            if (!value || typeof value !== 'object') continue;
            if (key === 'properties' || key === 'additionalProperties') {
                if (Array.isArray(value)) value.forEach((part: any) => collectRefs(part, refs));
                else if (key === 'properties')
                    Object.values(value).forEach(part => collectRefs(part, refs));
                else collectRefs(value, refs);
            } else {
                if (Array.isArray(value)) value.forEach((part: any) => collectRefs(part, refs));
                else collectRefs(value, refs);
            }
        }
        for (const key of ['allOf', 'oneOf', 'anyOf']) {
            for (const part of schema[key] ?? []) {
                if (part?.title && !part.$ref) refs.add(part.title);
                collectRefs(part, refs);
            }
        }
    };

    // A `oneOf` whose object branches are told apart by a tag (`kind:
    // "scalar"`) or by a key only one branch has (`{"additive": 1}`) gets a
    // direct dispatch, so decoding a value runs one branch's validator instead
    // of trying every branch through a JSON round trip.
    const branchObject = (part: any): { model: string; schema: any } | undefined => {
        const ref = part?.$ref?.split('/').pop();
        const schema = ref ? schemas[ref] : part;
        const model = ref ?? part?.title;
        if (!model || !schema || schema.oneOf || schema.enum) return undefined;
        const types = Array.isArray(schema.type) ? schema.type : [schema.type];
        if (!types.includes('object') && !schema.properties && !schema.allOf) return undefined;
        return { model, schema };
    };
    const annotateOneOfDispatch = (schema: any): void => {
        const all: any[] = schema?.oneOf ?? [];
        if (all.length < 2) return;
        // At most one branch may be a string enum (a named easing next to curve
        // objects): a string value goes straight to it.
        const stringBranches = all.filter(part => {
            const ref = part?.$ref?.split('/').pop();
            const target = ref ? schemas[ref] : part;
            return ref && target?.type === 'string' && Array.isArray(target?.enum);
        });
        if (stringBranches.length > 1) return;
        const parts = all.filter(part => !stringBranches.includes(part));
        if (parts.length === 0) return;
        const branches = parts.map(branchObject);
        if (branches.some(branch => !branch)) return;
        const stringModel = stringBranches[0]?.$ref?.split('/').pop();
        const flat = branches.map(branch => ({ model: branch!.model, ...flatten(branch!.schema) }));
        const shared = Object.keys(flat[0].properties).filter(key =>
            flat.every(branch => branch.properties[key])
        );
        for (const key of shared.sort()) {
            const values = flat.map(branch => branch.properties[key]?.enum);
            if (!values.every(value => Array.isArray(value) && value.length === 1)) continue;
            if (!flat.every(branch => branch.required.has(key))) continue;
            if (new Set(values.map(value => String(value[0]))).size !== flat.length) continue;
            schema['x-osbtk-py-dispatch'] = true;
            if (stringModel) schema['x-osbtk-py-string-tag'] = stringModel;
            schema['x-osbtk-py-tags'] = flat.map((branch, index) => ({
                property: key,
                value: String(values[index][0]),
                model: branch.model,
            }));
            return;
        }
        const keys = flat.map(branch =>
            [...branch.required].find(key =>
                flat.every(other => other === branch || !other.properties[key])
            )
        );
        if (keys.every(key => key !== undefined)) {
            schema['x-osbtk-py-dispatch'] = true;
            if (stringModel) schema['x-osbtk-py-string-tag'] = stringModel;
            schema['x-osbtk-py-key-tags'] = flat.map((branch, index) => ({
                key: keys[index],
                model: branch.model,
            }));
        }
    };

    const refsByModel = new Map<string, Set<string>>();
    const schemaByName = new Map<string, any>();
    const annotate = (name: string, schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        schemaByName.set(name, schema);
        const math = PY_MATH_MODELS[name];
        if (math) {
            schema[math] = true;
            if (name !== 'Box2') schema['x-osbtk-py-uses-math'] = true;
        }
        if (name === 'CubicBezierEasing') schema['x-osbtk-py-cubic-bezier'] = true;
        if (name === 'Easing') schema['x-osbtk-py-easing'] = true;

        const flattened = flatten(schema);
        const annotated = Object.values<any>(schema.properties ?? {}).some(
            value => value?.['x-osbtk-inherited'] !== undefined
        );
        const effectiveProperties: Record<string, any> = annotated
            ? (schema.properties ?? {})
            : flattened.properties;
        const required = annotated ? new Set<string>(schema.required ?? []) : flattened.required;
        for (const [property, definition] of Object.entries<any>(effectiveProperties)) {
            if (!definition || typeof definition !== 'object') continue;
            definition['x-osbtk-py-ctor-type'] = definition['x-osbtk-bytes']
                ? 'bytes'
                : pythonType(definition);
        }
        const requiredOwn = Object.entries<any>(effectiveProperties).filter(
            ([property, definition]) =>
                !definition?.['x-osbtk-inherited'] &&
                !definition?.readOnly &&
                required.has(property)
        );
        schema['x-osbtk-py-required-ctor'] =
            requiredOwn.length > 0 &&
            !PY_MATH_MODELS[name] &&
            name !== 'CubicBezierEasing' &&
            name !== 'Easing';

        const refs = new Set<string>();
        collectRefs(schema, refs);
        for (const definition of Object.values<any>(effectiveProperties)) {
            collectRefs(definition, refs);
        }
        if (schema['x-osbtk-parent']) refs.add(schema['x-osbtk-parent']);
        delete refs[name];

        if (name.endsWith('Request')) {
            const unions: any[] = [];
            for (const [property, definition] of Object.entries<any>(effectiveProperties)) {
                if (!definition || typeof definition !== 'object') continue;
                const inner =
                    definition.oneOf?.find((part: any) => part?.type !== 'null') ?? definition;
                let ref = inner?.$ref?.split('/').pop();
                let list = false;
                if (!ref) {
                    const types = Array.isArray(inner?.type) ? inner.type : [inner?.type];
                    if (types.includes('array')) {
                        ref = inner?.items?.$ref?.split('/').pop();
                        list = true;
                    }
                }
                if (!ref) continue;
                const branches = (schemas[ref]?.oneOf ?? [])
                    .map((part: any) => part?.$ref?.split('/').pop())
                    .filter((branch: string | undefined): branch is string => Boolean(branch));
                if (branches.length === 0) continue;
                unions.push({ field: snake(property), union: ref, branches, list, scalar: !list });
                refs.add(ref);
                for (const branch of branches) refs.add(branch);
            }
            if (unions.length > 0) schema['x-osbtk-py-child-unions'] = unions;
        }

        annotateOneOfDispatch(schema);

        refsByModel.set(name, new Set([...refs].filter(ref => ref !== name)));

        for (const part of schema.oneOf ?? []) {
            if (part?.title && !part.$ref) annotate(part.title, part);
        }
    };
    for (const [name, schema] of Object.entries<any>(schemas)) annotate(name, schema);

    const closure = new Map<string, Set<string>>();
    for (const name of refsByModel.keys()) closure.set(name, new Set());
    let changed = true;
    while (changed) {
        changed = false;
        for (const [name, refs] of refsByModel) {
            const cur = closure.get(name)!;
            for (const ref of refs) {
                if (
                    cur.has(ref) &&
                    (!closure.get(ref) || [...closure.get(ref)!].every(r => cur.has(r)))
                )
                    continue;
                if (!cur.has(ref)) {
                    cur.add(ref);
                    changed = true;
                }
                for (const reachable of closure.get(ref) ?? []) {
                    if (!cur.has(reachable)) {
                        cur.add(reachable);
                        changed = true;
                    }
                }
            }
        }
    }
    for (const [name, refs] of refsByModel) {
        const lines = (ref: string) => {
            const segments = modelSegments(ref).slice(1);
            return `from osbtk.models.${segments.join('.')}.${snake(ref)} import ${ref}`;
        };
        const postponed = new Set<string>();
        for (const ref of refs) {
            if (closure.get(ref)?.has(name)) postponed.add(ref);
        }
        const sorted = [...refs].sort((a, b) => a.localeCompare(b));
        const schema = schemaByName.get(name);
        if (schema) {
            schema['x-osbtk-py-imports'] = sorted.filter(ref => !postponed.has(ref)).map(lines);
            schema['x-osbtk-py-postponed-imports'] = sorted
                .filter(ref => postponed.has(ref))
                .map(lines);
        }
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
        // Keep the generated ApiClient payload-aware so the bridge can pass typed
        // values (including raw bytes) without JSON stringify/parse on the transport.
        const apiClientPath = join(targets.python, 'api_client.py');
        let apiClientSource = readFileSync(apiClientPath, 'utf8');
        const oldDeserialize = `        # deserialize response data
        response_text = None
        return_data = None
        try:
            if response_type in ("bytearray", "bytes"):
                return_data = response_data.data
            elif response_type == "file":
                return_data = self.__deserialize_file(response_data)
            elif response_type is not None:`;
        const newDeserialize = `        # deserialize response data
        response_text = None
        return_data = None
        bridge_response = getattr(response_data, "response", None)
        has_payload = bool(getattr(bridge_response, "has_payload", False))
        payload = getattr(bridge_response, "payload", None)
        success = 200 <= response_data.status <= 299
        try:
            if has_payload and not success:
                response_text = json.dumps(payload)
            elif has_payload and response_type not in (None, "bytearray", "bytes", "file"):
                return_data = self.__deserialize(payload, response_type)
            elif response_type in ("bytearray", "bytes"):
                return_data = response_data.data
            elif response_type == "file":
                return_data = self.__deserialize_file(response_data)
            elif response_type is not None:`;
        if (!apiClientSource.includes(oldDeserialize)) {
            throw new Error('openapi: Python ApiClient payload patch target not found');
        }
        apiClientSource = apiClientSource.replace(oldDeserialize, newDeserialize);
        const oldBodySerialize = `        # body
        if body:
            body = self.sanitize_for_serialization(body)`;
        const newBodySerialize = `        # body
        if body and getattr(self.rest_client, "_value_bridge", None) is None:
            body = self.sanitize_for_serialization(body)`;
        if (!apiClientSource.includes(oldBodySerialize)) {
            throw new Error('openapi: Python ApiClient typed body patch target not found');
        }
        writeFileSync(
            apiClientPath,
            apiClientSource.replace(oldBodySerialize, newBodySerialize),
            'utf8'
        );
        placementPython(targets.python);
        emitPythonClient();
        console.log(`openapi: generated Python SDK into ${targets.python}`);
    } finally {
        rmSync(out, { recursive: true, force: true });
    }
}
