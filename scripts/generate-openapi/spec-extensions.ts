/**
 * Temporary-spec annotations consumed by the custom Mustache templates.
 *
 * The checked-in OpenAPI contract stays untouched; each generator receives a
 * copy enriched with `x-osbtk-*` extensions so templates can express the
 * schema-dependent relationships Mustache itself cannot compare.
 */

type Schema = Record<string, any>;
type Document = { components?: { schemas?: Record<string, Schema> } };

/** Adds the parent and inherited-property flags used by the allOf Info/State models. */
export function annotateAllOfInheritance(document: Document): void {
    const schemas = document.components?.schemas;
    if (!schemas) return;

    const flatten = (
        name: string,
        seen = new Set<string>()
    ): { properties: Record<string, Schema>; required: string[] } => {
        const schema = schemas[name];
        if (!schema || seen.has(name)) return { properties: {}, required: [] };
        seen.add(name);
        const properties: Record<string, Schema> = {};
        const required = new Set<string>();
        if (!schema.allOf) {
            for (const [key, value] of Object.entries<Schema>(schema.properties ?? {})) {
                properties[key] = value;
            }
            for (const key of schema.required ?? []) required.add(key);
            return { properties, required: [...required] };
        }
        for (const part of schema.allOf as Schema[]) {
            const ref = part.$ref?.split('/').pop() as string | undefined;
            const resolved = ref ? flatten(ref, seen) : undefined;
            if (resolved) {
                for (const [key, value] of Object.entries(resolved.properties)) {
                    properties[key] = value;
                }
                for (const key of resolved.required) required.add(key);
            }
            for (const [key, value] of Object.entries<Schema>(part.properties ?? {})) {
                properties[key] = value;
            }
            for (const key of part.required ?? []) required.add(key);
        }
        for (const [key, value] of Object.entries<Schema>(schema.properties ?? {})) {
            properties[key] = value;
        }
        for (const key of schema.required ?? []) required.add(key);
        return { properties, required: [...required] };
    };

    for (const [name, schema] of Object.entries(schemas)) {
        if (!/(?:Info|State)$/.test(name) || !schema.allOf) continue;
        const parent = schema.allOf
            .map((part: Schema) => part.$ref?.split('/').pop())
            .find((ref: string | undefined): ref is string => Boolean(ref));
        if (!parent) continue;
        const inherited = flatten(parent);
        const own = flatten(name);
        const properties: Record<string, Schema> = {};
        const markInherited = (value: Schema): Schema => ({
            ...value,
            'x-osbtk-inherited': true,
            ...Object.fromEntries(
                ['oneOf', 'anyOf', 'allOf'].flatMap(key => {
                    if (!Array.isArray(value[key])) return [];
                    return [
                        [
                            key,
                            value[key].map((part: Schema) =>
                                part?.type === 'null'
                                    ? part
                                    : { ...part, 'x-osbtk-inherited': true }
                            ),
                        ],
                    ];
                })
            ),
        });
        for (const [key, value] of Object.entries(inherited.properties)) {
            properties[key] = markInherited(value);
        }
        for (const [key, value] of Object.entries(own.properties)) {
            if (!(key in inherited.properties)) properties[key] = value;
        }
        const required = [...new Set([...inherited.required, ...own.required])];
        const parentFile = parent
            .replace(/([a-z0-9])([A-Z])/g, '$1_$2')
            .replace(/([A-Z])([A-Z][a-z])/g, '$1_$2')
            .toLowerCase();
        schemas[name] = {
            description: schema.description,
            type: 'object',
            properties,
            ...(required.length > 0 ? { required } : {}),
            'x-osbtk-parent': parent,
            'x-osbtk-parent-file': parentFile,
        };
    }
}

/** The required property every branch fixes to its own single value (`kind`, `mode`), if any. */
function oneOfTag(
    branches: any[]
): { property: string; branches: { tag: string; model: string }[] } | null {
    const fixed = (branch: any, property: string): string | undefined => {
        const definition = branch?.properties?.[property];
        const values =
            definition?.enum ?? (definition?.const !== undefined ? [definition.const] : []);
        return (branch?.required ?? []).includes(property) && values.length === 1
            ? String(values[0])
            : undefined;
    };
    for (const property of Object.keys(branches[0]?.properties ?? {})) {
        const tags = branches.map(branch => fixed(branch, property));
        if (tags.every(tag => tag !== undefined) && new Set(tags).size === tags.length) {
            return {
                property,
                branches: branches.map((branch, index) => ({
                    tag: tags[index]!,
                    model: branch.title,
                })),
            };
        }
    }
    return null;
}

/** Branches that are each an object with exactly one required, distinct property (`{ "additive": true }`). */
function oneOfKeys(branches: any[]): { key: string; model: string }[] | null {
    const keys = branches.map(branch => {
        const properties = Object.keys(branch?.properties ?? {});
        return properties.length === 1 && (branch.required ?? []).includes(properties[0])
            ? properties[0]
            : undefined;
    });
    if (keys.some(key => key === undefined) || new Set(keys).size !== keys.length) return null;
    return branches.map((branch, index) => ({ key: keys[index]!, model: branch.title }));
}

/**
 * Marks `oneOf` schemas whose branch can be read off the JSON: `x-osbtk-oneof-tag`
 * (a property every branch fixes to its own value, e.g. `kind`) or
 * `x-osbtk-oneof-keyed` (each branch is an object with one distinct key). The
 * templates dispatch on it instead of the generators' default of decoding every
 * branch in turn (C# and Java throw for each miss: about 0.5 ms per value).
 */
export function annotateOneOfDispatch(document: Document): void {
    for (const schema of Object.values<any>(document.components?.schemas ?? {})) {
        const branches: any[] = schema?.oneOf ?? [];
        if (
            branches.length < 2 ||
            branches.some(branch => !branch?.title || branch.type !== 'object')
        ) {
            continue;
        }
        const tag = oneOfTag(branches);
        if (tag) {
            schema['x-osbtk-oneof-tag'] = tag;
            continue;
        }
        const keys = oneOfKeys(branches);
        if (keys) schema['x-osbtk-oneof-keyed'] = keys;
    }
}
