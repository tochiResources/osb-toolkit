# ControlPoint
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **beatDuration** | **Double** | Beat duration in milliseconds (only meaningful on red lines). | [default to null] |
| **beatPerMeasure** | **Integer** | Beats per measure (&#x60;meter&#x60;). | [default to null] |
| **bpm** | **Double** | Tempo in beats per minute derived from the beat duration. | [default to null] |
| **customSampleSet** | **Integer** | The custom sample-set index. | [default to null] |
| **effectFlags** | **Integer** | The osu! effect flags bitfield. | [default to null] |
| **isKiai** | **Boolean** | Whether kiai time is active. | [default to null] |
| **omitFirstBarLine** | **Boolean** | Whether the first bar line is omitted. | [default to null] |
| **sampleSet** | [**SampleSet**](SampleSet.md) | The sample set for hit objects under this point. | [default to null] |
| **speedMultiplier** | **Double** | Slider velocity multiplier (&#x60;1.0&#x60; on red lines). | [default to null] |
| **time** | **Double** | The point&#39;s start time in milliseconds. | [default to null] |
| **timingChange** | **Boolean** | Whether this is a red (uninherited) line. | [default to null] |
| **volume** | **Double** | The default sample volume (&#x60;0..&#x3D;100&#x60;). | [default to null] |



