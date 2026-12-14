# Beatmap
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **approachRate** | **Double** | Approach rate. | [default to null] |
| **artist** | **String** | The map artist. | [default to null] |
| **audioFilename** | **String** | The audio filename referenced by the map. | [default to null] |
| **backgroundPath** | **String** | The map&#39;s background filename from &#x60;[Events]&#x60;, if any. | [optional] [default to null] |
| **bookmarks** | **List** | Editor bookmark timestamps in milliseconds. | [default to null] |
| **breaks** | [**List**](BeatmapBreak.md) | Break intervals from &#x60;[Events]&#x60;. | [default to null] |
| **circleSize** | **Double** | Circle size. | [default to null] |
| **comboColors** | [**List**](Color4.md) | Combo colors from &#x60;[Colours]&#x60; (empty when the map has none). | [default to null] |
| **creator** | **String** | The map creator. | [default to null] |
| **formatVersion** | **Integer** | The &#x60;.osu&#x60; format version. | [default to null] |
| **hitObjects** | [**List**](HitObject.md) | The map&#39;s hit objects. | [default to null] |
| **hpDrainRate** | **Double** | HP drain rate. | [default to null] |
| **id** | **Long** | The beatmap id from &#x60;[Metadata]&#x60;. | [default to null] |
| **mode** | **Integer** | The ruleset mode (&#x60;0&#x60; &#x3D; osu!standard, &#x60;1&#x60; &#x3D; taiko, &#x60;2&#x60; &#x3D; catch, &#x60;3&#x60; &#x3D; mania). | [default to null] |
| **overallDifficulty** | **Double** | Overall difficulty. | [default to null] |
| **sliderMultiplier** | **Double** | Slider velocity multiplier. | [default to null] |
| **sliderTickRate** | **Double** | Slider tick rate. | [default to null] |
| **stackLeniency** | **Double** | Stack leniency. | [default to null] |
| **timingPoints** | [**List**](ControlPoint.md) | The map&#39;s control points. | [default to null] |
| **title** | **String** | The map title. | [default to null] |
| **version** | **String** | The difficulty name. | [default to null] |



