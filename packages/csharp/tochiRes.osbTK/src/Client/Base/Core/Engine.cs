#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Engine` base client.
/// </summary>
public abstract class Engine
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Engine` API client bound to the stateless native bridge.</summary>
    protected static EngineAPI Api =>
        new EngineAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
    /// </summary>
    /// <returns>The effective limits</returns>
    public static Model.MemoryLimits ConfigureMemory() =>
        ConfigureMemory(new EngineConfigureMemoryOptions {  });

    /// <summary>
    /// Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
    /// </summary>
    /// <param name="cacheBytes">The most bytes the in-memory caches keep (`0` disables them).</param>
    /// <returns>The effective limits</returns>
    public static Model.MemoryLimits ConfigureMemory(int? cacheBytes) =>
        ConfigureMemory(new EngineConfigureMemoryOptions { CacheBytes = cacheBytes });

    /// <summary>
    /// Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
    /// </summary>
    /// <param name="cacheBytes">The most bytes the in-memory caches keep (`0` disables them).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The effective limits</returns>
    public static Model.MemoryLimits ConfigureMemory(int? cacheBytes, EngineConfigureMemoryOptions options)
    {
        options.CacheBytes = cacheBytes;
        return ConfigureMemory(options);
    }

    /// <summary>
    /// Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
    /// </summary>
    /// <param name="options">`Engine.configureMemory`: the limits to change; absent fields keep their value.</param>
    /// <returns>The effective limits</returns>
    public static Model.MemoryLimits ConfigureMemory(EngineConfigureMemoryOptions options) => Api.ConfigureMemory(new Model.EngineConfigureMemoryRequest(cacheBytes: options.CacheBytes, recycleBytes: options.RecycleBytes, recycleIdleMs: options.RecycleIdleMs));

    /// <summary>
    /// Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.
    /// </summary>
    /// <returns>The memory usage</returns>
    public static Model.MemoryUsage MemoryUsage() => Api.MemoryUsage();

    /// <summary>
    /// Drop the toolkit's in-memory caches now (disk caches are kept).
    /// </summary>
    /// <returns>The released bytes</returns>
    public static Model.MemoryRelease ReleaseMemory() => Api.ReleaseMemory();

    /// <summary>
    /// Return the native osbTK engine version string.
    /// </summary>
    /// <returns>The runtime version</returns>
    public static string Version() => Api.Version().VarVersion;
}
