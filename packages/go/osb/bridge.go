package osb

import (
	"bytes"
	"context"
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

func jsonSafeWireValue(value any) any {
	switch typed := value.(type) {
	case []byte:
		out := make([]int, len(typed))
		for index, item := range typed {
			out[index] = int(item)
		}
		return out
	case map[string]any:
		out := make(map[string]any, len(typed))
		for key, item := range typed {
			out[key] = jsonSafeWireValue(item)
		}
		return out
	case []any:
		out := make([]any, len(typed))
		for index, item := range typed {
			out[index] = jsonSafeWireValue(item)
		}
		return out
	default:
		return value
	}
}

// bridgeTransport is an http.RoundTripper that routes the generated client's
// requests to the native JSON bridge instead of the network. The operation is
// the last path segment (which is exactly the native `op`); the request body is
// merged with it. Bridge errors come back as a 400 so the client raises them.
type bridgeTransport struct {
	exec       bridgeExecutor
	execBinary func([]byte) ([]byte, error)
}

type bridgeBodyContextKey struct{}

func transportSupportsBinary(transport http.RoundTripper) bool {
	switch typed := transport.(type) {
	case bridgeTransport:
		return typed.execBinary != nil
	case *bridgeTransport:
		return typed != nil && typed.execBinary != nil
	}
	return false
}

// prepareBridgePostBody keeps the typed request object in context for the
// binary bridge transport so it never has to serialize JSON text first.
func prepareBridgePostBody(
	transport http.RoundTripper,
	postBody interface{},
	contentType string,
) (*bytes.Buffer, interface{}, error) {
	if transportSupportsBinary(transport) {
		return nil, postBody, nil
	}
	body, err := setBody(postBody, contentType)
	return body, nil, err
}

func attachBridgeBody(request *http.Request, body interface{}) *http.Request {
	return request.WithContext(context.WithValue(request.Context(), bridgeBodyContextKey{}, body))
}

func (transport bridgeTransport) RoundTrip(request *http.Request) (*http.Response, error) {
	body := map[string]any{}
	if typed := request.Context().Value(bridgeBodyContextKey{}); typed != nil {
		mapped, err := wireObject(typed)
		if err != nil {
			return nil, err
		}
		body = mapped
	} else if request.Body != nil {
		data, err := io.ReadAll(request.Body)
		if err != nil {
			return nil, err
		}
		if len(bytes.TrimSpace(data)) > 0 {
			decoder := json.NewDecoder(bytes.NewReader(data))
			decoder.UseNumber()
			if err := decoder.Decode(&body); err != nil {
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
	if transport.execBinary != nil {
		requestBytes, err := EncodeWireValue(body)
		if err != nil {
			return nil, err
		}
		framed, err := transport.execBinary(requestBytes)
		if err != nil {
			return nil, err
		}
		frames, err := DecodeWireFrames(framed)
		if err != nil {
			return nil, err
		}
		var response any
		found := false
		for _, frame := range frames {
			if frame.Kind == WireFrameError {
				response = map[string]any{"error": wireErrorMessage(frame.Value)}
				found = true
				break
			}
			if frame.Kind == WireFrameResult {
				response = frame.Value
				found = true
				break
			}
		}
		if !found {
			return nil, fmt.Errorf("osb: binary bridge operation returned no result frame")
		}
		responseBytes, err := json.Marshal(jsonSafeWireValue(response))
		if err != nil {
			return nil, err
		}
		responseText = string(responseBytes)
	} else if transport.exec != nil {
		encoded, err := json.Marshal(body)
		if err != nil {
			return nil, err
		}
		responseText, err = transport.exec(string(encoded))
		if err != nil {
			return nil, err
		}
	} else {
		return nil, fmt.Errorf("osb: no bridge transport configured")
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
