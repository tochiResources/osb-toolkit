#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Sprite2d` base client.
/// </summary>
public abstract class Sprite2d : Node2d
{
    private readonly Sprite2dAPI api;

    /// <summary>
    /// Creates a new abstract `Sprite2d` base client.
    /// </summary>
    protected Sprite2d(Configuration configuration, Sprite2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Object2d();
    }

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    public void Additive() =>
        this.Additive(new Object2dAdditiveOptions {  });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    public void Additive(Model.EasingValue easing) =>
        this.Additive(new Object2dAdditiveOptions { Easing = easing });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    public void Additive(Model.EasingValue easing, double startTime) =>
        this.Additive(new Object2dAdditiveOptions { Easing = easing, StartTime = startTime });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    public void Additive(Model.EasingValue easing, double startTime, double endTime) =>
        this.Additive(new Object2dAdditiveOptions { Easing = easing, StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="additive">Whether additive blending is enabled.</param>
    public void Additive(Model.EasingValue easing, double startTime, double endTime, bool? additive) =>
        this.Additive(new Object2dAdditiveOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Additive = additive });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="options">An additive-blend mutation request for a 2D sprite.</param>
    public void Additive(Object2dAdditiveOptions options)
    {
        (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Object2dAdditiveRequest(additive: options.Additive, easing: options.Easing, endTime: options.EndTime, varObject: BindModel<Model.Object2d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Return whether the 2d sprite is additive at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return whether the 2d sprite is additive at a time.</returns>
    public bool AdditiveAt(double time) =>
        this.AdditiveAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Return whether the 2d sprite is additive at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return whether the 2d sprite is additive at a time.</returns>
    public bool AdditiveAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AdditiveAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 2D sprite's static configuration (the node configuration plus its texture).</param>
    /// <returns>Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Sprite2dInfo Configure(Sprite2dConfigureOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Sprite2dConfigureRequest(commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, name: options.Name, varObject: BindModel<Model.Object2d>(this.RawValue), origin: options.Origin, texturePath: options.TexturePath));

    /// <summary>
    /// Return the 2d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(double time) =>
        this.DofAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Return the 2d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 2d sprite's identity, transform, texture and fallback information.
    /// </summary>
    /// <returns>Return the 2d sprite's identity, transform, texture and fallback information.</returns>
    public new Model.Sprite2dInfo Info() => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(varObject: BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return the 2d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(double time) =>
        this.LodAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Return the 2d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite2dState StateAt(double time) =>
        this.StateAt(new Object2dStateOptions { Time = time });

    /// <summary>
    /// Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite2dState StateAt(Object2dStateOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(node: BindModel<Model.Node2d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 2d sprite's active texture path at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d sprite's active texture path at a time.</returns>
    public string TexturePathAt(double time) =>
        this.TexturePathAt(new Object2dTimeOptions { Time = time });

    /// <summary>
    /// Return the 2d sprite's active texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d sprite's active texture path at a time.</returns>
    public string TexturePathAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TexturePathAt(new Model.Object2dTimeRequest(varObject: BindModel<Model.Object2d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Write the 2d sprite as .osb text.
    /// </summary>
    /// <returns>Write the 2d sprite as .osb text.</returns>
    public string WriteOsb() =>
        this.WriteOsb(new Object2dWriteOsbOptions {  });

    /// <summary>
    /// Write the 2d sprite as .osb text.
    /// </summary>
    /// <param name="exportSettings">Optional writer/export settings.</param>
    /// <returns>Write the 2d sprite as .osb text.</returns>
    public string WriteOsb(Model.ExportSettings exportSettings) =>
        this.WriteOsb(new Object2dWriteOsbOptions { ExportSettings = exportSettings });

    /// <summary>
    /// Write the 2d sprite as .osb text.
    /// </summary>
    /// <param name="options">A `.osb` write request for a 2D object.</param>
    /// <returns>Write the 2d sprite as .osb text.</returns>
    public string WriteOsb(Object2dWriteOsbOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WriteOsb(new Model.Object2dWriteOsbRequest(exportSettings: options.ExportSettings, varObject: BindModel<Model.Object2d>(this.RawValue))).Value;
}
