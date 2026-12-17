#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SampleBase = global::tochiRes.osbTK.Client.Base.Runtime.Sample;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The abstract OsbClient `Sample` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
/// </summary>
public abstract class Sample : SampleBase, IDisposable
{
    private Sample(Configuration configuration, SampleAPI api, ClientLease lease, int layer, int sample)
        : base(configuration, api, layer, sample)
    {
        InitializeClient(lease.Configuration, lease);
    }

    internal static Sample CreateClient(Configuration configuration, int layer, int sample) =>
        new SampleImpl(ClientSessions.Runtime(configuration), layer, sample);

    /// <summary>
    /// Returns whether `value` is a `Sample` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is SampleBase;

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected override Sample CreateSampleClient(int layer, int sample) => Sample.CreateClient(ClientConfiguration, layer, sample);

    private sealed class SampleImpl : Sample
    {
        internal SampleImpl(ClientLease lease, int layer, int sample)
            : base(lease.Configuration, new SampleAPI(lease.Transport, lease.Transport, lease.Configuration), lease, layer, sample)
        {
        }
    }
}
