from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.audio_effects_api import AudioEffectsAPI
from osbtk.models.api.effects.create_backwards_request import CreateBackwardsRequest
from osbtk.models.api.effects.create_bass_treble_request import CreateBassTrebleRequest
from osbtk.models.api.effects.create_compressor_request import CreateCompressorRequest
from osbtk.models.api.effects.create_delay_request import CreateDelayRequest
from osbtk.models.api.effects.create_distortion_request import CreateDistortionRequest
from osbtk.models.api.effects.create_flange_chorus_request import CreateFlangeChorusRequest
from osbtk.models.api.effects.create_gate_request import CreateGateRequest
from osbtk.models.api.effects.create_high_low_pass_request import CreateHighLowPassRequest
from osbtk.models.api.effects.create_modulator_request import CreateModulatorRequest
from osbtk.models.api.effects.create_parametric_eq_request import CreateParametricEQRequest
from osbtk.models.api.effects.create_reverb_request import CreateReverbRequest
from osbtk.models.api.effects.create_stereo_mixer_request import CreateStereoMixerRequest
from osbtk.models.api.effects.create_tone_request import CreateToneRequest
from osbtk.models.effects.effect import Effect
from osbtk.client.options import CreateBackwardsOptions, CreateBassTrebleOptions, CreateCompressorOptions, CreateDelayOptions, CreateDistortionOptions, CreateFlangeChorusOptions, CreateGateOptions, CreateHighLowPassOptions, CreateModulatorOptions, CreateParametricEQOptions, CreateReverbOptions, CreateStereoMixerOptions, CreateToneOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class AudioEffects(ABC):
    """The stateless osb_client `AudioEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `AudioEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> AudioEffectsAPI:
        """Returns the generated `AudioEffects` API bound to the stateless native bridge."""
        return AudioEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_backwards(cls, swapChannels: Optional[bool]) -> Effect:
        """Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            swapChannels: Swap Channels.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_backwards(cls, options: CreateBackwardsOptions) -> Effect:
        """Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Backwards` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_backwards(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Backwards` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBackwardsOptions) else CreateBackwardsOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_backwards(CreateBackwardsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_bass_treble(cls, bass: Optional[float], treble: Optional[float]) -> Effect:
        """Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            bass: Bass [range -100..100].
            treble: Treble [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_bass_treble(cls, options: CreateBassTrebleOptions) -> Effect:
        """Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Bass & Treble` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_bass_treble(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Bass & Treble` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBassTrebleOptions) else CreateBassTrebleOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_bass_treble(CreateBassTrebleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_compressor(cls, threshold: Optional[float], ratio: Optional[float], knee: Optional[float], attack: Optional[float], release: Optional[float], autoRelease: Optional[bool], makeupGain: Optional[float], outputLimit: Optional[float]) -> Effect:
        """Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            threshold: Threshold (dB) [range -60..0].
            ratio: Ratio (x:1) [range 0.4..30].
            knee: Knee (dB) [range 0..30].
            attack: Attack (ms) [range 0..400].
            release: Release (ms) [range 1..4000].
            autoRelease: Auto Release.
            makeupGain: Makeup Gain (dB) [range -30..30].
            outputLimit: Output Limit (dB) [range -30..0].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_compressor(cls, options: CreateCompressorOptions) -> Effect:
        """Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Compressor` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_compressor(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Compressor` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCompressorOptions) else CreateCompressorOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_compressor(CreateCompressorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_delay(cls, delayTime: Optional[float], delayAmount: Optional[float], feedback: Optional[float], dryOut: Optional[float], wetOut: Optional[float]) -> Effect:
        """Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            delayTime: Delay Time (milliseconds) [range 1..10000].
            delayAmount: Delay Amount [range 0..100].
            feedback: Feedback [range 0..100].
            dryOut: Dry Out [range 0..100].
            wetOut: Wet Out [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_delay(cls, options: CreateDelayOptions) -> Effect:
        """Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Delay` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_delay(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Delay` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDelayOptions) else CreateDelayOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_delay(CreateDelayRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_distortion(cls, distortionType: Optional[int], drive: Optional[float], gain: Optional[float], mix: Optional[float], volume: Optional[float], bitDepth: Optional[float], downsample: Optional[float]) -> Effect:
        """Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            distortionType: Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).
            drive: Drive [range 0..100].
            gain: Gain [range 0..300].
            mix: Mix [range 0..100].
            volume: Volume [range 0..100].
            bitDepth: Resolution (bit) [range 1..24].
            downsample: Downsample (x) [range 1..64].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_distortion(cls, options: CreateDistortionOptions) -> Effect:
        """Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Distortion` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_distortion(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Distortion` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDistortionOptions) else CreateDistortionOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_distortion(CreateDistortionRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_flange_chorus(cls, voiceSeparationTime: Optional[float], voices: Optional[float], modulationRate: Optional[float], modulationDepth: Optional[float], voicePhaseChange: Optional[float], invertPhase: Optional[bool], stereoVoices: Optional[bool], dryOut: Optional[float], wetOut: Optional[float]) -> Effect:
        """Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            voiceSeparationTime: Voice Separation Time (ms) [range 0..100].
            voices: Voices [range 1..8].
            modulationRate: Modulation Rate [range 0..10].
            modulationDepth: Modulation Depth [range 0..100].
            voicePhaseChange: Voice Phase Change.
            invertPhase: Invert Phase.
            stereoVoices: Stereo Voices.
            dryOut: Dry Out [range 0..100].
            wetOut: Wet Out [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_flange_chorus(cls, options: CreateFlangeChorusOptions) -> Effect:
        """Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Flange & Chorus` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_flange_chorus(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Flange & Chorus` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFlangeChorusOptions) else CreateFlangeChorusOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_flange_chorus(CreateFlangeChorusRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gate(cls, threshold: Optional[float], attack: Optional[float], hold: Optional[float], release: Optional[float]) -> Effect:
        """Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            threshold: Threshold (dB) [range -60..0].
            attack: Attack (ms) [range 0..1000].
            hold: Hold (ms) [range 0..2500].
            release: Release (ms) [range 5..4000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_gate(cls, options: CreateGateOptions) -> Effect:
        """Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Gate` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_gate(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Gate` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGateOptions) else CreateGateOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_gate(CreateGateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_high_low_pass(cls, filterOptions: Optional[int], cutoffFrequency: Optional[float], dryOut: Optional[float], wetOut: Optional[float]) -> Effect:
        """Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            filterOptions: Filter Options (0: High Pass, 1: Low Pass).
            cutoffFrequency: Cutoff Frequency [range 20..20000].
            dryOut: Dry Out [range 0..100].
            wetOut: Wet Out [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_high_low_pass(cls, options: CreateHighLowPassOptions) -> Effect:
        """Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `High-Low Pass` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_high_low_pass(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `High-Low Pass` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateHighLowPassOptions) else CreateHighLowPassOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_high_low_pass(CreateHighLowPassRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_modulator(cls, modulationType: Optional[int], modulationRate: Optional[float], modulationDepth: Optional[float], amplitudeModulation: Optional[float]) -> Effect:
        """Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            modulationType: Modulation Type (0: Sine, 1: Triangle).
            modulationRate: Modulation Rate [range 0..100].
            modulationDepth: Modulation Depth [range 0..100].
            amplitudeModulation: Amplitude Modulation [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_modulator(cls, options: CreateModulatorOptions) -> Effect:
        """Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Modulator` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_modulator(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Modulator` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateModulatorOptions) else CreateModulatorOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_modulator(CreateModulatorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_parametric_eq(cls, band1Enable: Optional[bool], band1Frequency: Optional[float], band1Bandwidth: Optional[float], band1BoostCut: Optional[float], band2Enable: Optional[bool], band2Frequency: Optional[float], band2Bandwidth: Optional[float], band2BoostCut: Optional[float], band3Enable: Optional[bool], band3Frequency: Optional[float], band3Bandwidth: Optional[float], band3BoostCut: Optional[float]) -> Effect:
        """Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            band1Enable: Band 1 Enabled.
            band1Frequency: Band 1 Frequency [range 20..20000].
            band1Bandwidth: Band 1 Bandwidth [range 1..100].
            band1BoostCut: Band 1 Boost/Cut [range -24..24].
            band2Enable: Band 2 Enabled.
            band2Frequency: Band 2 Frequency [range 20..20000].
            band2Bandwidth: Band 2 Bandwidth [range 1..100].
            band2BoostCut: Band 2 Boost/Cut [range -24..24].
            band3Enable: Band 3 Enabled.
            band3Frequency: Band 3 Frequency [range 20..20000].
            band3Bandwidth: Band 3 Bandwidth [range 1..100].
            band3BoostCut: Band 3 Boost/Cut [range -24..24].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_parametric_eq(cls, options: CreateParametricEQOptions) -> Effect:
        """Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Parametric EQ` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_parametric_eq(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Parametric EQ` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateParametricEQOptions) else CreateParametricEQOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_parametric_eq(CreateParametricEQRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_reverb(cls, reverbTime: Optional[float], diffusion: Optional[float], decay: Optional[float], brightness: Optional[float], dryOut: Optional[float], wetOut: Optional[float]) -> Effect:
        """Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            reverbTime: Reverb Time (milliseconds) [range 1..5000].
            diffusion: Diffusion [range 0..100].
            decay: Decay [range 0..100].
            brightness: Brightness [range 0..100].
            dryOut: Dry Out [range 0..100].
            wetOut: Wet Out [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_reverb(cls, options: CreateReverbOptions) -> Effect:
        """Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Reverb` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_reverb(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Reverb` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateReverbOptions) else CreateReverbOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_reverb(CreateReverbRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_stereo_mixer(cls, leftLevel: Optional[float], rightLevel: Optional[float], leftPan: Optional[float], rightPan: Optional[float], invertPhase: Optional[bool]) -> Effect:
        """Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            leftLevel: Left Level [range 0..400].
            rightLevel: Right Level [range 0..400].
            leftPan: Left Pan [range -100..100].
            rightPan: Right Pan [range -100..100].
            invertPhase: Invert Phase.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_stereo_mixer(cls, options: CreateStereoMixerOptions) -> Effect:
        """Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Stereo Mixer` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_stereo_mixer(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Stereo Mixer` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateStereoMixerOptions) else CreateStereoMixerOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_stereo_mixer(CreateStereoMixerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_tone(cls, waveformOptions: Optional[int], frequency1: Optional[float], frequency2: Optional[float], frequency3: Optional[float], frequency4: Optional[float], frequency5: Optional[float], level: Optional[float]) -> Effect:
        """Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            waveformOptions: Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).
            frequency1: Frequency 1 [range 0..22000].
            frequency2: Frequency 2 [range 0..22000].
            frequency3: Frequency 3 [range 0..22000].
            frequency4: Frequency 4 [range 0..22000].
            frequency5: Frequency 5 [range 0..22000].
            level: Level [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_tone(cls, options: CreateToneOptions) -> Effect:
        """Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Tone` Audio effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_tone(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Tone` Audio effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateToneOptions) else CreateToneOptions(*args, **kwargs)
        return AudioEffectsAPI(cls._configuration()).create_tone(CreateToneRequest(**to_kwargs(options)))
