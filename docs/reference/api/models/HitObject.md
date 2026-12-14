# HitObject
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additions** | **Integer** | The raw osu! hit-sound bitfield. | [default to null] |
| **additionsSampleSet** | [**SampleSet**](SampleSet.md) | The sample set used by the object&#39;s hitsound additions. | [default to null] |
| **color** | [**Color4**](Color4.md) | The combo color assigned to the object. | [default to null] |
| **colorIndex** | **Integer** | The combo color index. | [default to null] |
| **comboIndex** | **Integer** | The one-based combo number. | [default to null] |
| **comboOffset** | **Integer** | The combo offset encoded in the object flags (&#x60;0..&#x3D;7&#x60;). | [default to null] |
| **customSampleSet** | **Integer** | The custom sample-set index. | [default to null] |
| **endPosition** | [**Vector2**](Vector2.md) | The object&#39;s position at its end time. | [default to null] |
| **endTime** | **Double** | The object&#39;s end time in milliseconds (equal to &#x60;start_time&#x60; for circles). | [default to null] |
| **flags** | **Integer** | The raw osu! object-type/flags bitfield. | [default to null] |
| **kind** | [**HitObjectKind**](HitObjectKind.md) | The object kind. | [default to null] |
| **newCombo** | **Boolean** | Whether the object starts a new combo. | [default to null] |
| **samplePath** | **String** | The optional custom sample filename. | [default to null] |
| **sampleSet** | [**SampleSet**](SampleSet.md) | The sample set used by the object. | [default to null] |
| **slider** | [**SliderData**](SliderData.md) | Slider geometry, when the object is a slider. | [optional] [default to null] |
| **stackHeight** | **Integer** | The stacking height used for visual offsets. | [default to null] |
| **stackOffset** | [**Vector2**](Vector2.md) | The visual stacking offset in storyboard pixels. | [default to null] |
| **startTime** | **Double** | The object&#39;s start time in milliseconds. | [default to null] |
| **volume** | **Double** | The sample volume (&#x60;0..&#x3D;100&#x60;). | [default to null] |
| **x** | **Double** | Horizontal playfield position in osu! pixels. | [default to null] |
| **y** | **Double** | Vertical playfield position in osu! pixels. | [default to null] |



