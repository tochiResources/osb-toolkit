#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Scene3d` client.
/// </summary>
public sealed class Scene3d
{
    private readonly Scene3dAPI api;

    public Scene3d(Scene3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Scene3d;

    /// <summary>
    /// A `Scene3d.generate` request: a plain 3D scene.
    /// </summary>
    /// <param name="Input">The 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public BakedStoryboard Generate(Scene3dInput Input) =>
        Generate(new Scene3dGenerateOptions { Input = Input });

    /// <summary>
    /// A `Scene3d.generate` request: a plain 3D scene.
    /// </summary>
    /// <param name="options">A `Scene3d.generate` request: a plain 3D scene.</param>
    /// <returns>Baked command spans</returns>
    public BakedStoryboard Generate(Scene3dGenerateOptions options) => api.Generate(new Scene3dGenerateRequest(options.Input));
}
