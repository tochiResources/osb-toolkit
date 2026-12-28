// Angelic Layer storyboard pipeline entry point.
//
// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
// (https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the Go SDK.
//
// The scoped `CreateStoryboard` runtime loads the showcase beatmap from the
// repository fixtures, authors each 2D/3D effect, bakes the keyframed sources
// and merges every result into one storyboard.

package storyboard

import (
	"context"
	"fmt"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

const (
	angelicWidth  = 854.0
	angelicHeight = 480.0
)

// BuildAngelicLayer recreates the showcase storyboard through the runtime.
func BuildAngelicLayer(ctx context.Context, client *clientkit.Client) (osb.Storyboard, error) {
	fixtureMapset := helpers.FixtureMapset()
	assetRoot, err := helpers.PrepareAngelicAssetRoot()
	if err != nil {
		return osb.Storyboard{}, err
	}

	var result osb.Storyboard

	err = clientkit.CreateStoryboardWithOptions(clientkit.StoryboardOptions{
		GeneratorContextOptions: options.GeneratorContextOptions{
			Width:      helpers.Ptr(angelicWidth),
			Height:     helpers.Ptr(angelicHeight),
			RandomSeed: helpers.Ptr(int64(0)),
			MapsetPath: &assetRoot,
		},
	}, func(generator *osbClientRuntime.Generator) error {
		if _, _, err := generator.ConfigureContext(ctx, options.GeneratorContextOptions{
			Width:      helpers.Ptr(angelicWidth),
			Height:     helpers.Ptr(angelicHeight),
			RandomSeed: helpers.Ptr(int64(0)),
			MapsetPath: &assetRoot,
		}); err != nil {
			return err
		}

		if _, _, err := generator.LoadMapset(ctx, options.PathOptions{
			Path: fixtureMapset,
		}); err != nil {
			return err
		}

		hitObjectsResult, _, err := generator.HitObjects(ctx)
		if err != nil {
			return err
		}

		hitObjects := hitObjectsResult.HitObjects
		world, _, err := generator.CreateWorld(ctx, options.WorldCreateOptions{})
		if err != nil {
			return err
		}

		// ## Live 2D layers

		if err := AddMain(ctx, generator, client); err != nil {
			return err
		}

		if err := AddTrademark(ctx, generator, client); err != nil {
			return err
		}

		if err := AddPulses(ctx, generator, client); err != nil {
			return err
		}

		if err := AddLyrics(ctx, generator); err != nil {
			return err
		}

		// ## Particle presets

		particle3d, err := AddParticles3D(ctx, generator, client, world)
		if err != nil {
			return err
		}

		seedZero := 0
		seedTen := 10

		if err := AddParticleEffect(
			ctx,
			generator,
			client,
			&seedZero,
			204522,
			262704,
			particleBottomOptions,
		); err != nil {
			return err
		}

		if err := AddParticleEffect(
			ctx,
			generator,
			client,
			&seedTen,
			204522,
			262704,
			particleTopOptions,
		); err != nil {
			return err
		}

		if _, _, err := generator.Seed(ctx, options.RandomSeedOptions{Seed: 10}); err != nil {
			return err
		}

		if err := AddParticleEffect(
			ctx,
			generator,
			client,
			nil,
			44522,
			51795,
			slowOptions,
		); err != nil {
			return err
		}

		if err := AddParticleEffect(
			ctx,
			generator,
			client,
			nil,
			291795,
			306340,
			slowOptions,
		); err != nil {
			return err
		}

		if err := AddParticleEffect(
			ctx,
			generator,
			client,
			&seedZero,
			204522,
			233613,
			featherAOptions,
		); err != nil {
			return err
		}

		if err := AddParticleEffect(
			ctx,
			generator,
			client,
			&seedZero,
			204522,
			233613,
			featherBOptions,
		); err != nil {
			return err
		}

		// ## Remaining 2D effects

		if err := AddPhyllotaxis(ctx, generator, client); err != nil {
			return err
		}

		abstract, err := AddAbstract3D(ctx, generator, client, world)
		if err != nil {
			return err
		}

		if err := AddHitobjectFollow(ctx, generator, client, hitObjects); err != nil {
			return err
		}

		if err := AddHitobjectHighlight(ctx, generator, hitObjects); err != nil {
			return err
		}

		// Merge the live storyboard with the baked 3D scenes in osu! layer order.

		live, _, err := generator.Storyboard(ctx)
		if err != nil {
			return err
		}

		parts := []osb.Storyboard{*live, particle3d, abstract}
		result = combineStoryboards(parts)
		return nil
	})

	if err != nil {
		return osb.Storyboard{}, err
	}

	return result, nil
}

func combineStoryboards(parts []osb.Storyboard) osb.Storyboard {
	order := []osb.OsbLayer{
		osb.OSBLAYER_BACKGROUND,
		osb.OSBLAYER_FAIL,
		osb.OSBLAYER_PASS,
		osb.OSBLAYER_FOREGROUND,
		osb.OSBLAYER_OVERLAY,
	}

	layers := make([]osb.StoryboardLayer, len(order))
	indexByLayer := make(map[osb.OsbLayer]int, len(order))

	for index, osbLayer := range order {
		layers[index] = osb.StoryboardLayer{
			Identifier:   string(osbLayer),
			Index:        int32(index),
			OsbLayer:     osbLayer,
			ReverseDepth: false,
			Samples:      make([]osb.StoryboardSample, 0),
			Sprites:      make([]osb.StoryboardSprite, 0),
		}

		indexByLayer[osbLayer] = index
	}

	for _, part := range parts {
		for _, layer := range part.Layers {
			targetIndex, ok := indexByLayer[layer.OsbLayer]

			if !ok {
				panic(fmt.Sprintf("unknown storyboard layer %q", layer.OsbLayer))
			}

			target := &layers[targetIndex]
			target.Sprites = append(target.Sprites, layer.Sprites...)
			target.Samples = append(target.Samples, layer.Samples...)
		}
	}

	return osb.Storyboard{Layers: layers}
}
