// Host filesystem I/O: directories, text/bytes, copies, renames and listings.
//
// The C# SDK has no separate `IO` client; .NET's System.IO is the host
// filesystem surface used by the SDK's file-path operations.

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Io
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-io");
        string ioDir = Path.Combine(root, "io");
        Directory.CreateDirectory(ioDir);
        string ioPath = Path.Combine(ioDir, "a.txt");
        File.WriteAllText(ioPath, "hello");
        string copied = Path.Combine(ioDir, "b.txt");
        File.Copy(ioPath, copied);
        string renamed = Path.Combine(ioDir, "c.txt");
        File.Move(copied, renamed);

        try
        {
            var summary = new
            {
                exists = File.Exists(renamed),
                isFile = File.Exists(renamed),
                isDir = Directory.Exists(ioDir),
                size = new FileInfo(renamed).Length,
                text = File.ReadAllText(renamed),
                bytes = File.ReadAllBytes(renamed).Length,
                entries = Directory
                    .GetFileSystemEntries(ioDir)
                    .Select(path => Path.GetFileName(path) ?? string.Empty)
                    .OrderBy(name => name, StringComparer.Ordinal)
                    .ToList(),
            };

            ExampleHelpers.Print(summary);
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
