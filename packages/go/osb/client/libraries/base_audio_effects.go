package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// audioEffectsBase is the stateless generated base client for AudioEffects.
type audioEffectsBase struct{}

// api returns the generated AudioEffects service bound to the shared stateless native bridge.
func (c audioEffectsBase) api() *osb.AudioEffectsService {
	return osb.StatelessAPI().AudioEffectsAPI
}

// CreateBackwards: Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Backwards` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateBackwards(ctx context.Context, options osbClient.CreateBackwardsOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBackwardsRequest()
	if options.SwapChannels != nil {
		body.SetSwapChannels(*options.SwapChannels)
	}
	return c.api().CreateBackwards(ctx).CreateBackwardsRequest(*body).Execute()
}

// CreateBassTreble: Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Bass & Treble` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateBassTreble(ctx context.Context, options osbClient.CreateBassTrebleOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateBassTrebleRequest()
	if options.Bass != nil {
		body.SetBass(*options.Bass)
	}
	if options.Treble != nil {
		body.SetTreble(*options.Treble)
	}
	return c.api().CreateBassTreble(ctx).CreateBassTrebleRequest(*body).Execute()
}

// CreateCompressor: Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Compressor` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateCompressor(ctx context.Context, options osbClient.CreateCompressorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateCompressorRequest()
	if options.Attack != nil {
		body.SetAttack(*options.Attack)
	}
	if options.AutoRelease != nil {
		body.SetAutoRelease(*options.AutoRelease)
	}
	if options.Knee != nil {
		body.SetKnee(*options.Knee)
	}
	if options.MakeupGain != nil {
		body.SetMakeupGain(*options.MakeupGain)
	}
	if options.OutputLimit != nil {
		body.SetOutputLimit(*options.OutputLimit)
	}
	if options.Ratio != nil {
		body.SetRatio(*options.Ratio)
	}
	if options.Release != nil {
		body.SetRelease(*options.Release)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateCompressor(ctx).CreateCompressorRequest(*body).Execute()
}

// CreateDelay: Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Delay` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateDelay(ctx context.Context, options osbClient.CreateDelayOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDelayRequest()
	if options.DelayAmount != nil {
		body.SetDelayAmount(*options.DelayAmount)
	}
	if options.DelayTime != nil {
		body.SetDelayTime(*options.DelayTime)
	}
	if options.DryOut != nil {
		body.SetDryOut(*options.DryOut)
	}
	if options.Feedback != nil {
		body.SetFeedback(*options.Feedback)
	}
	if options.WetOut != nil {
		body.SetWetOut(*options.WetOut)
	}
	return c.api().CreateDelay(ctx).CreateDelayRequest(*body).Execute()
}

// CreateDistortion: Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Distortion` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateDistortion(ctx context.Context, options osbClient.CreateDistortionOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateDistortionRequest()
	if options.BitDepth != nil {
		body.SetBitDepth(*options.BitDepth)
	}
	if options.DistortionType != nil {
		body.SetDistortionType(*options.DistortionType)
	}
	if options.Downsample != nil {
		body.SetDownsample(*options.Downsample)
	}
	if options.Drive != nil {
		body.SetDrive(*options.Drive)
	}
	if options.Gain != nil {
		body.SetGain(*options.Gain)
	}
	if options.Mix != nil {
		body.SetMix(*options.Mix)
	}
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	return c.api().CreateDistortion(ctx).CreateDistortionRequest(*body).Execute()
}

// CreateFlangeChorus: Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Flange & Chorus` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateFlangeChorus(ctx context.Context, options osbClient.CreateFlangeChorusOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateFlangeChorusRequest()
	if options.DryOut != nil {
		body.SetDryOut(*options.DryOut)
	}
	if options.InvertPhase != nil {
		body.SetInvertPhase(*options.InvertPhase)
	}
	if options.ModulationDepth != nil {
		body.SetModulationDepth(*options.ModulationDepth)
	}
	if options.ModulationRate != nil {
		body.SetModulationRate(*options.ModulationRate)
	}
	if options.StereoVoices != nil {
		body.SetStereoVoices(*options.StereoVoices)
	}
	if options.VoicePhaseChange != nil {
		body.SetVoicePhaseChange(*options.VoicePhaseChange)
	}
	if options.VoiceSeparationTime != nil {
		body.SetVoiceSeparationTime(*options.VoiceSeparationTime)
	}
	if options.Voices != nil {
		body.SetVoices(*options.Voices)
	}
	if options.WetOut != nil {
		body.SetWetOut(*options.WetOut)
	}
	return c.api().CreateFlangeChorus(ctx).CreateFlangeChorusRequest(*body).Execute()
}

// CreateGate: Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Gate` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateGate(ctx context.Context, options osbClient.CreateGateOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateGateRequest()
	if options.Attack != nil {
		body.SetAttack(*options.Attack)
	}
	if options.Hold != nil {
		body.SetHold(*options.Hold)
	}
	if options.Release != nil {
		body.SetRelease(*options.Release)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	return c.api().CreateGate(ctx).CreateGateRequest(*body).Execute()
}

// CreateHighLowPass: Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `High-Low Pass` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateHighLowPass(ctx context.Context, options osbClient.CreateHighLowPassOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateHighLowPassRequest()
	if options.CutoffFrequency != nil {
		body.SetCutoffFrequency(*options.CutoffFrequency)
	}
	if options.DryOut != nil {
		body.SetDryOut(*options.DryOut)
	}
	if options.FilterOptions != nil {
		body.SetFilterOptions(*options.FilterOptions)
	}
	if options.WetOut != nil {
		body.SetWetOut(*options.WetOut)
	}
	return c.api().CreateHighLowPass(ctx).CreateHighLowPassRequest(*body).Execute()
}

// CreateModulator: Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Modulator` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateModulator(ctx context.Context, options osbClient.CreateModulatorOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateModulatorRequest()
	if options.AmplitudeModulation != nil {
		body.SetAmplitudeModulation(*options.AmplitudeModulation)
	}
	if options.ModulationDepth != nil {
		body.SetModulationDepth(*options.ModulationDepth)
	}
	if options.ModulationRate != nil {
		body.SetModulationRate(*options.ModulationRate)
	}
	if options.ModulationType != nil {
		body.SetModulationType(*options.ModulationType)
	}
	return c.api().CreateModulator(ctx).CreateModulatorRequest(*body).Execute()
}

// CreateParametricEQ: Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Parametric EQ` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateParametricEQ(ctx context.Context, options osbClient.CreateParametricEQOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateParametricEQRequest()
	if options.Band1Bandwidth != nil {
		body.SetBand1Bandwidth(*options.Band1Bandwidth)
	}
	if options.Band1BoostCut != nil {
		body.SetBand1BoostCut(*options.Band1BoostCut)
	}
	if options.Band1Enable != nil {
		body.SetBand1Enable(*options.Band1Enable)
	}
	if options.Band1Frequency != nil {
		body.SetBand1Frequency(*options.Band1Frequency)
	}
	if options.Band2Bandwidth != nil {
		body.SetBand2Bandwidth(*options.Band2Bandwidth)
	}
	if options.Band2BoostCut != nil {
		body.SetBand2BoostCut(*options.Band2BoostCut)
	}
	if options.Band2Enable != nil {
		body.SetBand2Enable(*options.Band2Enable)
	}
	if options.Band2Frequency != nil {
		body.SetBand2Frequency(*options.Band2Frequency)
	}
	if options.Band3Bandwidth != nil {
		body.SetBand3Bandwidth(*options.Band3Bandwidth)
	}
	if options.Band3BoostCut != nil {
		body.SetBand3BoostCut(*options.Band3BoostCut)
	}
	if options.Band3Enable != nil {
		body.SetBand3Enable(*options.Band3Enable)
	}
	if options.Band3Frequency != nil {
		body.SetBand3Frequency(*options.Band3Frequency)
	}
	return c.api().CreateParametricEQ(ctx).CreateParametricEQRequest(*body).Execute()
}

// CreateReverb: Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Reverb` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateReverb(ctx context.Context, options osbClient.CreateReverbOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateReverbRequest()
	if options.Brightness != nil {
		body.SetBrightness(*options.Brightness)
	}
	if options.Decay != nil {
		body.SetDecay(*options.Decay)
	}
	if options.Diffusion != nil {
		body.SetDiffusion(*options.Diffusion)
	}
	if options.DryOut != nil {
		body.SetDryOut(*options.DryOut)
	}
	if options.ReverbTime != nil {
		body.SetReverbTime(*options.ReverbTime)
	}
	if options.WetOut != nil {
		body.SetWetOut(*options.WetOut)
	}
	return c.api().CreateReverb(ctx).CreateReverbRequest(*body).Execute()
}

// CreateStereoMixer: Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Stereo Mixer` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateStereoMixer(ctx context.Context, options osbClient.CreateStereoMixerOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateStereoMixerRequest()
	if options.InvertPhase != nil {
		body.SetInvertPhase(*options.InvertPhase)
	}
	if options.LeftLevel != nil {
		body.SetLeftLevel(*options.LeftLevel)
	}
	if options.LeftPan != nil {
		body.SetLeftPan(*options.LeftPan)
	}
	if options.RightLevel != nil {
		body.SetRightLevel(*options.RightLevel)
	}
	if options.RightPan != nil {
		body.SetRightPan(*options.RightPan)
	}
	return c.api().CreateStereoMixer(ctx).CreateStereoMixerRequest(*body).Execute()
}

// CreateTone: Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.
//
// ctx: The request context.
// options: Request to create the `Tone` Audio effect.
//
// returns: The configured effect model
func (c audioEffectsBase) CreateTone(ctx context.Context, options osbClient.CreateToneOptions) (*osb.Effect, *http.Response, error) {
	body := osb.NewCreateToneRequest()
	if options.Frequency1 != nil {
		body.SetFrequency1(*options.Frequency1)
	}
	if options.Frequency2 != nil {
		body.SetFrequency2(*options.Frequency2)
	}
	if options.Frequency3 != nil {
		body.SetFrequency3(*options.Frequency3)
	}
	if options.Frequency4 != nil {
		body.SetFrequency4(*options.Frequency4)
	}
	if options.Frequency5 != nil {
		body.SetFrequency5(*options.Frequency5)
	}
	if options.Level != nil {
		body.SetLevel(*options.Level)
	}
	if options.WaveformOptions != nil {
		body.SetWaveformOptions(*options.WaveformOptions)
	}
	return c.api().CreateTone(ctx).CreateToneRequest(*body).Execute()
}
