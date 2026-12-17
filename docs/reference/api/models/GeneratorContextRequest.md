> osbClient SDK type: `GeneratorContextOptions` ([`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# GeneratorContextRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **baseName** | **String** | The script base identifier. | [optional] [default to null] |
| **filesystem** | [**FilesystemContext**](FilesystemContext.md) | The filesystem context (&#x60;native&#x60; or &#x60;memory&#x60;; default &#x60;native&#x60;). | [optional] [default to null] |
| **height** | **Double** | The storyboard height in pixels (default &#x60;480&#x60;). | [optional] [default to null] |
| **mapsetPath** | **String** | The mapset root directory. | [optional] [default to null] |
| **multithreaded** | **Boolean** | Whether the effect is marked multithreaded. | [optional] [default to null] |
| **name** | **String** | The script name. | [optional] [default to null] |
| **projectPath** | **String** | The project root directory. | [optional] [default to null] |
| **randomSeed** | **Long** | Optionally reseed the deterministic RNG. | [optional] [default to null] |
| **storyboardFolder** | **String** | The storyboard folder name. | [optional] [default to null] |
| **width** | **Double** | The storyboard width in pixels (default &#x60;640&#x60;). | [optional] [default to null] |



