# OptimizeOptionsInput
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **deduplicate** | **Boolean** | Remove commands identical to an earlier command of the same type. | [optional] [default to null] |
| **deduplicateSprites** | **Boolean** | Remove sprites identical to an earlier sprite on the same layer. | [optional] [default to null] |
| **flattenLoops** | **Boolean** | Expand loop groups into repeated top-level commands. | [optional] [default to null] |
| **flattenTriggers** | **Boolean** | Expand trigger groups into top-level commands. | [optional] [default to null] |
| **mergeAdjacent** | **Boolean** | Merge a command with the next when they are continuous. | [optional] [default to null] |
| **removeRedundant** | **Boolean** | Remove zero-duration commands whose value does not change. | [optional] [default to null] |
| **sortSprites** | **Boolean** | Stable-sort each layer&#39;s sprites by their earliest command time. | [optional] [default to null] |
| **splitThreshold** | **Double** | Split commands longer than this many milliseconds (into linear pieces). | [optional] [default to null] |



