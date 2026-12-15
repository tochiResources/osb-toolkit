package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// audioBase is the abstract generated base client for Audio.
type audioBase struct {
	api         *osbtk.AudioService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newAudioBase(api *osbtk.AudioService, session *osbtk.ClientSession, owns bool) *audioBase {
	return &audioBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *audioBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *audioBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AudioDuration: Return the duration of the runtime's loaded audio in milliseconds.
//
// ctx: The request context.
//
// returns: The loaded audio duration
func (c *audioBase) AudioDuration(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api.AudioDuration(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.AudioDuration, resp, nil
}

// Fft: Sample FFT magnitudes from a WAV file at a time with the requested bin count.
//
// ctx: The request context.
// options: An FFT request against a `.wav` file.
//
// returns: The FFT magnitudes
func (c *audioBase) Fft(ctx context.Context, options osbClient.FftOptions) (*osbtk.FftResult, *http.Response, error) {
	body := osbtk.NewFftRequest(options.Path)
	if options.Cutoff != nil {
		body.SetCutoff(*options.Cutoff)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.FloatingPointValues != nil {
		body.SetFloatingPointValues(*options.FloatingPointValues)
	}
	if options.FrequencyCutoff != nil {
		body.SetFrequencyCutoff(*options.FrequencyCutoff)
	}
	if options.LengthMultiplier != nil {
		body.SetLengthMultiplier(*options.LengthMultiplier)
	}
	if options.Magnitudes != nil {
		body.SetMagnitudes(*options.Magnitudes)
	}
	if options.SplitChannels != nil {
		body.SetSplitChannels(*options.SplitChannels)
	}
	if options.Stretch != nil {
		body.SetStretch(*options.Stretch)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.Fft(ctx).FftRequest(*body).Execute()
}

// GetFft: Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
//
// ctx: The request context.
// options: An FFT request against the runtime's loaded audio.
//
// returns: The FFT magnitudes
func (c *audioBase) GetFft(ctx context.Context, options osbClient.GetFftOptions) (*osbtk.FftResult, *http.Response, error) {
	body := osbtk.NewGetFftRequest(options.Magnitudes, options.Time)
	if options.Cutoff != nil {
		body.SetCutoff(*options.Cutoff)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.FloatingPointValues != nil {
		body.SetFloatingPointValues(*options.FloatingPointValues)
	}
	if options.FrequencyCutoff != nil {
		body.SetFrequencyCutoff(*options.FrequencyCutoff)
	}
	if options.LengthMultiplier != nil {
		body.SetLengthMultiplier(*options.LengthMultiplier)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.SplitChannels != nil {
		body.SetSplitChannels(*options.SplitChannels)
	}
	if options.Stretch != nil {
		body.SetStretch(*options.Stretch)
	}
	return c.api.GetFft(ctx).GetFftRequest(*body).Execute()
}

// GetFftFrequency: Return the dominant or custom FFT frequency in hertz.
//
// ctx: The request context.
// options: Query the FFT frequency for an audio path or custom override.
//
// returns: The FFT frequency in hertz
func (c *audioBase) GetFftFrequency(ctx context.Context, options osbClient.FftFrequencyOptions) (float64, *http.Response, error) {
	body := osbtk.NewFftFrequencyRequest()
	if options.CustomFrequency != nil {
		body.SetCustomFrequency(*options.CustomFrequency)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	value, resp, err := c.api.GetFftFrequency(ctx).FftFrequencyRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
