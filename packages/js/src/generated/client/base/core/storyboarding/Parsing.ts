import type { Configuration } from '../../../../runtime';
import { ParsingAPI } from '../../../../api/storyboarding/ParsingAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { ParseOsbResult } from '../../../../models/api/parsing/ParseOsbResult';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { ParseBytesOptions, ParseObjOptions, ParseStoryboardOptions, TextRequestOptions } from '../../../options';
import { isParseBytesOptions, isParseObjOptions, isParseStoryboardOptions, isTextRequestOptions } from '../../../options';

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
    static parseGltf(bytes: Uint8Array): Node3d;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static parseGltf(bytes: Uint8Array, options?: Omit<ParseBytesOptions, 'bytes'>): Node3d;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseGltf(options: ParseBytesOptions): Node3d;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseGltf(...args: unknown[]): Node3d {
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
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @returns The parsed mesh node
     */
    static parseObj(text: string): Node3d;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static parseObj(text: string, options?: Omit<ParseObjOptions, 'text'>): Node3d;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseObj(options: ParseObjOptions): Node3d;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseObj(...args: unknown[]): Node3d {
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
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    static parseOsb(text: string): ParseOsbResult;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static parseOsb(options: TextRequestOptions): ParseOsbResult;
    /**
     * Parse .osb storyboard text into a sprite-count summary.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    static parseOsb(...args: unknown[]): ParseOsbResult {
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
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    static parseOsu(text: string): Beatmap;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static parseOsu(options: TextRequestOptions): Beatmap;
    /**
     * Parse .osu beatmap text into the typed beatmap model.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    static parseOsu(...args: unknown[]): Beatmap {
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
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static parseStl(bytes: Uint8Array): Node3d;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param options The remaining options (`parseOptions`).
     *
     * @returns The parsed mesh node
     */
    static parseStl(bytes: Uint8Array, options?: Omit<ParseBytesOptions, 'bytes'>): Node3d;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseStl(options: ParseBytesOptions): Node3d;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static parseStl(...args: unknown[]): Node3d {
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
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param text The `.osb` or `.osu [Events]` text payload.
     *
     * @returns The parsed storyboard
     */
    static parseStoryboard(text: string): Storyboard;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param text The `.osb` or `.osu [Events]` text payload.
     * @param options The remaining options (`detectLoops`).
     *
     * @returns The parsed storyboard
     */
    static parseStoryboard(text: string, options?: Omit<ParseStoryboardOptions, 'text'>): Storyboard;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param options A request parsing storyboard text into the storyboard model.
     *
     * @returns The parsed storyboard
     */
    static parseStoryboard(options: ParseStoryboardOptions): Storyboard;
    /**
     * Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
     *
     * @param options A request parsing storyboard text into the storyboard model.
     *
     * @returns The parsed storyboard
     */
    static parseStoryboard(...args: unknown[]): Storyboard {
        const options: ParseStoryboardOptions =
            args.length === 1 && isParseStoryboardOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as ParseStoryboardOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), text: args[0] } as ParseStoryboardOptions)
            : (() => {
                  throw new TypeError(`parseStoryboard: unsupported arguments`);
              })();
        return new ParsingAPI(this.configuration).parseStoryboard(options);
    }
}
