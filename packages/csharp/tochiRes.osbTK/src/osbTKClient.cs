using System;
using System.Runtime.CompilerServices;

using tochiRes.osbTK.Client;

using NativeRuntime = global::tochiRes.osbTK.Native.Runtime;

namespace tochiRes.osbTK.Client;

/// <summary>
/// The shared native bridge transport and ownership for a generated osbClient
/// superset instance. Stateless clients share a stateless bridge; runtime-bound
/// clients share one native runtime handle and its bridge.
/// </summary>
internal sealed class ClientSession : IDisposable
{
    private readonly Action? _onDispose;
    private readonly NativeRuntime? _runtime;
    private bool _disposed;

    internal ClientSession(
        Configuration configuration,
        osbTKTransport transport,
        NativeRuntime? runtime = null,
        Action? onDispose = null
    )
    {
        Configuration = configuration;
        Transport = transport;
        _runtime = runtime;
        _onDispose = onDispose;
    }

    internal Configuration Configuration { get; }

    internal osbTKTransport Transport { get; }

    internal bool IsDisposed => _disposed;

    public void Dispose()
    {
        if (_disposed)
        {
            return;
        }
        _disposed = true;
        _onDispose?.Invoke();
        _runtime?.Dispose();
    }
}

/// <summary>
/// A client's reference to a <see cref="ClientSession"/>. Only the client that
/// created the session owns and disposes it; clients created by a parent
/// factory share the session without taking ownership.
/// </summary>
internal sealed class ClientLease : IDisposable
{
    private readonly bool _owned;

    internal ClientLease(ClientSession session, bool owned)
    {
        Session = session;
        _owned = owned;
    }

    internal ClientSession Session { get; }

    internal Configuration Configuration => Session.Configuration;

    internal osbTKTransport Transport => Session.Transport;

    internal bool IsDisposed => Session.IsDisposed;

    public void Dispose()
    {
        if (_owned)
        {
            Session.Dispose();
        }
    }
}

/// <summary>Creates and resolves native bridge sessions for generated clients.</summary>
internal static class ClientSessions
{
    private static readonly ConditionalWeakTable<Configuration, ClientSession> RuntimeSessions = new();
    private static readonly Configuration StatelessConfigurationValue = new();
    private static readonly osbTKTransport StatelessTransportValue = new();

    /// <summary>The shared configuration wired to the stateless native bridge.</summary>
    internal static Configuration StatelessConfiguration => StatelessConfigurationValue;

    /// <summary>The shared transport wired to the stateless native bridge.</summary>
    internal static osbTKTransport StatelessTransport => StatelessTransportValue;

    /// <summary>Resolves the transport bound to a configuration, if it has a live runtime session.</summary>
    internal static osbTKTransport Transport(Configuration? configuration)
    {
        if (configuration is not null && RuntimeSessions.TryGetValue(configuration, out ClientSession? session))
        {
            return session.Transport;
        }
        return StatelessTransportValue;
    }

    internal static ClientLease Stateless(Configuration? configuration = null)
    {
        Configuration resolved = configuration ?? StatelessConfigurationValue;
        return new ClientLease(new ClientSession(resolved, StatelessTransportValue), false);
    }

    internal static void SetFilesystem(global::tochiRes.osbTK.Model.FilesystemContext? filesystem)
    {
        osbTKTransport.FilesystemContext = filesystem == global::tochiRes.osbTK.Model.FilesystemContext.Memory
            ? "memory"
            : "native";
    }

    internal static ClientLease Runtime(
        Configuration? configuration,
        double width = 640,
        double height = 480,
        global::tochiRes.osbTK.Model.FilesystemContext? filesystem = null
    )
    {
        SetFilesystem(filesystem);
        if (configuration is not null && RuntimeSessions.TryGetValue(configuration, out ClientSession? existing))
        {
            return new ClientLease(existing, false);
        }
        Configuration resolved = configuration ?? new Configuration();
        NativeRuntime runtime = new(width, height);
        ClientSession? session = null;
        session = new ClientSession(
            resolved,
            new osbTKTransport(runtime),
            runtime,
            () => RuntimeSessions.Remove(resolved)
        );
        RuntimeSessions.Add(resolved, session);
        return new ClientLease(session, true);
    }
}
