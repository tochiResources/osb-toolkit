#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Animation` client.
/// </summary>
public class Animation : Sprite
{
    private readonly AnimationAPI animationApi;

    public Animation(AnimationAPI animationApi, SpriteAPI sprites, int layer, int sprite) : base(sprites, layer, sprite)
    {
        this.animationApi = animationApi;
    }

    new public static bool InstanceOf(object value) => value is Animation;

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The animation's effective end time in milliseconds</returns>
    public double EndTime() => animationApi.EndTime(new Model.HandleRequest(this.layer, this.sprite)).Value;

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(double Time) =>
        this.FrameAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(SpriteTimeOptions options) => animationApi.FrameAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The animation sprite's initial state and animation metadata</returns>
    public new Model.SpriteInfo Info() => animationApi.Info(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <returns>The duration of one animation loop in milliseconds</returns>
    public double LoopDuration() => animationApi.LoopDuration(new Model.HandleRequest(this.layer, this.sprite)).Value;

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The frame-numbered texture path at the time</returns>
    public string TexturePathAt(double Time) =>
        this.TexturePathAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// A sprite handle pair plus a sample time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The frame-numbered texture path at the time</returns>
    public string TexturePathAt(SpriteTimeOptions options) => animationApi.TexturePathAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time)).Value;
}
