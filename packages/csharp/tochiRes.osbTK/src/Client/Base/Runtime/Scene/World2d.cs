#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using World2dRuntime = global::tochiRes.osbTK.Client.Runtime.World2d;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `World2d` base client.
/// </summary>
public abstract class World2d : World
{
    private readonly World2dAPI api;

    /// <summary>
    /// Creates a new abstract `World2d` base client.
    /// </summary>
    protected World2d(Configuration configuration, World2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.World();
    }

    /// <summary>
    /// Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
    /// </summary>
    /// <returns>Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.</returns>
    public World2dRuntime Create() =>
        this.Create(new WorldCreateOptions {  });

    /// <summary>
    /// Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <returns>Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.</returns>
    public World2dRuntime Create(List<Model.Node3d> children) =>
        this.Create(new WorldCreateOptions { Children = children });

    /// <summary>
    /// Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
    /// </summary>
    /// <param name="children">Top-level nodes hosted by the world; they inherit the world node transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.</returns>
    public World2dRuntime Create(List<Model.Node3d> children, WorldCreateOptions options)
    {
        options.Children = children;
        return this.Create(options);
    }

    /// <summary>
    /// Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
    /// </summary>
    /// <param name="options">Wire request for `World.create` / `Generator.createWorld` with its payload fields.</param>
    /// <returns>Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.</returns>
    public World2dRuntime Create(WorldCreateOptions options) => (World2dRuntime)CreateValueClient("World2d", (new World2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Create(new Model.WorldCreateRequest(children: options.Children, color: options.Color, name: options.Name, opacity: options.Opacity, orientation: options.Orientation, pivot: options.Pivot, position: options.Position, rotation: options.Rotation, rotationX: options.RotationX, rotationY: options.RotationY, rotationZ: options.RotationZ, scale: options.Scale, space: options.Space, timeline: options.Timeline, zDepth: options.ZDepth)));
}
