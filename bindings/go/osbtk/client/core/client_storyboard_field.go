package core

// StoryboardField is the static stateless OsbClient client.
type StoryboardField struct {
	storyboardFieldBase
}

// IsStoryboardField reports whether `value` is a `*StoryboardField` client.
func IsStoryboardField(value any) bool {
	_, ok := value.(*StoryboardField)
	return ok
}
