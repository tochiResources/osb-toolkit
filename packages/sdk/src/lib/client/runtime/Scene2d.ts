import { Scene2dAPI } from '../../api/Scene2dAPI';
import type { Scene2dInput } from '../../models/Scene2dInput';
import type { Storyboard } from '../../models/Storyboard';
import type { Scene2dGenerateOptions } from '../options';
import { isScene2dGenerateOptions } from '../options';

/**
 * The clean `Scene2d` client.
 */
export class Scene2d {
    constructor(private readonly api: Scene2dAPI) {}

    static instanceOf(value: unknown): value is Scene2d {
        return value instanceof Scene2d;
    }

    /**
     * A `Scene2d.generate` request: a plain 2D scene.
     *
     * @param input The 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    async generate(input: Scene2dInput): Promise<Storyboard>;
    /**
     * A `Scene2d.generate` request: a plain 2D scene.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    async generate(options: Scene2dGenerateOptions): Promise<Storyboard>;
    async generate(optionsOrInput?: Scene2dGenerateOptions | Scene2dInput): Promise<Storyboard> {
        const options: Scene2dGenerateOptions = isScene2dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene2dGenerateOptions);
        return this.api.generate(options);
    }
}
