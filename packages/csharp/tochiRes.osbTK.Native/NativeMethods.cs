using System.Runtime.InteropServices;
using System.Text;

namespace tochiRes.osbTK.Native;

/// <summary>
/// Calls into the osb C ABI (<c>crates/osb-native</c>). The library is loaded by
/// path, from <c>OSBTK_NATIVE_LIB</c>, next to the app or this assembly (also
/// under <c>runtimes/&lt;rid&gt;/native/</c> and the per-architecture folder the
/// .NET Framework build targets copy it into), from the platform loader's search
/// path, or by walking up to the cargo <c>target/{debug,release}</c> directory.
/// Its exports are called through <c>unmanaged[Cdecl]</c> function pointers, so
/// the same code runs on .NET Framework 4.6.1+, .NET Core and .NET 5+.
/// </summary>
internal static unsafe class NativeMethods
{
    private static readonly string[] Profiles = ["debug", "release"];

    private static readonly delegate* unmanaged[Cdecl]<IntPtr> VersionFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, IntPtr> ExecFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, byte*, nuint, IntPtr*, IntPtr*, nuint*, int> ExecBlobFn;
    private static readonly delegate* unmanaged[Cdecl]<byte*, nuint, IntPtr*, nuint*, int> ExecBinaryFn;
    private static readonly delegate* unmanaged[Cdecl]<byte*, nuint, IntPtr*, nuint*, int> CallOpenFn;
    private static readonly delegate* unmanaged[Cdecl]<uint, IntPtr*, nuint*, int> CallNextFn;
    private static readonly delegate* unmanaged[Cdecl]<uint, IntPtr*, nuint*, int> CallCloseFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, nuint, void> BytesFreeFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, void> StringFreeFn;
    private static readonly delegate* unmanaged[Cdecl]<double, double, IntPtr> RuntimeNewFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, void> RuntimeFreeFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, IntPtr, IntPtr> RuntimeExecFn;
    private static readonly delegate* unmanaged[Cdecl]<IntPtr, byte*, nuint, IntPtr*, nuint*, int> RuntimeExecBinaryFn;

    static NativeMethods()
    {
        IntPtr library = Load();
        VersionFn = (delegate* unmanaged[Cdecl]<IntPtr>)Export(library, "osbtk_version");
        ExecFn = (delegate* unmanaged[Cdecl]<IntPtr, IntPtr>)Export(library, "osbtk_exec");
        ExecBlobFn = (delegate* unmanaged[Cdecl]<IntPtr, byte*, nuint, IntPtr*, IntPtr*, nuint*, int>)Export(library, "osbtk_exec_blob");
        ExecBinaryFn = (delegate* unmanaged[Cdecl]<byte*, nuint, IntPtr*, nuint*, int>)Export(library, "osbtk_exec_binary");
        CallOpenFn = (delegate* unmanaged[Cdecl]<byte*, nuint, IntPtr*, nuint*, int>)Export(library, "osbtk_call_open");
        CallNextFn = (delegate* unmanaged[Cdecl]<uint, IntPtr*, nuint*, int>)Export(library, "osbtk_call_next");
        CallCloseFn = (delegate* unmanaged[Cdecl]<uint, IntPtr*, nuint*, int>)Export(library, "osbtk_call_close");
        BytesFreeFn = (delegate* unmanaged[Cdecl]<IntPtr, nuint, void>)Export(library, "osbtk_bytes_free");
        StringFreeFn = (delegate* unmanaged[Cdecl]<IntPtr, void>)Export(library, "osbtk_string_free");
        RuntimeNewFn = (delegate* unmanaged[Cdecl]<double, double, IntPtr>)Export(library, "osbtk_runtime_new");
        RuntimeFreeFn = (delegate* unmanaged[Cdecl]<IntPtr, void>)Export(library, "osbtk_runtime_free");
        RuntimeExecFn = (delegate* unmanaged[Cdecl]<IntPtr, IntPtr, IntPtr>)Export(library, "osbtk_runtime_exec");
        RuntimeExecBinaryFn = (delegate* unmanaged[Cdecl]<IntPtr, byte*, nuint, IntPtr*, nuint*, int>)Export(library, "osbtk_runtime_exec_binary");
    }

    public static string Version() => Take(VersionFn());

    public static string Exec(string requestJson)
    {
        IntPtr input = ToUtf8(requestJson);
        try
        {
            return Take(ExecFn(input));
        }
        finally
        {
            Marshal.FreeHGlobal(input);
        }
    }

    public static BlobResult ExecBlob(string requestJson, byte[] input)
    {
        IntPtr requestPtr = ToUtf8(requestJson);
        byte[] payload = input ?? Array.Empty<byte>();
        try
        {
            IntPtr metaPtr = IntPtr.Zero;
            IntPtr dataPtr = IntPtr.Zero;
            nuint dataLen = 0;
            fixed (byte* inputPtr = payload)
            {
                ExecBlobFn(requestPtr, inputPtr, (nuint)payload.Length, &metaPtr, &dataPtr, &dataLen);
            }
            string meta = Take(metaPtr);
            byte[] bytes = new byte[(int)dataLen];
            if (dataPtr != IntPtr.Zero && dataLen > 0)
            {
                try
                {
                    Marshal.Copy(dataPtr, bytes, 0, (int)dataLen);
                }
                finally
                {
                    BytesFreeFn(dataPtr, dataLen);
                }
            }
            return new BlobResult(meta, bytes);
        }
        finally
        {
            Marshal.FreeHGlobal(requestPtr);
        }
    }

    public static byte[] ExecBinary(byte[] request) => StatelessBinaryCall(0, request);

    public static byte[] CallOpen(byte[] request) => StatelessBinaryCall(1, request);

    private static byte[] StatelessBinaryCall(int kind, byte[] request)
    {
        byte[] payload = request ?? Array.Empty<byte>();
        fixed (byte* requestPtr = payload)
        {
            IntPtr data = IntPtr.Zero;
            nuint dataLength = 0;
            if (kind == 0)
            {
                ExecBinaryFn(requestPtr, (nuint)payload.Length, &data, &dataLength);
            }
            else
            {
                CallOpenFn(requestPtr, (nuint)payload.Length, &data, &dataLength);
            }
            return TakeBytes(data, dataLength);
        }
    }

    public static byte[] CallNext(uint session)
    {
        IntPtr data = IntPtr.Zero;
        nuint dataLength = 0;
        CallNextFn(session, &data, &dataLength);
        return TakeBytes(data, dataLength);
    }

    public static byte[] CallClose(uint session)
    {
        IntPtr data = IntPtr.Zero;
        nuint dataLength = 0;
        CallCloseFn(session, &data, &dataLength);
        return TakeBytes(data, dataLength);
    }

    private static byte[] TakeBytes(IntPtr data, nuint length)
    {
        int count = (int)length;
        byte[] bytes = new byte[count];
        if (data != IntPtr.Zero && count > 0)
        {
            try
            {
                Marshal.Copy(data, bytes, 0, count);
            }
            finally
            {
                BytesFreeFn(data, length);
            }
        }
        return bytes;
    }

    public static IntPtr RuntimeNew(double width, double height) => RuntimeNewFn(width, height);

    public static void RuntimeFree(IntPtr sb) => RuntimeFreeFn(sb);

    public static string RuntimeExec(IntPtr sb, string requestJson)
    {
        IntPtr input = ToUtf8(requestJson);
        try
        {
            return Take(RuntimeExecFn(sb, input));
        }
        finally
        {
            Marshal.FreeHGlobal(input);
        }
    }

    /// <summary>
    /// Runs a binary wire request against a runtime handle and returns framed
    /// binary response bytes.
    /// </summary>
    public static byte[] RuntimeExecBinary(IntPtr sb, byte[] request)
    {
        byte[] payload = request ?? Array.Empty<byte>();
        fixed (byte* requestPtr = payload)
        {
            IntPtr data = IntPtr.Zero;
            nuint dataLength = 0;
            RuntimeExecBinaryFn(sb, requestPtr, (nuint)payload.Length, &data, &dataLength);
            return TakeBytes(data, dataLength);
        }
    }

    /// <summary>Copies <paramref name="value"/> to unmanaged memory as NUL-terminated UTF-8.</summary>
    private static IntPtr ToUtf8(string value)
    {
        int length = Encoding.UTF8.GetByteCount(value);
        IntPtr buffer = Marshal.AllocHGlobal(length + 1);
        fixed (char* chars = value)
        {
            Encoding.UTF8.GetBytes(chars, value.Length, (byte*)buffer, length);
        }
        ((byte*)buffer)[length] = 0;
        return buffer;
    }

    /// <summary>Reads and frees a NUL-terminated UTF-8 string the engine returned.</summary>
    private static string Take(IntPtr result)
    {
        if (result == IntPtr.Zero)
        {
            return string.Empty;
        }

        try
        {
            byte* bytes = (byte*)result;
            int length = 0;
            while (bytes[length] != 0)
            {
                length++;
            }
            return Encoding.UTF8.GetString(bytes, length);
        }
        finally
        {
            StringFreeFn(result);
        }
    }

    private static string FileName =>
        RuntimeInformation.IsOSPlatform(OSPlatform.Windows) ? "osb_native.dll"
        : RuntimeInformation.IsOSPlatform(OSPlatform.OSX) ? "libosb_native.dylib"
        : "libosb_native.so";

    /// <summary>The NuGet runtime identifier of this process (<c>win-x86</c>, <c>linux-arm</c>, ...).</summary>
    private static string RuntimeId
    {
        get
        {
            string os = RuntimeInformation.IsOSPlatform(OSPlatform.Windows) ? "win"
                : RuntimeInformation.IsOSPlatform(OSPlatform.OSX) ? "osx"
                : "linux";
            return $"{os}-{ArchitectureTag}";
        }
    }

    /// <summary>The process architecture as a runtime-identifier suffix.</summary>
    private static string ArchitectureTag => RuntimeInformation.ProcessArchitecture switch
    {
        Architecture.X86 => "x86",
        Architecture.Arm => "arm",
        Architecture.Arm64 => "arm64",
        _ => "x64",
    };

    private static IntPtr Load()
    {
        string? configured = Environment.GetEnvironmentVariable("OSBTK_NATIVE_LIB");
        if (!string.IsNullOrEmpty(configured) && File.Exists(configured) && TryLoad(configured!, out IntPtr configuredHandle))
        {
            return configuredHandle;
        }

        var roots = new List<string>();
        if (!string.IsNullOrEmpty(AppContext.BaseDirectory))
        {
            roots.Add(AppContext.BaseDirectory);
        }

        string? assemblyDirectory = Path.GetDirectoryName(typeof(NativeMethods).Assembly.Location);
        if (!string.IsNullOrEmpty(assemblyDirectory) && !roots.Contains(assemblyDirectory!))
        {
            roots.Add(assemblyDirectory!);
        }

        foreach (string root in roots)
        {
            foreach (string candidate in new[]
            {
                Path.Combine(root, FileName),
                Path.Combine(root, "runtimes", RuntimeId, "native", FileName),
                // Where the .NET Framework build targets copy each architecture's library.
                Path.Combine(root, "osbtk-native", ArchitectureTag, FileName),
            })
            {
                if (File.Exists(candidate) && TryLoad(candidate, out IntPtr handle))
                {
                    return handle;
                }
            }
        }

        // The platform loader's own search path (system-installed libraries).
        if (TryLoad(FileName, out IntPtr searchedHandle))
        {
            return searchedHandle;
        }

        string? directory = AppContext.BaseDirectory;
        for (int depth = 0; depth < 8 && directory is not null; depth++)
        {
            foreach (string profile in Profiles)
            {
                string candidate = Path.Combine(directory, "target", profile, FileName);
                if (File.Exists(candidate) && TryLoad(candidate, out IntPtr handle))
                {
                    return handle;
                }
            }

            directory = Path.GetDirectoryName(directory);
        }

        throw new DllNotFoundException(
            $"The osb native library ({FileName}, {RuntimeId}) was not found. Install the tochiRes.osbTK package for this "
                + "architecture, build it with `cargo build -p osb-native`, or set OSBTK_NATIVE_LIB to its path."
        );
    }

    private static IntPtr Export(IntPtr library, string name)
    {
        IntPtr address = GetExport(library, name);
        return address != IntPtr.Zero
            ? address
            : throw new EntryPointNotFoundException($"The osb native library has no `{name}` export.");
    }

#if NET5_0_OR_GREATER
    private static bool TryLoad(string path, out IntPtr handle) => NativeLibrary.TryLoad(path, out handle);

    private static IntPtr GetExport(IntPtr library, string name) =>
        NativeLibrary.TryGetExport(library, name, out IntPtr address) ? address : IntPtr.Zero;
#else
    private static bool TryLoad(string path, out IntPtr handle)
    {
        handle = RuntimeInformation.IsOSPlatform(OSPlatform.Windows) ? Kernel32.LoadLibraryW(path) : Dl.Open(path);
        return handle != IntPtr.Zero;
    }

    private static IntPtr GetExport(IntPtr library, string name) =>
        RuntimeInformation.IsOSPlatform(OSPlatform.Windows) ? Kernel32.GetProcAddress(library, name) : Dl.Symbol(library, name);

    private static class Kernel32
    {
        [DllImport("kernel32", CharSet = CharSet.Unicode, SetLastError = true)]
        public static extern IntPtr LoadLibraryW(string path);

        [DllImport("kernel32", CharSet = CharSet.Ansi, BestFitMapping = false, ThrowOnUnmappableChar = true)]
        public static extern IntPtr GetProcAddress(IntPtr module, string name);
    }

    /// <summary><c>dlopen</c>/<c>dlsym</c>: in <c>libdl.so.2</c> on glibc, <c>libdl</c> elsewhere.</summary>
    private static class Dl
    {
        private const int RtldNow = 2;

        public static IntPtr Open(string path)
        {
            try
            {
                return Glibc.dlopen(path, RtldNow);
            }
            catch (DllNotFoundException)
            {
                return Libdl.dlopen(path, RtldNow);
            }
        }

        public static IntPtr Symbol(IntPtr library, string name)
        {
            try
            {
                return Glibc.dlsym(library, name);
            }
            catch (DllNotFoundException)
            {
                return Libdl.dlsym(library, name);
            }
        }

        private static class Glibc
        {
            [DllImport("libdl.so.2", CharSet = CharSet.Ansi, BestFitMapping = false, ThrowOnUnmappableChar = true)]
            public static extern IntPtr dlopen(string path, int flags);

            [DllImport("libdl.so.2", CharSet = CharSet.Ansi, BestFitMapping = false, ThrowOnUnmappableChar = true)]
            public static extern IntPtr dlsym(IntPtr library, string name);
        }

        private static class Libdl
        {
            [DllImport("libdl", CharSet = CharSet.Ansi, BestFitMapping = false, ThrowOnUnmappableChar = true)]
            public static extern IntPtr dlopen(string path, int flags);

            [DllImport("libdl", CharSet = CharSet.Ansi, BestFitMapping = false, ThrowOnUnmappableChar = true)]
            public static extern IntPtr dlsym(IntPtr library, string name);
        }
    }
#endif
}
