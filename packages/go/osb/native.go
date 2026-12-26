// Package osb is the typed Go SDK over the osbTK native engine. The models and services in this package are generated from the
// OpenAPI contract in `crates/osb-api`; this file wraps the native C ABI
// (`osbtk_exec` / `osbtk_runtime_exec`) with `purego`, so no cgo is required.
package osb

import (
	"fmt"
	"os"
	"path/filepath"
	"runtime"
	"sync"
	"unsafe"

	"github.com/ebitengine/purego"
)

type nativeLibrary struct {
	version      func() *byte
	exec         func(*byte) *byte
	execBlob     func(*byte, *byte, uintptr, **byte, **byte, *uintptr) int32
	execBinaryFn func(*byte, uintptr, **byte, *uintptr) int32
	callOpenFn   func(*byte, uintptr, **byte, *uintptr) int32
	callNextFn   func(uint32, **byte, *uintptr) int32
	callCloseFn  func(uint32, **byte, *uintptr) int32
	bytesFree    func(*byte, uintptr)
	stringFree   func(*byte)
	runtimeNew   func(float64, float64) uintptr
	runtimeFree  func(uintptr)
	runtimeExec  func(uintptr, *byte) *byte
	// runtimeExecBinaryFn runs a binary wire request against a runtime handle.
	runtimeExecBinaryFn func(uintptr, *byte, uintptr, **byte, *uintptr) int32
}

var (
	nativeOnce sync.Once
	nativeLib  *nativeLibrary
	nativeErr  error
)

func libraryNames() []string {
	switch runtime.GOOS {
	case "windows":
		return []string{"osb_native.dll"}
	case "darwin":
		return []string{"libosb_native.dylib"}
	default:
		return []string{"libosb_native.so"}
	}
}

// findLibrary locates the cdylib from OSBTK_NATIVE_LIB, next to the executable
// or working directory, or by walking up to a cargo target/{debug,release}
// directory. As a final fallback it returns the platform library name so the
// OS loader can resolve a system-installed library from its search path.
func findLibrary() (string, error) {
	if override := os.Getenv("OSBTK_NATIVE_LIB"); override != "" {
		if _, err := os.Stat(override); err == nil {
			return override, nil
		}
	}
	names := libraryNames()
	var roots []string
	if executable, err := os.Executable(); err == nil {
		roots = append(roots, filepath.Dir(executable))
	}
	if directory, err := os.Getwd(); err == nil {
		roots = append(roots, directory)
	}
	for _, root := range roots {
		for _, name := range names {
			candidate := filepath.Join(root, name)
			if _, err := os.Stat(candidate); err == nil {
				return candidate, nil
			}
		}
		directory := root
		for depth := 0; depth < 8; depth++ {
			for _, name := range names {
				for _, profile := range []string{"debug", "release"} {
					candidate := filepath.Join(directory, "target", profile, name)
					if _, err := os.Stat(candidate); err == nil {
						return candidate, nil
					}
				}
			}
			parent := filepath.Dir(directory)
			if parent == directory {
				break
			}
			directory = parent
		}
	}
	return names[0], nil
}

func loadNative() (*nativeLibrary, error) {
	nativeOnce.Do(func() {
		path, err := findLibrary()
		if err != nil {
			nativeErr = err
			return
		}
		handle, err := openLibrary(path)
		if err != nil {
			nativeErr = fmt.Errorf("osb: %w", err)
			return
		}
		library := &nativeLibrary{}
		purego.RegisterLibFunc(&library.version, handle, "osbtk_version")
		purego.RegisterLibFunc(&library.exec, handle, "osbtk_exec")
		purego.RegisterLibFunc(&library.execBlob, handle, "osbtk_exec_blob")
		purego.RegisterLibFunc(&library.execBinaryFn, handle, "osbtk_exec_binary")
		purego.RegisterLibFunc(&library.callOpenFn, handle, "osbtk_call_open")
		purego.RegisterLibFunc(&library.callNextFn, handle, "osbtk_call_next")
		purego.RegisterLibFunc(&library.callCloseFn, handle, "osbtk_call_close")
		purego.RegisterLibFunc(&library.bytesFree, handle, "osbtk_bytes_free")
		purego.RegisterLibFunc(&library.stringFree, handle, "osbtk_string_free")
		purego.RegisterLibFunc(&library.runtimeNew, handle, "osbtk_runtime_new")
		purego.RegisterLibFunc(&library.runtimeFree, handle, "osbtk_runtime_free")
		purego.RegisterLibFunc(&library.runtimeExec, handle, "osbtk_runtime_exec")
		purego.RegisterLibFunc(&library.runtimeExecBinaryFn, handle, "osbtk_runtime_exec_binary")
		nativeLib = library
	})
	return nativeLib, nativeErr
}

func cString(value string) []byte {
	buffer := make([]byte, len(value)+1)
	copy(buffer, value)
	return buffer
}

func goString(pointer *byte) string {
	if pointer == nil {
		return ""
	}
	length := 0
	for ptr := unsafe.Pointer(pointer); *(*byte)(unsafe.Add(ptr, length)) != 0; length++ {
	}
	return string(unsafe.Slice(pointer, length))
}

// callExec runs a stateless JSON request against the native bridge.
func (library *nativeLibrary) callExec(request string) (string, error) {
	buffer := cString(request)
	result := library.exec(&buffer[0])
	runtime.KeepAlive(buffer)
	if result == nil {
		return "", fmt.Errorf("osb: null response")
	}
	text := goString(result)
	library.stringFree(result)
	return text, nil
}

// callExecBlob runs a byte-carrying IO request over the raw bridge transport.
func (library *nativeLibrary) callExecBlob(request string, input []byte) (string, []byte, error) {
	buffer := cString(request)
	var inputPtr *byte
	if len(input) > 0 {
		inputPtr = &input[0]
	}
	var outJSON *byte
	var outData *byte
	var outLen uintptr
	library.execBlob(&buffer[0], inputPtr, uintptr(len(input)), &outJSON, &outData, &outLen)
	runtime.KeepAlive(buffer)
	runtime.KeepAlive(input)
	if outJSON == nil {
		return "", nil, fmt.Errorf("osb: null response")
	}
	meta := goString(outJSON)
	library.stringFree(outJSON)
	var output []byte
	if outData != nil && outLen > 0 {
		output = make([]byte, int(outLen))
		copy(output, unsafe.Slice(outData, int(outLen)))
		library.bytesFree(outData, outLen)
	}
	return meta, output, nil
}

func (library *nativeLibrary) takeBytes(pointer *byte, length uintptr) []byte {
	if pointer == nil || length == 0 {
		return []byte{}
	}
	result := make([]byte, int(length))
	copy(result, unsafe.Slice(pointer, int(length)))
	library.bytesFree(pointer, length)
	return result
}

func (library *nativeLibrary) callExecBinary(request []byte) ([]byte, error) {
	buffer := request
	if len(buffer) == 0 {
		buffer = []byte{0}
	}
	var outData *byte
	var outLen uintptr
	library.execBinaryFn(&buffer[0], uintptr(len(request)), &outData, &outLen)
	runtime.KeepAlive(buffer)
	return library.takeBytes(outData, outLen), nil
}

func (library *nativeLibrary) callRuntimeExecBinary(handle uintptr, request []byte) ([]byte, error) {
	buffer := request
	if len(buffer) == 0 {
		buffer = []byte{0}
	}
	var outData *byte
	var outLen uintptr
	library.runtimeExecBinaryFn(handle, &buffer[0], uintptr(len(request)), &outData, &outLen)
	runtime.KeepAlive(buffer)
	return library.takeBytes(outData, outLen), nil
}

func (library *nativeLibrary) binaryOpen(request []byte) ([]byte, error) {
	buffer := request
	if len(buffer) == 0 {
		buffer = []byte{0}
	}
	var outData *byte
	var outLen uintptr
	library.callOpenFn(&buffer[0], uintptr(len(request)), &outData, &outLen)
	runtime.KeepAlive(buffer)
	return library.takeBytes(outData, outLen), nil
}

func (library *nativeLibrary) binaryNext(session uint32) ([]byte, error) {
	var outData *byte
	var outLen uintptr
	library.callNextFn(session, &outData, &outLen)
	return library.takeBytes(outData, outLen), nil
}

func (library *nativeLibrary) binaryClose(session uint32) ([]byte, error) {
	var outData *byte
	var outLen uintptr
	library.callCloseFn(session, &outData, &outLen)
	return library.takeBytes(outData, outLen), nil
}

// Version returns the native runtime version string.
func Version() (string, error) {
	library, err := loadNative()
	if err != nil {
		return "", err
	}
	result := library.version()
	if result == nil {
		return "", nil
	}
	text := goString(result)
	library.stringFree(result)
	return text, nil
}
