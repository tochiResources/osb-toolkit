package osb

import (
	"bytes"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"path"
	"strings"
	"sync"
)

var filesystemContext = struct {
	sync.RWMutex
	value string
}{value: "native"}

// SetFilesystemContext selects the global filesystem context attached to
// bridge requests.
func SetFilesystemContext(value string) {
	if value == "" {
		value = "native"
	}
	filesystemContext.Lock()
	filesystemContext.value = value
	filesystemContext.Unlock()
}

// CurrentFilesystemContext returns the global filesystem context attached to bridge
// requests.
func CurrentFilesystemContext() string {
	filesystemContext.RLock()
	defer filesystemContext.RUnlock()
	return filesystemContext.value
}

// bridgeExecutor runs a JSON request against the native bridge and returns the
// JSON response.
type bridgeExecutor func(request string) (string, error)

// blobExecutor runs a byte-carrying IO request over the raw bridge transport.
type blobExecutor func(request string, input []byte) (string, []byte, error)

var rawIOOps = map[string]bool{
	"IO.read": true, "IO.readSync": true,
	"IO.readBuffer": true, "IO.readBufferSync": true,
	"IO.readBlob": true, "IO.readBlobSync": true,
	"IO.write": true, "IO.writeSync": true,
	"IO.writeBuffer": true, "IO.writeBufferSync": true,
	"IO.writeBlob": true, "IO.writeBlobSync": true,
	"IO.append": true, "IO.appendSync": true,
	"IO.appendBuffer": true, "IO.appendBufferSync": true,
	"IO.appendBlob": true, "IO.appendBlobSync": true,
	"IO.readStreamChunk": true, "IO.readStreamChunkSync": true,
	"IO.writeStreamChunk": true, "IO.writeStreamChunkSync": true,
	"IO.closeWriteStream": true, "IO.closeWriteStreamSync": true,
}

func bytesFromJSON(value any) []byte {
	items, ok := value.([]any)
	if !ok {
		return nil
	}
	out := make([]byte, 0, len(items))
	for _, item := range items {
		if number, ok := item.(float64); ok {
			out = append(out, byte(number))
		}
	}
	return out
}

// bridgeTransport is an http.RoundTripper that routes the generated client's
// requests to the native JSON bridge instead of the network. The operation is
// the last path segment (which is exactly the native `op`); the request body is
// merged with it. Bridge errors come back as a 400 so the client raises them.
type bridgeTransport struct {
	exec     bridgeExecutor
	execBlob blobExecutor
}

func (transport bridgeTransport) RoundTrip(request *http.Request) (*http.Response, error) {
	body := map[string]any{}
	if request.Body != nil {
		data, err := io.ReadAll(request.Body)
		if err != nil {
			return nil, err
		}
		if len(bytes.TrimSpace(data)) > 0 {
			if err := json.Unmarshal(data, &body); err != nil {
				return nil, err
			}
		}
	}
	op := path.Base(request.URL.Path)
	body["op"] = op
	if _, ok := body["filesystem"]; !ok {
		body["filesystem"] = CurrentFilesystemContext()
	}
	responseText := ""
	if rawIOOps[op] && transport.execBlob != nil {
		var input []byte
		if content, ok := body["content"]; ok {
			input = bytesFromJSON(content)
			delete(body, "content")
		}
		if buffer, ok := body["buffer"].(map[string]any); ok {
			if content, ok := buffer["content"]; ok {
				input = bytesFromJSON(content)
			}
			delete(body, "buffer")
		}
		if blob, ok := body["blob"].(map[string]any); ok {
			if content, ok := blob["content"]; ok {
				input = bytesFromJSON(content)
			}
			if _, ok := body["mimeType"]; !ok {
				if mime, ok := blob["mimeType"].(string); ok {
					body["mimeType"] = mime
				}
			}
			delete(body, "blob")
		}
		encoded, err := json.Marshal(body)
		if err != nil {
			return nil, err
		}
		meta, output, err := transport.execBlob(string(encoded), input)
		if err != nil {
			return nil, err
		}
		var response map[string]any
		if err := json.Unmarshal([]byte(meta), &response); err != nil {
			response = map[string]any{"error": fmt.Sprintf("invalid bridge response: %v", err)}
		} else if strings.Contains(op, "read") || strings.Contains(op, "write") || strings.HasPrefix(op, "IO.closeWriteStream") {
			content := make([]int32, len(output))
			for index, value := range output {
				content[index] = int32(value)
			}
			response["content"] = content
		}
		responseBytes, err := json.Marshal(response)
		if err != nil {
			return nil, err
		}
		responseText = string(responseBytes)
	} else {
		encoded, err := json.Marshal(body)
		if err != nil {
			return nil, err
		}
		responseText, err = transport.exec(string(encoded))
		if err != nil {
			return nil, err
		}
	}

	status := http.StatusOK
	var probe map[string]any
	if json.Unmarshal([]byte(responseText), &probe) == nil {
		if _, isError := probe["error"]; isError {
			status = http.StatusBadRequest
		}
	}

	return &http.Response{
		StatusCode: status,
		Status:     http.StatusText(status),
		Header:     http.Header{"Content-Type": []string{"application/json"}},
		Body:       io.NopCloser(strings.NewReader(responseText)),
		Request:    request,
	}, nil
}
