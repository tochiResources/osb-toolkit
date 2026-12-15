#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using DiagnosticsBase = global::tochiRes.osbTK.Client.Base.Libraries.Diagnostics;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Diagnostics` client.
/// </summary>
public class Diagnostics : DiagnosticsBase, IDisposable
{
    /// <summary>
    /// Creates a new `Diagnostics` client.
    /// </summary>
    public Diagnostics(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Diagnostics(ClientLease lease)
        : base(new DiagnosticsAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Diagnostics` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Diagnostics;


}
