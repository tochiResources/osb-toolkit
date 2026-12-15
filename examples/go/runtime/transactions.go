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
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {

		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}

		if _, err := sb.BeginTransaction(ctx); err != nil {
			panic(err)
		}
		if _, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path: "sb/temporary.png", Origin: osbtk.OSBORIGIN_CENTRE,
		}); err != nil {
			panic(err)
		}
		rolledBack, _, err := sb.RollbackTransaction(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := sb.BeginTransaction(ctx); err != nil {
			panic(err)
		}
		if _, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path: "sb/committed.png", Origin: osbtk.OSBORIGIN_CENTRE,
		}); err != nil {
			panic(err)
		}
		committed, _, err := sb.CommitTransaction(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := sb.BeginTransaction(ctx); err != nil {
			panic(err)
		}
		generatorRolledBack, _, err := sb.RollbackTransaction(ctx)
		if err != nil {
			panic(err)
		}
		if _, err := sb.BeginTransaction(ctx); err != nil {
			panic(err)
		}
		generatorCommitted, _, err := sb.CommitTransaction(ctx)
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
