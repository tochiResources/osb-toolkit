package runtime

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// Sprite is the OsbClient high-level client.
type Sprite struct {
	*spriteBase
}

func newSpriteFromSession(session *osb.ClientSession, layer, sprite int32, owns bool) *Sprite {
	return &Sprite{spriteBase: newSpriteBase(session.API.SpriteAPI, session, owns, layer, sprite)}
}

// IsSprite reports whether `value` is a `*Sprite` client.
func IsSprite(value any) bool {
	_, ok := value.(*Sprite)
	return ok
}
