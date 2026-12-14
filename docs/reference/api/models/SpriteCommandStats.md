# SpriteCommandStats
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **byKind** | [**List**](CommandKindStats.md) | Per-kind command counts and costs. | [default to null] |
| **commandCost** | **Double** | The total command cost (leaf commands including nested groups). | [default to null] |
| **commandCount** | **Integer** | The number of top-level commands plus loop/trigger groups. | [default to null] |
| **endTime** | **Double** | The latest command/group time. | [default to null] |
| **hasAnchorCommand** | **Boolean** | Whether the sprite has any anchor command. | [default to null] |
| **hasColorCommand** | **Boolean** | Whether the sprite has any color command. | [default to null] |
| **hasFadeCommand** | **Boolean** | Whether the sprite has any fade command. | [default to null] |
| **hasIncompatibleCommands** | **Boolean** | Whether move and moveX/moveY (or scale and scaleVec) are mixed. | [default to null] |
| **hasMoveCommand** | **Boolean** | Whether the sprite has any move command. | [default to null] |
| **hasMoveXCommand** | **Boolean** | Whether the sprite has any horizontal move command. | [default to null] |
| **hasMoveYCommand** | **Boolean** | Whether the sprite has any vertical move command. | [default to null] |
| **hasOverlappedCommands** | **Boolean** | Whether per-kind command timelines overlap. | [default to null] |
| **hasParameterCommand** | **Boolean** | Whether the sprite has any parameter command. | [default to null] |
| **hasRotateCommand** | **Boolean** | Whether the sprite has any rotate command. | [default to null] |
| **hasScaleCommand** | **Boolean** | Whether the sprite has any scale command. | [default to null] |
| **hasScaleVecCommand** | **Boolean** | Whether the sprite has any per-axis scale command. | [default to null] |
| **loopCount** | **Integer** | The number of loop groups. | [default to null] |
| **startTime** | **Double** | The earliest command/group time. | [default to null] |
| **triggerCount** | **Integer** | The number of trigger groups. | [default to null] |



