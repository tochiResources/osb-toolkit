# Shape
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **booleanOperation** | [**BooleanOperation**](BooleanOperation.md) | The operation used to combine &#x60;points&#x60; with &#x60;clip&#x60;. | [optional] [default to null] |
| **cap** | [**LineCap**](LineCap.md) | The stroke end cap (default &#x60;butt&#x60;). | [optional] [default to null] |
| **center** | [**Vector2**](Vector2.md) | The centre (rect/rounded-rect/ellipse/circle/text). | [default to null] |
| **clip** | [**List**](Vector2.md) | A polygon to combine with &#x60;points&#x60; before drawing. | [optional] [default to null] |
| **cornerRadius** | **Double** | The corner radius for a rounded rectangle. | [optional] [default to null] |
| **curveKind** | [**CurveKind**](CurveKind.md) | How a &#x60;Path&#x60;&#39;s points are joined (default &#x60;catmullRom&#x60;). | [optional] [default to null] |
| **dash** | **List** | A dash pattern as &#x60;[dash, gap]&#x60; lengths. | [optional] [default to null] |
| **fill** | [**RgbaColor**](RgbaColor.md) | The fill colour. | [optional] [default to null] |
| **fillGradient** | [**LinearGradient**](LinearGradient.md) | A linear-gradient fill; overrides &#x60;fill&#x60;. | [optional] [default to null] |
| **fillPattern** | [**PatternFill**](PatternFill.md) | A pattern fill; overrides &#x60;fill&#x60;. | [optional] [default to null] |
| **join** | [**LineJoin**](LineJoin.md) | The stroke corner join (default &#x60;miter&#x60;). | [optional] [default to null] |
| **kind** | [**ShapeKind**](ShapeKind.md) | The shape kind. | [default to null] |
| **points** | [**List**](Vector2.md) | Explicit points (line endpoints, polygon/path vertices). | [optional] [default to null] |
| **size** | [**Vector2**](Vector2.md) | The size (width and height; a circle&#39;s diameter is &#x60;size.x&#x60;). | [default to null] |
| **stroke** | [**RgbaColor**](RgbaColor.md) | The stroke colour. | [optional] [default to null] |
| **strokeWidth** | **Double** | The stroke width in pixels (default &#x60;1&#x60;). | [optional] [default to null] |
| **text** | **String** | The text payload for a &#x60;Text&#x60; shape. | [optional] [default to null] |



