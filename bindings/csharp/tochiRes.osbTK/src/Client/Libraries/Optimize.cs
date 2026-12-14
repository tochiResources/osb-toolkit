#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The clean `Optimize` client.
/// </summary>
public sealed class Optimize
{
    private readonly OptimizeAPI api;

    public Optimize(OptimizeAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Optimize;

    /// <summary>
    /// An `.osb` optimization request.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeOsb(Model.OptimizeOptionsInput Options, string Text) =>
        this.OptimizeOsb(new OptimizeOptions { Options = Options, Text = Text });

    /// <summary>
    /// An `.osb` optimization request.
    /// </summary>
    /// <param name="options">An `.osb` optimization request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeOsb(OptimizeOptions options) => api.OptimizeOsb(new Model.OptimizeRequest(options.Options, options.Text));

    /// <summary>
    /// An `.osu` optimization request.
    /// </summary>
    /// <param name="Text">The `.osu` beatmap text.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public Model.OptimizeOsuResult OptimizeOsu(string Text) =>
        this.OptimizeOsu(new OptimizeOsuOptions { Text = Text });

    /// <summary>
    /// An `.osu` optimization request.
    /// </summary>
    /// <param name="options">An `.osu` optimization request.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public Model.OptimizeOsuResult OptimizeOsu(OptimizeOsuOptions options) => api.OptimizeOsu(new Model.OptimizeOsuRequest(options.Text));

    /// <summary>
    /// A live-model optimization/export request.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeStoryboard(Model.OptimizeOptionsInput Options, Model.Storyboard Storyboard) =>
        this.OptimizeStoryboard(new OptimizeStoryboardOptions { Options = Options, Storyboard = Storyboard });

    /// <summary>
    /// A live-model optimization/export request.
    /// </summary>
    /// <param name="options">A live-model optimization/export request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeStoryboard(OptimizeStoryboardOptions options) => api.OptimizeStoryboard(new Model.OptimizeStoryboardRequest(options.Options, options.Storyboard));
}
