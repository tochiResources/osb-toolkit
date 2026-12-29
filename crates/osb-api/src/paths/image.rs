#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Mask.sprite",
    tag = "Mask",
    operation_id = "Mask.sprite",
    description = "Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.",
    request_body = crate::mask::MaskSpriteRequest,
    responses((status = 200, description = "The masked sprite", body = crate::mask::MaskSpriteResult))
)]
#[allow(dead_code)]
pub(crate) fn mask_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Mask.layer",
    tag = "Mask",
    operation_id = "Mask.layer",
    description = "Mask every sprite of a storyboard layer.",
    request_body = crate::mask::MaskLayerRequest,
    responses((status = 200, description = "The masked storyboard", body = crate::mask::MaskLayerResult))
)]
#[allow(dead_code)]
pub(crate) fn mask_layer() {}

#[utoipa::path(
    post,
    path = "/bridge/Render.planBakes",
    tag = "Render",
    operation_id = "Render.planBakes",
    description = "Classify an After Effects project's layers (native, bake, synthesize, skip) and plan each bake's frame range, output path, `aerender` arguments and resulting `Animation`. Planning only.",
    request_body = crate::mask::RenderPlanBakesRequest,
    responses((status = 200, description = "The plan", body = crate::mask::BakePlan))
)]
#[allow(dead_code)]
pub(crate) fn render_plan_bakes() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.info",
    tag = "Image",
    operation_id = "Image.info",
    description = "Read an image's dimensions and format metadata from a file path.",
    request_body = PathRequest,
    responses((status = 200, description = "The image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_info() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.process",
    tag = "Image",
    operation_id = "Image.process",
    description = "Apply image filters, transforms and effects and write the result to an output path.",
    request_body = ImageProcessRequest,
    responses((status = 200, description = "The processed image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_process() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.glow",
    tag = "Image",
    operation_id = "Image.glow",
    description = "Draw a glow behind an image and write the result.",
    request_body = ImageGlowRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_glow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.dropShadow",
    tag = "Image",
    operation_id = "Image.dropShadow",
    description = "Draw a drop shadow behind an image and write the result.",
    request_body = ImageDropShadowRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_drop_shadow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.outline",
    tag = "Image",
    operation_id = "Image.outline",
    description = "Draw an outline behind an image and write the result.",
    request_body = ImageOutlineRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_outline() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.bevel",
    tag = "Image",
    operation_id = "Image.bevel",
    description = "Bevel an image's alpha edges and write the result.",
    request_body = ImageBevelRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_bevel() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.gradientMap",
    tag = "Image",
    operation_id = "Image.gradientMap",
    description = "Remap an image's luminance between two colors and write the result.",
    request_body = ImageGradientMapRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_gradient_map() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.pattern",
    tag = "Image",
    operation_id = "Image.pattern",
    description = "Overlay a repeating pattern on an image and write the result.",
    request_body = ImagePatternRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_pattern() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.blur",
    tag = "Image",
    operation_id = "Image.blur",
    description = "Gaussian-blur an image by a sigma and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_blur() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.sharpen",
    tag = "Image",
    operation_id = "Image.sharpen",
    description = "Unsharp-mask an image by a sigma and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_sharpen() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.brightness",
    tag = "Image",
    operation_id = "Image.brightness",
    description = "Change an image's brightness (`-1..=1`) and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_brightness() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.contrast",
    tag = "Image",
    operation_id = "Image.contrast",
    description = "Change an image's contrast (`-1..=1`) and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_contrast() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.pixelate",
    tag = "Image",
    operation_id = "Image.pixelate",
    description = "Pixelate an image with a block size and write the result.",
    request_body = ImageAdjustRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_pixelate() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.grayscale",
    tag = "Image",
    operation_id = "Image.grayscale",
    description = "Convert an image to grayscale and write the result.",
    request_body = ImageFilterRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_grayscale() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.invert",
    tag = "Image",
    operation_id = "Image.invert",
    description = "Invert an image's colors and write the result.",
    request_body = ImageFilterRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_invert() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.resize",
    tag = "Image",
    operation_id = "Image.resize",
    description = "Resize an image and write the result.",
    request_body = ImageResizeRequest,
    responses((status = 200, description = "The written image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn image_resize() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createGlow",
    tag = "Image",
    operation_id = "Image.createGlow",
    description = "Create a reusable glow effect.",
    request_body = ImageGlowCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageGlow))
)]
#[allow(dead_code)]
pub(crate) fn image_create_glow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createDropShadow",
    tag = "Image",
    operation_id = "Image.createDropShadow",
    description = "Create a reusable drop-shadow effect.",
    request_body = ImageDropShadowCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageDropShadow))
)]
#[allow(dead_code)]
pub(crate) fn image_create_drop_shadow() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createOutline",
    tag = "Image",
    operation_id = "Image.createOutline",
    description = "Create a reusable outline effect.",
    request_body = ImageOutlineCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageOutline))
)]
#[allow(dead_code)]
pub(crate) fn image_create_outline() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createBevel",
    tag = "Image",
    operation_id = "Image.createBevel",
    description = "Create a reusable bevel effect.",
    request_body = ImageBevelCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageBevel))
)]
#[allow(dead_code)]
pub(crate) fn image_create_bevel() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createGradientMap",
    tag = "Image",
    operation_id = "Image.createGradientMap",
    description = "Create a reusable gradient-map effect.",
    request_body = ImageGradientMapCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageGradientMap))
)]
#[allow(dead_code)]
pub(crate) fn image_create_gradient_map() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createPattern",
    tag = "Image",
    operation_id = "Image.createPattern",
    description = "Create a reusable pattern effect.",
    request_body = ImagePatternCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImagePattern))
)]
#[allow(dead_code)]
pub(crate) fn image_create_pattern() {}

#[utoipa::path(
    post,
    path = "/bridge/Image.createColor",
    tag = "Image",
    operation_id = "Image.createColor",
    description = "Create an 8-bit RGBA image color.",
    request_body = ImageColorCreateRequest,
    responses((status = 200, description = "The effect value, reusable in image and text options", body = ImageColor))
)]
#[allow(dead_code)]
pub(crate) fn image_create_color() {}

#[utoipa::path(
    post,
    path = "/bridge/ImageGen.renderShapes",
    tag = "ImageGen",
    operation_id = "ImageGen.renderShapes",
    description = "Render vector shapes into an image and return its dimensions and metadata.",
    request_body = RenderShapesRequest,
    responses((status = 200, description = "The rendered image's metadata", body = ImageInfo))
)]
#[allow(dead_code)]
pub(crate) fn render_shapes() {}

#[utoipa::path(
    post,
    path = "/bridge/ImageGen.packAtlas",
    tag = "ImageGen",
    operation_id = "ImageGen.packAtlas",
    description = "Pack frame images into a sprite atlas and return its frames and output metadata.",
    request_body = AtlasRequest,
    responses((status = 200, description = "The packed atlas", body = AtlasResult))
)]
#[allow(dead_code)]
pub(crate) fn pack_atlas() {}

#[utoipa::path(
    post,
    path = "/bridge/Procedural.generate",
    tag = "Procedural",
    operation_id = "Procedural.generate",
    description = "Generate procedural sprite resources and return the manifest of written files.",
    request_body = SpriteGenerateRequest,
    responses((status = 200, description = "The generated sprite manifest", body = SpriteManifestResult))
)]
#[allow(dead_code)]
pub(crate) fn procedural_generate() {}
