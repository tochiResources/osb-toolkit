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
    /// <param name="Easing">The easing function.</param>
    public void Additive(Model.EasingValue Easing) =>
        this.Additive(new Object3dAdditiveOptions { Easing = Easing });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Additive(Model.EasingValue Easing, double StartTime) =>
        this.Additive(new Object3dAdditiveOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Additive(new Object3dAdditiveOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Additive">Whether additive blending is enabled.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime, bool? Additive) =>
        this.Additive(new Object3dAdditiveOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Additive = Additive });

    /// <summary>
    /// Apply an additive-blend command to the 3d sprite.
    /// </summary>
    /// <param name="options">An additive-blend mutation request for a 3D sprite.</param>
    public void Additive(Object3dAdditiveOptions options)
    {
        (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Object3dAdditiveRequest(options.Additive, options.Easing, options.EndTime, BindModel<Model.Object3d>(this.RawValue), options.StartTime));
    }

    /// <summary>
    /// Return whether the 3d sprite is additive at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return whether the 3d sprite is additive at a time.</returns>
    public bool AdditiveAt(double Time) =>
        this.AdditiveAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return whether the 3d sprite is additive at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return whether the 3d sprite is additive at a time.</returns>
    public bool AdditiveAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AdditiveAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 3d sprite's state and flags and return its information.
    /// </summary>
    /// <param name="options">Update a 3D sprite's state, flags and texture.</param>
    /// <returns>Configure the 3d sprite's state and flags and return its information.</returns>
    public Model.Sprite3dInfo Configure(Sprite3dConfigureOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Sprite3dConfigureRequest(options.Additive, options.Color, options.CommandSplitThreshold, options.Dimensions, options.DofDisabled, options.DofLevel, options.Exclude, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object3d>(this.RawValue), options.Opacity, options.Orientation, options.Origin, options.Pivot, options.Position, options.Rotation, options.RotationX, options.RotationY, options.RotationZ, options.Scale, options.SortIndex, options.Sorter, options.TexturePath, options.ZDepth));

    /// <summary>
    /// Return the 3d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(double Time) =>
        this.DofAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d sprite's identity, transform, texture and fallback information.
    /// </summary>
    /// <returns>Return the 3d sprite's identity, transform, texture and fallback information.</returns>
    public new Model.Sprite3dInfo Info() => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object3dRequest(BindModel<Model.Object3d>(this.RawValue)));

    /// <summary>
    /// Return the 3d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(double Time) =>
        this.LodAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite3dState StateAt(double Time) =>
        this.StateAt(new Object3dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="options">A request to sample a 3D node.</param>
    /// <returns>Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite3dState StateAt(Object3dStateOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object3dStateRequest(BindModel<Model.Node3d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 3d sprite's active texture path at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 3d sprite's active texture path at a time.</returns>
    public string TexturePathAt(double Time) =>
        this.TexturePathAt(new Object3dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 3d sprite's active texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 3D object.</param>
    /// <returns>Return the 3d sprite's active texture path at a time.</returns>
    public string TexturePathAt(Object3dTimeOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TexturePathAt(new Model.Object3dTimeRequest(BindModel<Model.Object3d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Write the 3d sprite as .osb text.
    /// </summary>
    /// <returns>Write the 3d sprite as .osb text.</returns>
    public string WriteOsb() =>
        this.WriteOsb(new Object3dWriteOsbOptions {  });

    /// <summary>
    /// Write the 3d sprite as .osb text.
    /// </summary>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>Write the 3d sprite as .osb text.</returns>
    public string WriteOsb(Model.ExportSettings ExportSettings) =>
        this.WriteOsb(new Object3dWriteOsbOptions { ExportSettings = ExportSettings });

    /// <summary>
    /// Write the 3d sprite as .osb text.
    /// </summary>
    /// <param name="options">A `.osb` write request for a 3D object.</param>
    /// <returns>Write the 3d sprite as .osb text.</returns>
    public string WriteOsb(Object3dWriteOsbOptions options) => (new Sprite3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WriteOsb(new Model.Object3dWriteOsbRequest(options.ExportSettings, BindModel<Model.Object3d>(this.RawValue))).Value;
}
