#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ControlPointBase = global::tochiRes.osbTK.Client.Base.Runtime.ControlPoint;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `ControlPoint` runtime value client. Initialize it directly or obtain it from the `Generator` factories; remember to call `Dispose()` after use when initialized explicitly.
/// </summary>
public class ControlPoint : ControlPointBase, IDisposable
{
    /// <summary>The bound runtime value model.</summary>
    public object Value => RawValue;

    /// <summary>Creates a new `ControlPoint` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly.</summary>
    public ControlPoint()
        : this(new GeneratorOptions())
    {
    }

    /// <summary>Creates a new `ControlPoint` client using the given generator options. Remember to dispose it after use when initialized explicitly.</summary>
    public ControlPoint(GeneratorOptions options)
        : this(ClientSessions.Runtime(
            (options ?? throw new ArgumentNullException(nameof(options))).Configuration,
            options.Width ?? 640,
            options.Height ?? 480,
            options.Filesystem))
    {
    }

    /// <summary>Creates a new `ControlPoint` client bound to the given value model. Remember to dispose it after use when initialized explicitly.</summary>
    public ControlPoint(Model.ControlPoint value, GeneratorOptions options = null)
        : this(value, ClientSessions.Runtime(
            (options ?? new GeneratorOptions()).Configuration,
            (options ?? new GeneratorOptions()).Width ?? 640,
            (options ?? new GeneratorOptions()).Height ?? 480,
            (options ?? new GeneratorOptions()).Filesystem))
    {
    }

    private ControlPoint(object value, ClientLease lease)
        : this(lease.Configuration, new ControlPointAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
    {
    }

    private ControlPoint(ClientLease lease)
        : this(lease.Configuration, new ControlPointAPI(lease.Transport, lease.Transport, lease.Configuration), lease)
    {
    }

    private ControlPoint(Configuration configuration, ControlPointAPI api, ClientLease lease, object value = null)
        : base(configuration, api, value)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static ControlPoint CreateClient(Configuration configuration = null, object value = null) =>
        new ControlPointImpl(ClientSessions.Runtime(configuration), value);

    /// <summary>
    /// Returns whether `value` is a `ControlPoint` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is ControlPointBase;

    /// <summary>Wraps a runtime value factory result as its public client.</summary>
    protected override object CreateValueClient(string tag, object value)
    {
        switch (tag)
        {
            case "ControlPoint":
                return ControlPoint.CreateClient(ClientConfiguration, value);
            default:
                throw new ArgumentException($"Unknown runtime value client: {tag}", nameof(tag));
        }
    }

    private sealed class ControlPointImpl : ControlPoint
    {
        internal ControlPointImpl(ClientLease lease, object value = null)
            : base(lease.Configuration, new ControlPointAPI(lease.Transport, lease.Transport, lease.Configuration), lease, value)
        {
        }
    }
}
