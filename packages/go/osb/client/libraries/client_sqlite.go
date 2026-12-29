package libraries

// Sqlite is the static stateless OsbClient client.
type Sqlite struct {
	sqliteBase
}

// IsSqlite reports whether `value` is a `*Sqlite` client.
func IsSqlite(value any) bool {
	_, ok := value.(*Sqlite)
	return ok
}
