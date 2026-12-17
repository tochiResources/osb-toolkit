> osbClient SDK type: `ControlPointCreateOptions` ([`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# ControlPointCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **beatDuration** | **Double** | Beat duration in milliseconds. | [optional] [default to null] |
| **beatPerMeasure** | **Integer** | Beats per measure. | [optional] [default to null] |
| **customSampleSet** | **Integer** | The custom sample-set index. | [optional] [default to null] |
| **effectFlags** | **Integer** | The osu! effect flags bitfield. | [optional] [default to null] |
| **isKiai** | **Boolean** | Whether kiai time is active. | [optional] [default to null] |
| **omitFirstBarLine** | **Boolean** | Whether the first bar line is omitted. | [optional] [default to null] |
| **sampleSet** | [**SampleSet**](SampleSet.md) | The sample set. | [optional] [default to null] |
| **speedMultiplier** | **Double** | Slider velocity multiplier. | [optional] [default to null] |
| **time** | **Double** | The point&#39;s start time in milliseconds. | [optional] [default to null] |
| **timingChange** | **Boolean** | Whether this is a red line. | [optional] [default to null] |
| **volume** | **Double** | The default sample volume. | [optional] [default to null] |



