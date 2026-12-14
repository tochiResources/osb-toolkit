#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Animation` client.
/// </summary>
public sealed class Animation
{
    private readonly AnimationAPI api;
    private readonly int layer;
    private readonly int sprite;

    public Animation(AnimationAPI api, int layer, int sprite)
    {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    public static bool InstanceOf(object value) => value is Animation;

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(double Time) =>
        FrameAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(SpriteTimeOptions options) => api.FrameAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The sprite's animation metadata</returns>
    public Model.AnimationMeta Info() => api.Info(new Model.HandleRequest(this.layer, this.sprite));
}
