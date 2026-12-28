// Shared fixtures and host helpers for the TypeScript SDK examples.

import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { Color4, Matrix4, Vector2, Vector3, type Client } from '@tochii/osb-sdk-js';

export const OSU = `osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:TypeScript Examples
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0
2000,-50,4,2,1,100,0,0

[HitObjects]
256,192,1000,1,0
`;

export const OSB = `[Events]
Sprite,Foreground,Centre,"sb/dot.png",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,420,240

`;

export const RGB = Color4.FromRgb(1, 0.5, 0.25);

export const IDENTITY = Matrix4.Identity;

export const cameraContext = {
    wvp: IDENTITY,
    camera: {
        viewProjection: IDENTITY,
        aspectRatio: 1,
        focusDistance: 1,
        resolutionScale: 1,
        nearClip: 0,
        nearFade: 0,
        farFade: 100,
        farClip: 100,
        dofFocus: 0,
        dofRange: 0,
        dofMaxBlur: 0,
    },

    spriteScale: Vector2.One,
    worldScale: Vector3.One,
    rotationXyz: Vector3.Zero,
    w: 1,
};

/** Runs an example operation and captures host/WASM limitations as data. */
export function attempt<T>(label: string, run: () => T): T | { unavailable: string } {
    try {
        return run();
    } catch (error) {
        return {
            unavailable: `${label}: ${error instanceof Error ? error.message : String(error)}`,
        };
    }
}

/** Creates a temporary directory for an example and returns its path. */
export async function createTempRoot(name: string, client: Client): Promise<string> {
    const root = join(tmpdir(), `osbtk-ts-${name}-${Date.now()}`);
    await client.io.createDirAll(root);
    return root;
}

/** Writes a short mono 440 Hz WAV file for audio examples. */
export async function writeWav(path: string, client: Client): Promise<void> {
    const sampleRate = 8000;
    const samples = 800;
    const bytes = new Uint8Array(44 + samples * 2);
    const view = new DataView(bytes.buffer);

    const writeString = (offset: number, text: string) => {
        for (let i = 0; i < text.length; i += 1) bytes[offset + i] = text.charCodeAt(i);
    };

    writeString(0, 'RIFF');
    view.setUint32(4, 36 + samples * 2, true);
    writeString(8, 'WAVEfmt ');
    view.setUint32(16, 16, true);
    view.setUint16(20, 1, true);
    view.setUint16(22, 1, true);
    view.setUint32(24, sampleRate, true);
    view.setUint32(28, sampleRate * 2, true);
    view.setUint16(32, 2, true);
    view.setUint16(34, 16, true);
    writeString(36, 'data');
    view.setUint32(40, samples * 2, true);

    for (let i = 0; i < samples; i += 1) {
        const value = Math.round(Math.sin((i / sampleRate) * 2 * Math.PI * 440) * 12000);
        view.setInt16(44 + i * 2, value, true);
    }

    await client.io.write({ path, content: Array.from(bytes) });
}
