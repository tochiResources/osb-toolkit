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
