> osbClient SDK type: `GetFftOptions` ([`Audio`](../runtime/Audio.md), [`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# GetFftRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cutoff** | **Double** | A normalization cut-off fraction in &#x60;0..&#x3D;1&#x60;. | [optional] [default to null] |
| **easing** | [**OsbEasing**](OsbEasing.md) | The easing applied across the bins. | [optional] [default to null] |
| **floatingPointValues** | **Integer** | Number of raw FFT floating-point values (default 1024). | [optional] [default to null] |
| **frequencyCutoff** | **Double** | A frequency cut-off in hertz (enables advanced spectrum sampling). | [optional] [default to null] |
| **lengthMultiplier** | **Integer** | Output length multiplier (source default 10 for advanced sampling). | [optional] [default to null] |
| **magnitudes** | **Integer** | Number of frequency bins. | [default to null] |
| **path** | **String** | Optional audio path (relative to the mapset root) to sample instead of the loaded audio. | [optional] [default to null] |
| **splitChannels** | **Boolean** | Whether to duplicate each bin into separate channel values. | [optional] [default to null] |
| **stretch** | **Double** | Spectrum stretch factor (1.0 by default). | [optional] [default to null] |
| **time** | **Double** | Sample time in milliseconds. | [default to null] |



