#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using ParsingBase = global::tochiRes.osbTK.Client.Base.Core.Parsing;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Parsing` client.
/// </summary>
public class Parsing : ParsingBase, IDisposable
{
    /// <summary>
    /// Creates a new `Parsing` client.
    /// </summary>
    public Parsing(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Parsing(ClientLease lease)
        : base(new ParsingAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Parsing` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Parsing;


}
