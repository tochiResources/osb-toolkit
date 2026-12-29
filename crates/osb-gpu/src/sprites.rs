//! The GPU sprite compositor: draws a frame's sprites with the render pipeline
//! and reads the frame back as RGBA8.
//!
//! A video export renders thousands of frames from one texture set, so the
//! per-frame GPU objects (output target, readback and instance buffers, sampler,
//! globals) and the uploaded sprite textures are kept in a [`FrameCache`] and
//! reused while their size, resolution or texture store stays the same.

use std::collections::HashMap;

use crate::{
    GpuError, GpuResult, Inner, RenderGlobals, RenderSprite, SpriteInstance, SpriteTexture,
    WGPU_LOCK,
};

/// Uploaded textures above this many bytes are dropped before more are cached
/// (when the device reports no VRAM budget of its own).
const DEFAULT_TEXTURE_BUDGET: u64 = 1024 * 1024 * 1024;

/// GPU objects reused across [`Inner::render_sprites`] calls.
#[derive(Default)]
pub(crate) struct FrameCache {
    sampler: Option<wgpu::Sampler>,
    smooth_sampler: Option<wgpu::Sampler>,
    globals: Option<([f32; 2], wgpu::Buffer, wgpu::BindGroup)>,
    output: Option<((u32, u32), wgpu::Texture, wgpu::TextureView)>,
    readback: Option<(u64, wgpu::Buffer)>,
    instances: Option<(u64, wgpu::Buffer)>,
    /// The texture store the cached uploads belong to.
    store: u64,
    textures: HashMap<String, CachedTexture>,
    texture_bytes: u64,
}

struct CachedTexture {
    size: (u32, u32),
    smooth: bool,
    bind: wgpu::BindGroup,
    _texture: wgpu::Texture,
}

impl FrameCache {
    fn sampler(&mut self, device: &wgpu::Device, smooth: bool) -> wgpu::Sampler {
        let slot = if smooth {
            &mut self.smooth_sampler
        } else {
            &mut self.sampler
        };
        slot.get_or_insert_with(|| {
            device.create_sampler(&wgpu::SamplerDescriptor {
                label: Some(if smooth {
                    "osb-gpu smooth sprite sampler"
                } else {
                    "osb-gpu sprite sampler"
                }),
                mag_filter: if smooth {
                    wgpu::FilterMode::Linear
                } else {
                    wgpu::FilterMode::Nearest
                },
                min_filter: if smooth {
                    wgpu::FilterMode::Linear
                } else {
                    wgpu::FilterMode::Nearest
                },
                address_mode_u: wgpu::AddressMode::ClampToEdge,
                address_mode_v: wgpu::AddressMode::ClampToEdge,
                ..Default::default()
            })
        })
        .clone()
    }
}

impl Inner {
    pub(crate) fn render_sprites(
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
        let mut cache = self
            .frame_cache
            .lock()
            .unwrap_or_else(|error| error.into_inner());
        let cache = &mut *cache;

        // Bind every texture this frame uses: cached uploads when the caller
        // names its store, a one-frame upload otherwise.
        let mut frame_bindings: Vec<Option<wgpu::BindGroup>> = Vec::with_capacity(textures.len());
        for texture in textures {
            if texture.width == 0 || texture.height == 0 {
                frame_bindings.push(None);
                continue;
            }
            let sampler = cache.sampler(&self.device, texture.smooth);
            let Some((store, name)) = texture.cache else {
                frame_bindings.push(Some(self.upload_texture(texture, &sampler).0));
                continue;
            };
            if cache.store != store {
                cache.store = store;
                cache.textures.clear();
                cache.texture_bytes = 0;
            }
            let size = (texture.width, texture.height);
            if let Some(cached) = cache
                .textures
                .get(name)
                .filter(|cached| cached.size == size && cached.smooth == texture.smooth)
            {
                frame_bindings.push(Some(cached.bind.clone()));
                continue;
            }
            let bytes = texture.pixels.len() as u64;
            let budget = self
                .max_vram_mb
                .map_or(DEFAULT_TEXTURE_BUDGET, |mb| u64::from(mb) * 1024 * 1024 / 2);
            if cache.texture_bytes + bytes > budget {
                cache.textures.clear();
                cache.texture_bytes = 0;
            }
            let (bind, handle) = self.upload_texture(texture, &sampler);
            cache.texture_bytes += bytes;
            cache.textures.insert(
                name.to_string(),
                CachedTexture {
                    size,
                    smooth: texture.smooth,
                    bind: bind.clone(),
                    _texture: handle,
                },
            );
            frame_bindings.push(Some(bind));
        }

        let mut instances = Vec::with_capacity(sprites.len());
        let mut runs: Vec<(usize, bool, u32, u32)> = Vec::new();
        for sprite in sprites {
            if !matches!(frame_bindings.get(sprite.texture), Some(Some(_))) {
                continue;
            }
            if sprite.scale[0] == 0.0 || sprite.scale[1] == 0.0 {
                continue;
            }
            let flags = u32::from(sprite.flip_h) | (u32::from(sprite.flip_v) << 1);
            let index = instances.len() as u32;
            instances.push(SpriteInstance {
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
            });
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

        if cache
            .globals
            .as_ref()
            .is_none_or(|(cached, ..)| *cached != resolution)
        {
            let buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
                label: Some("osb-gpu sprite globals"),
                size: std::mem::size_of::<RenderGlobals>() as u64,
                usage: wgpu::BufferUsages::UNIFORM | wgpu::BufferUsages::COPY_DST,
                mapped_at_creation: false,
            });
            let globals = RenderGlobals {
                resolution,
                pad: [0.0, 0.0],
            };
            self.queue
                .write_buffer(&buffer, 0, bytemuck::bytes_of(&globals));
            let bind = self.device.create_bind_group(&wgpu::BindGroupDescriptor {
                label: Some("osb-gpu sprite globals"),
                layout: &self.sprite_global_layout,
                entries: &[wgpu::BindGroupEntry {
                    binding: 0,
                    resource: buffer.as_entire_binding(),
                }],
            });
            cache.globals = Some((resolution, buffer, bind));
        }

        if cache
            .output
            .as_ref()
            .is_none_or(|(size, ..)| *size != (width, height))
        {
            let texture = self.make_texture(width, height);
            let view = texture.create_view(&Default::default());
            cache.output = Some(((width, height), texture, view));
        }

        let instance_bytes = (instances.len() * std::mem::size_of::<SpriteInstance>()) as u64;
        if cache
            .instances
            .as_ref()
            .is_none_or(|(capacity, _)| *capacity < instance_bytes)
        {
            // Grow geometrically so a storyboard's busiest frames settle quickly.
            let capacity = instance_bytes.next_power_of_two();
            let buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
                label: Some("osb-gpu sprite instances"),
                size: capacity,
                usage: wgpu::BufferUsages::VERTEX | wgpu::BufferUsages::COPY_DST,
                mapped_at_creation: false,
            });
            cache.instances = Some((capacity, buffer));
        }

        let unpadded = width * 4;
        let align = wgpu::COPY_BYTES_PER_ROW_ALIGNMENT;
        let padded = unpadded.div_ceil(align) * align;
        let buffer_size = u64::from(padded) * u64::from(height);
        if cache
            .readback
            .as_ref()
            .is_none_or(|(size, _)| *size != buffer_size)
        {
            let buffer = self.device.create_buffer(&wgpu::BufferDescriptor {
                label: Some("osb-gpu sprite readback"),
                size: buffer_size,
                usage: wgpu::BufferUsages::COPY_DST | wgpu::BufferUsages::MAP_READ,
                mapped_at_creation: false,
            });
            cache.readback = Some((buffer_size, buffer));
        }

        let (_, _, global_bind) = cache.globals.as_ref().expect("sprite globals");
        let (_, output, output_view) = cache.output.as_ref().expect("sprite output");
        let (_, readback) = cache.readback.as_ref().expect("sprite readback");
        let (_, instance_buffer) = cache.instances.as_ref().expect("sprite instances");
        self.queue
            .write_buffer(instance_buffer, 0, bytemuck::cast_slice(&instances));

        let mut encoder = self
            .device
            .create_command_encoder(&wgpu::CommandEncoderDescriptor {
                label: Some("osb-gpu sprite encoder"),
            });
        {
            let mut pass = encoder.begin_render_pass(&wgpu::RenderPassDescriptor {
                label: Some("osb-gpu sprites"),
                color_attachments: &[Some(wgpu::RenderPassColorAttachment {
                    view: output_view,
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
            pass.set_vertex_buffer(0, instance_buffer.slice(..instance_bytes));
            pass.set_bind_group(0, global_bind, &[]);
            for (texture, additive, first, count) in runs {
                let Some(Some(bind)) = frame_bindings.get(texture) else {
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
        encoder.copy_texture_to_buffer(
            wgpu::TexelCopyTextureInfo {
                texture: output,
                mip_level: 0,
                origin: wgpu::Origin3d::ZERO,
                aspect: wgpu::TextureAspect::All,
            },
            wgpu::TexelCopyBufferInfo {
                buffer: readback,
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
        if padded == unpadded {
            pixels.extend_from_slice(&mapped[..(unpadded * height) as usize]);
        } else {
            for row in 0..height as usize {
                let start = row * padded as usize;
                pixels.extend_from_slice(&mapped[start..start + unpadded as usize]);
            }
        }
        drop(mapped);
        readback.unmap();
        Ok(Some(pixels))
    }

    /// Uploads one sprite texture and binds it with `sampler`.
    fn upload_texture(
        &self,
        texture: &SpriteTexture<'_>,
        sampler: &wgpu::Sampler,
    ) -> (wgpu::BindGroup, wgpu::Texture) {
        let size = wgpu::Extent3d {
            width: texture.width,
            height: texture.height,
            depth_or_array_layers: 1,
        };
        let handle = self.device.create_texture(&wgpu::TextureDescriptor {
            label: Some("osb-gpu sprite texture"),
            size,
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
            size,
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
                    resource: wgpu::BindingResource::Sampler(sampler),
                },
            ],
        });
        (bind, handle)
    }
}
