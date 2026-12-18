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
    /// Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.
    /// </summary>
    /// <param name="options">Set a sprite's (or animation's) static configuration: name, export flags and After Effects-style in/out points. Output clips the commands to the points: commands crossing a point are split there and the state at the in point is held, like a texture switch, so motion stays continuous.</param>
    /// <returns>The configured animation information</returns>
    public Model.AnimationInfo Configure(SpriteConfigureOptions options) => animationApi.Configure(new Model.SpriteConfigureRequest(commandSplitThreshold: options.CommandSplitThreshold, exclude: options.Exclude, inPoint: options.InPoint, layer: this.layer, name: options.Name, outPoint: options.OutPoint, sprite: this.sprite));

    /// <summary>
    /// Return the effective end time of the animation sprite in milliseconds.
    /// </summary>
    /// <returns>The animation's effective end time in milliseconds</returns>
    public double EndTime() => animationApi.EndTime(new Model.HandleRequest(layer: this.layer, sprite: this.sprite)).Value;

    /// <summary>
    /// Return the frame index active at the requested time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(double time) =>
        this.FrameAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Return the frame index active at the requested time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The active animation frame</returns>
    public Model.FrameIndexResult FrameAt(SpriteTimeOptions options) => animationApi.FrameAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time));

    /// <summary>
    /// Return the animation sprite's initial state and frame metadata.
    /// </summary>
    /// <returns>The animation sprite's initial state and animation metadata</returns>
    public new Model.AnimationInfo Info() => animationApi.Info(new Model.HandleRequest(layer: this.layer, sprite: this.sprite));

    /// <summary>
    /// Return the duration of one complete animation loop in milliseconds.
    /// </summary>
    /// <returns>The duration of one animation loop in milliseconds</returns>
    public double LoopDuration() => animationApi.LoopDuration(new Model.HandleRequest(layer: this.layer, sprite: this.sprite)).Value;

    /// <summary>
    /// Sample the animation sprite's state at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The sampled animation sprite state</returns>
    public Model.AnimationState StateAt(double time) =>
        this.StateAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Sample the animation sprite's state at a time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The sampled animation sprite state</returns>
    public Model.AnimationState StateAt(SpriteTimeOptions options) => animationApi.StateAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time));

    /// <summary>
    /// Return the frame-numbered texture path active at the requested time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>The frame-numbered texture path at the time</returns>
    public string TexturePathAt(double time) =>
        this.TexturePathAt(new SpriteTimeOptions { Time = time });

    /// <summary>
    /// Return the frame-numbered texture path active at the requested time.
    /// </summary>
    /// <param name="options">A sprite handle pair plus a sample time.</param>
    /// <returns>The frame-numbered texture path at the time</returns>
    public string TexturePathAt(SpriteTimeOptions options) => animationApi.TexturePathAt(new Model.SpriteTimeRequest(layer: this.layer, sprite: this.sprite, time: options.Time)).Value;
}
