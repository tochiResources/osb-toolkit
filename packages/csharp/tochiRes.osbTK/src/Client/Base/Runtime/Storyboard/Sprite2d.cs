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
    /// <param name="Easing">The easing function.</param>
    public void Additive(Model.EasingValue Easing) =>
        this.Additive(new Object2dAdditiveOptions { Easing = Easing });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    public void Additive(Model.EasingValue Easing, double StartTime) =>
        this.Additive(new Object2dAdditiveOptions { Easing = Easing, StartTime = StartTime });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime) =>
        this.Additive(new Object2dAdditiveOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="StartTime">The command start time in milliseconds.</param>
    /// <param name="EndTime">The command end time in milliseconds.</param>
    /// <param name="Additive">Whether additive blending is enabled.</param>
    public void Additive(Model.EasingValue Easing, double StartTime, double EndTime, bool? Additive) =>
        this.Additive(new Object2dAdditiveOptions { Easing = Easing, StartTime = StartTime, EndTime = EndTime, Additive = Additive });

    /// <summary>
    /// Apply an additive-blend command to the 2d sprite.
    /// </summary>
    /// <param name="options">An additive-blend mutation request for a 2D sprite.</param>
    public void Additive(Object2dAdditiveOptions options)
    {
        (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Additive(new Model.Object2dAdditiveRequest(options.Additive, options.Easing, options.EndTime, BindModel<Model.Object2d>(this.RawValue), options.StartTime));
    }

    /// <summary>
    /// Return whether the 2d sprite is additive at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return whether the 2d sprite is additive at a time.</returns>
    public bool AdditiveAt(double Time) =>
        this.AdditiveAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return whether the 2d sprite is additive at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return whether the 2d sprite is additive at a time.</returns>
    public bool AdditiveAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AdditiveAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Configure the 2d sprite's state and flags and return its information.
    /// </summary>
    /// <param name="options">Update a 2D sprite's state, flags and texture.</param>
    /// <returns>Configure the 2d sprite's state and flags and return its information.</returns>
    public Model.Sprite2dInfo Configure(Sprite2dConfigureOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Configure(new Model.Sprite2dConfigureRequest(options.Additive, options.Anchor, options.Color, options.CommandSplitThreshold, options.DofDisabled, options.DofLevel, options.Exclude, options.FlipH, options.FlipV, options.Layer, options.LodDisabled, options.LodLevel, options.Name, BindModel<Model.Object2d>(this.RawValue), options.Opacity, options.Origin, options.Position, options.Rotation, options.Scale, options.TexturePath));

    /// <summary>
    /// Return the 2d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(double Time) =>
        this.DofAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d sprite's depth-of-field fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d sprite's depth-of-field fallback information at a time.</returns>
    public Model.DOFSpriteInfo DofAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).DofAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 2d sprite's identity, transform, texture and fallback information.
    /// </summary>
    /// <returns>Return the 2d sprite's identity, transform, texture and fallback information.</returns>
    public new Model.Sprite2dInfo Info() => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).Info(new Model.Object2dRequest(BindModel<Model.Object2d>(this.RawValue)));

    /// <summary>
    /// Return the 2d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(double Time) =>
        this.LodAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d sprite's level-of-detail fallback information at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d sprite's level-of-detail fallback information at a time.</returns>
    public Model.LODSpriteInfo LodAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).LodAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time));

    /// <summary>
    /// Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite2dState StateAt(double Time) =>
        this.StateAt(new Object2dStateOptions { Time = Time });

    /// <summary>
    /// Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
    /// </summary>
    /// <param name="options">A request to sample a 2D node.</param>
    /// <returns>Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.</returns>
    public new Model.Sprite2dState StateAt(Object2dStateOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).StateAt(new Model.Object2dStateRequest(BindModel<Model.Node2d>(this.RawValue), options.Time));

    /// <summary>
    /// Return the 2d sprite's active texture path at a time.
    /// </summary>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>Return the 2d sprite's active texture path at a time.</returns>
    public string TexturePathAt(double Time) =>
        this.TexturePathAt(new Object2dTimeOptions { Time = Time });

    /// <summary>
    /// Return the 2d sprite's active texture path at a time.
    /// </summary>
    /// <param name="options">An active-state query for a 2D object.</param>
    /// <returns>Return the 2d sprite's active texture path at a time.</returns>
    public string TexturePathAt(Object2dTimeOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).TexturePathAt(new Model.Object2dTimeRequest(BindModel<Model.Object2d>(this.RawValue), options.Time)).Value;

    /// <summary>
    /// Write the 2d sprite as .osb text.
    /// </summary>
    /// <returns>Write the 2d sprite as .osb text.</returns>
    public string WriteOsb() =>
        this.WriteOsb(new Object2dWriteOsbOptions {  });

    /// <summary>
    /// Write the 2d sprite as .osb text.
    /// </summary>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>Write the 2d sprite as .osb text.</returns>
    public string WriteOsb(Model.ExportSettings ExportSettings) =>
        this.WriteOsb(new Object2dWriteOsbOptions { ExportSettings = ExportSettings });

    /// <summary>
    /// Write the 2d sprite as .osb text.
    /// </summary>
    /// <param name="options">A `.osb` write request for a 2D object.</param>
    /// <returns>Write the 2d sprite as .osb text.</returns>
    public string WriteOsb(Object2dWriteOsbOptions options) => (new Sprite2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).WriteOsb(new Model.Object2dWriteOsbRequest(options.ExportSettings, BindModel<Model.Object2d>(this.RawValue))).Value;
}
