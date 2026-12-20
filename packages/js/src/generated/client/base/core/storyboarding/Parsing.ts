import type { Configuration } from '../../../../runtime';
import { ParsingAPI } from '../../../../api/storyboarding/ParsingAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { ParseOsbResult } from '../../../../models/api/parsing/ParseOsbResult';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import { BeatmapFromJSON } from '../../../../models/beatmap/Beatmap';
import { Node3dFromJSON } from '../../../../models/storyboard/Node3d';
import { ParseBytesRequestToJSON } from '../../../../models/api/parsing/ParseBytesRequest';
import { ParseObjRequestToJSON } from '../../../../models/api/parsing/ParseObjRequest';
import { ParseOsbResultFromJSON } from '../../../../models/api/parsing/ParseOsbResult';
import { StoryboardFromJSON } from '../../../../models/storyboard/Storyboard';
import { TextRequestToJSON } from '../../../../models/api/text/TextRequest';
import type { ParseBytesOptions, ParseObjOptions, TextRequestOptions } from '../../../options';
import { isParseBytesOptions, isParseObjOptions, isTextRequestOptions } from '../../../options';

/**
 * The stateless osbClient `Parsing` base client.
 */
export abstract class Parsing {
    /** The stateless native bridge configuration resolved by the `Parsing` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Parsing` must be bound to a stateless native bridge.');
    }

    /** The generated `Parsing` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Parsing` must be bound to a stateless native bridge.');
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(bytes: number[]): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(bytes: number[], options?: Omit<ParseBytesOptions, 'bytes'>): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(options: ParseBytesOptions): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(...args: unknown[]): Promise<Node3d> {
        const options: ParseBytesOptions =
            args.length === 1 && isParseBytesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ bytes: args[0] } as ParseBytesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), bytes: args[0] } as ParseBytesOptions)
            : (() => {
                  throw new TypeError(`parseGltf: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseGltf(options);
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * Synchronous variant of `parseGltf`.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static parseGltfSync(bytes: number[]): Node3d;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * Synchronous variant of `parseGltf`.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static parseGltfSync(bytes: number[], options?: Omit<ParseBytesOptions, 'bytes'>): Node3d;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * Synchronous variant of `parseGltf`.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseGltfSync(options: ParseBytesOptions): Node3d;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * Synchronous variant of `parseGltf`.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseGltfSync(...args: unknown[]): Node3d {
        const options: ParseBytesOptions =
            args.length === 1 && isParseBytesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ bytes: args[0] } as ParseBytesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), bytes: args[0] } as ParseBytesOptions)
            : (() => {
                  throw new TypeError(`parseGltf: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Parsing.parseGltf', ParseBytesRequestToJSON(options), Node3dFromJSON);
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(text: string): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static async parseObj(text: string, options?: Omit<ParseObjOptions, 'text'>): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(options: ParseObjOptions): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(...args: unknown[]): Promise<Node3d> {
        const options: ParseObjOptions =
            args.length === 1 && isParseObjOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as ParseObjOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), text: args[0] } as ParseObjOptions)
            : (() => {
                  throw new TypeError(`parseObj: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseObj(options);
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * Synchronous variant of `parseObj`.
     *
     * @param text The OBJ text.
     *
     * @returns The parsed mesh node
     */
    static parseObjSync(text: string): Node3d;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * Synchronous variant of `parseObj`.
     *
     * @param text The OBJ text.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static parseObjSync(text: string, options?: Omit<ParseObjOptions, 'text'>): Node3d;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * Synchronous variant of `parseObj`.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseObjSync(options: ParseObjOptions): Node3d;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * Synchronous variant of `parseObj`.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseObjSync(...args: unknown[]): Node3d {
        const options: ParseObjOptions =
            args.length === 1 && isParseObjOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as ParseObjOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), text: args[0] } as ParseObjOptions)
            : (() => {
                  throw new TypeError(`parseObj: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Parsing.parseObj', ParseObjRequestToJSON(options), Node3dFromJSON);
    }

    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    static async parseOsb(text: string): Promise<ParseOsbResult>;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static async parseOsb(options: TextRequestOptions): Promise<ParseOsbResult>;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static async parseOsb(...args: unknown[]): Promise<ParseOsbResult> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseOsb: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseOsb(options);
    }

    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * Synchronous variant of `parseOsb`.
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    static parseOsbSync(text: string): ParseOsbResult;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * Synchronous variant of `parseOsb`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static parseOsbSync(options: TextRequestOptions): ParseOsbResult;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * Synchronous variant of `parseOsb`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static parseOsbSync(...args: unknown[]): ParseOsbResult {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseOsb: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Parsing.parseOsb', TextRequestToJSON(options), ParseOsbResultFromJSON);
    }

    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    static async parseOsu(text: string): Promise<Beatmap>;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static async parseOsu(options: TextRequestOptions): Promise<Beatmap>;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static async parseOsu(...args: unknown[]): Promise<Beatmap> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseOsu: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseOsu(options);
    }

    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * Synchronous variant of `parseOsu`.
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    static parseOsuSync(text: string): Beatmap;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * Synchronous variant of `parseOsu`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static parseOsuSync(options: TextRequestOptions): Beatmap;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * Synchronous variant of `parseOsu`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static parseOsuSync(...args: unknown[]): Beatmap {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseOsu: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Parsing.parseOsu', TextRequestToJSON(options), BeatmapFromJSON);
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(bytes: number[]): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static async parseStl(bytes: number[], options?: Omit<ParseBytesOptions, 'bytes'>): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(options: ParseBytesOptions): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(...args: unknown[]): Promise<Node3d> {
        const options: ParseBytesOptions =
            args.length === 1 && isParseBytesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ bytes: args[0] } as ParseBytesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), bytes: args[0] } as ParseBytesOptions)
            : (() => {
                  throw new TypeError(`parseStl: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseStl(options);
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * Synchronous variant of `parseStl`.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static parseStlSync(bytes: number[]): Node3d;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * Synchronous variant of `parseStl`.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static parseStlSync(bytes: number[], options?: Omit<ParseBytesOptions, 'bytes'>): Node3d;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * Synchronous variant of `parseStl`.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseStlSync(options: ParseBytesOptions): Node3d;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * Synchronous variant of `parseStl`.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseStlSync(...args: unknown[]): Node3d {
        const options: ParseBytesOptions =
            args.length === 1 && isParseBytesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ bytes: args[0] } as ParseBytesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), bytes: args[0] } as ParseBytesOptions)
            : (() => {
                  throw new TypeError(`parseStl: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Parsing.parseStl', ParseBytesRequestToJSON(options), Node3dFromJSON);
    }

    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param text The text payload.
     *
     * @returns The parsed storyboard
     */
    static async parseStoryboard(text: string): Promise<Storyboard>;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed storyboard
     */
    static async parseStoryboard(options: TextRequestOptions): Promise<Storyboard>;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed storyboard
     */
    static async parseStoryboard(...args: unknown[]): Promise<Storyboard> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseStoryboard: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseStoryboard(options);
    }

    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * Synchronous variant of `parseStoryboard`.
     *
     * @param text The text payload.
     *
     * @returns The parsed storyboard
     */
    static parseStoryboardSync(text: string): Storyboard;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * Synchronous variant of `parseStoryboard`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed storyboard
     */
    static parseStoryboardSync(options: TextRequestOptions): Storyboard;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * Synchronous variant of `parseStoryboard`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed storyboard
     */
    static parseStoryboardSync(...args: unknown[]): Storyboard {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`parseStoryboard: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Parsing.parseStoryboard', TextRequestToJSON(options), StoryboardFromJSON);
    }
}
