import type {
    BytesWriteResult,
    IOBufferSource,
    IOStreamSource,
    IOSyncDataSource,
} from '@tochii/osb-sdk-wasm/types';

import type { IORawBytes } from '../../types/io';

export function isArrayBuffer(value: unknown): value is ArrayBuffer {
    return Object.prototype.toString.call(value) === '[object ArrayBuffer]';
}

/** Whether `value` is a plain numeric byte array rather than an array of chunks. */
export function ioIsByteArray(value: unknown): value is readonly number[] {
    return Array.isArray(value) && value.every(item => typeof item === 'number');
}

export function ioToBytes(value: IORawBytes): Uint8Array {
    if (Array.isArray(value)) return Uint8Array.from(value as number[]);
    if (isArrayBuffer(value)) return new Uint8Array(value);
    const view = value as ArrayBufferView;
    return new Uint8Array(view.buffer as ArrayBuffer, view.byteOffset, view.byteLength);
}

export function ioToArrayBuffer(bytes: Uint8Array): ArrayBuffer {
    return bytes.buffer.slice(bytes.byteOffset, bytes.byteOffset + bytes.byteLength) as ArrayBuffer;
}

export function ioWriteResult(value: unknown): BytesWriteResult {
    const result = value as
        | { content?: number[]; bytes?: Uint8Array; filepath: string; written?: boolean }
        | undefined;
    return {
        content: result?.bytes ?? Uint8Array.from(result?.content ?? []),
        filepath: result?.filepath ?? '',
        written: result?.written ?? false,
    };
}

export function ioIsAsyncSource(source: unknown): boolean {
    if (typeof source !== 'object' || source === null) return false;
    if (typeof (source as Blob).stream === 'function') return true;
    if (typeof (source as ReadableStream).getReader === 'function') return true;
    return typeof (source as AsyncIterable<unknown>)[Symbol.asyncIterator] === 'function';
}

export function ioSyncChunks(source: IOSyncDataSource | readonly number[]): Uint8Array[] {
    if (ioIsAsyncSource(source)) {
        throw new TypeError(
            'This IO source is asynchronous; use the async operation or pass bytes/ArrayBuffer/iterable'
        );
    }
    if (typeof source === 'string') return [new TextEncoder().encode(source)];
    if (ioIsByteArray(source)) return [Uint8Array.from(source)];
    if (isArrayBuffer(source) || ArrayBuffer.isView(source)) {
        return [ioToBytes(source as IORawBytes)];
    }
    const chunks: Uint8Array[] = [];
    for (const chunk of source as Iterable<IORawBytes>) chunks.push(ioToBytes(chunk));
    return chunks;
}

export async function* ioAsyncChunks(
    source: IOStreamSource | readonly number[]
): AsyncGenerator<Uint8Array> {
    if (ioIsByteArray(source)) {
        yield Uint8Array.from(source);
        return;
    }
    if (isArrayBuffer(source) || ArrayBuffer.isView(source)) {
        yield ioToBytes(source as IORawBytes);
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
                    if (value) yield ioToBytes(value);
                }
            } finally {
                reader.releaseLock();
            }
            return;
        }
        const asyncIterable = source as AsyncIterable<IORawBytes>;
        if (typeof asyncIterable[Symbol.asyncIterator] === 'function') {
            for await (const chunk of asyncIterable) yield ioToBytes(chunk);
            return;
        }
        const stream = source as ReadableStream<IORawBytes>;
        if (typeof stream.getReader === 'function') {
            const reader = stream.getReader();
            try {
                for (;;) {
                    const { done, value } = await reader.read();
                    if (done) break;
                    if (value !== undefined) yield ioToBytes(value);
                }
            } finally {
                reader.releaseLock();
            }
            return;
        }
        const iterable = source as Iterable<IORawBytes>;
        if (typeof iterable[Symbol.iterator] === 'function') {
            for (const chunk of iterable) yield ioToBytes(chunk);
            return;
        }
    }
    throw new TypeError(
        'Expected bytes/ArrayBuffer, Blob, ReadableStream, async iterable or iterable'
    );
}

export function ioConcat(chunks: Uint8Array[]): Uint8Array {
    if (chunks.length === 0) return new Uint8Array();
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
