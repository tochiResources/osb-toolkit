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

// IsSprite reports whether `value` is a `*Sprite` client.
func IsSprite(value any) bool {
	_, ok := value.(*Sprite)
	return ok
}
