//! Loss reports for document conversion and writes.

use std::collections::BTreeMap;
use std::fmt;

/// One thing that cannot be represented in the target format.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct AeLoss {
    /// A stable short category (for example `pad-byte` or `opaque-list`).
    pub category: String,
    /// A human-readable detail naming the chunk or value.
    pub detail: String,
}

/// What a conversion or write changed, dropped or could not represent, plus
/// standing limitations of the writer.
#[derive(Debug, Clone, PartialEq, Eq, Default)]
pub struct AeReport {
    /// Every loss found, in discovery order.
    pub losses: Vec<AeLoss>,
    /// Standing limitations of the writer (not losses of this document).
    pub limitations: Vec<String>,
}

impl AeReport {
    /// An empty report.
    pub fn new() -> Self {
        AeReport::default()
    }

    /// Add a loss.
    pub fn loss(&mut self, category: &str, detail: impl Into<String>) {
        self.losses.push(AeLoss {
            category: category.to_string(),
            detail: detail.into(),
        });
    }

    /// Whether no data would be lost.
    pub fn is_lossless(&self) -> bool {
        self.losses.is_empty()
    }

    /// The number of losses.
    pub fn total(&self) -> usize {
        self.losses.len()
    }

    /// Loss counts by category.
    pub fn categories(&self) -> BTreeMap<String, usize> {
        let mut counts = BTreeMap::new();
        for loss in &self.losses {
            *counts.entry(loss.category.clone()).or_insert(0) += 1;
        }
        counts
    }

    /// Add the standing limitations of the document writer.
    pub fn with_document_limitations(mut self) -> Self {
        self.limitations = document_limitations();
        self
    }
}

impl fmt::Display for AeReport {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        if self.is_lossless() {
            return write!(formatter, "the document is lossless in this format");
        }
        write!(
            formatter,
            "the document has {} loss(es); enable allowLosses to write anyway",
            self.total()
        )?;
        let counts = self
            .categories()
            .into_iter()
            .map(|(category, count)| format!("{category}: {count}"))
            .collect::<Vec<_>>()
            .join(", ");
        write!(formatter, " ({counts})")
    }
}

/// Standing limitations of [`crate::AeDocument`]'s writers.
pub fn document_limitations() -> Vec<String> {
    vec![
        "Writers serialize the chunk tree as given; use `DocumentBuilder` to populate new-project settings, effect definitions, layer styles, ICC profiles and default tables.".into(),
        "`.aepx` XML stores odd-body pad bytes as an implicit zero; non-zero pad bytes are reported losses.".into(),
        "`.aepx` XML maps `LIST btdk` to `<btdk bdata>`; opaque lists of other types are reported losses.".into(),
        "Non-canonical `alas` alias JSON is written as `<alas bdata>` and reported as a mapping loss; it still round-trips through this crate's reader.".into(),
    ]
}
