using System;
using System.Collections.Generic;
using System.Net;
using System.Threading;
using System.Threading.Tasks;

using Newtonsoft.Json;
using Newtonsoft.Json.Linq;
using Newtonsoft.Json.Serialization;

using tochiRes.osbTK.Client;

using NativeFacade = global::tochiRes.osbTK.Native.osb;
using NativeRuntime = global::tochiRes.osbTK.Native.Runtime;

namespace tochiRes.osbTK;

/// <summary>
/// The bridge transport: implements the generated client's HTTP-client interfaces
/// by routing every call to the native JSON bridge - <c>osbtk_exec</c>, or
/// <c>osbtk_runtime_exec</c> when a runtime handle is bound - instead of the
/// network. The operation name is the last path segment, which is exactly the
/// native <c>op</c>.
/// </summary>
internal sealed class osbTKTransport : ISynchronousClient, IAsynchronousClient
{
    internal static string FilesystemContext { get; set; } = "native";

    private readonly NativeRuntime? _sb;

    internal osbTKTransport(NativeRuntime? sb = null)
    {
        _sb = sb;
    }

    public ApiResponse<T> Post<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => Execute<T>(path, options);

    public Task<ApiResponse<T>> PostAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => Task.FromResult(Execute<T>(path, options));

    public ApiResponse<T> Get<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => throw Unsupported("GET");

    public Task<ApiResponse<T>> GetAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => throw Unsupported("GET");

    public ApiResponse<T> Put<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => throw Unsupported("PUT");

    public Task<ApiResponse<T>> PutAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => throw Unsupported("PUT");

    public ApiResponse<T> Delete<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => throw Unsupported("DELETE");

    public Task<ApiResponse<T>> DeleteAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => throw Unsupported("DELETE");

    public ApiResponse<T> Head<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => throw Unsupported("HEAD");

    public Task<ApiResponse<T>> HeadAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => throw Unsupported("HEAD");

    public ApiResponse<T> Options<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => throw Unsupported("OPTIONS");

    public Task<ApiResponse<T>> OptionsAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => throw Unsupported("OPTIONS");

    public ApiResponse<T> Patch<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!
    ) => throw Unsupported("PATCH");

    public Task<ApiResponse<T>> PatchAsync<T>(
        string path,
        RequestOptions options,
        IReadableConfiguration configuration = null!,
        CancellationToken cancellationToken = default
    ) => throw Unsupported("PATCH");

    private static NotSupportedException Unsupported(string method) =>
        new($"the osb bridge only supports POST (got {method})");

    private static readonly JsonSerializer RequestSerializer = JsonSerializer.Create(
        new JsonSerializerSettings
        {
            NullValueHandling = NullValueHandling.Ignore,
            ContractResolver = new DefaultContractResolver
            {
                NamingStrategy = new CamelCaseNamingStrategy
                {
                    OverrideSpecifiedNames = false,
                },
            },
        }
    );

    private static JToken DecodeBinaryResponse(byte[] responseBytes)
    {
        List<RawFrame> frames = WireCodec.DecodeFrames(responseBytes);
        foreach (RawFrame frame in frames)
        {
            if (frame.Kind == WireCodec.FrameError)
            {
                string message = frame.Value is Dictionary<string, object?> map
                    && map.TryGetValue("error", out object? error)
                    && error is string text
                    ? text
                    : "binary bridge operation failed";
                throw new osbTKException(message);
            }
            if (frame.Kind == WireCodec.FrameResult)
            {
                return WireCodec.ToJToken(frame.Value);
            }
        }
        throw new osbTKException("binary bridge operation returned no result frame");
    }

    private ApiResponse<T> Execute<T>(string path, RequestOptions options)
    {
        string op = path.TrimEnd('/').Split('/')[^1];
        JObject request =
            options?.Data is null
                ? new JObject()
                : JObject.FromObject(options.Data, RequestSerializer);
        request["op"] = op;
        if (request["filesystem"] is null)
        {
            request["filesystem"] = FilesystemContext;
        }
        string responseJson;
        JToken token;
        if (_sb is null)
        {
            byte[] responseBytes = NativeFacade.ExecBinary(WireCodec.EncodeObject(request));
            token = DecodeBinaryResponse(responseBytes);
            responseJson = token.ToString(Formatting.None);
        }
        else
        {
            string requestJson = request.ToString(Formatting.None);
            responseJson = _sb.Exec(requestJson);
            token = JToken.Parse(responseJson);
        }

        if (token is JObject error && error.TryGetValue("error", out JToken? message))
        {
            throw new osbTKException(message.Value<string>() ?? "unknown native error");
        }

        T data = token.Type == JTokenType.Null ? default! : token.ToObject<T>()!;
        return new ApiResponse<T>(HttpStatusCode.OK, new Multimap<string, string>(), data, responseJson);
    }
}
