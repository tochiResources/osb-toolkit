// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-context.ts

import { join } from "node:path";

import { createStoryboard, createClient } from "@tochii/osb-sdk-js";

import { attempt, createTempRoot, writeWav } from "../helpers";

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot("runtime-context", client);
    const wavPath = join(root, "tone.wav");
    await writeWav(wavPath, client);
    const projectFile = join(root, "project.txt");
    await client.io.writeString(projectFile, "project metadata");

    try {
        createStoryboard({ width: 640, height: 480 }, (generator) => {
            const context = generator.configureContext({
                name: "ExampleEffect",
                baseName: "map",
                storyboardFolder: "sb",
                multithreaded: false,
                randomSeed: 42,
                projectPath: root,
                mapsetPath: root,
            });
            const info = generator.contextInfo();
            generator.log("runtime example");
            generator.log("second line");
            const logText = generator.logText();
            generator.setLog("reset");
            generator.addDependency("dep.txt");
            const watched = generator.isWatched("dep.txt");
            const seeded = generator.seed(123);
            const seed = generator.randomSeed();
            const random = generator.random({ max: 10, min: 0 });
            const randomInt = generator.randomInt({
                max: 10,
                min: 0,
            });
            const audioDuration = attempt("Generator.loadAudio", () =>
                generator.loadAudio(wavPath),
            );
            const fft = generator.getFft({ time: 0, magnitudes: 4 });
            const fftFrequency = generator.getFftFrequency({
                customFrequency: 800,
            });
            const projectText = attempt("Generator.readProjectFile", () =>
                generator.readProjectFile(projectFile),
            );

            console.log({
                context: context.name,
                info: info.name,
                logText,
                watched,
                seeded: seeded.seed,
                seed: seed.seed,
                random,
                randomInt: randomInt.value,
                audioDuration:
                    typeof audioDuration === "number" ? audioDuration : audioDuration.unavailable,
                fftBins: fft.magnitudes.length,
                fftFrequency,
                projectText,
            });
        });
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
