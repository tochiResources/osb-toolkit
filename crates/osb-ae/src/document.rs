//! Owned After Effects document: lossless chunk tree, typed view and writers.
//!
//! [`AeDocument`] preserves a project tree without dropping chunks that the
//! typed view does not interpret. It reads `.aep` and `.aepx` into the same
//! owned tree, writes the binary container byte for byte, and serialises the
//! inverse `.aepx` XML mapping with a strict [`AeReport`] of anything XML
//! cannot represent. Writers refuse lossy output unless `allow_losses` is set.

use crate::error::{AeError, AeResult};
use crate::report::AeReport;
use crate::tree::{self, AepFile, Chunk, Limits};

/// An owned After Effects project document.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct AeDocument {
    file: AepFile,
}

impl AeDocument {
    /// An empty document (no top-level chunks, no trailer).
    pub fn new() -> Self {
        AeDocument {
            file: AepFile {
                chunks: Vec::new(),
                trailer: Vec::new(),
            },
        }
    }

    /// Parse a binary `.aep` container.
    pub fn parse_aep(bytes: &[u8]) -> AeResult<Self> {
        Self::parse_aep_with_limits(bytes, Limits::default())
    }

    /// Parse a binary `.aep` container with explicit limits.
    pub fn parse_aep_with_limits(bytes: &[u8], limits: Limits) -> AeResult<Self> {
        tree::parse_with_limits(bytes, limits).map(Self::from_file)
    }

    /// Parse an XML `.aepx` document from bytes.
    pub fn parse_aepx(bytes: &[u8]) -> AeResult<Self> {
        Self::parse_aepx_with_limits(bytes, Limits::default())
    }

    /// Parse an XML `.aepx` document from text.
    pub fn parse_aepx_text(text: &str) -> AeResult<Self> {
        Self::parse_aepx(text.as_bytes())
    }

    /// Parse an XML `.aepx` document with explicit limits.
    pub fn parse_aepx_with_limits(bytes: &[u8], limits: Limits) -> AeResult<Self> {
        crate::aepx::parse_with_limits(bytes, limits).map(Self::from_file)
    }

    /// Wrap an owned chunk tree.
    pub fn from_file(file: AepFile) -> Self {
        AeDocument { file }
    }

    /// Build a document from top-level chunks and a trailer.
    pub fn from_chunks(chunks: Vec<Chunk>, trailer: Vec<u8>) -> Self {
        AeDocument {
            file: AepFile { chunks, trailer },
        }
    }

    /// The owned chunk tree.
    pub fn file(&self) -> &AepFile {
        &self.file
    }

    /// Mutable access to the owned chunk tree.
    pub fn file_mut(&mut self) -> &mut AepFile {
        &mut self.file
    }

    /// Consume the document and return its chunk tree.
    pub fn into_file(self) -> AepFile {
        self.file
    }

    /// The top-level chunks.
    pub fn chunks(&self) -> &[Chunk] {
        &self.file.chunks
    }

    /// Mutable top-level chunks.
    pub fn chunks_mut(&mut self) -> &mut Vec<Chunk> {
        &mut self.file.chunks
    }

    /// The trailer bytes after the RIFX container.
    pub fn trailer(&self) -> &[u8] {
        &self.file.trailer
    }

    /// The XMP packet in the trailer, when present.
    pub fn xmp(&self) -> Option<&[u8]> {
        self.file.xmp()
    }

    /// A typed read-only view over this document, when it has a root folder.
    pub fn view(&self) -> Option<crate::typed::Project<'_, '_>> {
        crate::typed::Project::new(&self.file)
    }

    /// The project settings view.
    pub fn settings(&self) -> crate::typed::ProjectSettings {
        crate::typed::ProjectSettings::read(&self.file)
    }

    /// Serialise the owned tree as a binary `.aep` container.
    pub fn write_aep(&self) -> AeResult<Vec<u8>> {
        tree::write(&self.file)
    }

    /// Serialise the owned tree as binary with an empty loss report plus the
    /// standing document limitations.
    pub fn write_aep_with_report(&self) -> AeResult<(Vec<u8>, AeReport)> {
        let bytes = tree::write(&self.file)?;
        Ok((bytes, AeReport::new().with_document_limitations()))
    }

    /// The byte length of the binary `.aep` container this document writes.
    pub fn encoded_len(&self) -> AeResult<u64> {
        tree::encoded_len(&self.file)
    }

    /// Stream the owned tree as a binary `.aep` container into `writer`
    /// without holding the encoded file in memory. Returns the byte count
    /// and the same report as [`AeDocument::write_aep_with_report`].
    pub fn write_aep_to(&self, writer: &mut impl std::io::Write) -> AeResult<(u64, AeReport)> {
        let written = tree::write_to(&self.file, writer)?;
        Ok((written, AeReport::new().with_document_limitations()))
    }

    /// Serialise the inverse `.aepx` XML mapping without enforcing strictness.
    pub fn write_aepx_with_report(&self) -> AeResult<(Vec<u8>, AeReport)> {
        let (bytes, report) = crate::aepx_write::write(&self.file)?;
        Ok((bytes, report.with_document_limitations()))
    }

    /// Inspect what an `.aepx` write would lose, without returning the bytes.
    pub fn aepx_report(&self) -> AeResult<AeReport> {
        self.write_aepx_with_report().map(|(_, report)| report)
    }

    /// Serialise the inverse `.aepx` XML mapping. Refuses to write when the
    /// mapping has losses unless `allow_losses` is true.
    pub fn write_aepx(&self, allow_losses: bool) -> AeResult<Vec<u8>> {
        let (bytes, report) = self.write_aepx_with_report()?;
        if !report.is_lossless() && !allow_losses {
            return Err(AeError::Lossy(report));
        }
        Ok(bytes)
    }
}

impl Default for AeDocument {
    fn default() -> Self {
        Self::new()
    }
}

#[cfg(test)]
#[path = "document_tests.rs"]
mod tests;
