package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.RenderAPI;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.BakePlan;
import moe.tochi.osbtk.model.BakePlanOptions;
import moe.tochi.osbtk.model.RenderPlanBakesRequest;
import moe.tochi.osbtk.client.RenderPlanBakesOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Render` base client.
 */
public abstract class Render {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param project The After Effects project.
     *
     * @return The plan
     */
    public static moe.tochi.osbtk.model.BakePlan planBakes(AeProject project) throws ApiException {
        return planBakes(RenderPlanBakesOptions.builder().project(project).build());
    }

    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param project The After Effects project.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The plan
     */
    public static moe.tochi.osbtk.model.BakePlan planBakes(AeProject project, RenderPlanBakesOptions.Builder options) throws ApiException {
        return planBakes(options.project(project).build());
    }

    /**
     * Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
     *
     * @param options `Render.planBakes`.
     *
     * @return The plan
     */
    public static moe.tochi.osbtk.model.BakePlan planBakes(RenderPlanBakesOptions options) throws ApiException {
        return new RenderAPI(configuration()).planBakes(new RenderPlanBakesRequest()
            .options(options.options)
            .project(options.project));
    }
}
