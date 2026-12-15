#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using CommandBase = global::tochiRes.osbTK.Client.Base.Core.Command;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Command` client.
/// </summary>
public class Command : CommandBase, IDisposable
{
    /// <summary>
    /// Creates a new `Command` client.
    /// </summary>
    public Command(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Command(ClientLease lease)
        : base(new CommandAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Command` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Command;


}
