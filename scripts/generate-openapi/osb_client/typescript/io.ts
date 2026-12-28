import type { Operation, OptionModel, OptionProperty, OverloadSet, ResultInfo } from '../shared';

export interface IoTypeScriptDeps {
    tsDoc: (
        tag: string,
        op: Operation,
        option: OptionModel | undefined,
        params: { name: string; description: string }[],
        indent?: string
    ) => string;
    tsResultType: (
        tag: string,
        op: Operation,
        clientType?: (name: string) => string,
        modelType?: (type: string) => string
    ) => string;
    tsPropertyTypeFor: (
        option: OptionModel,
        property: OptionProperty,
        modelType?: (type: string) => string
    ) => string;
    tsGuardName: (option: OptionModel) => string;
    tsParamName: (name: string) => string;
    orderedProperties: (option: OptionModel) => OptionProperty[];
    overloadSets: (op: Operation, option: OptionModel) => OverloadSet[];
    restParamName: (set: OverloadSet) => string;
    parameterDescription: (property: OptionProperty) => string;
    optionsDescription: (option: OptionModel) => string;
    osbClientResultInfo: (tag: string, op: Operation) => ResultInfo;
}

/** Builds the typed Node-style async and `*Sync` methods for the generated `IO` client. */
export function createIoTypeScript(deps: IoTypeScriptDeps) {
    const {
        tsDoc,
        tsResultType,
        tsPropertyTypeFor,
        tsGuardName,
        tsParamName,
        orderedProperties,
        overloadSets,
        restParamName,
        parameterDescription,
        optionsDescription,
        osbClientResultInfo,
    } = deps;

    const tsIoCustomBaseOps = new Set([
        'read',
        'readBuffer',
        'readBlob',
        'write',
        'writeBuffer',
        'writeBlob',
        'append',
        'appendBuffer',
        'appendBlob',
        'openReadStream',
        'readStreamChunk',
        'closeReadStream',
        'openWriteStream',
        'writeStreamChunk',
        'closeWriteStream',
        'cancelStream',
    ]);

    function tsIoThrow(methodName: string): string {
        return `(() => {
                  throw new TypeError(\`${methodName}: unsupported arguments\`);
              })()`;
    }

    function tsIoPathPrelude(methodName: string): string {
        return `        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : ${tsIoThrow(methodName)};`;
    }

    function tsIoDataPrelude(methodName: string, field: string, valueType: string): string {
        return `        const options: { path: string; ${field}: ${valueType} } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'path' in args[0] &&
            '${field}' in args[0]
            ? (args[0] as { path: string; ${field}: ${valueType} })
            : args.length === 2
            ? ({ path: args[0] as string, ${field}: args[1] as ${valueType} })
            : ${tsIoThrow(methodName)};`;
    }

    function tsIoIdPrelude(methodName: string): string {
        return `        const options: { id: string } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string })
            : args.length === 1
            ? ({ id: args[0] as string })
            : ${tsIoThrow(methodName)};`;
    }

    function tsIoChunkPrelude(
        methodName: string,
        field: 'maxBytes' | 'content',
        type: string
    ): string {
        if (field === 'maxBytes') {
            return `        const options: { id: string; maxBytes?: number } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0]
            ? (args[0] as { id: string; maxBytes?: number })
            : args.length >= 1
            ? ({ id: args[0] as string, maxBytes: args[1] as number | undefined })
            : ${tsIoThrow(methodName)};`;
        }
        return `        const options: { id: string; content: ${type} } =
            args.length === 1 &&
            typeof args[0] === 'object' &&
            args[0] !== null &&
            'id' in args[0] &&
            'content' in args[0]
            ? (args[0] as { id: string; content: ${type} })
            : args.length === 2
            ? ({ id: args[0] as string, content: args[1] as ${type} })
            : ${tsIoThrow(methodName)};`;
    }

    function tsIoDoc(summary: string, params: [string, string][] = []): string {
        const lines = ['    /**', `     * ${summary}`];
        if (params.length > 0) {
            lines.push('     *');
            for (const [name, description] of params)
                lines.push(`     * @param ${name} ${description}`);
        }
        lines.push('     */');
        return lines.join('\n');
    }

    /** Custom typed/sync methods for the `IO` generated client (Node-style async + `Sync`). */
    function tsIoCustomMethod(base: string, isSync: boolean): string {
        const name = `${base}${isSync ? 'Sync' : ''}`;
        const prefix = isSync ? 'static ' : 'static async ';
        const promise = (type: string): string => (isSync ? type : `Promise<${type}>`);
        const syncSuffix = isSync ? 'Sync' : '';
        const helper = (baseName: string, sync = isSync): string =>
            `io${baseName.charAt(0).toUpperCase()}${baseName.slice(1)}${sync ? 'Sync' : ''}`;
        const pathPrelude = (method: string = name) => tsIoPathPrelude(method);
        const pathOverloads = (result: string, summary: string, extra = ''): string =>
            `${tsIoDoc(summary)}
    ${prefix}${name}(path: string${extra}): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: PathOptions${extra}): ${result};`;
        const dataOverloads = (
            field: string,
            valueType: string,
            result: string,
            summary: string
        ): string =>
            `${tsIoDoc(summary)}
    ${prefix}${name}(path: string, ${field}: ${valueType}): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: { path: string; ${field}: ${valueType} }): ${result};`;

        if (base === 'read') {
            const result = promise('Uint8Array');
            const call = helper('read');
            return `${pathOverloads(result, 'Read a file into raw bytes.')}
${tsIoDoc('Read a file into raw bytes.')}
    ${prefix}${name}(...args: unknown[]): ${result} {
${pathPrelude()}
        return ${call}(options.path);
    }`;
        }
        if (base === 'readBuffer') {
            const result = promise('ArrayBuffer');
            const call = helper('readBuffer');
            return `${pathOverloads(result, 'Read a file into an owned `ArrayBuffer`.')}
${tsIoDoc('Read a file into an owned `ArrayBuffer`.')}
    ${prefix}${name}(...args: unknown[]): ${result} {
${pathPrelude()}
        return ${call}(options.path);
    }`;
        }
        if (base === 'readBlob') {
            const result = promise('Blob');
            const call = helper('readBlob');
            const summary = 'Read a file as a `Blob`, inferring its media type from its extension.';
            return `${tsIoDoc(summary)}
    ${prefix}${name}(path: string, type?: string): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: PathOptions, type?: string): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
        const options: PathOptions =
            args.length >= 1 && isPathOptions(args[0])
            ? args[0]
            : args.length >= 1 && typeof args[0] === 'string'
            ? ({ path: args[0] } as PathOptions)
            : ${tsIoThrow(name)};
        const type = args.length >= 2 ? (args[1] as string | undefined) : undefined;
        return ${call}(options.path, type);
    }`;
        }
        if (base === 'write' || base === 'append') {
            const contentType = isSync
                ? 'IOSyncDataSource | readonly number[]'
                : 'IODataSource | readonly number[]';
            const isAppend = base === 'append';
            const summary = isAppend
                ? 'Append bytes, text or a stream/blob to a file, creating it when missing.'
                : 'Write bytes, text, a buffer, blob or stream to a file.';
            const result = isAppend ? promise('void') : promise('BytesWriteResult');
            const call = helper(base);
            return `${dataOverloads('content', contentType, result, summary)}
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoDataPrelude(name, 'content', contentType)}
        return ${call}(options.path, options.content);
    }`;
        }
        if (base === 'writeBuffer' || base === 'appendBuffer') {
            const isAppend = base === 'appendBuffer';
            const summary = isAppend
                ? 'Append an `ArrayBuffer` or view to a file, creating it when missing.'
                : 'Write an `ArrayBuffer` or view to a file.';
            const result = isAppend ? promise('void') : promise('BytesWriteResult');
            const call = helper(base);
            return `${dataOverloads('buffer', 'IOBufferSource | readonly number[]', result, summary)}
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoDataPrelude(name, 'buffer', 'IOBufferSource | readonly number[]')}
        return ${call}(options.path, options.buffer);
    }`;
        }
        if (base === 'writeBlob' || base === 'appendBlob') {
            const isAppend = base === 'appendBlob';
            const summary = isAppend ? 'Append a `Blob` to a file.' : 'Write a `Blob` to a file.';
            const result = isAppend ? promise('void') : promise('BytesWriteResult');
            const call = helper(base);
            return `${dataOverloads('blob', 'Blob', result, summary)}
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoDataPrelude(name, 'blob', 'Blob')}
        return ${call}(options.path, options.blob);
    }`;
        }
        if (base === 'openReadStream' || base === 'openWriteStream') {
            const summary =
                base === 'openReadStream'
                    ? 'Open a chunked read stream session and return its id.'
                    : 'Open a chunked write stream session and return its id.';
            const result = promise('string');
            const call = helper(base);
            return `${pathOverloads(result, summary)}
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${pathPrelude()}
        return ${call}(options.path);
    }`;
        }
        if (base === 'readStreamChunk') {
            const summary = 'Read the next chunk from an open read stream session.';
            const result = promise('IOStreamChunk');
            const call = helper(base);
            return `${tsIoDoc(summary)}
    ${prefix}${name}(id: string, maxBytes?: number): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: { id: string; maxBytes?: number }): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoChunkPrelude(name, 'maxBytes', 'number')}
        return ${call}(options.id, options.maxBytes);
    }`;
        }
        if (base === 'writeStreamChunk') {
            const summary = 'Append a chunk to an open write stream session.';
            const result = promise('void');
            const call = helper(base);
            return `${tsIoDoc(summary)}
    ${prefix}${name}(id: string, content: IOBufferSource): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: { id: string; content: IOBufferSource }): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoChunkPrelude(name, 'content', 'IOBufferSource')}
        return ${call}(options.id, options.content);
    }`;
        }
        if (base === 'closeReadStream' || base === 'cancelStream') {
            const summary =
                base === 'closeReadStream'
                    ? 'Close an open read stream session.'
                    : 'Close and discard any open stream session.';
            const result = promise('void');
            const call = helper(base);
            return `${tsIoDoc(summary)}
    ${prefix}${name}(id: string): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: { id: string }): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoIdPrelude(name)}
        return ${call}(options.id);
    }`;
        }
        if (base === 'closeWriteStream') {
            const summary =
                'Close an open write stream session and return the persisted write result.';
            const result = promise('BytesWriteResult');
            const call = helper(base);
            return `${tsIoDoc(summary)}
    ${prefix}${name}(id: string): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(options: { id: string }): ${result};
${tsIoDoc(summary)}
    ${prefix}${name}(...args: unknown[]): ${result} {
${tsIoIdPrelude(name)}
        return ${call}(options.id);
    }`;
        }
        return '';
    }

    /** Extra Node-style stream convenience methods (not contract operations). */
    function tsIoStreamExtras(): string {
        const method = (
            name: string,
            isSync: boolean,
            summary: string,
            result: string,
            prelude: string,
            body: string,
            overloads: string
        ): string => `${tsIoDoc(summary)}
${overloads}
${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(...args: unknown[]): ${
        isSync ? result : `Promise<${result}>`
    } {
${prelude}
        return ${body};
    }`;

        const readStream = (isSync: boolean): string => {
            const name = `readStream${isSync ? 'Sync' : ''}`;
            const result = 'ReadableStream<Uint8Array>';
            const summary = "Open a `ReadableStream` over a file's bytes.";
            const overloads = `${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(path: string): ${
        isSync ? result : `Promise<${result}>`
    };
${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(options: PathOptions): ${
        isSync ? result : `Promise<${result}>`
    };`;
            return method(
                name,
                isSync,
                summary,
                result,
                tsIoPathPrelude(name),
                `${isSync ? 'ioReadStreamSync' : 'ioReadStream'}(options.path)`,
                overloads
            );
        };
        const streamSource = (isSync: boolean): string => {
            const name = `writeStream${isSync ? 'Sync' : ''}`;
            const result = 'BytesWriteResult';
            const sourceType = isSync ? 'IOSyncDataSource' : 'IOStreamSource';
            const summary = 'Write a readable stream, async iterable, iterable or blob to a file.';
            const overloads = `${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(path: string, source: ${sourceType}): ${
        isSync ? result : `Promise<${result}>`
    };
${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(options: { path: string; source: ${sourceType} }): ${
        isSync ? result : `Promise<${result}>`
    };`;
            return method(
                name,
                isSync,
                summary,
                result,
                tsIoDataPrelude(name, 'source', sourceType),
                `${isSync ? 'ioWriteStreamSync' : 'ioWriteStream'}(options.path, options.source)`,
                overloads
            );
        };
        const appendStream = (isSync: boolean): string => {
            const name = `appendStream${isSync ? 'Sync' : ''}`;
            const result = 'void';
            const sourceType = isSync ? 'IOSyncDataSource' : 'IOStreamSource';
            const summary = "Append a stream's bytes to a file, creating it when missing.";
            const overloads = `${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(path: string, source: ${sourceType}): ${
        isSync ? result : `Promise<${result}>`
    };
${tsIoDoc(summary)}
    ${isSync ? 'static ' : 'static async '}${name}(options: { path: string; source: ${sourceType} }): ${
        isSync ? result : `Promise<${result}>`
    };`;
            return method(
                name,
                isSync,
                summary,
                result,
                tsIoDataPrelude(name, 'source', sourceType),
                `${isSync ? 'ioAppendStreamSync' : 'ioAppendStream'}(options.path, options.source)`,
                overloads
            );
        };
        return [
            readStream(false),
            readStream(true),
            streamSource(false),
            streamSource(true),
            appendStream(false),
            appendStream(true),
        ].join('\n\n');
    }

    /** The synchronous `*Sync` wrapper for a non-custom IO operation. */
    function tsIoSyncGenericMethod(
        tag: string,
        op: Operation,
        option: OptionModel | undefined,
        modelType: TsTypeMapper
    ): string {
        const result = tsResultType(tag, op, name => name, modelType);
        const info = osbClientResultInfo(tag, op);
        const unwrap = (call: string): string => {
            if (info.kind === 'void') return `        ${call};`;
            if (info.property) {
                return `        return (${call} as { ${info.property}: ${result} }).${info.property};`;
            }
            return `        return ${call} as ${result};`;
        };
        const methodPrefix = 'static ';
        const hasOptions = (option?.properties.length ?? 0) > 0;
        if (!option || !hasOptions) {
            const call = `syncIOExec({ op: '${tag}.${op.name}' })`;
            return `${tsDoc(tag, op, option, [])}    ${methodPrefix}${op.name}(): ${result} {\n${unwrap(call)}\n    }`;
        }
        const optionType = option.name;
        const overload = orderedProperties(option);
        const sets = overloadSets(op, option);
        const signatures = sets.map(set => {
            const positional = set.map(
                param =>
                    `${tsParamName(param.name)}: ${tsPropertyTypeFor(option, param.property, modelType)}`
            );
            const rest = set.rest
                ? [
                      `${restParamName(set)}?: Omit<${optionType}, ${set.map(param => `'${param.property.name}'`).join(' | ') || 'never'}>`,
                  ]
                : [];
            const doc = tsDoc(tag, op, option, [
                ...set.map(param => ({
                    name: tsParamName(param.name),
                    description: parameterDescription(param.property),
                })),
                ...(set.rest
                    ? [
                          {
                              name: restParamName(set),
                              description: `The remaining options (${set.rest.map(property => `\`${property.name}\``).join(', ')}).`,
                          },
                      ]
                    : []),
            ]);
            return `${doc}    ${methodPrefix}${op.name}(${[...positional, ...rest].join(', ')}): ${result};`;
        });
        signatures.push(
            `${tsDoc(tag, op, option, [{ name: 'options', description: optionsDescription(option) }])}    ${methodPrefix}${op.name}(options: ${optionType}): ${result};`
        );
        const cases = sets
            .map(set => {
                const fields = set.flatMap((param, index) =>
                    param.fields.map(field => `${field}: args[${index}]`)
                );
                const spread = set.rest ? [`...(args[${set.length}] as object | undefined)`] : [];
                return `args.length === ${set.length + (set.rest ? 1 : 0)}\n            ? ({ ${[...spread, ...fields].join(', ')} } as ${optionType})`;
            })
            .join('\n            : ');
        const prelude = `        const options: ${optionType} =
            args.length === 1 && ${tsGuardName(option)}(args[0])
            ? args[0]
            : ${cases}
            : (() => {
                  throw new TypeError(\`${op.name}: unsupported arguments\`);
              })();`;
        const implementationDoc = tsDoc(tag, op, option, [
            { name: 'options', description: optionsDescription(option) },
        ]);
        return `${signatures.join('\n')}\n${implementationDoc}    ${methodPrefix}${op.name}(...args: unknown[]): ${result} {\n${prelude}\n${unwrap(`syncIOExec({ ...options, op: '${tag}.${op.name}' })`)}\n    }`;
    }

    return {
        customBaseOps: tsIoCustomBaseOps,
        customMethod: tsIoCustomMethod,
        streamExtras: tsIoStreamExtras,
        syncGenericMethod: tsIoSyncGenericMethod,
    };
}
