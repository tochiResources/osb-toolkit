import { describe, expect, it } from 'vitest';

import {
    FRAME_END,
    FRAME_PROGRESS,
    FRAME_RESULT,
    RawClient,
    RawSession,
    TypedSession,
} from '../src/runtime/index.js';

describe('raw binary session transport', () => {
    it('pulls operation frames on demand through RawClient.openRaw', () => {
        const client = new RawClient();
        const session = client.openRaw({ op: 'Engine.version' });
        expect(session).toBeInstanceOf(RawSession);
        expect(session.id).toBeGreaterThan(0);
        const frames = [...session];
        const result = frames.find(frame => frame.kind === FRAME_RESULT);
        expect(result?.value).toMatchObject({ version: expect.any(String) });
        expect(session.next().done).toBe(true);
    });

    it('streams progress frames and forwards the progress callback', () => {
        const events: { phase: string }[] = [];
        const client = new RawClient();
        const session = client.openRaw(
            {
                op: 'IO.exportOsb',
                text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,1000,1,1\n',
            },
            event => events.push(event as { phase: string })
        );
        const frames = [...session];
        expect(frames.some(frame => frame.kind === FRAME_PROGRESS)).toBe(true);
        expect(events.length).toBeGreaterThan(0);
        expect(frames.at(-1)?.kind).toBe(FRAME_RESULT);
    });

    it('releases a session when the iterator is returned early', () => {
        const client = new RawClient();
        const session = client.openRaw({ op: 'Engine.version' });
        const first = session.next();
        expect(first.done).toBe(false);
        session.return();
        expect(session.next().done).toBe(true);
        expect(client.openRaw({ op: 'Engine.version' }).next().done).toBe(false);
    });

    it('supports call.open / call.next / call.close request operations', () => {
        const client = new RawClient();
        const opened = [...client.callRaw({ op: 'call.open', request: { op: 'Engine.version' } })];
        const session = (
            opened.find(frame => frame.kind === FRAME_RESULT)?.value as { session: number }
        ).session;
        expect(session).toBeGreaterThan(0);

        const kinds: number[] = [];
        for (let index = 0; index < 16; index++) {
            const frames = [...client.callRaw({ op: 'call.next', session })];
            expect(frames).toHaveLength(1);
            kinds.push(frames[0]!.kind);
            if (frames[0]!.kind === FRAME_END) break;
        }
        expect(kinds.some(kind => kind === FRAME_RESULT)).toBe(true);
        expect(kinds.at(-1)).toBe(FRAME_END);

        const closed = [...client.callRaw({ op: 'call.close', session })];
        expect(
            (closed.find(frame => frame.kind === FRAME_RESULT)?.value as { closed: boolean }).closed
        ).toBe(true);
    });

    it('streams typed progress and decodes the final result through TypedSession', () => {
        const client = new RawClient();
        const stream = client.openTyped(
            {
                op: 'IO.exportOsb',
                text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,1000,1,1\n',
            },
            value => value as { bytes?: Uint8Array | number[] }
        );
        expect(stream).toBeInstanceOf(TypedSession);
        const phases: unknown[] = [];
        for (const event of stream) phases.push((event as { phase?: unknown }).phase);
        expect(phases.length).toBeGreaterThan(0);
        expect(stream.completed).toBe(true);
        expect(stream.result).toBeDefined();
        expect(stream.next().done).toBe(true);
        stream.close();
    });

    it('callTyped decodes a result without exposing a session handle', () => {
        const client = new RawClient();
        const result = client.callTyped(
            { op: 'Engine.version' },
            value => value as { version: string }
        );
        expect(typeof result.version).toBe('string');
        expect(result.version.length).toBeGreaterThan(0);
    });
});
