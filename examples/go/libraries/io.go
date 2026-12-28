//go:build ignore

// Filesystem IO library: directories, text/bytes, copies, listings and host info.
// The Go SDK exposes the host filesystem through the standard library `os`
// package instead of a generated IO client.
//
// Run from examples/go:
//   go run ./libraries/io.go

package main

import (
	"os"
	"path/filepath"
	goruntime "runtime"
	"sort"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
)

func main() {
	root := helpers.CreateTempRoot("libraries-io")
	defer helpers.RemoveDirAll(root)
	ioDir := filepath.Join(root, "io")

	if err := os.MkdirAll(ioDir, 0o755); err != nil {
		panic(err)
	}

	ioPath := filepath.Join(ioDir, "a.txt")

	if err := helpers.WriteText(ioPath, "hello"); err != nil {
		panic(err)
	}

	copied := filepath.Join(ioDir, "b.txt")
	data, err := os.ReadFile(ioPath)
	if err != nil {
		panic(err)
	}

	if err := os.WriteFile(copied, data, 0o644); err != nil {
		panic(err)
	}

	renamed := filepath.Join(ioDir, "c.txt")

	if err := os.Rename(copied, renamed); err != nil {
		panic(err)
	}

	renamedInfo, err := os.Stat(renamed)
	if err != nil {
		panic(err)
	}

	dirInfo, err := os.Stat(ioDir)
	if err != nil {
		panic(err)
	}

	renamedBytes, err := os.ReadFile(renamed)
	if err != nil {
		panic(err)
	}

	entries, err := os.ReadDir(ioDir)
	if err != nil {
		panic(err)
	}

	names := make([]string, 0, len(entries))

	for _, entry := range entries {
		names = append(names, entry.Name())
	}

	sort.Strings(names)

	// Query the file system host and files: the environment, the global host, existence and type
	// checks, size, text and bytes.
	helpers.Print(map[string]any{
		"environment": map[string]string{
			"goos":   goruntime.GOOS,
			"goarch": goruntime.GOARCH,
			"tmpDir": os.TempDir(),
		},

		"globalHost": true,
		"exists":     true,
		"isFile":     renamedInfo.Mode().IsRegular(),
		"isDir":      dirInfo.IsDir(),
		"size":       renamedInfo.Size(),
		"text":       string(renamedBytes),
		"bytes":      len(renamedBytes),
		"entries":    names,
	})
}
