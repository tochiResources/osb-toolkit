# ActiveItemResult
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **activeCommands** | **Boolean** | Whether the selected item has active commands at &#x60;time&#x60;. | [default to null] |
| **dimension** | [**SceneKind**](SceneKind.md) | The selected item&#39;s dimension (&#x60;scene2d&#x60;/&#x60;scene3d&#x60;), when applicable. | [optional] [default to null] |
| **found** | **Boolean** | Whether an active item was found. | [default to null] |
| **index** | **Long** | The selected item&#39;s explicit or list-position index. | [optional] [default to null] |
| **kind** | **String** | The item kind (&#x60;camera&#x60;, &#x60;scene&#x60; or &#x60;timeline&#x60;). | [default to null] |
| **name** | **String** | The selected item&#39;s name, when labelled. | [optional] [default to null] |
| **position** | **Integer** | The selected item&#39;s list position. | [optional] [default to null] |
| **time** | **Double** | The queried time in milliseconds, when supplied. | [optional] [default to null] |



