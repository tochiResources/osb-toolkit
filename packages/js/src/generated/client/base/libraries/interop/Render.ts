import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { RenderAPI } from '../../../../api/interop/RenderAPI';
import type { AeProject } from '../../../../models/interop/AeProject';
import type { BakePlan } from '../../../../models/interop/BakePlan';
import type { RenderPlanBakesOptions } from '../../../options';
import { isRenderPlanBakesOptions } from '../../../options';

/**
 * The stateless osbClient `Render` base client.
 */
export abstract class Render {
    /** The stateless native bridge configuration resolved by the `Render` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Render` must be bound to a stateless native bridge.');
    }

    /** The generated `Render` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Render` must be bound to a stateless native bridge.');
    }

    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param project The After Effects project.
     *
     * @returns The plan
     */
    static planBakes(project: AeProject): BakePlan;
    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param project The After Effects project.
     * @param options The remaining options (`options`).
     *
     * @returns The plan
     */
    static planBakes(project: AeProject, options?: Omit<RenderPlanBakesOptions, 'project'>): BakePlan;
    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param options `Render.planBakes`.
     *
     * @returns The plan
     */
    static planBakes(options: RenderPlanBakesOptions): BakePlan;
    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param options `Render.planBakes`.
     *
     * @returns The plan
     */
    static planBakes(...args: unknown[]): BakePlan {
        const options: RenderPlanBakesOptions =
            args.length === 1 && isRenderPlanBakesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ project: args[0] } as RenderPlanBakesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), project: args[0] } as RenderPlanBakesOptions)
            : (() => {
                  throw new TypeError(`planBakes: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new RenderAPI(this.configuration).planBakes(options));
    }
}
