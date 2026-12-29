//! Shared processing backend, resource and cache options.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// Which processing backend to prefer.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum ProcessingBackend {
    /// Use the GPU for supported effects when a hardware graphics card is
    /// detected, and the CPU otherwise (the default).
    #[default]
    Auto,
    /// Use only the CPU. GPU-only effects are skipped and reported.
    Cpu,
    /// Use only the GPU.
    Gpu,
}

fn default_true() -> bool {
    true
}

/// The resource fields common to AE baking and generator options.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct ProcessingSettings {
    /// Backend preference (`auto`, `cpu` or `gpu`).
    pub backend: ProcessingBackend,
    /// Enable GPU hardware acceleration where available (default true). When
    /// false, processing uses the CPU and GPU-only effects are reported as
    /// skipped.
    #[serde(default = "default_true")]
    pub hardware_acceleration: bool,
    /// Maximum CPU worker threads (clamped to the detected core count).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_cpu_cores: Option<u32>,
    /// Explicit logical core/worker slot indices to use (`[]` = all detected).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cpu_cores: Vec<u32>,
    /// Maximum GPU VRAM budget in MiB for working textures.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_gpu_vram_mb: Option<u32>,
    /// Explicit GPU adapter index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gpu_index: Option<u32>,
    /// Preferred GPU adapter name substring.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub gpu_adapter: Option<String>,
    /// Maximum number of GPU frames allowed in flight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_gpu_frames: Option<u32>,
    /// Maximum CPU memory budget in MiB (advisory; used for cache/worker caps).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_memory_mb: Option<u32>,
    /// Store generated textures/frames on disk instead of only in memory.
    pub disk_cache: bool,
    /// Cache folder paths. All are created when missing and searched on read;
    /// writes go to the first folder.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cache_directories: Vec<String>,
}

impl Default for ProcessingSettings {
    fn default() -> Self {
        ProcessingSettings {
            backend: ProcessingBackend::Auto,
            hardware_acceleration: true,
            max_cpu_cores: None,
            cpu_cores: Vec::new(),
            max_gpu_vram_mb: None,
            gpu_index: None,
            gpu_adapter: None,
            max_gpu_frames: None,
            max_memory_mb: None,
            disk_cache: false,
            cache_directories: Vec::new(),
        }
    }
}

impl ProcessingSettings {
    pub fn gpu_options(&self) -> osb_gpu::GpuOptions {
        // Auto mode only picks hardware adapters. Software adapters listed by
        // `Media.gpuAdapters` become selectable when the caller explicitly
        // names one with `gpuIndex` or `gpuAdapter`.
        let explicit_selection = self.gpu_index.is_some()
            || self
                .gpu_adapter
                .as_deref()
                .is_some_and(|name| !name.trim().is_empty());
        osb_gpu::GpuOptions {
            adapter_name: self.gpu_adapter.clone(),
            adapter_index: self.gpu_index,
            max_vram_mb: self.max_gpu_vram_mb,
            allow_software: explicit_selection,
        }
    }
}

/// Enumerate the GPU adapters visible to the toolkit, including software adapters.
pub fn gpu_adapters() -> Vec<osb_gpu::GpuAdapterInfo> {
    osb_gpu::adapters()
}

/// The resolved backend and worker budgets for one operation.
#[derive(Debug, Clone, PartialEq)]
pub struct ResolvedProcessing {
    pub requested: ProcessingBackend,
    pub hardware_acceleration: bool,
    pub use_gpu: bool,
    pub use_cpu: bool,
    pub cpu_workers: u32,
    pub gpu_frames_in_flight: u32,
    pub gpu_available: bool,
    pub cpu_available: bool,
    pub gpu_info: Option<String>,
    pub gpu_error: Option<String>,
    pub notes: Vec<String>,
}

impl ResolvedProcessing {
    pub fn resolve(settings: &ProcessingSettings) -> Self {
        let detected_cpus = std::thread::available_parallelism()
            .map(|value| value.get() as u32)
            .unwrap_or(0);
        let cpu_available = detected_cpus > 0;
        let mut workers = if settings.cpu_cores.is_empty() {
            detected_cpus
        } else {
            let mut unique = settings.cpu_cores.clone();
            unique.sort_unstable();
            unique.dedup();
            u32::try_from(unique.len())
                .unwrap_or(u32::MAX)
                .min(detected_cpus.max(1))
        };
        if let Some(max) = settings.max_cpu_cores.filter(|max| *max > 0) {
            workers = workers.min(max);
        }
        if !cpu_available {
            workers = 0;
        }
        let mut notes = Vec::new();
        if !cpu_available {
            notes.push("no CPU cores were detected".to_string());
        }
        let gpu_options = settings.gpu_options();
        let hardware_acceleration = settings.hardware_acceleration;
        if !hardware_acceleration {
            notes.push("hardware acceleration is disabled".to_string());
        }
        let probe = if settings.backend == ProcessingBackend::Cpu || !hardware_acceleration {
            None
        } else {
            osb_gpu::probe(&gpu_options)
        };
        let gpu_available = probe.is_some();
        let gpu_info = probe.as_ref().map(osb_gpu::GpuAdapterInfo::display);
        let gpu_error = if !hardware_acceleration {
            (settings.backend == ProcessingBackend::Gpu)
                .then(|| "hardware acceleration is disabled".to_string())
        } else if settings.backend != ProcessingBackend::Cpu && probe.is_none() {
            Some("no hardware GPU adapter was detected".to_string())
        } else {
            None
        };
        let (use_gpu, use_cpu) = if !hardware_acceleration {
            (false, cpu_available)
        } else {
            match settings.backend {
                ProcessingBackend::Auto => (gpu_available, cpu_available),
                ProcessingBackend::Cpu => (false, cpu_available),
                ProcessingBackend::Gpu => (gpu_available, false),
            }
        };
        if !hardware_acceleration && settings.backend == ProcessingBackend::Gpu {
            notes.push(
                "GPU processing was requested but hardware acceleration is disabled; using the CPU"
                    .to_string(),
            );
        } else if settings.backend == ProcessingBackend::Gpu && !gpu_available {
            notes.push("GPU processing was requested but no hardware GPU is available".to_string());
        }
        if settings.backend == ProcessingBackend::Cpu && !cpu_available {
            notes.push("CPU processing was requested but no CPU was detected".to_string());
        }
        if !use_gpu && !use_cpu {
            notes.push("no processing backend is available for this operation".to_string());
        }
        let gpu_frames_in_flight = settings
            .max_gpu_frames
            .filter(|frames| *frames > 0)
            .unwrap_or(1)
            .min(64);
        ResolvedProcessing {
            requested: settings.backend,
            hardware_acceleration,
            use_gpu,
            use_cpu,
            cpu_workers: workers,
            gpu_frames_in_flight,
            gpu_available,
            cpu_available,
            gpu_info,
            gpu_error,
            notes,
        }
    }

    pub fn gpu_only_skip_reason(&self) -> String {
        if !self.hardware_acceleration {
            return "GPU-only effect skipped because hardware acceleration is disabled".to_string();
        }
        match self.requested {
            ProcessingBackend::Cpu => "GPU-only effect skipped in CPU mode".to_string(),
            ProcessingBackend::Gpu => {
                "GPU-only effect skipped because no hardware GPU is available".to_string()
            }
            ProcessingBackend::Auto => {
                "GPU-only effect skipped because no hardware GPU was detected".to_string()
            }
        }
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn resolves_backends_and_resource_caps() {
        let cpu = ResolvedProcessing::resolve(&ProcessingSettings {
            backend: ProcessingBackend::Cpu,
            max_cpu_cores: Some(2),
            ..Default::default()
        });
        assert!(!cpu.use_gpu);
        assert_eq!(cpu.use_cpu, cpu.cpu_available);
        assert!(cpu.cpu_workers <= 2);
        assert!(cpu.notes.iter().all(|note| !note.contains("no CPU")));

        let bogus_gpu = ResolvedProcessing::resolve(&ProcessingSettings {
            backend: ProcessingBackend::Gpu,
            gpu_index: Some(u32::MAX),
            ..Default::default()
        });
        assert!(!bogus_gpu.use_gpu);
        assert!(!bogus_gpu.use_cpu);
        assert!(bogus_gpu.gpu_error.is_some());

        let cpu_fallback = ResolvedProcessing::resolve(&ProcessingSettings {
            backend: ProcessingBackend::Cpu,
            ..Default::default()
        });
        assert!(cpu_fallback.gpu_only_skip_reason().contains("CPU mode"));

        let no_hardware = ResolvedProcessing::resolve(&ProcessingSettings {
            backend: ProcessingBackend::Auto,
            hardware_acceleration: false,
            ..Default::default()
        });
        assert!(!no_hardware.use_gpu);
        assert_eq!(no_hardware.use_cpu, no_hardware.cpu_available);
        assert!(!no_hardware.hardware_acceleration);
        assert!(no_hardware
            .notes
            .iter()
            .any(|note| note.contains("hardware acceleration is disabled")));
        assert!(no_hardware
            .gpu_only_skip_reason()
            .contains("hardware acceleration"));

        let auto_options = ProcessingSettings::default().gpu_options();
        assert!(!auto_options.allow_software);
        let explicit = ProcessingSettings {
            gpu_index: Some(0),
            ..Default::default()
        }
        .gpu_options();
        assert!(explicit.allow_software);
        let named = ProcessingSettings {
            gpu_adapter: Some("llvmpipe".to_string()),
            ..Default::default()
        }
        .gpu_options();
        assert!(named.allow_software);
        let blank = ProcessingSettings {
            gpu_adapter: Some("   ".to_string()),
            ..Default::default()
        }
        .gpu_options();
        assert!(!blank.allow_software);
    }

    #[test]
    fn disk_cache_creates_directories_and_reuses_bytes() {
        let root = osb_core::io::temp_dir_guard("osbtk-cache-test").unwrap();
        let directory = root.join("nested/cache");
        let dirs = vec![directory.to_string_lossy().to_string()];
        let mut cache = crate::cache::CacheStore::new(true, &dirs).unwrap();
        assert!(directory.exists());
        assert!(cache.load("a.png").is_none());
        cache.store("a.png", b"hello").unwrap();
        assert_eq!(cache.load("a.png").as_deref(), Some(&b"hello"[..]));
        assert_eq!(cache.writes(), 1);
        assert!(cache.hits() >= 1);
        let mut reopened = crate::cache::CacheStore::new(false, &dirs).unwrap();
        assert_eq!(reopened.load("a.png").as_deref(), Some(&b"hello"[..]));
    }
}
