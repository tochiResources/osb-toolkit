package osb

import (
	"errors"
	"net/http"
	goruntime "runtime"
	"sync"
)

// ClientSession owns the generated ClientAPI and, for a runtime-bound client,
// the native storyboard runtime handle shared by factory-created child clients.
type ClientSession struct {
	// API is the generated bridge client wired to this session's bridge.
	API *ClientAPI

	configuration *Configuration
	library       *nativeLibrary
	handle        uintptr
	closed        bool
}

// NewStatelessSession creates a stateless bridge session. With no explicit
// configuration it routes the generated API clients to osbtk_exec.
func NewStatelessSession(configuration *Configuration) *ClientSession {
	if configuration == nil {
		configuration = NewConfiguration()
		configuration.HTTPClient = &http.Client{Transport: bridgeTransport{
			exec: func(request string) (string, error) {
				library, err := loadNative()
				if err != nil {
					return "", err
				}
				return library.callExec(request)
			},
			execBlob: func(request string, input []byte) (string, []byte, error) {
				library, err := loadNative()
				if err != nil {
					return "", nil, err
				}
				return library.callExecBlob(request, input)
			},
		}}
	}
	return &ClientSession{API: NewClientAPI(configuration), configuration: configuration}
}

// NewRuntimeSession creates a live native runtime and a generated API client
// wired to osbtk_runtime_exec.
func NewRuntimeSession(configuration *Configuration, width, height float64) (*ClientSession, error) {
	library, err := loadNative()
	if err != nil {
		return nil, err
	}
	handle := library.runtimeNew(width, height)
	if handle == 0 {
		return nil, errors.New("osb: native runtime creation failed")
	}
	resolved := NewConfiguration()
	if configuration != nil {
		*resolved = *configuration
	}
	session := &ClientSession{
		configuration: resolved,
		library:       library,
		handle:        handle,
	}
	resolved.HTTPClient = &http.Client{Transport: bridgeTransport{
		exec:     session.exec,
		execBlob: session.execBlob,
	}}
	session.API = NewClientAPI(resolved)
	goruntime.SetFinalizer(session, func(value *ClientSession) { value.Close() })
	return session, nil
}

func (session *ClientSession) exec(request string) (string, error) {
	if session == nil || session.library == nil || session.handle == 0 {
		return "", errors.New("osb: runtime session is closed")
	}
	return session.callExec(request)
}

func (session *ClientSession) execBlob(request string, input []byte) (string, []byte, error) {
	library, err := loadNative()
	if err != nil {
		return "", nil, err
	}
	return library.callExecBlob(request, input)
}

func (session *ClientSession) callExec(request string) (string, error) {
	cRequest := cString(request)
	result := session.library.runtimeExec(session.handle, &cRequest[0])
	goruntime.KeepAlive(cRequest)
	if result == nil {
		return "", errors.New("osb: null response")
	}
	text := goString(result)
	session.library.stringFree(result)
	return text, nil
}

// Close releases the session's native runtime. Safe to call more than once.
func (session *ClientSession) Close() {
	if session == nil || session.closed {
		return
	}
	session.closed = true
	if session.library != nil && session.handle != 0 {
		goruntime.SetFinalizer(session, nil)
		session.library.runtimeFree(session.handle)
		session.handle = 0
	}
}

// Closed reports whether the session's native runtime has been released.
func (session *ClientSession) Closed() bool {
	return session == nil || session.closed
}

var (
	statelessOnce sync.Once
	statelessAPI  *ClientAPI
)

// StatelessAPI returns the shared generated API client wired to the stateless
// native bridge. Generated stateless clients resolve their API dynamically
// through this bridge.
func StatelessAPI() *ClientAPI {
	statelessOnce.Do(func() {
		statelessAPI = NewStatelessSession(nil).API
	})
	return statelessAPI
}
