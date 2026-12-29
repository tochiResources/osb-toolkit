//! Streams built `.aep` documents to disk through a temporary file.

use std::io::Write;

/// Bytes buffered before each append to the temporary file.
const FLUSH_BYTES: usize = 8 << 20;

/// The temporary file a write to `path` streams into before it is renamed.
/// The name is fixed per target, so a write interrupted by a killed process
/// is replaced (and its leftover removed) by the next write to that target.
pub(super) fn partial_path(path: &str) -> String {
    format!("{path}.partial")
}

/// A [`Write`] that streams into `path` through `osb_core::io` (the native
/// filesystem or the installed host), appending every [`FLUSH_BYTES`].
/// Dropped without [`TempFile::commit`], it deletes the file.
pub(super) struct TempFile {
    path: String,
    buffer: Vec<u8>,
    started: bool,
    committed: bool,
    /// Bytes flushed so far and the expected total, reported as `write`
    /// progress after every flush.
    written: u64,
    total: Option<u64>,
}

impl TempFile {
    pub(super) fn create(path: String, total: Option<u64>) -> Result<TempFile, String> {
        if osb_core::io::exists(&path) {
            osb_core::io::remove_file(&path).map_err(|error| error.to_string())?;
        }
        Ok(TempFile {
            path,
            buffer: Vec::with_capacity(FLUSH_BYTES),
            started: false,
            committed: false,
            written: 0,
            total,
        })
    }

    fn flush_buffer(&mut self) -> std::io::Result<()> {
        if self.started && self.buffer.is_empty() {
            return Ok(());
        }
        let result = if self.started {
            osb_core::io::append(&self.path, &self.buffer)
        } else {
            osb_core::io::write(&self.path, &self.buffer).map(|_| ())
        };
        result.map_err(std::io::Error::from)?;
        self.started = true;
        self.written += self.buffer.len() as u64;
        self.buffer.clear();
        if let Some(total) = self.total.filter(|total| *total > 0) {
            osb_core::progress::report("write", self.written as f64, Some(total as f64));
        }
        Ok(())
    }

    /// Flush the rest and rename the file onto `target` (replacing it).
    pub(super) fn commit(mut self, target: &str) -> Result<(), String> {
        self.flush_buffer().map_err(|error| error.to_string())?;
        osb_core::io::rename(&self.path, target).map_err(|error| error.to_string())?;
        self.committed = true;
        Ok(())
    }
}

impl Write for TempFile {
    fn write(&mut self, bytes: &[u8]) -> std::io::Result<usize> {
        if self.buffer.len() + bytes.len() > FLUSH_BYTES && !self.buffer.is_empty() {
            self.flush_buffer()?;
        }
        if bytes.len() >= FLUSH_BYTES {
            // Large blocks go straight through instead of being copied.
            let pending = std::mem::replace(&mut self.buffer, bytes.to_vec());
            self.flush_buffer()?;
            self.buffer = pending;
        } else {
            self.buffer.extend_from_slice(bytes);
        }
        Ok(bytes.len())
    }

    fn flush(&mut self) -> std::io::Result<()> {
        Ok(())
    }
}

impl Drop for TempFile {
    fn drop(&mut self) {
        if !self.committed && osb_core::io::exists(&self.path) {
            let _ = osb_core::io::remove_file(&self.path);
        }
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn streams_appends_and_renames_or_cleans_up() {
        let dir = std::env::temp_dir().join(format!("osb-aep-write-{}", std::process::id()));
        std::fs::create_dir_all(&dir).unwrap();
        let target = dir.join("out.aep").to_string_lossy().into_owned();
        let partial = partial_path(&target);

        let payload: Vec<u8> = (0..FLUSH_BYTES * 2 + 17).map(|i| i as u8).collect();
        let mut file = TempFile::create(partial.clone(), None).unwrap();
        file.write_all(&payload[..10]).unwrap();
        file.write_all(&payload[10..FLUSH_BYTES + 5]).unwrap();
        file.write_all(&payload[FLUSH_BYTES + 5..]).unwrap();
        file.commit(&target).unwrap();
        assert_eq!(std::fs::read(&target).unwrap(), payload);
        assert!(!std::path::Path::new(&partial).exists());

        // Dropped before commit (an error or cancellation): the file is gone
        // and the previous output is untouched.
        let mut file = TempFile::create(partial.clone(), None).unwrap();
        file.write_all(&payload).unwrap();
        drop(file);
        assert!(!std::path::Path::new(&partial).exists());
        assert_eq!(std::fs::read(&target).unwrap().len(), payload.len());
        std::fs::remove_dir_all(&dir).unwrap();
    }
}
