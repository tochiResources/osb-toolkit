import {
    cpSync,
    mkdtempSync,
    readdirSync,
    readFileSync,
    rmSync,
    statSync,
    writeFileSync,
} from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { emitJavaClient } from '../osb_client';
import { runGenerator, targets, templateDir } from '../shared';
import { annotateAllOfInheritance, annotateOneOfDispatch } from '../spec-extensions';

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
    const schemas = document.components?.schemas ?? {};
    annotateAllOfInheritance(document);
    annotateOneOfDispatch(document);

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

    const annotate = (name: string, schema: any): void => {
        if (!schema || typeof schema !== 'object') return;
        if (JAVA_MATH_MODELS.includes(name)) {
            schema[`x-osbtk-java-math-${name.toLowerCase()}`] = true;
        }
        if (name === 'CommandValue') schema['x-osbtk-java-command-factories'] = true;
        if (name === 'CubicBezierEasing') schema['x-osbtk-java-cubic-bezier'] = true;
        if (name === 'Easing') schema['x-osbtk-java-easing'] = true;
        const flattened = flatten(schema);
        const annotated = Object.values<any>(schema.properties ?? {}).some(
            value => value?.['x-osbtk-inherited'] !== undefined
        );
        const effectiveProperties = annotated ? (schema.properties ?? {}) : flattened.properties;
        const ownReadWrite = Object.entries<any>(effectiveProperties).filter(
            ([, value]) => !value?.['x-osbtk-inherited'] && !value?.readOnly
        );
        const required = annotated ? new Set<string>(schema.required ?? []) : flattened.required;
        const requiredOwn = ownReadWrite
            .map(([property]) => property)
            .filter(property => required.has(property));
        schema['x-osbtk-java-required-ctor'] =
            requiredOwn.length > 0 &&
            !JAVA_MATH_MODELS.includes(name) &&
            name !== 'CubicBezierEasing' &&
            name !== 'Easing';
        for (const part of schema.oneOf ?? []) {
            if (part?.title) annotate(part.title, part);
        }
    };
    for (const [name, schema] of Object.entries<any>(schemas)) annotate(name, schema);
    for (const item of Object.values<any>(document.paths ?? {})) {
        for (const operation of Object.values<any>(item)) {
            if (Array.isArray(operation?.tags)) {
                operation.tags = operation.tags.map((tag: string) => (tag === 'IO' ? 'I O' : tag));
            }
        }
    }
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
            if (entry === 'api' || entry === 'model') {
                rmSync(to, { recursive: true, force: true });
                cpSync(from, to, { recursive: true });
            } else if (statSync(from).isDirectory()) {
                cpSync(from, to, { recursive: true, force: true });
            } else if (entry.endsWith('.java')) {
                cpSync(from, to, { force: true });
            }
        }
        // Keep generated requests binary-first: when the configured OkHttp client
        // carries the binary bridge, encode the typed request object straight to a
        // wire frame request body instead of serializing JSON text on the transport.
        const apiClientPath = join(target, 'ApiClient.java');
        let apiClientSource = readFileSync(apiClientPath, 'utf8');
        const importAnchor = 'import moe.tochi.osbtk.auth.Authentication;';
        if (!apiClientSource.includes('import moe.tochi.osbtk.bridge.BridgeInterceptor;')) {
            apiClientSource = apiClientSource.replace(
                importAnchor,
                [
                    'import com.google.gson.JsonElement;',
                    'import com.google.gson.JsonObject;',
                    importAnchor,
                    'import moe.tochi.osbtk.bridge.BridgeInterceptor;',
                    'import moe.tochi.osbtk.bridge.Wire;',
                ].join('\n')
            );
        }
        const oldBodyBranch = `        } else {
            reqBody = serialize(body, contentType);
        }`;
        const newBodyBranch = `        } else {
            BridgeInterceptor binaryBridge = binaryBridge();
            String operation = path.substring(path.lastIndexOf('/') + 1);
            if (binaryBridge != null && !BridgeInterceptor.isRawIoOp(operation)) {
                reqBody = buildBinaryRequestBody(operation, body);
            } else {
                reqBody = serialize(body, contentType);
            }
        }`;
        if (!apiClientSource.includes('buildBinaryRequestBody(')) {
            if (!apiClientSource.includes(oldBodyBranch)) {
                throw new Error('openapi: Java ApiClient binary request patch target not found');
            }
            apiClientSource = apiClientSource.replace(oldBodyBranch, newBodyBranch);
            const methodAnchor =
                '    protected String requestBodyToString(RequestBody requestBody) throws ApiException {';
            if (!apiClientSource.includes(methodAnchor)) {
                throw new Error('openapi: Java ApiClient method patch target not found');
            }
            const helper = `    private BridgeInterceptor binaryBridge() {
        if (httpClient == null) {
            return null;
        }
        for (Interceptor interceptor : httpClient.interceptors()) {
            if (interceptor instanceof BridgeInterceptor binary
                    && binary.supportsBinary()) {
                return binary;
            }
        }
        return null;
    }

    private RequestBody buildBinaryRequestBody(String operation, Object body) throws ApiException {
        final JsonElement tree;
        try {
            tree = JSON.getGson().toJsonTree(body);
        } catch (RuntimeException error) {
            throw new ApiException(error);
        }
        JsonObject request =
                tree != null && tree.isJsonObject() ? tree.getAsJsonObject() : new JsonObject();
        request.addProperty("op", operation);
        if (!request.has("filesystem")) {
            request.addProperty("filesystem", BridgeInterceptor.filesystemContext());
        }
        return RequestBody.create(
                Wire.encode(request), MediaType.parse("application/x-osbtk-wire"));
    }

`;
            apiClientSource = apiClientSource.replace(methodAnchor, helper + methodAnchor);
        }
        writeFileSync(apiClientPath, apiClientSource, 'utf8');
        emitJavaClient();
        console.log(`openapi: generated Java SDK into ${targets.java}`);
    } finally {
        rmSync(out, { recursive: true, force: true });
    }
}
