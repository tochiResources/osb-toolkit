//go:build ignore

// Runtime and generator transaction rollback/commit behavior.
//
// Run from examples/go:
//   go run ./runtime/transactions.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	err := clientkit.CreateStoryboard(func(sb *clientkit.OsbRuntime) error {

		foreground, err := sb.GetLayer("Foreground")
		if err != nil {
			panic(err)
		}

		if err := sb.BeginTransaction(); err != nil {
			panic(err)
		}
		if _, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path: "sb/temporary.png", Origin: osbtk.OSBORIGIN_CENTRE,
		}); err != nil {
			panic(err)
		}
		rolledBack, err := sb.RollbackTransaction()
		if err != nil {
			panic(err)
		}

		if err := sb.BeginTransaction(); err != nil {
			panic(err)
		}
		if _, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path: "sb/committed.png", Origin: osbtk.OSBORIGIN_CENTRE,
		}); err != nil {
			panic(err)
		}
		committed, err := sb.CommitTransaction()
		if err != nil {
			panic(err)
		}

		if _, err := sb.Generator.BeginTransaction(ctx); err != nil {
			panic(err)
		}
		generatorRolledBack, _, err := sb.Generator.RollbackTransaction(ctx)
		if err != nil {
			panic(err)
		}
		if _, err := sb.Generator.BeginTransaction(ctx); err != nil {
			panic(err)
		}
		generatorCommitted, _, err := sb.Generator.CommitTransaction(ctx)
		if err != nil {
			panic(err)
		}

		shared.Print(map[string]any{
			"rolledBack":          rolledBack,
			"committed":           committed,
			"generatorRolledBack": generatorRolledBack,
			"generatorCommitted":  generatorCommitted,
		})
		return nil
	})
	if err != nil {
		panic(err)
	}
}
