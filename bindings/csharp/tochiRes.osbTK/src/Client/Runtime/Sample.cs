#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using SampleBase = global::tochiRes.osbTK.Client.Base.Runtime.Sample;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Sample` client.
/// </summary>
public class Sample : SampleBase, IDisposable
{
    /// <summary>
    /// Creates a new `Sample` client.
    /// </summary>
    public Sample(Configuration configuration = null, int layer = 0, int sample = 0)
        : this(ClientSessions.Runtime(configuration), layer, sample)
    {
    }

    private Sample(ClientLease lease, int layer, int sample)
        : base(new SampleAPI(lease.Transport, lease.Transport, lease.Configuration), layer, sample)
    {
        InitializeClient(lease.Configuration, lease);
    }

    /// <summary>
    /// Returns whether `value` is a `Sample` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Sample;

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected override Sample CreateSampleClient(int layer, int sample) => new Sample(ClientConfiguration, layer, sample);
}
