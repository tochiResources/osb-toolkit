// Compact binary wire codec shared by the WASM runtime's binary bridge.
//
// Value tags match `crates/osb-native/src/wire.rs`:
// 0 null, 1 false, 2 true, 3 i64, 4 u64, 5 f64, 6 string, 7 bytes,
// 8 array, 9 map. Frames are `[kind u8][payloadLen u32 LE][payload]`.

export const WIRE_PROTOCOL_VERSION = 1;
export const WIRE_SCHEMA_HASH = 'osbtk-wire-v1';

/** Stable FNV-1a 32-bit operation id matching `crates/osb-native/src/op_ids.rs`. */
export function wireOpId(name: string): number {
    let hash = 0x811c9dc5;
    for (const byte of textEncoder.encode(name)) {
        hash ^= byte;
        hash = Math.imul(hash, 0x01000193) >>> 0;
    }
    return hash >>> 0;
}

export const WIRE_NULL = 0;
export const WIRE_FALSE = 1;
export const WIRE_TRUE = 2;
export const WIRE_I64 = 3;
export const WIRE_U64 = 4;
export const WIRE_F64 = 5;
export const WIRE_STR = 6;
export const WIRE_BYTES = 7;
export const WIRE_ARRAY = 8;
export const WIRE_MAP = 9;

export const FRAME_RESULT = 0;
export const FRAME_PROGRESS = 1;
export const FRAME_ERROR = 2;
export const FRAME_END = 3;

export interface RawFrame {
    kind: number;
    value: unknown;
}

const textEncoder = new TextEncoder();
const textDecoder = new TextDecoder('utf-8');

class WireWriter {
    private data = new Uint8Array(256);
    private view = new DataView(this.data.buffer);
    length = 0;

    private ensure(extra: number): void {
        const needed = this.length + extra;
        if (needed <= this.data.length) return;
        let capacity = this.data.length * 2;
        while (capacity < needed) capacity *= 2;
        const next = new Uint8Array(capacity);
        next.set(this.data.subarray(0, this.length));
        this.data = next;
        this.view = new DataView(this.data.buffer);
    }

    byte(value: number): void {
        this.ensure(1);
        this.data[this.length++] = value & 0xff;
    }

    u32(value: number): void {
        this.ensure(4);
        this.view.setUint32(this.length, value >>> 0, true);
        this.length += 4;
    }

    f64(value: number): void {
        this.ensure(8);
        this.view.setFloat64(this.length, value, true);
        this.length += 8;
    }

    /** Writes a safe integer as a little-endian two's-complement i64 without `BigInt`. */
    i64(value: number): void {
        this.ensure(8);
        const integer = Math.trunc(value);
        const high = Math.floor(integer / 4294967296);
        this.view.setUint32(this.length, integer - high * 4294967296, true);
        this.view.setInt32(this.length + 4, high, true);
        this.length += 8;
    }

    u64(value: number): void {
        this.ensure(8);
        this.view.setBigUint64(this.length, BigInt(Math.trunc(value)), true);
        this.length += 8;
    }

    bytes(value: Uint8Array): void {
        this.ensure(value.length);
        this.data.set(value, this.length);
        this.length += value.length;
    }

    /** Writes a length-prefixed UTF-8 string straight into the buffer. */
    str(value: string): void {
        const count = value.length;
        // Every UTF-16 unit encodes to at most three UTF-8 bytes.
        this.ensure(4 + count * 3);
        const start = this.length + 4;
        const data = this.data;
        let index = 0;
        for (; index < count; index++) {
            const code = value.charCodeAt(index);
            if (code >= 0x80) break;
            data[start + index] = code;
        }
        let written = index;
        if (index < count) {
            written += textEncoder.encodeInto(
                value.slice(index),
                data.subarray(start + index)
            ).written;
        }
        this.view.setUint32(this.length, written, true);
        this.length = start + written;
    }

    /** Reserves a u32 slot to patch later, returning its offset. */
    reserveU32(): number {
        this.ensure(4);
        const offset = this.length;
        this.length += 4;
        return offset;
    }

    patchU32(offset: number, value: number): void {
        this.view.setUint32(offset, value >>> 0, true);
    }

    finish(): Uint8Array {
        return this.data.slice(0, this.length);
    }
}

function asBytes(value: unknown): Uint8Array | undefined {
    if (value instanceof Uint8Array) return value;
    if (value instanceof ArrayBuffer) return new Uint8Array(value);
    if (ArrayBuffer.isView(value)) {
        return new Uint8Array(value.buffer, value.byteOffset, value.byteLength);
    }
    return undefined;
}

function encodeInto(value: unknown, out: WireWriter): void {
    if (value === null || value === undefined) {
        out.byte(WIRE_NULL);
        return;
    }
    if (typeof value === 'boolean') {
        out.byte(value ? WIRE_TRUE : WIRE_FALSE);
        return;
    }
    if (typeof value === 'number') {
        if (!Number.isFinite(value)) {
            out.byte(WIRE_NULL);
            return;
        }
        if (Number.isInteger(value) && Number.isSafeInteger(value)) {
            if (value < 0) {
                out.byte(WIRE_I64);
                out.i64(value);
            } else if (value <= Number.MAX_SAFE_INTEGER) {
                out.byte(WIRE_I64);
                out.i64(value);
            } else {
                out.byte(WIRE_F64);
                out.f64(value);
            }
            return;
        }
        out.byte(WIRE_F64);
        out.f64(value);
        return;
    }
    if (typeof value === 'bigint') {
        if (value < 0n) {
            out.byte(WIRE_I64);
            out.i64(Number(value));
        } else {
            out.byte(WIRE_U64);
            out.u64(Number(value));
        }
        return;
    }
    if (typeof value === 'string') {
        out.byte(WIRE_STR);
        out.str(value);
        return;
    }
    const bytes = asBytes(value);
    if (bytes) {
        out.byte(WIRE_BYTES);
        out.u32(bytes.length);
        out.bytes(bytes);
        return;
    }
    if (Array.isArray(value)) {
        out.byte(WIRE_ARRAY);
        out.u32(value.length);
        for (const item of value) encodeInto(item, out);
        return;
    }
    if (typeof value === 'object') {
        const source = value as Record<string, unknown>;
        // Match JSON.stringify behavior for objects with an explicit toJSON hook.
        if (typeof source.toJSON === 'function') {
            encodeInto((source.toJSON as () => unknown)(), out);
            return;
        }
        out.byte(WIRE_MAP);
        const countOffset = out.reserveU32();
        let count = 0;
        for (const key in source) {
            if (!Object.prototype.hasOwnProperty.call(source, key)) continue;
            const item = source[key];
            if (item === undefined || typeof item === 'function' || typeof item === 'symbol')
                continue;
            out.str(key);
            encodeInto(item, out);
            count++;
        }
        out.patchU32(countOffset, count);
        return;
    }
    out.byte(WIRE_NULL);
}

export function encodeWireValue(value: unknown): Uint8Array {
    const writer = new WireWriter();
    encodeInto(value, writer);
    return writer.finish();
}

class WireReader {
    private view: DataView;
    offset = 0;
    constructor(private readonly data: Uint8Array) {
        this.view = new DataView(data.buffer, data.byteOffset, data.byteLength);
    }
    private need(count: number): void {
        if (this.offset + count > this.data.length) {
            throw new Error('truncated wire value');
        }
    }
    byte(): number {
        this.need(1);
        return this.data[this.offset++] ?? 0;
    }
    u32(): number {
        this.need(4);
        const value = this.view.getUint32(this.offset, true);
        this.offset += 4;
        return value;
    }
    f64(): number {
        this.need(8);
        const value = this.view.getFloat64(this.offset, true);
        this.offset += 8;
        return value;
    }
    /** Reads a little-endian i64 as a number without `BigInt`. */
    i64(): number {
        this.need(8);
        const low = this.view.getUint32(this.offset, true);
        const high = this.view.getInt32(this.offset + 4, true);
        this.offset += 8;
        return high * 4294967296 + low;
    }
    u64(): number {
        this.need(8);
        const low = this.view.getUint32(this.offset, true);
        const high = this.view.getUint32(this.offset + 4, true);
        this.offset += 8;
        return high * 4294967296 + low;
    }
    /** Reads a length-prefixed UTF-8 string, decoding short ASCII inline. */
    str(): string {
        const count = this.u32();
        this.need(count);
        const start = this.offset;
        this.offset += count;
        if (count <= 32) {
            const data = this.data;
            let text = '';
            for (let index = start; index < start + count; index++) {
                const byte = data[index]!;
                if (byte >= 0x80) return textDecoder.decode(data.subarray(start, start + count));
                text += String.fromCharCode(byte);
            }
            return text;
        }
        return textDecoder.decode(this.data.subarray(start, start + count));
    }
    slice(count: number): Uint8Array {
        this.need(count);
        const value = this.data.subarray(this.offset, this.offset + count);
        this.offset += count;
        return value;
    }
}

function decodeFrom(reader: WireReader): unknown {
    const tag = reader.byte();
    switch (tag) {
        case WIRE_NULL:
            return null;
        case WIRE_FALSE:
            return false;
        case WIRE_TRUE:
            return true;
        case WIRE_I64:
            return reader.i64();
        case WIRE_U64:
            return reader.u64();
        case WIRE_F64:
            return reader.f64();
        case WIRE_STR:
            return reader.str();
        case WIRE_BYTES:
            return reader.slice(reader.u32()).slice();
        case WIRE_ARRAY: {
            const count = reader.u32();
            const out = new Array(count);
            for (let index = 0; index < count; index++) out[index] = decodeFrom(reader);
            return out;
        }
        case WIRE_MAP: {
            const count = reader.u32();
            const out: Record<string, unknown> = {};
            for (let index = 0; index < count; index++) {
                const key = reader.str();
                out[key] = decodeFrom(reader);
            }
            return out;
        }
        default:
            throw new Error(`unknown wire value tag: ${tag}`);
    }
}

export function decodeWireValue(bytes: Uint8Array): unknown {
    const reader = new WireReader(bytes);
    return decodeFrom(reader);
}

export function encodeWireFrame(kind: number, value: unknown): Uint8Array {
    const payload = encodeWireValue(value);
    const out = new Uint8Array(5 + payload.length);
    const view = new DataView(out.buffer);
    out[0] = kind & 0xff;
    view.setUint32(1, payload.length, true);
    out.set(payload, 5);
    return out;
}

export function decodeWireFrames(bytes: Uint8Array): RawFrame[] {
    const frames: RawFrame[] = [];
    const view = new DataView(bytes.buffer, bytes.byteOffset, bytes.byteLength);
    let offset = 0;
    while (offset < bytes.length) {
        if (offset + 5 > bytes.length) throw new Error('truncated wire frame header');
        const kind = bytes[offset]!;
        const length = view.getUint32(offset + 1, true);
        const start = offset + 5;
        const end = start + length;
        if (end > bytes.length) throw new Error('truncated wire frame payload');
        frames.push({ kind, value: decodeWireValue(bytes.subarray(start, end)) });
        offset = end;
    }
    return frames;
}

/** A pull iterator over raw binary bridge frames. */
export class RawGenerator implements IterableIterator<RawFrame> {
    private index = 0;
    private closed = false;
    constructor(
        private readonly frames: RawFrame[],
        private readonly onClose?: () => void
    ) {}

    next(): IteratorResult<RawFrame> {
        if (this.closed || this.index >= this.frames.length) {
            this.closed = true;
            return { done: true, value: undefined };
        }
        return { done: false, value: this.frames[this.index++]! };
    }

    return(value?: unknown): IteratorResult<RawFrame> {
        if (!this.closed) {
            this.closed = true;
            this.onClose?.();
        }
        return { done: true, value: value as RawFrame };
    }

    throw(error?: unknown): IteratorResult<RawFrame> {
        this.return();
        throw error;
    }

    [Symbol.iterator](): IterableIterator<RawFrame> {
        return this;
    }
}
