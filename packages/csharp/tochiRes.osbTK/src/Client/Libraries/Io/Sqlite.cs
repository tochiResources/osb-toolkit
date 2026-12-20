#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SqliteBase = global::tochiRes.osbTK.Client.Base.Libraries.Sqlite;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Sqlite` client. Its static methods resolve the generated API against the shared stateless native bridge; it cannot be initialized explicitly.
/// </summary>
public abstract class Sqlite : SqliteBase
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static new Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Sqlite` API client bound to the stateless native bridge.</summary>
    protected static new SqliteAPI Api =>
        new SqliteAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);
}
