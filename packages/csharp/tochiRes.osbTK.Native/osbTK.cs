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

    /// <summary>Runs a byte-carrying IO request over the raw transport.</summary>
    public static BlobResult ExecBlob(string requestJson, byte[] input) =>
        NativeMethods.ExecBlob(requestJson, input);
}
