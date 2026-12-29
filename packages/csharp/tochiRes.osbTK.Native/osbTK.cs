namespace tochiRes.osbTK.Native;

/// <summary>
/// Thin C# facade over the osb native engine (). One
/// implementation, shared with the Rust plug-ins, the TypeScript packages and the
/// other language bindings via the golden corpus.
/// </summary>
public static class osb
{
    /// <summary>The native runtime version string.</summary>
    public static string Version() => NativeMethods.Version();

    /// <summary>
    /// Runs a JSON request (<c>{"op": "..."}</c>) against the whole runtime -
    /// every operation, such as <c>Parsing.parseOsu</c> or
    /// <c>Helpers.call</c> (<c>scene3d.bakeWorld</c> bakes a 3D world) - and returns JSON.
    /// </summary>
    public static string Exec(string requestJson) => NativeMethods.Exec(requestJson);

    /// <summary>Runs a binary wire request and returns its framed response bytes.</summary>
    public static byte[] ExecBinary(byte[] request) => NativeMethods.ExecBinary(request);

    /// <summary>Opens a raw pull session for a binary request.</summary>
    public static byte[] CallOpen(byte[] request) => NativeMethods.CallOpen(request);

    /// <summary>Pulls the next frame from a raw session.</summary>
    public static byte[] CallNext(uint session) => NativeMethods.CallNext(session);

    /// <summary>Releases a raw session.</summary>
    public static byte[] CallClose(uint session) => NativeMethods.CallClose(session);

    /// <summary>Runs a byte-carrying IO request over the raw transport.</summary>
    public static BlobResult ExecBlob(string requestJson, byte[] input) =>
        NativeMethods.ExecBlob(requestJson, input);
}
