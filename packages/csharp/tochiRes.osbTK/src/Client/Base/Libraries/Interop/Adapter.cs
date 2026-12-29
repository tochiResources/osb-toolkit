#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Adapter` base client.
/// </summary>
public abstract class Adapter
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Adapter` API client bound to the stateless native bridge.</summary>
    protected static AdapterAPI Api =>
        new AdapterAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Get an adapter by id.
    /// </summary>
    /// <param name="id">The adapter id.</param>
    /// <returns>The adapter</returns>
    public static Model.AdapterDescriptor Get(string id) =>
        Get(new AdapterIdOptions { Id = id });

    /// <summary>
    /// Get an adapter by id.
    /// </summary>
    /// <param name="options">`Adapter.get` / `Adapter.unregister`.</param>
    /// <returns>The adapter</returns>
    public static Model.AdapterDescriptor Get(AdapterIdOptions options) => Api.Get(new Model.AdapterIdRequest(id: options.Id));

    /// <summary>
    /// List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.
    /// </summary>
    /// <returns>The adapters</returns>
    public static Model.AdapterList List() => Api.List();

    /// <summary>
    /// Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
    /// </summary>
    /// <param name="adapter">The adapter to register.</param>
    /// <returns>The registered adapter</returns>
    public static Model.AdapterDescriptor Register(Model.AdapterDescriptor adapter) =>
        Register(new AdapterRegisterOptions { Adapter = adapter });

    /// <summary>
    /// Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
    /// </summary>
    /// <param name="options">`Adapter.register`.</param>
    /// <returns>The registered adapter</returns>
    public static Model.AdapterDescriptor Register(AdapterRegisterOptions options) => Api.Register(new Model.AdapterRegisterRequest(adapter: options.Adapter));

    /// <summary>
    /// Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
    /// </summary>
    /// <param name="id">The adapter id.</param>
    /// <returns>Whether an adapter was removed</returns>
    public static bool Unregister(string id) =>
        Unregister(new AdapterIdOptions { Id = id });

    /// <summary>
    /// Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
    /// </summary>
    /// <param name="options">`Adapter.get` / `Adapter.unregister`.</param>
    /// <returns>Whether an adapter was removed</returns>
    public static bool Unregister(AdapterIdOptions options) => Api.Unregister(new Model.AdapterIdRequest(id: options.Id)).Value;
}
