package osb

import (
	"encoding/binary"
	"encoding/json"
	"fmt"
	"math"
	"reflect"
	"sort"
)

const (
	WireProtocolVersion = 1
	WireSchemaHash      = "osbtk-wire-v1"

	TagNull  = 0
	TagFalse = 1
	TagTrue  = 2
	TagI64   = 3
	TagU64   = 4
	TagF64   = 5
	TagStr   = 6
	TagBytes = 7
	TagArray = 8
	TagMap   = 9

	WireFrameResult   = 0
	WireFrameProgress = 1
	WireFrameError    = 2
	WireFrameEnd      = 3
)

func wireOpID(name string) uint32 {
	hash := uint32(0x811c9dc5)
	for index := 0; index < len(name); index++ {
		hash ^= uint32(name[index])
		hash *= 0x01000193
	}
	return hash
}

func writeU32(out *[]byte, value uint32) {
	*out = append(*out, byte(value), byte(value>>8), byte(value>>16), byte(value>>24))
}

func writeU64(out *[]byte, value uint64) {
	var buffer [8]byte
	binary.LittleEndian.PutUint64(buffer[:], value)
	*out = append(*out, buffer[:]...)
}

func encodeWireValue(value any, out *[]byte) error {
	switch typed := value.(type) {
	case nil:
		*out = append(*out, TagNull)
	case bool:
		if typed {
			*out = append(*out, TagTrue)
		} else {
			*out = append(*out, TagFalse)
		}
	case string:
		*out = append(*out, TagStr)
		writeU32(out, uint32(len(typed)))
		*out = append(*out, typed...)
	case []byte:
		*out = append(*out, TagBytes)
		writeU32(out, uint32(len(typed)))
		*out = append(*out, typed...)
	case int:
		return encodeWireValue(int64(typed), out)
	case int8:
		return encodeWireValue(int64(typed), out)
	case int16:
		return encodeWireValue(int64(typed), out)
	case int32:
		return encodeWireValue(int64(typed), out)
	case int64:
		*out = append(*out, TagI64)
		writeU64(out, uint64(typed))
	case uint:
		return encodeWireValue(uint64(typed), out)
	case uint8:
		return encodeWireValue(uint64(typed), out)
	case uint16:
		return encodeWireValue(uint64(typed), out)
	case uint32:
		return encodeWireValue(uint64(typed), out)
	case uint64:
		*out = append(*out, TagU64)
		writeU64(out, typed)
	case float32:
		return encodeWireValue(float64(typed), out)
	case float64:
		if math.IsNaN(typed) || math.IsInf(typed, 0) {
			*out = append(*out, TagNull)
			return nil
		}
		if math.Trunc(typed) == typed && typed >= -9007199254740992 && typed <= 9007199254740992 {
			*out = append(*out, TagI64)
			writeU64(out, uint64(int64(typed)))
			return nil
		}
		*out = append(*out, TagF64)
		writeU64(out, math.Float64bits(typed))
	case json.Number:
		if integer, err := typed.Int64(); err == nil {
			return encodeWireValue(integer, out)
		}
		if number, err := typed.Float64(); err == nil {
			return encodeWireValue(number, out)
		}
		return fmt.Errorf("osb: invalid wire number %q", typed.String())
	case []any:
		*out = append(*out, TagArray)
		writeU32(out, uint32(len(typed)))
		for _, item := range typed {
			if err := encodeWireValue(item, out); err != nil {
				return err
			}
		}
	case []string:
		*out = append(*out, TagArray)
		writeU32(out, uint32(len(typed)))
		for _, item := range typed {
			if err := encodeWireValue(item, out); err != nil {
				return err
			}
		}
	case []int:
		*out = append(*out, TagArray)
		writeU32(out, uint32(len(typed)))
		for _, item := range typed {
			if err := encodeWireValue(item, out); err != nil {
				return err
			}
		}
	case map[string]any:
		*out = append(*out, TagMap)
		writeU32(out, uint32(len(typed)))
		keys := make([]string, 0, len(typed))
		for key := range typed {
			keys = append(keys, key)
		}
		sort.Strings(keys)
		for _, key := range keys {
			writeU32(out, uint32(len(key)))
			*out = append(*out, key...)
			if err := encodeWireValue(typed[key], out); err != nil {
				return err
			}
		}
	default:
		return encodeReflectWireValue(reflect.ValueOf(value), out)
	}
	return nil
}

func encodeReflectWireValue(value reflect.Value, out *[]byte) error {
	for value.IsValid() && (value.Kind() == reflect.Interface || value.Kind() == reflect.Pointer) {
		if value.IsNil() {
			*out = append(*out, TagNull)
			return nil
		}
		if value.CanInterface() {
			if mapper, ok := value.Interface().(interface {
				ToMap() (map[string]interface{}, error)
			}); ok {
				mapped, err := mapper.ToMap()
				if err != nil {
					return err
				}
				return encodeWireValue(mapped, out)
			}
			if oneOf, ok := value.Interface().(interface {
				GetActualInstance() interface{}
			}); ok {
				return encodeWireValue(oneOf.GetActualInstance(), out)
			}
		}
		value = value.Elem()
	}
	if !value.IsValid() {
		*out = append(*out, TagNull)
		return nil
	}
	if value.CanInterface() {
		if mapper, ok := value.Interface().(interface {
			ToMap() (map[string]interface{}, error)
		}); ok {
			mapped, err := mapper.ToMap()
			if err != nil {
				return err
			}
			return encodeWireValue(mapped, out)
		}
		if oneOf, ok := value.Interface().(interface {
			GetActualInstance() interface{}
		}); ok {
			return encodeWireValue(oneOf.GetActualInstance(), out)
		}
	}
	oneOfType := reflect.TypeOf((*interface {
		GetActualInstance() interface{}
	})(nil)).Elem()
	if value.Kind() != reflect.Pointer && reflect.PointerTo(value.Type()).Implements(oneOfType) {
		pointer := reflect.New(value.Type())
		pointer.Elem().Set(value)
		oneOf := pointer.Interface().(interface {
			GetActualInstance() interface{}
		})
		return encodeWireValue(oneOf.GetActualInstance(), out)
	}
	switch value.Kind() {
	case reflect.Bool:
		if value.Bool() {
			*out = append(*out, TagTrue)
		} else {
			*out = append(*out, TagFalse)
		}
	case reflect.Int, reflect.Int8, reflect.Int16, reflect.Int32, reflect.Int64:
		*out = append(*out, TagI64)
		writeU64(out, uint64(value.Int()))
	case reflect.Uint, reflect.Uint8, reflect.Uint16, reflect.Uint32, reflect.Uint64, reflect.Uintptr:
		*out = append(*out, TagU64)
		writeU64(out, value.Uint())
	case reflect.Float32, reflect.Float64:
		number := value.Float()
		if math.IsNaN(number) || math.IsInf(number, 0) {
			*out = append(*out, TagNull)
			return nil
		}
		if math.Trunc(number) == number && number >= -9007199254740992 && number <= 9007199254740992 {
			*out = append(*out, TagI64)
			writeU64(out, uint64(int64(number)))
			return nil
		}
		*out = append(*out, TagF64)
		writeU64(out, math.Float64bits(number))
	case reflect.String:
		text := value.String()
		*out = append(*out, TagStr)
		writeU32(out, uint32(len(text)))
		*out = append(*out, text...)
	case reflect.Slice:
		if value.IsNil() {
			*out = append(*out, TagNull)
			return nil
		}
		if value.Type().Elem().Kind() == reflect.Uint8 {
			bytes := value.Bytes()
			*out = append(*out, TagBytes)
			writeU32(out, uint32(len(bytes)))
			*out = append(*out, bytes...)
			return nil
		}
		*out = append(*out, TagArray)
		writeU32(out, uint32(value.Len()))
		for index := 0; index < value.Len(); index++ {
			if err := encodeReflectWireValue(value.Index(index), out); err != nil {
				return err
			}
		}
	case reflect.Array:
		*out = append(*out, TagArray)
		writeU32(out, uint32(value.Len()))
		for index := 0; index < value.Len(); index++ {
			if err := encodeReflectWireValue(value.Index(index), out); err != nil {
				return err
			}
		}
	case reflect.Map:
		if value.IsNil() {
			*out = append(*out, TagNull)
			return nil
		}
		if value.Type().Key().Kind() != reflect.String {
			return fmt.Errorf("osb: wire map keys must be strings")
		}
		keys := value.MapKeys()
		sort.Slice(keys, func(i, j int) bool { return keys[i].String() < keys[j].String() })
		*out = append(*out, TagMap)
		writeU32(out, uint32(len(keys)))
		for _, key := range keys {
			text := key.String()
			writeU32(out, uint32(len(text)))
			*out = append(*out, text...)
			if err := encodeReflectWireValue(value.MapIndex(key), out); err != nil {
				return err
			}
		}
	case reflect.Struct:
		object := make(map[string]any)
		valueType := value.Type()
		for index := 0; index < value.NumField(); index++ {
			field := valueType.Field(index)
			if field.PkgPath != "" {
				continue
			}
			name := field.Name
			if tag := field.Tag.Get("json"); tag != "" {
				if tag == "-" {
					continue
				}
				if comma := indexOfComma(tag); comma >= 0 {
					name = tag[:comma]
				} else {
					name = tag
				}
			} else if len(name) > 0 {
				name = string(name[0]|0x20) + name[1:]
			}
			if name == "" {
				continue
			}
			fieldValue := value.Field(index)
			if fieldValue.Kind() == reflect.Pointer && fieldValue.IsNil() {
				continue
			}
			object[name] = fieldValue.Interface()
		}
		return encodeWireValue(object, out)
	default:
		return fmt.Errorf("osb: cannot encode %s on the wire", value.Type())
	}
	return nil
}

func indexOfComma(value string) int {
	for index := 0; index < len(value); index++ {
		if value[index] == ',' {
			return index
		}
	}
	return -1
}

// wireObject converts a typed request/model value into the map shape used by
// binary bridge requests without a JSON round trip.
func wireObject(value any) (map[string]any, error) {
	switch typed := value.(type) {
	case map[string]any:
		return typed, nil
	case interface {
		ToMap() (map[string]interface{}, error)
	}:
		mapped, err := typed.ToMap()
		if err != nil {
			return nil, err
		}
		if mapped == nil {
			return map[string]any{}, nil
		}
		result := make(map[string]any, len(mapped))
		for key, item := range mapped {
			result[key] = item
		}
		return result, nil
	}
	reflected := reflect.ValueOf(value)
	for reflected.IsValid() && (reflected.Kind() == reflect.Pointer || reflected.Kind() == reflect.Interface) {
		if reflected.IsNil() {
			return map[string]any{}, nil
		}
		reflected = reflected.Elem()
	}
	if reflected.IsValid() && reflected.Kind() == reflect.Map && reflected.Type().Key().Kind() == reflect.String {
		result := make(map[string]any, reflected.Len())
		iterator := reflected.MapRange()
		for iterator.Next() {
			result[iterator.Key().String()] = iterator.Value().Interface()
		}
		return result, nil
	}
	if !reflected.IsValid() || reflected.Kind() != reflect.Struct {
		return nil, fmt.Errorf("osb: request body %T is not an object", value)
	}
	if reflected.CanInterface() {
		if mapper, ok := reflected.Interface().(interface {
			ToMap() (map[string]interface{}, error)
		}); ok {
			mapped, err := mapper.ToMap()
			if err != nil {
				return nil, err
			}
			result := make(map[string]any, len(mapped))
			for key, item := range mapped {
				result[key] = item
			}
			return result, nil
		}
	}
	result := make(map[string]any)
	valueType := reflected.Type()
	for index := 0; index < reflected.NumField(); index++ {
		field := valueType.Field(index)
		if field.PkgPath != "" {
			continue
		}
		name := field.Name
		if len(name) > 0 {
			name = string(name[0]|0x20) + name[1:]
		}
		if tag := field.Tag.Get("json"); tag != "" {
			if tag == "-" {
				continue
			}
			if comma := indexOfComma(tag); comma >= 0 {
				name = tag[:comma]
			} else {
				name = tag
			}
		}
		fieldValue := reflected.Field(index)
		if fieldValue.Kind() == reflect.Pointer && fieldValue.IsNil() {
			continue
		}
		result[name] = fieldValue.Interface()
	}
	return result, nil
}

// EncodeWireValue encodes one value into the compact binary wire format.
func EncodeWireValue(value any) ([]byte, error) {
	out := make([]byte, 0, 128)
	if err := encodeWireValue(value, &out); err != nil {
		return nil, err
	}
	return out, nil
}

// EncodeWireFrame wraps an encoded value in a frame header.
func EncodeWireFrame(kind byte, value any) ([]byte, error) {
	payload, err := EncodeWireValue(value)
	if err != nil {
		return nil, err
	}
	frame := make([]byte, 5+len(payload))
	frame[0] = kind
	binary.LittleEndian.PutUint32(frame[1:5], uint32(len(payload)))
	copy(frame[5:], payload)
	return frame, nil
}

type wireReader struct {
	data   []byte
	offset int
}

func (reader *wireReader) take(count int) ([]byte, error) {
	if count < 0 || reader.offset+count > len(reader.data) {
		return nil, fmt.Errorf("truncated wire value")
	}
	slice := reader.data[reader.offset : reader.offset+count]
	reader.offset += count
	return slice, nil
}

func (reader *wireReader) u8() (byte, error) {
	value, err := reader.take(1)
	if err != nil {
		return 0, err
	}
	return value[0], nil
}

func (reader *wireReader) u32() (uint32, error) {
	value, err := reader.take(4)
	if err != nil {
		return 0, err
	}
	return binary.LittleEndian.Uint32(value), nil
}

func (reader *wireReader) u64() (uint64, error) {
	value, err := reader.take(8)
	if err != nil {
		return 0, err
	}
	return binary.LittleEndian.Uint64(value), nil
}

func (reader *wireReader) value() (any, error) {
	tag, err := reader.u8()
	if err != nil {
		return nil, err
	}
	switch tag {
	case TagNull:
		return nil, nil
	case TagFalse:
		return false, nil
	case TagTrue:
		return true, nil
	case TagI64:
		value, err := reader.u64()
		return int64(value), err
	case TagU64:
		return reader.u64()
	case TagF64:
		value, err := reader.u64()
		return math.Float64frombits(value), err
	case TagStr:
		length, err := reader.u32()
		if err != nil {
			return nil, err
		}
		bytes, err := reader.take(int(length))
		if err != nil {
			return nil, err
		}
		return string(bytes), nil
	case TagBytes:
		length, err := reader.u32()
		if err != nil {
			return nil, err
		}
		bytes, err := reader.take(int(length))
		if err != nil {
			return nil, err
		}
		result := make([]byte, len(bytes))
		copy(result, bytes)
		return result, nil
	case TagArray:
		length, err := reader.u32()
		if err != nil {
			return nil, err
		}
		items := make([]any, 0, length)
		for index := uint32(0); index < length; index++ {
			item, err := reader.value()
			if err != nil {
				return nil, err
			}
			items = append(items, item)
		}
		return items, nil
	case TagMap:
		length, err := reader.u32()
		if err != nil {
			return nil, err
		}
		result := make(map[string]any, length)
		for index := uint32(0); index < length; index++ {
			keyLen, err := reader.u32()
			if err != nil {
				return nil, err
			}
			keyBytes, err := reader.take(int(keyLen))
			if err != nil {
				return nil, err
			}
			item, err := reader.value()
			if err != nil {
				return nil, err
			}
			result[string(keyBytes)] = item
		}
		return result, nil
	default:
		return nil, fmt.Errorf("unknown wire value tag: %d", tag)
	}
}

// DecodeWireValue decodes one complete value from bytes.
func DecodeWireValue(data []byte) (any, error) {
	reader := &wireReader{data: data}
	value, err := reader.value()
	if err != nil {
		return nil, err
	}
	if reader.offset != len(data) {
		return nil, fmt.Errorf("wire value has trailing bytes")
	}
	return value, nil
}

// RawFrame is one decoded frame from the binary wire transport.
type RawFrame struct {
	Kind  byte
	Value any
}

// DecodeWireFrames decodes all concatenated frames in data.
func DecodeWireFrames(data []byte) ([]RawFrame, error) {
	frames := make([]RawFrame, 0, 1)
	offset := 0
	for offset < len(data) {
		if offset+5 > len(data) {
			return nil, fmt.Errorf("truncated wire frame header")
		}
		kind := data[offset]
		length := int(binary.LittleEndian.Uint32(data[offset+1 : offset+5]))
		start := offset + 5
		end := start + length
		if end > len(data) {
			return nil, fmt.Errorf("truncated wire frame payload")
		}
		value, err := DecodeWireValue(data[start:end])
		if err != nil {
			return nil, err
		}
		frames = append(frames, RawFrame{Kind: kind, Value: value})
		offset = end
	}
	return frames, nil
}

// RawGenerator is a pull iterator over buffered native session frames.
type RawGenerator struct {
	session  uint32
	finished bool
	err      error
}

// OpenRawGenerator opens a raw session for a request map.
func OpenRawGenerator(request map[string]any) (*RawGenerator, error) {
	encoded, err := EncodeWireValue(request)
	if err != nil {
		return nil, err
	}
	library, err := loadNative()
	if err != nil {
		return nil, err
	}
	response, err := library.binaryOpen(encoded)
	if err != nil {
		return nil, err
	}
	frames, err := DecodeWireFrames(response)
	if err != nil {
		return nil, err
	}
	for _, frame := range frames {
		if frame.Kind == WireFrameError {
			return nil, fmt.Errorf("%s", wireErrorMessage(frame.Value))
		}
		if frame.Kind != WireFrameResult {
			continue
		}
		values, ok := frame.Value.(map[string]any)
		if !ok {
			return nil, fmt.Errorf("raw session open returned no session id")
		}
		if message, ok := values["error"].(string); ok {
			return nil, fmt.Errorf("%s", message)
		}
		switch session := values["session"].(type) {
		case int64:
			return &RawGenerator{session: uint32(session)}, nil
		case uint64:
			return &RawGenerator{session: uint32(session)}, nil
		case float64:
			return &RawGenerator{session: uint32(session)}, nil
		}
	}
	return nil, fmt.Errorf("raw session open returned no result frame")
}

func wireErrorMessage(value any) string {
	if values, ok := value.(map[string]any); ok {
		if message, ok := values["error"].(string); ok {
			return message
		}
	}
	if value == nil {
		return "binary bridge operation failed"
	}
	return fmt.Sprint(value)
}

// Next pulls the next frame; done is true when exhausted.
func (generator *RawGenerator) Next() (frame RawFrame, ok bool, err error) {
	if generator.finished {
		return RawFrame{}, false, generator.err
	}
	library, loadErr := loadNative()
	if loadErr != nil {
		generator.finished = true
		generator.err = loadErr
		return RawFrame{}, false, loadErr
	}
	data, callErr := library.binaryNext(generator.session)
	if callErr != nil {
		generator.Close()
		generator.err = callErr
		return RawFrame{}, false, callErr
	}
	if len(data) == 0 {
		generator.finished = true
		return RawFrame{}, false, nil
	}
	frames, decodeErr := DecodeWireFrames(data)
	if decodeErr != nil {
		generator.Close()
		generator.err = decodeErr
		return RawFrame{}, false, decodeErr
	}
	if len(frames) == 0 || frames[0].Kind == WireFrameEnd {
		generator.finished = true
		return RawFrame{}, false, nil
	}
	frame = frames[0]
	if frame.Kind == WireFrameResult || frame.Kind == WireFrameError {
		generator.finished = true
		library.binaryClose(generator.session)
	}
	return frame, true, nil
}

// Close releases the raw session.
func (generator *RawGenerator) Close() {
	if generator.session == 0 {
		return
	}
	if library, err := loadNative(); err == nil {
		_, _ = library.binaryClose(generator.session)
	}
	generator.session = 0
	generator.finished = true
}

// RawClient is a raw binary bridge client returning frame generators/lists.
type RawClient struct {
	BaseRequest map[string]any
}

func (client RawClient) merged(request map[string]any) map[string]any {
	merged := make(map[string]any, len(client.BaseRequest)+len(request)+2)
	for key, value := range client.BaseRequest {
		merged[key] = value
	}
	for key, value := range request {
		merged[key] = value
	}
	if _, ok := merged["filesystem"]; !ok {
		merged["filesystem"] = CurrentFilesystemContext()
	}
	if op, ok := merged["op"].(string); ok && op != "" {
		if len(op) >= 5 && op[:5] == "call." {
			merged["op"] = op
		} else {
			delete(merged, "op")
			merged["opId"] = uint64(wireOpID(op))
		}
	}
	return merged
}

// Open opens a pull generator for request.
func (client RawClient) Open(request map[string]any) (*RawGenerator, error) {
	return OpenRawGenerator(client.merged(request))
}

// Call runs request and collects all frames.
func (client RawClient) Call(request map[string]any) ([]RawFrame, error) {
	generator, err := client.Open(request)
	if err != nil {
		return nil, err
	}
	defer generator.Close()
	frames := make([]RawFrame, 0, 4)
	for {
		frame, ok, err := generator.Next()
		if err != nil {
			return nil, err
		}
		if !ok {
			break
		}
		frames = append(frames, frame)
	}
	return frames, nil
}
