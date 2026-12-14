#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Scene2d` client.
/// </summary>
public sealed class Scene2d
{
    private readonly Scene2dAPI api;

    public Scene2d(Scene2dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Scene2d;

    /// <summary>
    /// A `Scene2d.generate` request: a plain 2D scene.
    /// </summary>
    /// <param name="Input">The 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public Storyboard Generate(Scene2dInput Input) =>
        Generate(new Scene2dGenerateOptions { Input = Input });

    /// <summary>
    /// A `Scene2d.generate` request: a plain 2D scene.
    /// </summary>
    /// <param name="options">A `Scene2d.generate` request: a plain 2D scene.</param>
    /// <returns>The baked 2D storyboard</returns>
    public Storyboard Generate(Scene2dGenerateOptions options) => api.Generate(new Scene2dGenerateRequest(options.Input));
}
