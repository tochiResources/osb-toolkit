using System;
using System.Collections;
using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Text;
using Newtonsoft.Json.Linq;

using NativeFacade = global::tochiRes.osbTK.Native.osb;

namespace tochiRes.osbTK;

/// <summary>Binary wire value/frame codec matching the Rust bridge (`wire.rs`).</summary>
internal static class WireCodec
{
    public const byte TagNull = 0;
    public const byte TagFalse = 1;
    public const byte TagTrue = 2;
    public const byte TagI64 = 3;
    public const byte TagU64 = 4;
    public const byte TagF64 = 5;
    public const byte TagStr = 6;
    public const byte TagBytes = 7;
    public const byte TagArray = 8;
    public const byte TagMap = 9;

    public const byte FrameResult = 0;
    public const byte FrameProgress = 1;
    public const byte FrameError = 2;
    public const byte FrameEnd = 3;

    public static uint WireOpId(string name)
    {
        uint hash = 2166136261u;
        foreach (byte value in Encoding.UTF8.GetBytes(name))
        {
            hash ^= value;
            hash *= 16777619u;
        }
        return hash;
    }

    public static byte[] EncodeObject(object? value)
    {
        using var stream = new MemoryStream();
        if (value is JToken token)
        {
            EncodeToken(token, stream);
        }
        else if (value is IDictionary<string, object?> map)
        {
            EncodeMap(map, stream);
        }
        else if (value is IDictionary dictionary)
        {
            EncodeGenericMap(dictionary, stream);
        }
        else
        {
            EncodeValue(value, stream);
        }
        return stream.ToArray();
    }

    public static byte[] EncodeFrame(byte kind, object? value)
    {
        byte[] payload = EncodeObject(value);
        byte[] frame = new byte[5 + payload.Length];
        frame[0] = kind;
        WriteU32(frame, 1, (uint)payload.Length);
        Buffer.BlockCopy(payload, 0, frame, 5, payload.Length);
        return frame;
    }

    private static void WriteU32(byte[] target, int offset, uint value)
    {
        target[offset] = (byte)(value & 0xff);
        target[offset + 1] = (byte)((value >> 8) & 0xff);
        target[offset + 2] = (byte)((value >> 16) & 0xff);
        target[offset + 3] = (byte)((value >> 24) & 0xff);
    }

    private static void WriteU32(Stream stream, uint value)
    {
        stream.WriteByte((byte)(value & 0xff));
        stream.WriteByte((byte)((value >> 8) & 0xff));
        stream.WriteByte((byte)((value >> 16) & 0xff));
        stream.WriteByte((byte)((value >> 24) & 0xff));
    }

    private static void WriteU64(Stream stream, ulong value)
    {
        for (int index = 0; index < 8; index++)
        {
            stream.WriteByte((byte)((value >> (index * 8)) & 0xff));
        }
    }

    private static void WriteF64(Stream stream, double value)
    {
        WriteU64(stream, (ulong)BitConverter.DoubleToInt64Bits(value));
    }

    private static void EncodeToken(JToken token, Stream stream)
    {
        switch (token.Type)
        {
            case JTokenType.Null:
            case JTokenType.Undefined:
                stream.WriteByte(TagNull);
                return;
            case JTokenType.Boolean:
                stream.WriteByte(token.Value<bool>() ? TagTrue : TagFalse);
                return;
            case JTokenType.Integer:
            {
                object? raw = ((JValue)token).Value;
                if (raw is ulong unsignedValue)
                {
                    if (unsignedValue <= long.MaxValue)
                    {
                        stream.WriteByte(TagI64);
                        WriteU64(stream, (ulong)(long)unsignedValue);
                    }
                    else
                    {
                        stream.WriteByte(TagU64);
                        WriteU64(stream, unsignedValue);
                    }
                }
                else
                {
                    long signedValue = raw is ulong unsignedSigned ? unchecked((long)unsignedSigned) : Convert.ToInt64(raw, CultureInfo.InvariantCulture);
                    stream.WriteByte(TagI64);
                    WriteU64(stream, unchecked((ulong)signedValue));
                }
                return;
            }
            case JTokenType.Float:
            {
                double number = token.Value<double>();
                if (double.IsNaN(number) || double.IsInfinity(number))
                {
                    stream.WriteByte(TagNull);
                }
                else
                {
                    stream.WriteByte(TagF64);
                    WriteF64(stream, number);
                }
                return;
            }
            case JTokenType.String:
            {
                byte[] bytes = Encoding.UTF8.GetBytes(token.Value<string>() ?? string.Empty);
                stream.WriteByte(TagStr);
                WriteU32(stream, (uint)bytes.Length);
                stream.Write(bytes, 0, bytes.Length);
                return;
            }
            case JTokenType.Bytes:
            {
                byte[] bytes = token.Value<byte[]>() ?? Array.Empty<byte>();
                stream.WriteByte(TagBytes);
                WriteU32(stream, (uint)bytes.Length);
                stream.Write(bytes, 0, bytes.Length);
                return;
            }
            case JTokenType.Array:
            {
                JArray array = (JArray)token;
                stream.WriteByte(TagArray);
                WriteU32(stream, (uint)array.Count);
                foreach (JToken item in array)
                {
                    EncodeToken(item, stream);
                }
                return;
            }
            case JTokenType.Raw:
                EncodeToken(JToken.Parse(token.ToString()), stream);
                return;
            case JTokenType.Object:
            {
                JObject obj = (JObject)token;
                stream.WriteByte(TagMap);
                WriteU32(stream, (uint)obj.Count);
                foreach (JProperty property in obj.Properties())
                {
                    byte[] key = Encoding.UTF8.GetBytes(property.Name);
                    WriteU32(stream, (uint)key.Length);
                    stream.Write(key, 0, key.Length);
                    EncodeToken(property.Value, stream);
                }
                return;
            }
            default:
            {
                byte[] bytes = Encoding.UTF8.GetBytes(token.ToString());
                stream.WriteByte(TagStr);
                WriteU32(stream, (uint)bytes.Length);
                stream.Write(bytes, 0, bytes.Length);
                return;
            }
        }
    }

    private static void EncodeMap(IDictionary<string, object?> map, Stream stream)
    {
        stream.WriteByte(TagMap);
        WriteU32(stream, (uint)map.Count);
        foreach (KeyValuePair<string, object?> pair in map)
        {
            byte[] key = Encoding.UTF8.GetBytes(pair.Key);
            WriteU32(stream, (uint)key.Length);
            stream.Write(key, 0, key.Length);
            EncodeValue(pair.Value, stream);
        }
    }

    private static void EncodeGenericMap(IDictionary map, Stream stream)
    {
        var entries = new List<KeyValuePair<string, object?>>();
        foreach (DictionaryEntry entry in map)
        {
            if (entry.Key is string key)
            {
                entries.Add(new KeyValuePair<string, object?>(key, entry.Value));
            }
        }
        stream.WriteByte(TagMap);
        WriteU32(stream, (uint)entries.Count);
        foreach (KeyValuePair<string, object?> pair in entries)
        {
            byte[] key = Encoding.UTF8.GetBytes(pair.Key);
            WriteU32(stream, (uint)key.Length);
            stream.Write(key, 0, key.Length);
            EncodeValue(pair.Value, stream);
        }
    }

    private static void EncodeValue(object? value, Stream stream)
    {
        switch (value)
        {
            case null:
                stream.WriteByte(TagNull);
                return;
            case JToken token:
                EncodeToken(token, stream);
                return;
            case bool boolean:
                stream.WriteByte(boolean ? TagTrue : TagFalse);
                return;
            case byte[] bytes:
                stream.WriteByte(TagBytes);
                WriteU32(stream, (uint)bytes.Length);
                stream.Write(bytes, 0, bytes.Length);
                return;
            case string text:
            {
                byte[] encoded = Encoding.UTF8.GetBytes(text);
                stream.WriteByte(TagStr);
                WriteU32(stream, (uint)encoded.Length);
                stream.Write(encoded, 0, encoded.Length);
                return;
            }
            case sbyte or byte or short or ushort or int or uint or long:
            {
                stream.WriteByte(TagI64);
                WriteU64(stream, (ulong)Convert.ToInt64(value, CultureInfo.InvariantCulture));
                return;
            }
            case ulong unsigned:
                stream.WriteByte(TagU64);
                WriteU64(stream, unsigned);
                return;
            case float or double or decimal:
            {
                double number = Convert.ToDouble(value, CultureInfo.InvariantCulture);
                if (double.IsNaN(number) || double.IsInfinity(number))
                {
                    stream.WriteByte(TagNull);
                }
                else
                {
                    stream.WriteByte(TagF64);
                    WriteF64(stream, number);
                }
                return;
            }
            case IDictionary<string, object?> map:
                EncodeMap(map, stream);
                return;
            case IDictionary dictionary:
                EncodeGenericMap(dictionary, stream);
                return;
            case IEnumerable sequence:
            {
                var items = new List<object?>();
                foreach (object? item in sequence)
                {
                    items.Add(item);
                }
                stream.WriteByte(TagArray);
                WriteU32(stream, (uint)items.Count);
                foreach (object? item in items)
                {
                    EncodeValue(item, stream);
                }
                return;
            }
            default:
                EncodeToken(JToken.FromObject(value), stream);
                return;
        }
    }

    public static object? DecodeValue(byte[] data, ref int offset)
    {
        if (offset >= data.Length)
        {
            throw new InvalidDataException("truncated wire value");
        }

        byte tag = data[offset++];
        switch (tag)
        {
            case TagNull:
                return null;
            case TagFalse:
                return false;
            case TagTrue:
                return true;
            case TagI64:
                return unchecked((long)ReadU64(data, ref offset));
            case TagU64:
                return ReadU64(data, ref offset);
            case TagF64:
                return BitConverter.Int64BitsToDouble(unchecked((long)ReadU64(data, ref offset)));
            case TagStr:
                return Encoding.UTF8.GetString(ReadBytes(data, ref offset, ReadU32(data, ref offset)));
            case TagBytes:
                return ReadBytes(data, ref offset, ReadU32(data, ref offset));
            case TagArray:
            {
                int count = checked((int)ReadU32(data, ref offset));
                var list = new List<object?>(count);
                for (int index = 0; index < count; index++)
                {
                    list.Add(DecodeValue(data, ref offset));
                }
                return list;
            }
            case TagMap:
            {
                int count = checked((int)ReadU32(data, ref offset));
                var map = new Dictionary<string, object?>(count);
                for (int index = 0; index < count; index++)
                {
                    string key = Encoding.UTF8.GetString(ReadBytes(data, ref offset, ReadU32(data, ref offset)));
                    map[key] = DecodeValue(data, ref offset);
                }
                return map;
            }
            default:
                throw new InvalidDataException($"unknown wire value tag: {tag}");
        }
    }

    private static uint ReadU32(byte[] data, ref int offset)
    {
        if (offset + 4 > data.Length)
        {
            throw new InvalidDataException("truncated wire value");
        }
        uint value = (uint)(data[offset] | (data[offset + 1] << 8) | (data[offset + 2] << 16) | (data[offset + 3] << 24));
        offset += 4;
        return value;
    }

    private static ulong ReadU64(byte[] data, ref int offset)
    {
        if (offset + 8 > data.Length)
        {
            throw new InvalidDataException("truncated wire value");
        }
        ulong value = 0;
        for (int index = 0; index < 8; index++)
        {
            value |= (ulong)data[offset + index] << (index * 8);
        }
        offset += 8;
        return value;
    }

    private static byte[] ReadBytes(byte[] data, ref int offset, uint length)
    {
        if (length > int.MaxValue || offset + (int)length > data.Length)
        {
            throw new InvalidDataException("truncated wire value");
        }
        byte[] result = new byte[(int)length];
        Buffer.BlockCopy(data, offset, result, 0, (int)length);
        offset += (int)length;
        return result;
    }

    public static List<RawFrame> DecodeFrames(byte[] data)
    {
        var frames = new List<RawFrame>();
        int offset = 0;
        while (offset < data.Length)
        {
            if (offset + 5 > data.Length)
            {
                throw new InvalidDataException("truncated wire frame header");
            }
            byte kind = data[offset++];
            uint length = ReadU32(data, ref offset);
            if (offset + (int)length > data.Length)
            {
                throw new InvalidDataException("truncated wire frame payload");
            }
            int start = offset;
            offset += (int)length;
            object? value = DecodeValue(data, ref start);
            frames.Add(new RawFrame(kind, value));
        }
        return frames;
    }

    public static JToken ToJToken(object? value)
    {
        switch (value)
        {
            case null:
                return JValue.CreateNull();
            case JToken token:
                return token;
            case bool boolean:
                return new JValue(boolean);
            case string text:
                return new JValue(text);
            case byte[] bytes:
            {
                var array = new JArray();
                foreach (byte item in bytes)
                {
                    array.Add((int)item);
                }
                return array;
            }
            case IDictionary<string, object?> map:
            {
                var obj = new JObject();
                foreach (KeyValuePair<string, object?> pair in map)
                {
                    obj[pair.Key] = ToJToken(pair.Value);
                }
                return obj;
            }
            case IDictionary dictionary:
            {
                var obj = new JObject();
                foreach (DictionaryEntry entry in dictionary)
                {
                    if (entry.Key is string key)
                    {
                        obj[key] = ToJToken(entry.Value);
                    }
                }
                return obj;
            }
            case IEnumerable sequence:
            {
                var array = new JArray();
                foreach (object? item in sequence)
                {
                    array.Add(ToJToken(item));
                }
                return array;
            }
            default:
                return JToken.FromObject(value);
        }
    }
}

/// <summary>One frame from the binary wire transport.</summary>
public sealed class RawFrame
{
    public RawFrame(byte kind, object? value)
    {
        Kind = kind;
        Value = value;
    }

    public byte Kind { get; }
    public object? Value { get; }
}

/// <summary>A pull iterator over buffered frames from a native raw session.</summary>
public sealed class RawGenerator : IEnumerable<RawFrame>, IEnumerator<RawFrame>, IDisposable
{
    private uint? _session;
    private bool _finished;
    private RawFrame? _current;

    private RawGenerator(uint session)
    {
        _session = session;
    }

    public static RawGenerator Open(object request)
    {
        byte[] response = NativeFacade.CallOpen(WireCodec.EncodeObject(request));
        foreach (RawFrame frame in WireCodec.DecodeFrames(response))
        {
            if (frame.Kind == WireCodec.FrameError)
            {
                throw new osbTKException(ErrorMessage(frame.Value));
            }
            if (frame.Kind != WireCodec.FrameResult)
            {
                continue;
            }
            if (frame.Value is Dictionary<string, object?> map)
            {
                if (map.TryGetValue("error", out object? error) && error is string message)
                {
                    throw new osbTKException(message);
                }
                if (map.TryGetValue("session", out object? sessionValue) && sessionValue != null)
                {
                    return new RawGenerator(Convert.ToUInt32(sessionValue, CultureInfo.InvariantCulture));
                }
            }
            throw new osbTKException("raw session open returned no session id");
        }
        throw new osbTKException("raw session open returned no result frame");
    }

    private static string ErrorMessage(object? value)
    {
        if (value is Dictionary<string, object?> map && map.TryGetValue("error", out object? error) && error is string message)
        {
            return message;
        }
        return value?.ToString() ?? "binary bridge operation failed";
    }

    public RawFrame Current => _current!;
    object IEnumerator.Current => Current!;

    public bool MoveNext()
    {
        if (_finished || _session is null)
        {
            return false;
        }
        byte[] data = NativeFacade.CallNext(_session.Value);
        if (data.Length == 0)
        {
            Dispose();
            return false;
        }
        List<RawFrame> frames = WireCodec.DecodeFrames(data);
        if (frames.Count == 0)
        {
            Dispose();
            return false;
        }
        RawFrame frame = frames[0];
        if (frame.Kind == WireCodec.FrameEnd)
        {
            Dispose();
            return false;
        }
        _current = frame;
        if (frame.Kind == WireCodec.FrameResult || frame.Kind == WireCodec.FrameError)
        {
            Release();
        }
        return true;
    }

    private void Release()
    {
        if (_session is null)
        {
            return;
        }
        try
        {
            NativeFacade.CallClose(_session.Value);
        }
        catch
        {
            // Session release is best-effort during iterator completion.
        }
        _session = null;
        _finished = true;
    }

    public void Reset() => throw new NotSupportedException();

    public void Dispose()
    {
        Release();
        _finished = true;
    }

    public RawGenerator GetEnumerator() => this;
    IEnumerator<RawFrame> IEnumerable<RawFrame>.GetEnumerator() => this;
    IEnumerator IEnumerable.GetEnumerator() => this;
}

/// <summary>Raw binary bridge client: operations return frame generators/lists.</summary>
public sealed class RawClient
{
    private readonly Dictionary<string, object?> _base;

    public RawClient(object? baseRequest = null)
    {
        _base = baseRequest is null ? new Dictionary<string, object?>() : ToMap(baseRequest);
    }

    private static Dictionary<string, object?> ToMap(object request)
    {
        if (request is Dictionary<string, object?> map)
        {
            return new Dictionary<string, object?>(map);
        }
        if (request is JObject obj)
        {
            return obj.Properties().ToDictionary(property => property.Name, property => (object?)property.Value);
        }
        throw new ArgumentException("raw client requests must be objects/dictionaries", nameof(request));
    }

    private Dictionary<string, object?> Merged(object request)
    {
        Dictionary<string, object?> merged = new Dictionary<string, object?>(_base);
        foreach (KeyValuePair<string, object?> pair in ToMap(request))
        {
            merged[pair.Key] = pair.Value;
        }
        if (!merged.ContainsKey("filesystem"))
        {
            merged["filesystem"] = osbTKTransport.FilesystemContext;
        }
        if (merged.TryGetValue("op", out object? opValue) && opValue is string op && op.Length > 0)
        {
            if (op.StartsWith("call.", StringComparison.Ordinal))
            {
                merged["op"] = op;
            }
            else
            {
                merged.Remove("op");
                merged["opId"] = WireCodec.WireOpId(op);
            }
        }
        return merged;
    }

    public RawGenerator Open(object request) => RawGenerator.Open(Merged(request));

    public List<RawFrame> Call(object request)
    {
        var frames = new List<RawFrame>();
        using RawGenerator generator = Open(request);
        while (generator.MoveNext())
        {
            frames.Add(generator.Current);
        }
        return frames;
    }
}
