#!/usr/bin/env -S tsx
// Render watchable storyboard videos with the native JS SDK.
//
// Without arguments, renders a generated 8-second showcase storyboard into
// `artifacts/videos/` as MP4, GIF and a few PNG frames. The showcase uses
// ImageGen/Text-generated textures and a generated WAV soundtrack so it needs
// no external assets.
//
// To render a real storyboard with its beatmap-set folder (textures, audio):
//   yarn render:video path/to/storyboard.osb path/to/SongFolder out.mp4
// The output extension picks the format: `.gif` uses Media.exportStoryboardGIF,
// anything else uses Media.exportStoryboardVideo. Optional flags:
//   --width N --height N --fps N --start S --end S --audio FILE --crf N
//   --preset ultrafast|veryfast|faster|fast|medium|slow|slower|veryslow
//
// Full-map preset (Angelic Layer fixture, 1920x1080, preview time to 321 s):
//   yarn render:video:full [resourceDir] [output.mp4]
// Exports start at the beatmap's PreviewTime by default; pass `--start S` to
// override (for example `--start 0` for the start of the map). The preset
// uses the hardest `.osu` in the resource folder (override with `--beatmap
// FILE`) to render the gameplay hit objects and mix map/skin hitsounds; pass
// `--no-hitobjects` or `--no-hitsounds` to disable those.
// The resource directory defaults to `fixtures/storyboards/2301567` (or
// `OSBTK_VIDEO_RESOURCE_DIR`); pass another mapset folder so textures and the
// map audio are available. Flags override the defaults:
//   --storyboard FILE --beatmap FILE --mapset DIR --mods HD,HR --skin DIR
//   --width N --height N --fps N --start S --end S --audio FILE
import { existsSync, mkdirSync, readdirSync, readFileSync, statSync, writeFileSync } from "node:fs";
import { dirname, join, resolve } from "node:path";

import {
    Color4,
    ShapeKind,
    VideoPreset,
    createClient,
    type ProgressEvent,
    type RgbaColor,
    type Shape,
    type TextStyle,
} from "@tochii/osb-sdk-js";

const client = createClient();
const VIDEO_DIR = resolve("artifacts/videos");

function rgba(r: number, g: number, b: number, a = 255): RgbaColor {
    return { r, g, b, a };
}

function option(name: string): string | undefined {
    const index = process.argv.indexOf(name);
    return index === -1 ? undefined : process.argv[index + 1];
}

function numberOption(name: string, fallback: number): number {
    const parsed = Number.parseFloat(option(name) ?? "");
    return Number.isFinite(parsed) ? parsed : fallback;
}

function progressLogger(label: string) {
    let lastPhase = "";
    return (event: ProgressEvent) => {
        const percent = event.percent === undefined ? "" : ` ${event.percent.toFixed(0)}%`;
        const key = `${event.phase}:${percent}`;
        if (event.done || key !== lastPhase) {
            lastPhase = key;
            console.log(`  ${label} ${event.phase}${percent}${event.done ? " (done)" : ""}`);
        }
    };
}

/** Generates the textures for the showcase storyboard. */
function createShowcaseAssets(assetsDir: string): {
    title: { width: number; height: number };
    subtitle: { width: number; height: number };
    footer: { width: number; height: number };
} {
    mkdirSync(assetsDir, { recursive: true });

    // Background: deep navy gradient-like bands, grid, center glow and stars.
    const background: Shape[] = [];
    for (let i = 0; i < 12; i++) {
        const y = i * 40;
        background.push({
            kind: ShapeKind.Rect,
            center: { x: 320, y: y + 20 },
            size: { x: 640, y: 40 },
            fill: rgba(8 + i * 2, 14 + i * 3, 32 + i * 5, 255),
        });
    }
    for (let x = 0; x <= 640; x += 40) {
        background.push({
            kind: ShapeKind.Line,
            center: { x: 0, y: 0 },
            size: { x: 1, y: 1 },
            points: [
                { x, y: 0 },
                { x, y: 480 },
            ],
            stroke: rgba(120, 180, 255, 28),
            strokeWidth: 1,
        });
    }
    for (let y = 0; y <= 480; y += 40) {
        background.push({
            kind: ShapeKind.Line,
            center: { x: 0, y: 0 },
            size: { x: 1, y: 1 },
            points: [
                { x: 0, y },
                { x: 640, y },
            ],
            stroke: rgba(120, 180, 255, 24),
            strokeWidth: 1,
        });
    }
    const glow = [220, 185, 150, 115, 80, 45];
    glow.forEach((radius, index) => {
        background.push({
            kind: ShapeKind.Circle,
            center: { x: 320, y: 240 },
            size: { x: radius * 2, y: radius * 2 },
            fill: rgba(56, 189, 248, 10 + index * 4),
        });
    });
    let seed = 2301567;
    const random = () => {
        seed = (seed * 1664525 + 1013904223) >>> 0;
        return seed / 0xffffffff;
    };
    for (let i = 0; i < 80; i++) {
        const radius = 1 + random() * 2.2;
        background.push({
            kind: ShapeKind.Circle,
            center: { x: random() * 640, y: random() * 480 },
            size: { x: radius * 2, y: radius * 2 },
            fill: rgba(200, 225, 255, Math.round(50 + random() * 140)),
        });
    }
    client.imageGen.renderShapes({
        width: 640,
        height: 480,
        shapes: background,
        output: join(assetsDir, "bg.png"),
    });

    // Cyan orb with a soft halo.
    const orb: Shape[] = [];
    const halo = [96, 82, 68, 56, 44];
    halo.forEach((radius, index) => {
        orb.push({
            kind: ShapeKind.Circle,
            center: { x: 100, y: 100 },
            size: { x: radius * 2, y: radius * 2 },
            fill: rgba(56, 189, 248, 12 + index * 8),
        });
    });
    orb.push({
        kind: ShapeKind.Circle,
        center: { x: 100, y: 100 },
        size: { x: 64, y: 64 },
        fill: rgba(56, 189, 248, 235),
    });
    orb.push({
        kind: ShapeKind.Circle,
        center: { x: 100, y: 100 },
        size: { x: 32, y: 32 },
        fill: rgba(224, 246, 255, 255),
    });
    orb.push({
        kind: ShapeKind.Circle,
        center: { x: 84, y: 82 },
        size: { x: 18, y: 18 },
        fill: rgba(255, 255, 255, 190),
    });
    client.imageGen.renderShapes({
        width: 200,
        height: 200,
        shapes: orb,
        output: join(assetsDir, "orb-cyan.png"),
    });

    // Pink orb for the opposite side of the orbit.
    const orbPink: Shape[] = [];
    halo.forEach((radius, index) => {
        orbPink.push({
            kind: ShapeKind.Circle,
            center: { x: 100, y: 100 },
            size: { x: radius * 2, y: radius * 2 },
            fill: rgba(244, 114, 182, 12 + index * 8),
        });
    });
    orbPink.push({
        kind: ShapeKind.Circle,
        center: { x: 100, y: 100 },
        size: { x: 58, y: 58 },
        fill: rgba(244, 114, 182, 235),
    });
    orbPink.push({
        kind: ShapeKind.Circle,
        center: { x: 100, y: 100 },
        size: { x: 28, y: 28 },
        fill: rgba(255, 232, 245, 255),
    });
    client.imageGen.renderShapes({
        width: 200,
        height: 200,
        shapes: orbPink,
        output: join(assetsDir, "orb-pink.png"),
    });

    // Dashed rotating ring.
    client.imageGen.renderShapes({
        width: 300,
        height: 300,
        shapes: [
            {
                kind: ShapeKind.Circle,
                center: { x: 150, y: 150 },
                size: { x: 250, y: 250 },
                stroke: rgba(125, 211, 252, 200),
                strokeWidth: 3,
                dash: [18, 12],
            },
            {
                kind: ShapeKind.Circle,
                center: { x: 150, y: 150 },
                size: { x: 188, y: 188 },
                stroke: rgba(244, 114, 182, 110),
                strokeWidth: 1.5,
                dash: [6, 10],
            },
        ],
        output: join(assetsDir, "ring.png"),
    });

    // Four-point sparkle.
    client.imageGen.renderShapes({
        width: 64,
        height: 64,
        shapes: [
            {
                kind: ShapeKind.Polygon,
                center: { x: 32, y: 32 },
                size: { x: 64, y: 64 },
                points: [
                    { x: 32, y: 4 },
                    { x: 39, y: 25 },
                    { x: 60, y: 32 },
                    { x: 39, y: 39 },
                    { x: 32, y: 60 },
                    { x: 25, y: 39 },
                    { x: 4, y: 32 },
                    { x: 25, y: 25 },
                ],
                fill: rgba(255, 255, 255, 245),
            },
        ],
        output: join(assetsDir, "sparkle.png"),
    });

    // Rounded card behind the text, with a subtle border.
    client.imageGen.renderShapes({
        width: 640,
        height: 480,
        shapes: [
            {
                kind: ShapeKind.RoundedRect,
                center: { x: 320, y: 240 },
                size: { x: 450, y: 230 },
                cornerRadius: 24,
                fill: rgba(9, 14, 30, 200),
                stroke: rgba(125, 211, 252, 100),
                strokeWidth: 1.5,
            },
        ],
        output: join(assetsDir, "card.png"),
    });

    const renderText = (name: string, text: string, style: TextStyle) => {
        const output = join(assetsDir, name);
        let rendered;
        try {
            rendered = client.text.render({
                text,
                output,
                style: { ...style, font: { family: style.font?.family ?? "Segoe UI" } },
            });
        } catch {
            rendered = client.text.render({ text, output, style });
        }
        return { width: rendered.width, height: rendered.height };
    };

    const title = renderText("title.png", "osbTK", {
        size: 104,
        color: Color4(1, 1, 1, 1),
        letterSpacing: 6,
        padding: 8,
    });
    const subtitle = renderText("subtitle.png", "STORYBOARD VIDEO EXPORT", {
        size: 24,
        color: Color4(0.75, 0.9, 1, 1),
        letterSpacing: 5,
        padding: 4,
    });
    const footer = renderText("footer.png", "pure-Rust media encode  ·  640x480  ·  30 fps", {
        size: 18,
        color: Color4(0.65, 0.75, 0.9, 1),
        letterSpacing: 1,
        padding: 2,
    });
    return { title, subtitle, footer };
}

/** A gentle generated soundtrack (four chords, mono 16-bit WAV). */
function writeSoundtrack(path: string): void {
    const sampleRate = 44100;
    const seconds = 8;
    const samples = sampleRate * seconds;
    const data = Buffer.alloc(samples * 2);
    const chords: number[][] = [
        [261.63, 311.13, 392.0], // C minor
        [207.65, 261.63, 311.13], // Ab major
        [233.08, 293.66, 349.23], // Bb major
        [174.61, 220.0, 261.63], // F major
    ];
    for (let i = 0; i < samples; i++) {
        const t = i / sampleRate;
        const chord = chords[Math.min(chords.length - 1, Math.floor(t / 2))]!;
        const local = t % 2;
        const envelope = Math.min(1, local / 0.18) * Math.min(1, (2 - local) / 0.35);
        let value = 0;
        for (const frequency of chord) {
            value += Math.sin(2 * Math.PI * frequency * t) * 0.14;
            value += Math.sin(2 * Math.PI * frequency * 2 * t) * 0.035;
        }
        const beat = 0.5;
        const step = Math.floor(t / beat) % 8;
        const arpFrequency = chord[step % chord.length]! * (step % 3 === 0 ? 2 : 1);
        const arpEnvelope = Math.exp(-((t % beat) / beat) * 4.5);
        value += Math.sin(2 * Math.PI * arpFrequency * t) * 0.07 * arpEnvelope;
        const fade = Math.min(1, t / 0.4) * Math.min(1, (seconds - t) / 0.7);
        const sample = Math.max(-1, Math.min(1, value * envelope * fade));
        data.writeInt16LE(Math.round(sample * 28000), i * 2);
    }
    const header = Buffer.alloc(44);
    header.write("RIFF", 0);
    header.writeUInt32LE(36 + data.length, 4);
    header.write("WAVE", 8);
    header.write("fmt ", 12);
    header.writeUInt32LE(16, 16);
    header.writeUInt16LE(1, 20);
    header.writeUInt16LE(1, 22);
    header.writeUInt32LE(sampleRate, 24);
    header.writeUInt32LE(sampleRate * 2, 28);
    header.writeUInt16LE(2, 32);
    header.writeUInt16LE(16, 34);
    header.write("data", 36);
    header.writeUInt32LE(data.length, 40);
    writeFileSync(path, Buffer.concat([header, data]));
}

function showcaseStoryboard(): string {
    const orbitPath = (points: Array<[number, number]>) =>
        points
            .map(([x, y], index) => {
                const next = points[(index + 1) % points.length]!;
                const start = index * 500;
                return `  M,0,${start},${start + 500},${x},${y},${next[0]},${next[1]}`;
            })
            .join("\n");

    return `[Events]
//Background
Sprite,Background,Centre,"bg.png",320,240
 F,0,0,8000,1,1

//Slowly rotating rings
Sprite,Background,Centre,"ring.png",320,240
 R,0,0,8000,-0.7,0.7
 S,0,0,8000,0.86,1.04
 F,0,0,700,0,1
 F,0,7200,8000,1,0

//Orbiting orbs
Sprite,Foreground,Centre,"orb-cyan.png",320,110
 L,0,4
${orbitPath([
    [320, 110],
    [490, 240],
    [320, 370],
    [150, 240],
])}
 S,0,0,8000,0.55,0.65
 F,0,0,500,0,1
 F,0,7300,8000,1,0

Sprite,Foreground,Centre,"orb-pink.png",320,370
 L,0,4
${orbitPath([
    [320, 370],
    [150, 240],
    [320, 110],
    [490, 240],
])}
 S,0,0,8000,0.5,0.6
 F,0,0,500,0,1
 F,0,7300,8000,1,0

//Central orb and sparkle
Sprite,Foreground,Centre,"orb-cyan.png",320,240
 S,0,300,1800,0.35,1.25
 F,0,300,1800,0,1
 R,0,300,8000,-0.6,0.6

Sprite,Foreground,Centre,"sparkle.png",320,240
 S,0,500,8000,0.35,0.55
 R,0,500,8000,0,3.14
 F,0,500,1600,0,1
 F,0,6800,7600,1,0

//Title card
Sprite,Foreground,Centre,"card.png",320,240
 F,0,700,1600,0,1
 F,0,6900,7600,1,0
 S,0,700,1700,0.88,1

Sprite,Foreground,Centre,"title.png",320,218
 F,0,800,1800,0,1
 F,0,6900,7600,1,0
 S,0,800,1900,0.78,1

Sprite,Foreground,Centre,"subtitle.png",320,302
 F,0,1300,2200,0,1
 F,0,6800,7500,1,0

Sprite,Foreground,Centre,"footer.png",320,336
 F,0,1700,2600,0,1
 F,0,6800,7500,1,0
`;
}

async function renderShowcase(): Promise<void> {
    const assetsDir = join(VIDEO_DIR, "assets");
    console.log("generating showcase assets...");
    createShowcaseAssets(assetsDir);
    const storyboard = showcaseStoryboard();
    writeFileSync(join(assetsDir, "showcase.osb"), `${storyboard}\n`);
    const soundtrack = join(assetsDir, "soundtrack.wav");
    writeSoundtrack(soundtrack);

    mkdirSync(VIDEO_DIR, { recursive: true });

    const mp4 = join(VIDEO_DIR, "showcase.mp4");
    console.log(`rendering ${mp4} ...`);
    const info = await client.media.exportStoryboardVideo(storyboard, assetsDir, mp4, 640, 480, {
        fps: 30,
        start: 0,
        end: 8,
        crf: 22,
        preset: VideoPreset.Medium,
        audioPath: soundtrack,
        onProgress: progressLogger("mp4"),
    });
    console.log(
        `  wrote ${mp4}: ${info.width}x${info.height}, ${info.duration}s, ${info.videoCodec}/${info.audioCodec}`,
    );

    const gif = join(VIDEO_DIR, "showcase.gif");
    console.log(`rendering ${gif} ...`);
    const gifInfo = client.media.exportStoryboardGIF(storyboard, assetsDir, gif, 480, 360, {
        fps: 12,
        start: 0,
        end: 4,
        onProgress: progressLogger("gif"),
    });
    console.log(`  wrote ${gif}: ${gifInfo.width}x${gifInfo.height}, ${gifInfo.duration}s`);

    const framesDir = join(VIDEO_DIR, "showcase-frames");
    console.log(`rendering ${framesDir} ...`);
    const frames = client.media.exportStoryboardFrames(storyboard, assetsDir, framesDir, 640, 480, {
        fps: 1,
        start: 1,
        end: 4,
        onProgress: progressLogger("frames"),
    });
    console.log(`  wrote ${frames.count} frames (${frames.pattern}) to ${framesDir}`);

    console.log(`\nwatch: ${mp4}`);
    console.log(`gif:   ${gif}`);
    console.log(`frames: ${framesDir}`);
}

interface RenderDefaults {
    width: number;
    height: number;
    fps: number;
    /** Explicit start time in seconds; omit to use the beatmap preview time. */
    start?: number;
    end?: number;
    audioPath?: string;
    beatmapPath?: string;
    mapsetPath?: string;
    hitobjects?: boolean;
    hitsounds?: boolean;
    mods?: string[];
    skinPath?: string;
    skinHitsounds?: boolean;
    crf?: number;
    preset?: keyof typeof VideoPreset;
}

type BeatmapModel = Awaited<ReturnType<typeof client.parsing.parseOsu>>;

function loadBeatmap(path: string): BeatmapModel {
    return client.parsing.parseOsu({ text: readFileSync(path, "utf8") });
}

function findHardestBeatmap(resourceDir: string): string | undefined {
    let best: { path: string; score: number } | undefined;
    try {
        for (const entry of readdirSync(resourceDir, { withFileTypes: true })) {
            if (!entry.isFile() || !entry.name.toLowerCase().endsWith(".osu")) continue;
            const path = join(resourceDir, entry.name);
            const beatmap = loadBeatmap(path);
            const score =
                beatmap.overallDifficulty * 100 +
                beatmap.approachRate +
                Math.min(beatmap.hitObjects.length, 9999) / 10000;
            if (!best || score > best.score) best = { path, score };
        }
    } catch {
        // Leave beatmap selection unset when the folder has no readable beatmaps.
    }
    return best?.path;
}

function findMapAudio(resourceDir: string): string | undefined {
    let best: { path: string; size: number } | undefined;
    try {
        for (const entry of readdirSync(resourceDir, { withFileTypes: true })) {
            if (!entry.isFile() || !/\.(mp3|ogg|wav|m4a)$/i.test(entry.name)) continue;
            const path = join(resourceDir, entry.name);
            const size = statSync(path).size;
            if (!best || size > best.size) best = { path, size };
        }
    } catch {
        // Missing resources still render (missing textures are skipped).
    }
    return best?.path;
}

async function renderFile(
    osbPath: string,
    resourceDir: string,
    output: string,
    defaults: RenderDefaults,
): Promise<void> {
    const text = readFileSync(osbPath, "utf8");
    const width = Math.round(numberOption("--width", defaults.width));
    const height = Math.round(numberOption("--height", defaults.height));
    const fps = numberOption("--fps", defaults.fps);
    const startOption = option("--start");
    const start =
        startOption !== undefined
            ? Number.parseFloat(startOption)
            : defaults.start;
    const crf = Math.round(numberOption("--crf", defaults.crf ?? 20));
    const endOption = option("--end");
    const end = endOption !== undefined ? Number.parseFloat(endOption) : defaults.end;
    const audioPath = option("--audio") ?? defaults.audioPath;
    const beatmapPath =
        option("--beatmap") ?? defaults.beatmapPath ?? findHardestBeatmap(resourceDir);
    const beatmap = beatmapPath ? loadBeatmap(beatmapPath) : undefined;
    const mapsetPath = option("--mapset") ?? defaults.mapsetPath;
    const hitobjects = process.argv.includes("--no-hitobjects")
        ? false
        : process.argv.includes("--hitobjects")
          ? true
          : defaults.hitobjects;
    const hitsounds = process.argv.includes("--no-hitsounds")
        ? false
        : process.argv.includes("--hitobjects")
          ? true
          : defaults.hitsounds;
    const modsOption = option("--mods");
    const mods = modsOption
        ? modsOption
              .split(",")
              .map((mod) => mod.trim())
              .filter(Boolean)
        : defaults.mods;
    const skinPath = option("--skin") ?? defaults.skinPath;
    const skinHitsounds = process.argv.includes("--skin-hitsounds") ? true : defaults.skinHitsounds;
    const presetName = (option("--preset") ??
        defaults.preset ??
        "medium") as keyof typeof VideoPreset;
    const options = {
        width,
        height,
        fps,
        ...(start !== undefined && Number.isFinite(start) ? { start } : {}),
        crf,
        ...(end !== undefined && Number.isFinite(end) ? { end } : {}),
        ...(audioPath ? { audioPath } : {}),
        ...(beatmap ? { beatmap } : {}),
        ...(mapsetPath ? { mapsetPath } : {}),
        ...(hitobjects !== undefined ? { hitobjects } : {}),
        ...(hitsounds !== undefined ? { hitsounds } : {}),
        ...(mods ? { mods } : {}),
        ...(skinPath ? { skinPath } : {}),
        ...(skinHitsounds !== undefined ? { skinHitsounds } : {}),
        ...(presetName in VideoPreset ? { preset: VideoPreset[presetName] } : {}),
        onProgress: progressLogger(output.endsWith(".gif") ? "gif" : "video"),
    };
    const parent = dirname(resolve(output));
    mkdirSync(parent, { recursive: true });
    if (/\.gif$/i.test(output)) {
        const info = client.media.exportStoryboardGIF(
            text,
            resourceDir,
            output,
            width,
            height,
            options,
        );
        console.log(`wrote ${output}: ${info.width}x${info.height}, ${info.duration}s`);
    } else {
        const info = await client.media.exportStoryboardVideo(
            text,
            resourceDir,
            output,
            width,
            height,
            options,
        );
        console.log(
            `wrote ${output}: ${info.width}x${info.height}, ${info.duration}s, ${info.videoCodec}/${info.audioCodec}`,
        );
    }
}

const VALUE_FLAGS = new Set([
    "--width",
    "--height",
    "--fps",
    "--start",
    "--end",
    "--audio",
    "--crf",
    "--preset",
    "--storyboard",
    "--resources",
    "--output",
    "--beatmap",
    "--mapset",
    "--mods",
    "--skin",
]);

function positionalArgs(args: string[]): string[] {
    const positional: string[] = [];
    for (let index = 0; index < args.length; index++) {
        const arg = args[index]!;
        if (arg.startsWith("--")) {
            if (VALUE_FLAGS.has(arg)) index++;
            continue;
        }
        positional.push(arg);
    }
    return positional;
}

async function renderExisting(positional: string[]): Promise<void> {
    const [osbPath, resourceDir, output] = positional;
    if (!osbPath || !resourceDir || !output) {
        throw new Error(
            "usage: tsx scripts/render-video.ts <storyboard.osb> <resourceDir> <output>",
        );
    }
    await renderFile(osbPath, resourceDir, output, {
        width: 640,
        height: 480,
        fps: 30,
    });
}

async function renderFull(positional: string[]): Promise<void> {
    const storyboard =
        option("--storyboard") ?? resolve("fixtures/storyboards/2301567/2301567.osb");
    const resourceDir =
        positional[0] ??
        option("--resources") ??
        process.env.OSBTK_VIDEO_RESOURCE_DIR ??
        resolve("fixtures/storyboards/2301567");
    const output =
        positional[1] ??
        option("--output") ??
        process.env.OSBTK_VIDEO_OUTPUT ??
        join(VIDEO_DIR, "angelic-layer-full.mp4");
    if (!existsSync(storyboard)) {
        throw new Error(`Angelic Layer storyboard not found: ${storyboard}`);
    }
    const audioPath = option("--audio") ?? findMapAudio(resourceDir);
    const beatmapPath = option("--beatmap") ?? findHardestBeatmap(resourceDir);
    if (!existsSync(join(resourceDir, "sb"))) {
        console.warn(
            `warning: no storyboard texture folder at ${join(resourceDir, "sb")}; pass the mapset folder or set OSBTK_VIDEO_RESOURCE_DIR for the artwork`,
        );
    }
    console.log(`rendering full Angelic Layer map from ${storyboard}`);
    console.log(`  resources: ${resourceDir}`);
    console.log(`  output:    ${output}`);
    if (audioPath) console.log(`  audio:     ${audioPath}`);
    if (beatmapPath) console.log(`  beatmap:   ${beatmapPath}`);
    await renderFile(storyboard, resourceDir, output, {
        width: 1920,
        height: 1080,
        fps: 30,
        end: 321,
        audioPath,
        beatmapPath,
        mapsetPath: resourceDir,
        hitobjects: true,
        hitsounds: true,
        mods: [],
    });
}

const args = process.argv.slice(2);
const mode = args[0];
if (mode === "full" || mode === "angelic" || mode === "angelic-layer") {
    await renderFull(positionalArgs(args.slice(1)));
} else if (positionalArgs(args).length >= 3) {
    await renderExisting(positionalArgs(args));
} else {
    await renderShowcase();
}
