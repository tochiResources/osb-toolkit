#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Render` base client.
/// </summary>
public abstract class Render
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Render` API client bound to the stateless native bridge.</summary>
    protected static RenderAPI Api =>
        new RenderAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
    /// </summary>
    /// <param name="project">The After Effects project.</param>
    /// <returns>The plan</returns>
    public static Model.BakePlan PlanBakes(Model.AeProject project) =>
        PlanBakes(new RenderPlanBakesOptions { Project = project });

    /// <summary>
    /// Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
    /// </summary>
    /// <param name="project">The After Effects project.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The plan</returns>
    public static Model.BakePlan PlanBakes(Model.AeProject project, RenderPlanBakesOptions options)
    {
        options.Project = project;
        return PlanBakes(options);
    }

    /// <summary>
    /// Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.
    /// </summary>
    /// <param name="options">`Render.planBakes`.</param>
    /// <returns>The plan</returns>
    public static Model.BakePlan PlanBakes(RenderPlanBakesOptions options) => Api.PlanBakes(new Model.RenderPlanBakesRequest(options: options.Options, project: options.Project));
}
