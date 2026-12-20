package shared

import (
	"context"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

// BuildAngelicLayer recreates the "Angelic layer (Kurubukko Remix)"
// storyboard by tochiii (https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the Go SDK: live 2D
// effects via Generator/layers/sprites/samples, synthetic beatmap parsing and
// 3D world/scene bakes via the SDK scene3d bakeWorld helper. Every effect
// seeds the deterministic RNG explicitly, so the structure is reproducible.
func BuildAngelicLayer(ctx context.Context) (osb.Storyboard, error) {
	generator, err := osbClientRuntime.NewGenerator(angelicWidth, angelicHeight)
	if err != nil {
		return osb.Storyboard{}, err
	}
	defer generator.Close()
	if _, _, err := generator.ConfigureContext(ctx, options.GeneratorContextOptions{
		Width:      Ptr(angelicWidth),
		Height:     Ptr(angelicHeight),
		RandomSeed: Ptr(int64(0)),
	}); err != nil {
		return osb.Storyboard{}, err
	}
	if _, _, err := generator.LoadBeatmap(ctx, options.TextRequestOptions{
		Text: syntheticBeatmap(),
	}); err != nil {
		return osb.Storyboard{}, err
	}
	hitObjectsResult, _, err := generator.HitObjects(ctx)
	if err != nil {
		return osb.Storyboard{}, err
	}
	hitObjects := hitObjectsResult.HitObjects

	authorMain(ctx, generator)
	authorTrademark(ctx, generator)
	authorPulses(ctx, generator)
	particle3d := authorParticles3D(ctx, generator)
	seedZero := 0
	seedTen := 10
	authorParticleEffect(ctx, generator, &seedZero, 204522, 262704, particleBottomOptions)
	authorParticleEffect(ctx, generator, &seedTen, 204522, 262704, particleTopOptions)
	seedAngelicRng(10)
	authorParticleEffect(ctx, generator, nil, 44522, 51795, slowOptions)
	authorParticleEffect(ctx, generator, nil, 291795, 306340, slowOptions)
	authorParticleEffect(ctx, generator, &seedZero, 204522, 233613, featherAOptions)
	authorParticleEffect(ctx, generator, &seedZero, 204522, 233613, featherBOptions)
	authorPhyllotaxis(ctx, generator)
	abstract := authorAbstract3D(ctx, generator)
	authorBeatmapEffects(ctx, generator, hitObjects)

	live, _, err := generator.Generate(ctx, options.GeneratorGenerateOptions{})
	if err != nil {
		return osb.Storyboard{}, err
	}
	parts := make([]osb.Storyboard, 0, 1+len(particle3d)+1)
	parts = append(parts, *live)
	parts = append(parts, particle3d...)
	parts = append(parts, abstract)
	return combineStoryboards(parts), nil
}
