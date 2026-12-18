#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Sprite3d` base client.
/// </summary>
public abstract class Sprite3d : Node3d
{
    private readonly Sprite3dAPI api;

    /// <summary>
    /// Creates a new abstract `Sprite3d` base client.
    /// </summary>
    protected Sprite3d(Configuration configuration, Sprite3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Node3d();
    }

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    public void Additive() =>
        this.Additive(new Object3dAdditiveOptions {  });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    public void Additive(Model.EasingValue easing) =>
        this.Additive(new Object3dAdditiveOptions { Easing = easing });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    public void Additive(Model.EasingValue easing, double startTime) =>
        this.Additive(new Object3dAdditiveOptions { Easing = easing, StartTime = startTime });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    public void Additive(Model.EasingValue easing, double startTime, double endTime) =>
        this.Additive(new Object3dAdditiveOptions { Easing = easing, StartTime = startTime, EndTime = endTime });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="startTime">The command start time in milliseconds.</param>
    /// <param name="endTime">The command end time in milliseconds.</param>
    /// <param name="additive">Whether additive blending is enabled.</param>
    public void Additive(Model.EasingValue easing, double startTime, double endTime, bool? additive) =>
        this.Additive(new Object3dAdditiveOptions { Easing = easing, StartTime = startTime, EndTime = endTime, Additive = additive });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="options">An additive-blend mutation request for a 3D sprite.</param>
    public void Additive(Object3dAdditiveOptions options)
    {
        (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Object3dAdditiveRequest(additive: options.Additive, easing: options.Easing, endTime: options.EndTime, varObject: BindModel<Model.Object3d>(this.RawValue), startTime: options.StartTime));
    }

    /// <summary>
    /// Return whether the 3d sprite is additive at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return whether the 3d sprite is additive at a time.</returns>
    public bool AdditiveAt(double time) =>
        this.AdditiveAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return whether the 3d sprite is additive at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return whether the 3d sprite is additive at a time.</returns>
    public bool AdditiveAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AdditiveAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
    /// </summary>
    /// <param name="options">Set a 3D sprite's static configuration (the node configuration plus its texture).</param>
    /// <returns>Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.</returns>
    public Model.Sprite3dInfo Configure(Sprite3dConfigureOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Sprite3dConfigureRequest(commandSplitThreshold: options.CommandSplitThreshold, dofDisabled: options.DofDisabled, dofLevel: options.DofLevel, exclude: options.Exclude, layer: options.Layer, lodDisabled: options.LodDisabled, lodLevel: options.LodLevel, name: options.Name, varObject: BindModel<Model.Object3d>(this.RawValue), origin: options.Origin, pivot: options.Pivot, sortIndex: options.SortIndex, sorter: options.Sorter, texturePath: options.TexturePath, zDepth: options.ZDepth));

    /// <summary>
    /// Return the 3d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(double time) =>
        this.DofAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 3d sprite's identity, transform, texture and fallback information.
    /// </summary>
    /// <returns>Return the 3d sprite's identity, transform, texture and fallback information.</returns>
    public new Model.Sprite3dInfo Info() => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(varObject: BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return the 3d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(double time) =>
        this.LodAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite3dState StateAt(double time) =>
        this.StateAt(new Object3dStateOptions { Time = time });

    /// <summary>
    /// Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite3dState StateAt(Object3dStateOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(node: BindModel<Model.Node3d>(this.RawValue), time: options.Time));

    /// <summary>
    /// Return the 3d sprite's active texture path at a time.
    /// </summary>
    /// <param name="time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d sprite's active texture path at a time.</returns>
    public string TexturePathAt(double time) =>
        this.TexturePathAt(new Object3dTimeOptions { Time = time });

    /// <summary>
    /// Return the 3d sprite's active texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d sprite's active texture path at a time.</returns>
    public string TexturePathAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TexturePathAt(new Model.Object3dTimeRequest(varObject: BindModel<Model.Object3d>(this.RawValue), time: options.Time)).Value;

    /// <summary>
    /// Write the 3d sprite as .osb text.
    /// </summary>
    /// <returns>Write the 3d sprite as .osb text.</returns>
    public string WriteOsb() =>
        this.WriteOsb(new Object3dWriteOsbOptions {  });

    /// <summary>
    /// Write the 3d sprite as .osb text.
    /// </summary>
    /// <param name="exportSettings">Optional writer/export settings.</param>
    /// <returns>Write the 3d sprite as .osb text.</returns>
    public string WriteOsb(Model.ExportSettings exportSettings) =>
        this.WriteOsb(new Object3dWriteOsbOptions { ExportSettings = exportSettings });

    /// <summary>
    /// Write the 3d sprite as .osb text.
    /// </summary>
    /// <param name="options">A `.osb` write request for a 3D object.</param>
    /// <returns>Write the 3d sprite as .osb text.</returns>
    public string WriteOsb(Object3dWriteOsbOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WriteOsb(new Model.Object3dWriteOsbRequest(exportSettings: options.ExportSettings, varObject: BindModel<Model.Object3d>(this.RawValue))).Value;
}
