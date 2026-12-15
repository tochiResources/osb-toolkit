package runtime

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Sprite is the OsbClient high-level client.
type Sprite struct {
	*spriteBase
}

func newSpriteFromSession(session *osbtk.ClientSession, layer, sprite int32, owns bool) *Sprite {
	return &Sprite{spriteBase: newSpriteBase(session.API.SpriteAPI, session, owns, layer, sprite)}
}

// NewSprite creates a Sprite client bound to a live native runtime.
func NewSprite(configuration *osbtk.Configuration, layer, sprite int32) (*Sprite, error) {
	session, err := osbtk.NewRuntimeSession(configuration, 640.0, 480.0)
	if err != nil {
		return nil, err
	}
	return NewSpriteWithSession(session, layer, sprite, true), nil
}

// NewSpriteWithSession creates a Sprite client sharing an existing bridge session.
func NewSpriteWithSession(session *osbtk.ClientSession, layer, sprite int32, owns bool) *Sprite {
	return newSpriteFromSession(session, layer, sprite, owns)
}

// IsSprite reports whether `value` is a `*Sprite` client.
func IsSprite(value any) bool {
	_, ok := value.(*Sprite)
	return ok
}
