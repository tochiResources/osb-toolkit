using System;
using System.Collections.Generic;
using System.Net;
using System.Threading;
using System.Threading.Tasks;

using Newtonsoft.Json;
using Newtonsoft.Json.Linq;
using Newtonsoft.Json.Serialization;

using tochiRes.osbTK.Client;

using BlobResult = global::tochiRes.osbTK.Native.BlobResult;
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
    private static readonly HashSet<string> RawIoOps = new HashSet<string>
    {
        "IO.read", "IO.readSync", "IO.readBuffer", "IO.readBufferSync",
        "IO.readBlob", "IO.readBlobSync", "IO.write", "IO.writeSync",
        "IO.writeBuffer", "IO.writeBufferSync", "IO.writeBlob", "IO.writeBlobSync",
        "IO.append", "IO.appendSync", "IO.appendBuffer", "IO.appendBufferSync",
        "IO.appendBlob", "IO.appendBlobSync", "IO.readStreamChunk",
        "IO.readStreamChunkSync", "IO.writeStreamChunk", "IO.writeStreamChunkSync",
        "IO.closeWriteStream", "IO.closeWriteStreamSync",
    };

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
        if (RawIoOps.Contains(op))
        {
            var input = new List<byte>();
            void AppendBytes(JToken content)
            {
                if (content is JArray array)
                {
                    foreach (JToken item in array)
                    {
                        input.Add((byte)item.Value<int>());
                    }
                }
            }
            if (request.TryGetValue("content", out JToken? content))
            {
                AppendBytes(content);
                request.Remove("content");
            }
            if (request.TryGetValue("buffer", out JToken? buffer) && buffer is JObject bufferObject)
            {
                if (bufferObject.TryGetValue("content", out JToken? bufferContent))
                {
                    AppendBytes(bufferContent);
                }
                request.Remove("buffer");
            }
            if (request.TryGetValue("blob", out JToken? blob) && blob is JObject blobObject)
            {
                if (blobObject.TryGetValue("content", out JToken? blobContent))
                {
                    AppendBytes(blobContent);
                }
                if (!request.ContainsKey("mimeType") && blobObject.TryGetValue("mimeType", out JToken? mime))
                {
                    request["mimeType"] = mime.DeepClone();
                }
                request.Remove("blob");
            }
            string metaJson = request.ToString(Formatting.None);
            BlobResult result = _sb is null
                ? NativeFacade.ExecBlob(metaJson, input.ToArray())
                : _sb.ExecBlob(metaJson, input.ToArray());
            JObject meta = string.IsNullOrWhiteSpace(result.Meta)
                ? new JObject()
                : JObject.Parse(result.Meta);
            if (
                op.IndexOf("read", StringComparison.Ordinal) >= 0
                || op.IndexOf("write", StringComparison.Ordinal) >= 0
                || op.StartsWith("IO.closeWriteStream", StringComparison.Ordinal)
            )
            {
                JArray bytes = new JArray();
                foreach (byte value in result.Bytes)
                {
                    bytes.Add((int)value);
                }
                meta["content"] = bytes;
            }
            responseJson = meta.ToString(Formatting.None);
        }
        else
        {
            string requestJson = request.ToString(Formatting.None);
            responseJson = _sb is null ? NativeFacade.Exec(requestJson) : _sb.Exec(requestJson);
        }

        JToken token = JToken.Parse(responseJson);
        if (token is JObject error && error.TryGetValue("error", out JToken? message))
        {
            throw new osbTKException(message.Value<string>() ?? "unknown native error");
        }

        T data = token.Type == JTokenType.Null ? default! : token.ToObject<T>()!;
        return new ApiResponse<T>(HttpStatusCode.OK, new Multimap<string, string>(), data, responseJson);
    }
}
