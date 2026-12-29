namespace tochiRes.osbTK.Native;

/// <summary>The metadata JSON and raw payload bytes of a byte-carrying bridge call.</summary>
public sealed class BlobResult
{
    public BlobResult(string meta, byte[] bytes)
    {
        Meta = meta;
        Bytes = bytes;
    }

    public string Meta { get; }
    public byte[] Bytes { get; }
}
