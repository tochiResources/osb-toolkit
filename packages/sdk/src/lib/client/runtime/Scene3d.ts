import { Scene3dAPI } from '../../api/Scene3dAPI';
import type { BakedStoryboard } from '../../models/BakedStoryboard';
import type { Scene3dInput } from '../../models/Scene3dInput';
import type { Scene3dGenerateOptions } from '../options';
import { isScene3dGenerateOptions } from '../options';

/**
 * The clean `Scene3d` client.
 */
export class Scene3d {
    constructor(private readonly api: Scene3dAPI) {}

    static instanceOf(value: unknown): value is Scene3d {
        return value instanceof Scene3d;
    }

    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param input The 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(input: Scene3dInput): Promise<BakedStoryboard>;
    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(options: Scene3dGenerateOptions): Promise<BakedStoryboard>;
    async generate(optionsOrInput?: Scene3dGenerateOptions | Scene3dInput): Promise<BakedStoryboard> {
        const options: Scene3dGenerateOptions = isScene3dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene3dGenerateOptions);
        return this.api.generate(options);
    }
}
