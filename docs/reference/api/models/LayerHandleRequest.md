> osbClient SDK type: `LayerHandleOptions` ([`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# LayerHandleRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **index** | **Integer** | The layer index to look up, optionally constrained by &#x60;osbLayer&#x60;. | [optional] [default to null] |
| **layerHandle** | **Integer** | An already-resolved layer handle supplied by clients when binding a layer value. | [optional] [default to null] |
| **name** | **String** | The layer name. When supplied without an index, the layer is created on first use. | [optional] [default to null] |
| **osbLayer** | [**OsbLayer**](OsbLayer.md) | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to &#x60;Foreground&#x60;. | [optional] [default to null] |



