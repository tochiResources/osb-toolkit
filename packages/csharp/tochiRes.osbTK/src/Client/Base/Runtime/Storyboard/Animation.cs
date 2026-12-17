#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Animation` base client.
/// </summary>
public abstract class Animation : Sprite
{
    private readonly AnimationAPI animationApi;

    /// <summary>
    /// Creates a new abstract `Animation` base client.
    /// </summary>
    protected Animation(Configuration configuration, AnimationAPI api, SpriteAPI sprites, int layer, int sprite) : base(configuration, sprites, layer, sprite)
    {
        ClientConfiguration = configuration;
        this.animationApi = api;
    }

    /// <summary>
    /// Return the effective end time of the animation sprite in milliseconds.
    /// </summary>
    /// <returns>The animation's effective end time in milliseconds</returns>
    public double EndTime() => animationApi.EndTime(new Model.HandleRequest(this.layer, this.sprite)).Value;

    /// <summary>
    /// Return the frame index active at the requested time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(double Time) =>
        this.FrameAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// Return the frame index active at the requested time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(SpriteTimeOptions options) => animationApi.FrameAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    /// <summary>
    /// Return the animation sprite's initial state and frame metadata.
    /// </summary>
    /// <returns>The animation sprite's initial state and animation metadata</returns>
    public new Model.AnimationInfo Info() => animationApi.Info(new Model.HandleRequest(this.layer, this.sprite));

    /// <summary>
    /// Return the duration of one complete animation loop in milliseconds.
    /// </summary>
    /// <returns>The duration of one animation loop in milliseconds</returns>
    public double LoopDuration() => animationApi.LoopDuration(new Model.HandleRequest(this.layer, this.sprite)).Value;

    /// <summary>
    /// Sample the animation sprite's state at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The sampled animation sprite state</returns>
    public Model.AnimationState StateAt(double Time) =>
        this.StateAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// Sample the animation sprite's state at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The sampled animation sprite state</returns>
    public Model.AnimationState StateAt(SpriteTimeOptions options) => animationApi.StateAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time));

    /// <summary>
    /// Return the frame-numbered texture path active at the requested time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The frame-numbered texture path at the time</returns>
    public string TexturePathAt(double Time) =>
        this.TexturePathAt(new SpriteTimeOptions { Time = Time });

    /// <summary>
    /// Return the frame-numbered texture path active at the requested time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The frame-numbered texture path at the time</returns>
    public string TexturePathAt(SpriteTimeOptions options) => animationApi.TexturePathAt(new Model.SpriteTimeRequest(this.layer, this.sprite, options.Time)).Value;
}
