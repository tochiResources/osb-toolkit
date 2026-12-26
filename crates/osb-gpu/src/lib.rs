//! A small native wgpu compute backend for osb-toolkit.
//!
//! EffectCraft's GPU compositor (`effectcraft-gpu`) keeps RGBA f32 working
//! textures on the device, compiles one compute module per effect family,
//! uploads the layer image once, executes a chain of pointwise/blur kernels
//! and reads the result back. This crate ports that architecture at a smaller
//! scale: one compact WGSL module with pointwise colour/LUT kernels, separable
//! box blur, noise and a few GPU-only stylised effects. The CPU image pipeline
//! remains authoritative; callers fall back cleanly when no hardware adapter
//! is available.

#[cfg(not(target_arch = "wasm32"))]
use std::collections::HashMap;
use std::sync::{Arc, LazyLock, Mutex};

use bytemuck::{Pod, Zeroable};

pub mod passes;

/// Adapter selection and memory constraints for a GPU device.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct GpuOptions {
    /// Preferred adapter name substring (case-insensitive).
    pub adapter_name: Option<String>,
    /// Preferred adapter index from [`adapters`].
    pub adapter_index: Option<u32>,
    /// Optional VRAM budget in MiB used to reject frames larger than the cap.
    pub max_vram_mb: Option<u32>,
    /// Allow software/CPU adapters (disabled by default in Auto mode).
    pub allow_software: bool,
}

/// Public description of an adapter.
#[derive(Debug, Clone, PartialEq)]
pub struct GpuAdapterInfo {
    pub index: u32,
    pub name: String,
    pub backend: String,
    pub device_type: String,
    pub is_software: bool,
}

impl GpuAdapterInfo {
    pub fn display(&self) -> String {
        format!("{} ({}, {})", self.name, self.backend, self.device_type)
    }
}

/// Summary of the selected device.
pub type GpuInfo = GpuAdapterInfo;

/// Errors reported by the GPU backend.
#[derive(Debug, Clone, PartialEq, Eq)]
pub enum GpuError {
    NoAdapter(String),
    Device(String),
    TooLarge(String),
    Kernel(String),
}

impl std::fmt::Display for GpuError {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        match self {
            GpuError::NoAdapter(message)
            | GpuError::Device(message)
            | GpuError::TooLarge(message)
            | GpuError::Kernel(message) => f.write_str(message),
        }
    }
}

impl std::error::Error for GpuError {}

pub type GpuResult<T> = Result<T, GpuError>;

/// One compute dispatch in an effect chain.
#[derive(Debug, Clone, PartialEq)]
pub struct GpuPass {
    /// Kernel opcode (see `shaders/gpu.wgsl`).
    pub op: u32,
    /// Integer parameters (four vec4s).
    pub ints: [u32; 16],
    /// Float parameters (sixteen vec4s; 64 floats).
    pub floats: [f32; 64],
    /// Optional table uploaded to the data storage buffer (curves, LUTs, ...).
    pub table: Vec<f32>,
}

impl Default for GpuPass {
    fn default() -> Self {
        GpuPass {
            op: 0,
            ints: [0; 16],
            floats: [0.0; 64],
            table: Vec::new(),
        }
    }
}

impl GpuPass {
    pub fn new(op: u32) -> Self {
        GpuPass {
            op,
            ..Self::default()
        }
    }

    pub fn int(mut self, index: usize, value: u32) -> Self {
        if index < self.ints.len() {
            self.ints[index] = value;
        }
        self
    }

    pub fn float(mut self, index: usize, value: f32) -> Self {
        if index < self.floats.len() {
            self.floats[index] = value;
        }
        self
    }

    pub fn table(mut self, table: Vec<f32>) -> Self {
        self.table = table;
        self
    }
}

/// A named effect chain.
#[derive(Debug, Clone, PartialEq)]
pub struct GpuEffect {
    pub name: String,
    pub passes: Vec<GpuPass>,
}

/// A decoded RGBA8 image.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct GpuImage {
    pub width: u32,
    pub height: u32,
    pub pixels: Vec<u8>,
}

impl GpuImage {
    pub fn new(width: u32, height: u32, pixels: Vec<u8>) -> Self {
        GpuImage {
            width,
            height,
            pixels,
        }
    }

    pub fn bytes(&self) -> usize {
        self.pixels.len()
    }
}

/// One RGBA8 texture for [`Gpu::render_sprites`].
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct SpriteTexture<'a> {
    pub width: u32,
    pub height: u32,
    pub pixels: &'a [u8],
}

impl<'a> SpriteTexture<'a> {
    pub fn new(width: u32, height: u32, pixels: &'a [u8]) -> Self {
        SpriteTexture {
            width,
            height,
            pixels,
        }
    }
}

/// One sprite for [`Gpu::render_sprites`], in osu! playfield coordinates.
#[derive(Debug, Clone, PartialEq)]
pub struct RenderSprite {
    pub texture: usize,
    pub position: [f32; 2],
    pub scale: [f32; 2],
    /// Origin + animatable anchor in texture pixels (before scale).
    pub anchor: [f32; 2],
    pub rotation: f32,
    pub color: [f32; 4],
    pub additive: bool,
    pub flip_h: bool,
    pub flip_v: bool,
}

impl Default for RenderSprite {
    fn default() -> Self {
        RenderSprite {
            texture: 0,
            position: [0.0, 0.0],
            scale: [1.0, 1.0],
            anchor: [0.0, 0.0],
            rotation: 0.0,
            color: [1.0, 1.0, 1.0, 1.0],
            additive: false,
            flip_h: false,
            flip_v: false,
        }
    }
}

#[cfg(not(target_arch = "wasm32"))]
fn block_on<F: std::future::Future>(future: F) -> F::Output {
    pollster::block_on(future)
}

#[cfg(not(target_arch = "wasm32"))]
fn instance() -> wgpu::Instance {
    wgpu::Instance::new(wgpu::InstanceDescriptor::new_without_display_handle())
}

#[cfg(not(target_arch = "wasm32"))]
fn describe(index: usize, info: &wgpu::AdapterInfo) -> GpuAdapterInfo {
    GpuAdapterInfo {
        index: index as u32,
        name: info.name.clone(),
        backend: format!("{:?}", info.backend),
        device_type: format!("{:?}", info.device_type),
        is_software: info.device_type == wgpu::DeviceType::Cpu,
    }
}

/// Enumerate all adapters visible to wgpu (including software adapters).
#[cfg(target_arch = "wasm32")]
pub fn adapters() -> Vec<GpuAdapterInfo> {
    Vec::new()
}

/// Enumerate all adapters visible to wgpu (including software adapters).
#[cfg(not(target_arch = "wasm32"))]
pub fn adapters() -> Vec<GpuAdapterInfo> {
    let _guard = WGPU_LOCK.lock().unwrap_or_else(|error| error.into_inner());
    let instance = instance();
    block_on(async move {
        instance
            .enumerate_adapters(wgpu::Backends::all())
            .await
            .into_iter()
            .enumerate()
            .map(|(index, adapter)| describe(index, &adapter.get_info()))
            .collect()
    })
}

#[cfg(not(target_arch = "wasm32"))]
async fn select_adapter(
    instance: &wgpu::Instance,
    options: &GpuOptions,
) -> GpuResult<(wgpu::Adapter, GpuInfo)> {
    let mut all = instance.enumerate_adapters(wgpu::Backends::all()).await;
    let descriptions: Vec<GpuAdapterInfo> = all
        .iter()
        .enumerate()
        .map(|(index, adapter)| describe(index, &adapter.get_info()))
        .collect();
    let allow = |info: &GpuAdapterInfo| options.allow_software || !info.is_software;
    let picked = if let Some(index) = options.adapter_index {
        descriptions
            .iter()
            .position(|info| info.index == index && allow(info))
    } else if let Some(name) = options
        .adapter_name
        .as_deref()
        .map(str::trim)
        .filter(|name| !name.is_empty())
    {
        let wanted = name.to_ascii_lowercase();
        descriptions
            .iter()
            .position(|info| allow(info) && info.name.to_ascii_lowercase().contains(&wanted))
    } else {
        descriptions.iter().position(allow)
    };
    let Some(index) = picked else {
        let names: Vec<String> = descriptions
            .iter()
            .filter(|info| allow(info))
            .map(GpuAdapterInfo::display)
            .collect();
        return Err(GpuError::NoAdapter(if names.is_empty() {
            "no hardware GPU adapter was detected".to_string()
        } else {
            format!("no matching GPU adapter (available: {})", names.join(", "))
        }));
    };
    let adapter = all.remove(index);
    let info = describe(index, &adapter.get_info());
    Ok((adapter, info))
}

impl Gpu {
    /// Request a headless GPU device matching `options`.
    #[cfg(target_arch = "wasm32")]
    pub fn try_new(_options: &GpuOptions) -> GpuResult<Self> {
        Err(GpuError::NoAdapter(
            "GPU compute is unavailable in this wasm build".to_string(),
        ))
    }

    /// Request a headless GPU device matching `options`.
    #[cfg(not(target_arch = "wasm32"))]
    pub fn try_new(options: &GpuOptions) -> GpuResult<Self> {
        let _guard = WGPU_LOCK.lock().unwrap_or_else(|error| error.into_inner());
        let instance = instance();
        let (adapter, info) = block_on(select_adapter(&instance, options))?;
        let limits = adapter.limits();
        let required_limits = wgpu::Limits {
            max_texture_dimension_2d: limits.max_texture_dimension_2d.min(16384),
            ..wgpu::Limits::default()
        };
        let (device, queue) = block_on(adapter.request_device(&wgpu::DeviceDescriptor {
            label: Some("osb-gpu"),
            required_limits,
            memory_hints: wgpu::MemoryHints::MemoryUsage,
            ..Default::default()
        }))
        .map_err(|error| GpuError::Device(error.to_string()))?;
        Gpu::from_parts(device, queue, info, options.max_vram_mb)
    }

    /// Build a handle from an existing wgpu device (for embedders sharing one).
    pub fn from_parts(
        device: wgpu::Device,
        queue: wgpu::Queue,
        info: GpuInfo,
        max_vram_mb: Option<u32>,
    ) -> GpuResult<Self> {
        let module = device.create_shader_module(wgpu::ShaderModuleDescriptor {
            label: Some("osb-gpu kernels"),
            source: wgpu::ShaderSource::Wgsl(include_str!("shaders/gpu.wgsl").into()),
        });
        let pipeline = device.create_compute_pipeline(&wgpu::ComputePipelineDescriptor {
            label: Some("osb-gpu kernels"),
            layout: None,
            module: &module,
            entry_point: Some("main"),
            compilation_options: Default::default(),
            cache: None,
        });
        let sprite_shader = device.create_shader_module(wgpu::ShaderModuleDescriptor {
            label: Some("osb-gpu sprites"),
            source: wgpu::ShaderSource::Wgsl(include_str!("shaders/sprite.wgsl").into()),
        });
        let sprite_global_layout =
            device.create_bind_group_layout(&wgpu::BindGroupLayoutDescriptor {
                label: Some("osb-gpu sprite globals"),
                entries: &[wgpu::BindGroupLayoutEntry {
                    binding: 0,
                    visibility: wgpu::ShaderStages::VERTEX,
                    ty: wgpu::BindingType::Buffer {
                        ty: wgpu::BufferBindingType::Uniform,
                        has_dynamic_offset: false,
                        min_binding_size: None,
                    },
                    count: None,
                }],
            });
        let sprite_texture_layout =
            device.create_bind_group_layout(&wgpu::BindGroupLayoutDescriptor {
                label: Some("osb-gpu sprite texture"),
                entries: &[
                    wgpu::BindGroupLayoutEntry {
                        binding: 0,
                        visibility: wgpu::ShaderStages::FRAGMENT,
                        ty: wgpu::BindingType::Texture {
                            sample_type: wgpu::TextureSampleType::Float { filterable: true },
                            view_dimension: wgpu::TextureViewDimension::D2,
                            multisampled: false,
                        },
                        count: None,
                    },
                    wgpu::BindGroupLayoutEntry {
                        binding: 1,
                        visibility: wgpu::ShaderStages::FRAGMENT,
                        ty: wgpu::BindingType::Sampler(wgpu::SamplerBindingType::Filtering),
                        count: None,
                    },
                ],
            });
        let sprite_layout = device.create_pipeline_layout(&wgpu::PipelineLayoutDescriptor {
            label: Some("osb-gpu sprite layout"),
            bind_group_layouts: &[Some(&sprite_global_layout), Some(&sprite_texture_layout)],
            immediate_size: 0,
        });
        let normal_blend = wgpu::BlendState {
            color: wgpu::BlendComponent {
                src_factor: wgpu::BlendFactor::SrcAlpha,
                dst_factor: wgpu::BlendFactor::OneMinusSrcAlpha,
                operation: wgpu::BlendOperation::Add,
            },
            alpha: wgpu::BlendComponent {
                src_factor: wgpu::BlendFactor::One,
                dst_factor: wgpu::BlendFactor::OneMinusSrcAlpha,
                operation: wgpu::BlendOperation::Add,
            },
        };
        let additive_blend = wgpu::BlendState {
            color: wgpu::BlendComponent {
                src_factor: wgpu::BlendFactor::SrcAlpha,
                dst_factor: wgpu::BlendFactor::One,
                operation: wgpu::BlendOperation::Add,
            },
            alpha: wgpu::BlendComponent {
                src_factor: wgpu::BlendFactor::One,
                dst_factor: wgpu::BlendFactor::One,
                operation: wgpu::BlendOperation::Add,
            },
        };
        let sprite_pipeline_normal =
            create_sprite_pipeline(&device, &sprite_shader, &sprite_layout, normal_blend);
        let sprite_pipeline_additive =
            create_sprite_pipeline(&device, &sprite_shader, &sprite_layout, additive_blend);
        Ok(Gpu {
            inner: Arc::new(Inner {
                device,
                queue,
                info,
                pipeline,
                sprite_pipeline_normal,
                sprite_pipeline_additive,
                sprite_global_layout,
                sprite_texture_layout,
                max_vram_mb,
                max_dim: 16384,
            }),
        })
    }

    pub fn info(&self) -> &GpuInfo {
        &self.inner.info
    }

    pub fn device(&self) -> &wgpu::Device {
        &self.inner.device
    }

    pub fn max_vram_bytes(&self) -> Option<u64> {
        self.inner.max_vram_mb.map(|mb| u64::from(mb) * 1024 * 1024)
    }

    /// Renders `sprites` in order into an RGBA8 frame using the GPU render pipeline.
    pub fn render_sprites(
        &self,
        width: u32,
        height: u32,
        resolution: [f32; 2],
        textures: &[SpriteTexture<'_>],
        sprites: &[RenderSprite],
    ) -> GpuResult<Option<Vec<u8>>> {
        if width == 0 || height == 0 {
            return Ok(Some(Vec::new()));
        }
        let max_dim = self
            .inner
            .device
            .limits()
            .max_texture_dimension_2d
            .min(self.inner.max_dim);
        if width > max_dim || height > max_dim {
            return Ok(None);
        }
        if textures.iter().any(|texture| {
            let expected = u64::from(texture.width) * u64::from(texture.height) * 4;
            let malformed =
                texture.width > 0 && texture.height > 0 && texture.pixels.len() as u64 != expected;
            texture.width > max_dim || texture.height > max_dim || malformed
        }) {
            // Returning `None` makes the caller fall back to CPU compositing
            // instead of feeding invalid dimensions/buffers to wgpu.
            return Ok(None);
        }
        if sprites.is_empty() {
            return Ok(Some(vec![0u8; (width as usize) * (height as usize) * 4]));
        }
        self.inner
            .render_sprites(width, height, resolution, textures, sprites)
    }

    pub fn apply(&self, effect: &GpuEffect, image: &GpuImage) -> GpuResult<Option<GpuImage>> {
        if image.width == 0 || image.height == 0 {
            return Ok(Some(image.clone()));
        }
        let (width, height) = (image.width, image.height);
        let max_dim = self
            .inner
            .device
            .limits()
            .max_texture_dimension_2d
            .min(self.inner.max_dim);
        if width > max_dim || height > max_dim {
            return Ok(None);
        }
        if let Some(cap) = self.max_vram_bytes() {
            let frame_bytes = u64::from(width) * u64::from(height) * 4 * 4;
            if frame_bytes > cap {
                return Err(GpuError::TooLarge(format!(
                    "frame needs {frame_bytes} bytes of GPU working textures, over the {cap} byte VRAM cap"
                )));
            }
        }
        if effect.passes.is_empty() {
            return Ok(Some(image.clone()));
        }
        self.inner.run(effect, image)
    }
}

/// Find a hardware adapter matching `options` without creating a device.
pub fn probe(options: &GpuOptions) -> Option<GpuAdapterInfo> {
    let allow = |info: &GpuAdapterInfo| options.allow_software || !info.is_software;
    if let Some(index) = options.adapter_index {
        return adapters()
            .into_iter()
            .find(|info| info.index == index && allow(info));
    }
    if let Some(name) = options
        .adapter_name
        .as_deref()
        .map(str::trim)
        .filter(|name| !name.is_empty())
    {
        let wanted = name.to_ascii_lowercase();
        return adapters()
            .into_iter()
            .find(|info| allow(info) && info.name.to_ascii_lowercase().contains(&wanted));
    }
    adapters().into_iter().find(allow)
}

#[cfg(not(target_arch = "wasm32"))]
static SHARED_DEVICES: LazyLock<Mutex<HashMap<String, Option<Gpu>>>> =
    LazyLock::new(|| Mutex::new(HashMap::new()));
#[cfg(not(target_arch = "wasm32"))]
static DEVICE_INIT_LOCK: LazyLock<Mutex<()>> = LazyLock::new(|| Mutex::new(()));
static WGPU_LOCK: LazyLock<Mutex<()>> = LazyLock::new(|| Mutex::new(()));

#[cfg(not(target_arch = "wasm32"))]
fn device_key(options: &GpuOptions) -> String {
    format!(
        "{}|{:?}|{:?}|{:?}|{}",
        options.adapter_name.as_deref().unwrap_or(""),
        options.adapter_index,
        options.max_vram_mb,
        options.allow_software,
        options.allow_software
    )
}

/// Reuse one headless device per adapter/resource configuration.
#[cfg(target_arch = "wasm32")]
pub fn shared(_options: &GpuOptions) -> Option<Gpu> {
    None
}

/// Reuse one headless device per adapter/resource configuration.
#[cfg(not(target_arch = "wasm32"))]
pub fn shared(options: &GpuOptions) -> Option<Gpu> {
    let key = device_key(options);
    if let Ok(cache) = SHARED_DEVICES.lock() {
        if let Some(device) = cache.get(&key) {
            return device.clone();
        }
    }
    let init = DEVICE_INIT_LOCK
        .lock()
        .unwrap_or_else(|error| error.into_inner());
    if let Ok(cache) = SHARED_DEVICES.lock() {
        if let Some(device) = cache.get(&key) {
            return device.clone();
        }
    }
    let created = Gpu::try_new(options).ok();
    if let Ok(mut cache) = SHARED_DEVICES.lock() {
        cache.insert(key, created.clone());
    }
    drop(init);
    created
}

/// Apply a chain to a decoded RGBA8 image and return the result.
pub fn apply(
    options: &GpuOptions,
    effect: &GpuEffect,
    image: &GpuImage,
) -> GpuResult<Option<GpuImage>> {
    let Some(gpu) = shared(options) else {
        return Ok(None);
    };
    gpu.apply(effect, image)
}

/// Render sprites with the shared GPU device, or `Ok(None)` when no hardware device exists.
pub fn render_sprites(
    options: &GpuOptions,
    width: u32,
    height: u32,
    resolution: [f32; 2],
    textures: &[SpriteTexture<'_>],
    sprites: &[RenderSprite],
) -> GpuResult<Option<Vec<u8>>> {
    let Some(gpu) = shared(options) else {
        return Ok(None);
    };
    gpu.render_sprites(width, height, resolution, textures, sprites)
}

fn create_sprite_pipeline(
    device: &wgpu::Device,
    shader: &wgpu::ShaderModule,
    layout: &wgpu::PipelineLayout,
    blend: wgpu::BlendState,
) -> wgpu::RenderPipeline {
    let attributes = [
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Float32x2,
            offset: 0,
            shader_location: 0,
        },
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Float32x2,
            offset: 8,
            shader_location: 1,
        },
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Float32x2,
            offset: 16,
            shader_location: 2,
        },
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Float32x4,
            offset: 24,
            shader_location: 3,
        },
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Float32,
            offset: 40,
            shader_location: 4,
        },
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Uint32,
            offset: 44,
            shader_location: 5,
        },
        wgpu::VertexAttribute {
            format: wgpu::VertexFormat::Float32x2,
            offset: 48,
            shader_location: 6,
        },
    ];
    let vertex_layout = wgpu::VertexBufferLayout {
        array_stride: std::mem::size_of::<SpriteInstance>() as u64,
        step_mode: wgpu::VertexStepMode::Instance,
        attributes: &attributes,
    };
    device.create_render_pipeline(&wgpu::RenderPipelineDescriptor {
        label: Some("osb-gpu sprite pipeline"),
        layout: Some(layout),
        vertex: wgpu::VertexState {
            module: shader,
            entry_point: Some("vs_main"),
            compilation_options: Default::default(),
            buffers: &[Some(vertex_layout)],
        },
        primitive: wgpu::PrimitiveState {
            topology: wgpu::PrimitiveTopology::TriangleList,
            cull_mode: None,
            ..Default::default()
        },
        depth_stencil: None,
        multisample: wgpu::MultisampleState::default(),
        fragment: Some(wgpu::FragmentState {
            module: shader,
            entry_point: Some("fs_main"),
            compilation_options: Default::default(),
            targets: &[Some(wgpu::ColorTargetState {
                format: wgpu::TextureFormat::Rgba8Unorm,
                blend: Some(blend),
                write_mask: wgpu::ColorWrites::ALL,
            })],
        }),
        multiview_mask: None,
        cache: None,
    })
}

/// Cheap-to-clone handle to a shared GPU device.
#[derive(Clone)]
pub struct Gpu {
    inner: Arc<Inner>,
}

struct Inner {
    device: wgpu::Device,
    queue: wgpu::Queue,
    info: GpuInfo,
    pipeline: wgpu::ComputePipeline,
    sprite_pipeline_normal: wgpu::RenderPipeline,
    sprite_pipeline_additive: wgpu::RenderPipeline,
    sprite_global_layout: wgpu::BindGroupLayout,
    sprite_texture_layout: wgpu::BindGroupLayout,
    max_vram_mb: Option<u32>,
    max_dim: u32,
}

#[repr(C)]
#[derive(Clone, Copy, Pod, Zeroable)]
struct Uniforms {
    ints: [u32; 16],
    floats: [f32; 64],
    /// `[opcode, 0, 0, 0]`; kept separate from `ints` so parameters never shadow it.
    info: [u32; 4],
}

#[repr(C)]
#[derive(Clone, Copy, Pod, Zeroable)]
struct SpriteInstance {
    position: [f32; 2],
    scale: [f32; 2],
    anchor: [f32; 2],
    color: [f32; 4],
    rotation: f32,
    flags: u32,
    tex_size: [f32; 2],
}

#[repr(C)]
#[derive(Clone, Copy, Pod, Zeroable)]
struct RenderGlobals {
    resolution: [f32; 2],
    pad: [f32; 2],
}

impl Inner {
    fn make_texture(&self, width: u32, height: u32) -> wgpu::Texture {
        self.device.create_texture(&wgpu::TextureDescriptor {
            label: Some("osb-gpu image"),
            size: wgpu::Extent3d {
                width,
                height,
                depth_or_array_layers: 1,
            },
            mip_level_count: 1,
            sample_count: 1,
            dimension: wgpu::TextureDimension::D2,
            format: wgpu::TextureFormat::Rgba8Unorm,
            usage: wgpu::TextureUsages::TEXTURE_BINDING
                | wgpu::TextureUsages::STORAGE_BINDING
                | wgpu::TextureUsages::COPY_DST
                | wgpu::TextureUsages::COPY_SRC
                | wgpu::TextureUsages::RENDER_ATTACHMENT,
            view_formats: &[],
        })
    }

    fn run(&self, effect: &GpuEffect, image: &GpuImage) -> GpuResult<Option<GpuImage>> {
        let _run = WGPU_LOCK.lock().unwrap_or_else(|error| error.into_inner());
        let (width, height) = (image.width, image.height);
        let layout = self.pipeline.get_bind_group_layout(0);
        let textures: Vec<wgpu::Texture> =
            (0..2).map(|_| self.make_texture(width, height)).collect();
        self.queue.write_texture(
            wgpu::TexelCopyTextureInfo {
                texture: &textures[0],
                mip_level: 0,
                origin: wgpu::Origin3d::ZERO,
                aspect: wgpu::TextureAspect::All,
            },
            &image.pixels,
            wgpu::TexelCopyBufferLayout {
                offset: 0,
                bytes_per_row: Some(width * 4),
                rows_per_image: Some(height),
            },
            wgpu::Extent3d {
                width,
                height,
                depth_or_array_layers: 1,
            },
        );

        let mut encoder = self
            .device
            .create_command_encoder(&wgpu::CommandEncoderDescriptor {
                label: Some("osb-gpu encoder"),
            });
        for (index, pass) in effect.passes.iter().enumerate() {
            let source = &textures[index % 2];
            let target = &textures[(index + 1) % 2];
            let uniforms = Uniforms {
                ints: pass.ints,
                floats: pass.floats,
                info: [pass.op, 0, 0, 0],
            };
            let uniform_buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
                label: Some("osb-gpu params"),
                size: std::mem::size_of::<Uniforms>() as u64,
                usage: wgpu::BufferUsages::UNIFORM | wgpu::BufferUsages::COPY_DST,
                mapped_at_creation: false,
            });
            self.queue
                .write_buffer(&uniform_buffer, 0, bytemuck::bytes_of(&uniforms));
            let mut table = pass.table.clone();
            if table.is_empty() {
                table.push(0.0);
            }
            let table_buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
                label: Some("osb-gpu table"),
                size: (table.len() * 4) as u64,
                usage: wgpu::BufferUsages::STORAGE | wgpu::BufferUsages::COPY_DST,
                mapped_at_creation: false,
            });
            self.queue
                .write_buffer(&table_buffer, 0, bytemuck::cast_slice(&table));
            let source_view = source.create_view(&Default::default());
            let target_view = target.create_view(&Default::default());
            let bind_group = self.device.create_bind_group(&wgpu::BindGroupDescriptor {
                label: Some("osb-gpu binds"),
                layout: &layout,
                entries: &[
                    wgpu::BindGroupEntry {
                        binding: 0,
                        resource: uniform_buffer.as_entire_binding(),
                    },
                    wgpu::BindGroupEntry {
                        binding: 1,
                        resource: wgpu::BindingResource::TextureView(&source_view),
                    },
                    wgpu::BindGroupEntry {
                        binding: 2,
                        resource: wgpu::BindingResource::TextureView(&target_view),
                    },
                    wgpu::BindGroupEntry {
                        binding: 3,
                        resource: table_buffer.as_entire_binding(),
                    },
                ],
            });
            let mut compute = encoder.begin_compute_pass(&wgpu::ComputePassDescriptor {
                label: Some("osb-gpu pass"),
                timestamp_writes: None,
            });
            compute.set_pipeline(&self.pipeline);
            compute.set_bind_group(0, &bind_group, &[]);
            compute.dispatch_workgroups(width.div_ceil(16), height.div_ceil(16), 1);
        }
        let final_texture = &textures[effect.passes.len() % 2];
        let unpadded = width * 4;
        let align = wgpu::COPY_BYTES_PER_ROW_ALIGNMENT;
        let padded = unpadded.div_ceil(align) * align;
        let buffer_size = u64::from(padded) * u64::from(height);
        let readback = self.device.create_buffer(&wgpu::BufferDescriptor {
            label: Some("osb-gpu readback"),
            size: buffer_size,
            usage: wgpu::BufferUsages::COPY_DST | wgpu::BufferUsages::MAP_READ,
            mapped_at_creation: false,
        });
        encoder.copy_texture_to_buffer(
            wgpu::TexelCopyTextureInfo {
                texture: final_texture,
                mip_level: 0,
                origin: wgpu::Origin3d::ZERO,
                aspect: wgpu::TextureAspect::All,
            },
            wgpu::TexelCopyBufferInfo {
                buffer: &readback,
                layout: wgpu::TexelCopyBufferLayout {
                    offset: 0,
                    bytes_per_row: Some(padded),
                    rows_per_image: Some(height),
                },
            },
            wgpu::Extent3d {
                width,
                height,
                depth_or_array_layers: 1,
            },
        );
        self.queue.submit([encoder.finish()]);
        let slice = readback.slice(..);
        let (sender, receiver) = std::sync::mpsc::channel();
        slice.map_async(wgpu::MapMode::Read, move |result| {
            let _ = sender.send(result);
        });
        let _ = self.device.poll(wgpu::PollType::Wait {
            submission_index: None,
            timeout: Some(std::time::Duration::from_secs(20)),
        });
        receiver
            .recv()
            .map_err(|error| GpuError::Kernel(error.to_string()))?
            .map_err(|error| GpuError::Kernel(error.to_string()))?;
        let mapped = slice
            .get_mapped_range()
            .map_err(|error| GpuError::Kernel(error.to_string()))?;
        let mut pixels = Vec::with_capacity((unpadded * height) as usize);
        for row in 0..height as usize {
            let start = row * padded as usize;
            pixels.extend_from_slice(&mapped[start..start + unpadded as usize]);
        }
        drop(mapped);
        readback.unmap();
        Ok(Some(GpuImage::new(width, height, pixels)))
    }

    fn render_sprites(
        &self,
        width: u32,
        height: u32,
        resolution: [f32; 2],
        textures: &[SpriteTexture<'_>],
        sprites: &[RenderSprite],
    ) -> GpuResult<Option<Vec<u8>>> {
        let _run = WGPU_LOCK.lock().unwrap_or_else(|error| error.into_inner());
        let max_dim = self
            .device
            .limits()
            .max_texture_dimension_2d
            .min(self.max_dim);
        if width > max_dim || height > max_dim {
            return Ok(None);
        }
        let output = self.make_texture(width, height);
        let output_view = output.create_view(&Default::default());
        let globals = RenderGlobals {
            resolution,
            pad: [0.0, 0.0],
        };
        let globals_buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
            label: Some("osb-gpu sprite globals"),
            size: std::mem::size_of::<RenderGlobals>() as u64,
            usage: wgpu::BufferUsages::UNIFORM | wgpu::BufferUsages::COPY_DST,
            mapped_at_creation: false,
        });
        self.queue
            .write_buffer(&globals_buffer, 0, bytemuck::bytes_of(&globals));
        let global_bind = self.device.create_bind_group(&wgpu::BindGroupDescriptor {
            label: Some("osb-gpu sprite globals"),
            layout: &self.sprite_global_layout,
            entries: &[wgpu::BindGroupEntry {
                binding: 0,
                resource: globals_buffer.as_entire_binding(),
            }],
        });
        let sampler = self.device.create_sampler(&wgpu::SamplerDescriptor {
            label: Some("osb-gpu sprite sampler"),
            mag_filter: wgpu::FilterMode::Nearest,
            min_filter: wgpu::FilterMode::Nearest,
            address_mode_u: wgpu::AddressMode::ClampToEdge,
            address_mode_v: wgpu::AddressMode::ClampToEdge,
            ..Default::default()
        });
        let mut texture_bindings = Vec::with_capacity(textures.len());
        for texture in textures {
            if texture.width == 0 || texture.height == 0 {
                texture_bindings.push(None);
                continue;
            }
            let handle = self.device.create_texture(&wgpu::TextureDescriptor {
                label: Some("osb-gpu sprite texture"),
                size: wgpu::Extent3d {
                    width: texture.width,
                    height: texture.height,
                    depth_or_array_layers: 1,
                },
                mip_level_count: 1,
                sample_count: 1,
                dimension: wgpu::TextureDimension::D2,
                format: wgpu::TextureFormat::Rgba8Unorm,
                usage: wgpu::TextureUsages::TEXTURE_BINDING | wgpu::TextureUsages::COPY_DST,
                view_formats: &[],
            });
            self.queue.write_texture(
                wgpu::TexelCopyTextureInfo {
                    texture: &handle,
                    mip_level: 0,
                    origin: wgpu::Origin3d::ZERO,
                    aspect: wgpu::TextureAspect::All,
                },
                texture.pixels,
                wgpu::TexelCopyBufferLayout {
                    offset: 0,
                    bytes_per_row: Some(texture.width * 4),
                    rows_per_image: Some(texture.height),
                },
                wgpu::Extent3d {
                    width: texture.width,
                    height: texture.height,
                    depth_or_array_layers: 1,
                },
            );
            let view = handle.create_view(&Default::default());
            let bind = self.device.create_bind_group(&wgpu::BindGroupDescriptor {
                label: Some("osb-gpu sprite texture"),
                layout: &self.sprite_texture_layout,
                entries: &[
                    wgpu::BindGroupEntry {
                        binding: 0,
                        resource: wgpu::BindingResource::TextureView(&view),
                    },
                    wgpu::BindGroupEntry {
                        binding: 1,
                        resource: wgpu::BindingResource::Sampler(&sampler),
                    },
                ],
            });
            texture_bindings.push(Some((bind, handle)));
        }
        let mut instances = Vec::with_capacity(sprites.len());
        let mut runs: Vec<(usize, bool, u32, u32)> = Vec::new();
        for sprite in sprites {
            let Some(Some((_, texture))) = texture_bindings.get(sprite.texture) else {
                continue;
            };
            let _ = texture;
            if sprite.scale[0] == 0.0 || sprite.scale[1] == 0.0 {
                continue;
            }
            let flags = u32::from(sprite.flip_h) | (u32::from(sprite.flip_v) << 1);
            let instance = SpriteInstance {
                position: sprite.position,
                scale: sprite.scale,
                anchor: sprite.anchor,
                color: sprite.color,
                rotation: sprite.rotation,
                flags,
                tex_size: [
                    textures[sprite.texture].width as f32,
                    textures[sprite.texture].height as f32,
                ],
            };
            let index = instances.len() as u32;
            instances.push(instance);
            if let Some(last) = runs.last_mut() {
                if last.0 == sprite.texture && last.1 == sprite.additive && last.2 + last.3 == index
                {
                    last.3 += 1;
                    continue;
                }
            }
            runs.push((sprite.texture, sprite.additive, index, 1));
        }
        if instances.is_empty() {
            return Ok(Some(vec![0u8; (width as usize) * (height as usize) * 4]));
        }
        let instance_buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
            label: Some("osb-gpu sprite instances"),
            size: (instances.len() * std::mem::size_of::<SpriteInstance>()) as u64,
            usage: wgpu::BufferUsages::VERTEX | wgpu::BufferUsages::COPY_DST,
            mapped_at_creation: false,
        });
        self.queue
            .write_buffer(&instance_buffer, 0, bytemuck::cast_slice(&instances));
        let mut encoder = self
            .device
            .create_command_encoder(&wgpu::CommandEncoderDescriptor {
                label: Some("osb-gpu sprite encoder"),
            });
        {
            let mut pass = encoder.begin_render_pass(&wgpu::RenderPassDescriptor {
                label: Some("osb-gpu sprites"),
                color_attachments: &[Some(wgpu::RenderPassColorAttachment {
                    view: &output_view,
                    depth_slice: None,
                    resolve_target: None,
                    ops: wgpu::Operations {
                        load: wgpu::LoadOp::Clear(wgpu::Color::TRANSPARENT),
                        store: wgpu::StoreOp::Store,
                    },
                })],
                depth_stencil_attachment: None,
                timestamp_writes: None,
                occlusion_query_set: None,
                multiview_mask: None,
            });
            pass.set_vertex_buffer(0, instance_buffer.slice(..));
            pass.set_bind_group(0, &global_bind, &[]);
            for (texture, additive, first, count) in runs {
                let Some(Some((bind, _))) = texture_bindings.get(texture) else {
                    continue;
                };
                pass.set_pipeline(if additive {
                    &self.sprite_pipeline_additive
                } else {
                    &self.sprite_pipeline_normal
                });
                pass.set_bind_group(1, bind, &[]);
                pass.draw(0..6, first..first + count);
            }
        }
        let unpadded = width * 4;
        let align = wgpu::COPY_BYTES_PER_ROW_ALIGNMENT;
        let padded = unpadded.div_ceil(align) * align;
        let buffer_size = u64::from(padded) * u64::from(height);
        let readback = self.device.create_buffer(&wgpu::BufferDescriptor {
            label: Some("osb-gpu sprite readback"),
            size: buffer_size,
            usage: wgpu::BufferUsages::COPY_DST | wgpu::BufferUsages::MAP_READ,
            mapped_at_creation: false,
        });
        encoder.copy_texture_to_buffer(
            wgpu::TexelCopyTextureInfo {
                texture: &output,
                mip_level: 0,
                origin: wgpu::Origin3d::ZERO,
                aspect: wgpu::TextureAspect::All,
            },
            wgpu::TexelCopyBufferInfo {
                buffer: &readback,
                layout: wgpu::TexelCopyBufferLayout {
                    offset: 0,
                    bytes_per_row: Some(padded),
                    rows_per_image: Some(height),
                },
            },
            wgpu::Extent3d {
                width,
                height,
                depth_or_array_layers: 1,
            },
        );
        self.queue.submit([encoder.finish()]);
        let slice = readback.slice(..);
        let (sender, receiver) = std::sync::mpsc::channel();
        slice.map_async(wgpu::MapMode::Read, move |result| {
            let _ = sender.send(result);
        });
        let _ = self.device.poll(wgpu::PollType::Wait {
            submission_index: None,
            timeout: Some(std::time::Duration::from_secs(20)),
        });
        receiver
            .recv()
            .map_err(|error| GpuError::Kernel(error.to_string()))?
            .map_err(|error| GpuError::Kernel(error.to_string()))?;
        let mapped = slice
            .get_mapped_range()
            .map_err(|error| GpuError::Kernel(error.to_string()))?;
        let mut pixels = Vec::with_capacity((unpadded * height) as usize);
        for row in 0..height as usize {
            let start = row * padded as usize;
            pixels.extend_from_slice(&mapped[start..start + unpadded as usize]);
        }
        drop(mapped);
        readback.unmap();
        Ok(Some(pixels))
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn adapter_probe_is_safe_without_hardware() {
        let _ = adapters();
        let _ = probe(&GpuOptions::default());
    }

    #[test]
    fn gpu_sprite_renderer_draws_sprites_when_a_hardware_adapter_exists() {
        let Some(gpu) = Gpu::try_new(&GpuOptions::default()).ok() else {
            return;
        };
        let texture = [255u8, 0, 0, 255];
        let textures = [SpriteTexture::new(1, 1, &texture)];
        let sprite = RenderSprite {
            position: [0.5, 0.5],
            anchor: [0.5, 0.5],
            ..Default::default()
        };
        let frame = gpu
            .render_sprites(2, 2, [2.0, 2.0], &textures, &[sprite.clone()])
            .unwrap()
            .unwrap();
        assert_eq!(&frame[..4], &[255, 0, 0, 255]);
        // Malformed texture buffers decline GPU compositing so the runtime
        // can fall back to CPU instead of panicking inside wgpu.
        let malformed = [SpriteTexture::new(2, 2, &texture)];
        assert!(gpu
            .render_sprites(2, 2, [2.0, 2.0], &malformed, &[sprite])
            .unwrap()
            .is_none());
    }

    #[test]
    fn gpu_kernels_run_when_a_hardware_adapter_exists() {
        let Some(gpu) = Gpu::try_new(&GpuOptions::default()).ok() else {
            return;
        };
        let image = GpuImage::new(2, 2, [255, 0, 0, 255].repeat(4));
        let effect = passes::effect("invert", vec![passes::invert(1.0)]);
        let out = gpu.apply(&effect, &image).unwrap().unwrap();
        assert_eq!(out.pixels[0], 0);
        assert_eq!(out.pixels[1], 255);
        assert_eq!(out.pixels[2], 255);
        let lumetri = passes::effect(
            "lumetri",
            vec![passes::LumetriPass {
                exposure: 2.0,
                saturation: 1.0,
                creative_saturation: 1.0,
                hdr_white: 1.0,
                secondary_saturation: 1.0,
                ..Default::default()
            }
            .into_pass()],
        );
        let graded = gpu.apply(&lumetri, &image).unwrap().unwrap();
        assert_eq!(graded.pixels[0], 255);
        assert_eq!(graded.pixels[1], 0);
        let secondary = passes::effect(
            "lumetri-secondary",
            vec![passes::LumetriPass {
                exposure: 1.0,
                saturation: 1.0,
                creative_saturation: 1.0,
                hdr_white: 1.0,
                hue_enabled: true,
                hue_center: 0.0,
                hue_range: 20.0,
                hue_softness: 10.0,
                saturation_enabled: true,
                saturation_high: 1.0,
                lightness_enabled: true,
                lightness_high: 1.0,
                show_mask: true,
                mask_style: 2,
                secondary_saturation: 1.0,
                ..Default::default()
            }
            .into_pass()],
        );
        let masked = gpu.apply(&secondary, &image).unwrap().unwrap();
        assert_eq!(masked.pixels[0], 255);
        assert_eq!(masked.pixels[2], 255);
    }
}
