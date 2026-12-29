import type {
    BytesWriteResult,
    IOBufferSource,
    IODataSource,
    IOStreamSource,
    IOSyncDataSource,
    IOPickerOptions,
    TextWriteResult,
} from '../types/index.js';

export function stringValue(value: unknown): string {
    return (value as { value: string }).value;
}

/** Builds the wire request for a picker dialog, dropping unset options. */
export function pickerRequest(options: IOPickerOptions | undefined): Record<string, unknown> {
    const request: Record<string, unknown> = {};
    if (!options) return request;
    if (options.title !== undefined) request.title = options.title;
    if (options.initialDirectory !== undefined) request.initialDirectory = options.initialDirectory;
    if (options.filters !== undefined && options.filters !== null) {
        request.filters = options.filters.map(filter => ({
            name: filter.name,
            extensions: filter.extensions ?? [],
        }));
    }
    if (options.suggestedName !== undefined) request.suggestedName = options.suggestedName;
    return request;
}

/** Converts a bridge picker result into its chosen paths, raising bridge errors. */
export function pickerPaths(value: unknown): string[] {
    if (typeof value === 'object' && value !== null && 'error' in value) {
        throw new Error(String((value as { error: unknown }).error));
    }
    const paths =
        typeof value === 'object' && value !== null
            ? (value as { paths?: unknown }).paths
            : undefined;
    return Array.isArray(paths)
        ? paths.filter((path): path is string => typeof path === 'string')
        : [];
}

export function isArrayBuffer(value: unknown): value is ArrayBuffer {
    return Object.prototype.toString.call(value) === '[object ArrayBuffer]';
}

export function toUint8Array(value: IOBufferSource): Uint8Array {
    if (isArrayBuffer(value)) return new Uint8Array(value);
    const view = value as ArrayBufferView;
    return new Uint8Array(view.buffer as ArrayBuffer, view.byteOffset, view.byteLength);
}

export function toArrayBuffer(bytes: Uint8Array): ArrayBuffer {
    return bytes.buffer.slice(bytes.byteOffset, bytes.byteOffset + bytes.byteLength) as ArrayBuffer;
}

export function toBytesResult(value: unknown): BytesWriteResult {
    const result = value as { content: number[]; filepath: string; written?: boolean };
    return {
        content: Uint8Array.from(result.content),
        filepath: result.filepath,
        written: result.written ?? false,
    };
}

export function toRawWriteResult(meta: unknown, content: Uint8Array): BytesWriteResult {
    const result =
        typeof meta === 'object' && meta !== null && !Array.isArray(meta)
            ? (meta as { filepath?: unknown; written?: unknown })
            : {};
    return {
        content,
        filepath: typeof result.filepath === 'string' ? result.filepath : '',
        written: result.written === true,
    };
}

export function rawMeta(meta: unknown): Record<string, unknown> {
    return typeof meta === 'object' && meta !== null && !Array.isArray(meta)
        ? (meta as Record<string, unknown>)
        : {};
}

export function toTextResult(value: unknown): TextWriteResult {
    const result = value as { content: string; filepath: string; written?: boolean };
    return {
        content: result.content,
        filepath: result.filepath,
        written: result.written ?? false,
    };
}

export function mimeTypeForPath(path: string): string {
    const dot = path.lastIndexOf('.');
    const extension = dot < 0 ? '' : path.slice(dot + 1).toLowerCase();
    switch (extension) {
        case 'png':
            return 'image/png';
        case 'jpg':
        case 'jpeg':
            return 'image/jpeg';
        case 'gif':
            return 'image/gif';
        case 'webp':
            return 'image/webp';
        case 'bmp':
            return 'image/bmp';
        case 'svg':
            return 'image/svg+xml';
        case 'ico':
            return 'image/x-icon';
        case 'tif':
        case 'tiff':
            return 'image/tiff';
        case 'mp3':
        case 'mp2':
        case 'mp1':
        case 'mpa':
            return 'audio/mpeg';
        case 'wav':
        case 'wave':
        case 'bwf':
        case 'rf64':
            return 'audio/wav';
        case 'ogg':
        case 'oga':
            return 'audio/ogg';
        case 'opus':
            return 'audio/opus';
        case 'flac':
            return 'audio/flac';
        case 'm4a':
        case 'm4b':
            return 'audio/mp4';
        case 'aac':
        case 'adts':
            return 'audio/aac';
        case 'aif':
        case 'aiff':
        case 'aifc':
            return 'audio/aiff';
        case 'ac3':
            return 'audio/ac3';
        case 'eac3':
        case 'ec3':
            return 'audio/eac3';
        case 'caf':
            return 'audio/x-caf';
        case 'mka':
            return 'audio/x-matroska';
        case 'weba':
            return 'audio/webm';
        case 'mp4':
            return 'video/mp4';
        case 'webm':
            return 'video/webm';
        case 'mov':
            return 'video/quicktime';
        case 'mkv':
            return 'video/x-matroska';
        case 'avi':
            return 'video/x-msvideo';
        case 'osu':
        case 'osb':
        case 'txt':
        case 'md':
        case 'json':
        case 'csv':
            return 'text/plain';
        case 'html':
        case 'htm':
            return 'text/html';
        case 'css':
            return 'text/css';
        case 'js':
        case 'mjs':
            return 'text/javascript';
        case 'xml':
            return 'application/xml';
        case 'zip':
        case 'osz':
        case 'osbtk':
            return 'application/zip';
        case 'pdf':
            return 'application/pdf';
        default:
            return 'application/octet-stream';
    }
}

export function isAsyncOnlySource(source: unknown): boolean {
    if (typeof source !== 'object' || source === null) return false;
    if (typeof (source as Blob).stream === 'function') return true;
    if (typeof (source as ReadableStream).getReader === 'function') return true;
    return typeof (source as AsyncIterable<unknown>)[Symbol.asyncIterator] === 'function';
}

export function concatChunks(chunks: Uint8Array[]): Uint8Array {
    if (chunks.length === 1) return chunks[0]!;
    let total = 0;
    for (const chunk of chunks) total += chunk.length;
    const output = new Uint8Array(total);
    let offset = 0;
    for (const chunk of chunks) {
        output.set(chunk, offset);
        offset += chunk.length;
    }
    return output;
}

export function syncChunks(source: IOSyncDataSource): Uint8Array[] {
    if (isAsyncOnlySource(source)) {
        throw new TypeError(
            'This IO source is asynchronous; use the async operation or pass bytes/ArrayBuffer/iterable'
        );
    }
    if (typeof source === 'string') return [new TextEncoder().encode(source)];
    if (isArrayBuffer(source) || ArrayBuffer.isView(source)) {
        return [toUint8Array(source as IOBufferSource)];
    }
    if (typeof (source as Iterable<unknown>)[Symbol.iterator] === 'function') {
        const chunks: Uint8Array[] = [];
        for (const chunk of source as Iterable<IOBufferSource>) {
            chunks.push(toUint8Array(chunk));
        }
        return chunks;
    }
    throw new TypeError('Expected a string, ArrayBuffer, view or synchronous iterable of bytes');
}

export async function* asyncChunks(
    source: IODataSource | IOStreamSource
): AsyncGenerator<Uint8Array> {
    if (typeof source === 'string') {
        yield new TextEncoder().encode(source);
        return;
    }
    if (isArrayBuffer(source) || ArrayBuffer.isView(source)) {
        yield toUint8Array(source as IOBufferSource);
        return;
    }
    if (typeof source === 'object' && source !== null) {
        const blob = source as Blob;
        if (typeof blob.stream === 'function') {
            const reader = blob.stream().getReader();
            try {
                for (;;) {
                    const { done, value } = await reader.read();
                    if (done) break;
                    if (value) yield toUint8Array(value);
                }
            } finally {
                reader.releaseLock();
            }
            return;
        }
        const asyncIterable = source as AsyncIterable<IOBufferSource>;
        if (typeof asyncIterable[Symbol.asyncIterator] === 'function') {
            for await (const chunk of asyncIterable) yield toUint8Array(chunk);
            return;
        }
        const stream = source as ReadableStream<IOBufferSource>;
        if (typeof stream.getReader === 'function') {
            const reader = stream.getReader();
            try {
                for (;;) {
                    const { done, value } = await reader.read();
                    if (done) break;
                    if (value !== undefined) yield toUint8Array(value);
                }
            } finally {
                reader.releaseLock();
            }
            return;
        }
        const iterable = source as Iterable<IOBufferSource>;
        if (typeof iterable[Symbol.iterator] === 'function') {
            for (const chunk of iterable) yield toUint8Array(chunk);
            return;
        }
    }
    throw new TypeError(
        'Expected a string, bytes/ArrayBuffer, Blob, ReadableStream, async iterable or iterable'
    );
}
