#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using TextBase = global::tochiRes.osbTK.Client.Base.Libraries.Text;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Text` client.
/// </summary>
public class Text : TextBase, IDisposable
{
    /// <summary>
    /// Creates a new `Text` client.
    /// </summary>
    public Text(Configuration configuration = null)
        : this(ClientSessions.Stateless(configuration))
    {
    }

    private Text(ClientLease lease)
        : base(new TextAPI(lease.Transport, lease.Transport, lease.Configuration))
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Text` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Text;


}
