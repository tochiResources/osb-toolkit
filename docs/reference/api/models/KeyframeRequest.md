> osbClient SDK type: `KeyframeOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **amount** | **Double** | The merge/blend amount. | [optional] [default to null] |
| **amplitude** | **Double** | The pulse amplitude. | [optional] [default to null] |
| **axis** | **String** | The channel axis (&#x60;x&#x60;, &#x60;y&#x60; or &#x60;z&#x60;). | [optional] [default to null] |
| **base** | **Double** | The pulse base value. | [optional] [default to null] |
| **beat** | **Double** | The alignment beat duration. | [optional] [default to null] |
| **channel** | [**oas_any_type_not_mapped**](.md) | A keyframe channel (&#x60;{ keys: [{ time, value: [...] }] }&#x60;). | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **count** | **Integer** | The repeat/resample/scatter count. | [optional] [default to null] |
| **decimals** | **Integer** | The simplification decimal precision. | [optional] [default to null] |
| **delta** | **Double** | The offset delta. | [optional] [default to null] |
| **deltaChannel** | [**oas_any_type_not_mapped**](.md) | A delta channel for offsetKeyframes. | [optional] [default to null] |
| **duration** | **Double** | The pulse duration. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | The easing function. | [optional] [default to null] |
| **end** | **Double** | The range end time. | [optional] [default to null] |
| **factor** | **Double** | The scaling factor. | [optional] [default to null] |
| **frequency** | **Double** | The pulse frequency. | [optional] [default to null] |
| **index** | **Integer** | The stagger index. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |
| **max** | [**oas_any_type_not_mapped**](.md) | The maximum randomization value (number or vec3 array depending on op). | [optional] [default to null] |
| **min** | [**oas_any_type_not_mapped**](.md) | The minimum randomization value (number or vec3 array depending on op). | [optional] [default to null] |
| **mode** | **String** | The flatten mode (&#x60;mean&#x60;, &#x60;first&#x60;, &#x60;last&#x60; or &#x60;value&#x60;). | [optional] [default to null] |
| **offset** | **Double** | The alignment offset. | [optional] [default to null] |
| **other** | [**oas_any_type_not_mapped**](.md) | A second channel for mergeKeyframes. | [optional] [default to null] |
| **phase** | **Double** | The pulse phase. | [optional] [default to null] |
| **pingPong** | **Boolean** | Whether repeats ping-pong. | [optional] [default to null] |
| **pivot** | **Double** | The mirror pivot value. | [optional] [default to null] |
| **samples** | **Integer** | The easing sample count. | [optional] [default to null] |
| **seed** | **Long** | The deterministic randomization seed. | [optional] [default to null] |
| **spread** | **Double** | The scatter spread. | [optional] [default to null] |
| **start** | **Double** | The range start time. | [optional] [default to null] |
| **step** | **Double** | The time/randomization step. | [optional] [default to null] |
| **subdivision** | **Integer** | The alignment subdivision. | [optional] [default to null] |
| **tolerance** | **Double** | The simplification tolerance. | [optional] [default to null] |
| **value** | **Double** | The flatten value when &#x60;mode&#x60; is &#x60;value&#x60;. | [optional] [default to null] |
| **window** | **Integer** | The smoothing window size. | [optional] [default to null] |



