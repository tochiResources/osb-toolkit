//! Cooperative progress reporting for long-running export/import operations.
//!
//! Operations report typed [`ProgressEvent`]s through the thread-local sink
//! installed by [`with_progress`]. Native, WASM and Node-API hosts install a
//! sink that forwards each event to the caller's JavaScript/Rust callback.
//! Without a sink the calls are a cheap no-op.

use std::cell::RefCell;

use serde::{Deserialize, Serialize};

/// One progress notification emitted while an operation runs.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ProgressEvent {
    /// The bridge operation id (for example `Media.exportStoryboardVideo`).
    pub operation: String,
    /// The current stage (`start`, `parse`, `render`, `encode`, `write`, `complete`, ...).
    pub phase: String,
    /// Completed units in this phase (frames, items, lines, ...).
    pub current: f64,
    /// Total units when known.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub total: Option<f64>,
    /// Normalized `0..=1` progress when a total is known.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fraction: Option<f64>,
    /// Percentage `0..=100` when a total is known.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub percent: Option<f64>,
    /// Optional human-readable detail for the current phase.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,
    /// Whether this is the final event for the operation.
    pub done: bool,
}

impl ProgressEvent {
    fn new(
        operation: &str,
        phase: &str,
        current: f64,
        total: Option<f64>,
        message: Option<String>,
    ) -> Self {
        let (fraction, percent) = total
            .filter(|total| total.is_finite() && *total > 0.0)
            .map(|total| {
                let fraction = if current.is_finite() {
                    (current / total).clamp(0.0, 1.0)
                } else {
                    0.0
                };
                (Some(fraction), Some(fraction * 100.0))
            })
            .unwrap_or((None, None));
        ProgressEvent {
            operation: operation.to_string(),
            phase: phase.to_string(),
            current: if current.is_finite() { current } else { 0.0 },
            total: total.filter(|total| total.is_finite()),
            fraction,
            percent,
            message,
            done: false,
        }
    }
}

type ProgressSink = Box<dyn FnMut(&ProgressEvent) + 'static>;

thread_local! {
    static SINK: RefCell<Option<ProgressSink>> = const { RefCell::new(None) };
    static OPERATION: RefCell<Option<String>> = const { RefCell::new(None) };
}

struct ProgressGuard {
    previous_operation: Option<String>,
    previous_sink: Option<ProgressSink>,
}

impl Drop for ProgressGuard {
    fn drop(&mut self) {
        SINK.with(|slot| *slot.borrow_mut() = self.previous_sink.take());
        OPERATION.with(|slot| *slot.borrow_mut() = self.previous_operation.take());
    }
}

/// Installs `sink` for the operation named `operation` while `action` runs,
/// restoring the previous sink/operation afterwards (including on panic).
pub fn with_progress<R>(
    operation: &str,
    sink: impl FnMut(&ProgressEvent) + 'static,
    action: impl FnOnce() -> R,
) -> R {
    let sink: ProgressSink = Box::new(sink);
    let previous_operation =
        OPERATION.with(|slot| slot.borrow_mut().replace(operation.to_string()));
    let previous_sink = SINK.with(|slot| slot.borrow_mut().replace(sink));
    let _guard = ProgressGuard {
        previous_operation,
        previous_sink,
    };
    action()
}

/// Reports progress in the current operation. Does nothing when no sink is
/// installed (so non-callback callers pay only a thread-local check).
pub fn report(phase: &str, current: f64, total: Option<f64>) {
    report_with_message(phase, current, total, None);
}

/// Reports progress with a detail message.
pub fn report_with_message(phase: &str, current: f64, total: Option<f64>, message: Option<String>) {
    let operation = OPERATION.with(|slot| slot.borrow().clone());
    let Some(operation) = operation else {
        return;
    };
    let mut event = ProgressEvent::new(&operation, phase, current, total, message);
    if phase == "complete" {
        event.done = true;
    }
    // Temporarily remove the sink so a callback that re-enters the bridge does
    // not panic on an active borrow; restore it after the callback returns.
    let mut sink = SINK.with(|slot| slot.borrow_mut().take());
    if let Some(callback) = sink.as_mut() {
        callback(&event);
    }
    SINK.with(|slot| {
        if slot.borrow().is_none() {
            *slot.borrow_mut() = sink;
        }
    });
}

/// Emits the standard start and completion events around `action`.
pub fn track<R>(action: impl FnOnce() -> R) -> R {
    report("start", 0.0, Some(1.0));
    let result = action();
    report("complete", 1.0, Some(1.0));
    result
}

/// Whether a progress sink is currently installed (avoids formatting strings
/// and computing counts when nobody asked for progress).
pub fn active() -> bool {
    SINK.with(|slot| slot.borrow().is_some())
}

/// Reports a phase-only progress event when a sink is installed.
pub fn phase(phase: &str, total: Option<f64>) {
    if active() {
        report(phase, 0.0, total);
    }
}

/// Reports one completed item in a loop (`index` is zero-based, `total` items).
pub fn item(phase: &str, index: usize, total: usize) {
    if active() {
        report(phase, (index + 1) as f64, Some(total as f64));
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    use std::sync::{Arc, Mutex};

    #[test]
    fn reports_and_restores_the_active_sink() {
        let events = Arc::new(Mutex::new(Vec::<ProgressEvent>::new()));
        let sink = Arc::clone(&events);
        with_progress(
            "Example.run",
            move |event| sink.lock().unwrap().push(event.clone()),
            || {
                report("load", 1.0, Some(4.0));
                report("complete", 4.0, Some(4.0));
            },
        );
        let events = events.lock().unwrap();
        assert_eq!(events.len(), 2);
        assert_eq!(events[0].operation, "Example.run");
        assert_eq!(events[0].phase, "load");
        assert_eq!(events[0].fraction, Some(0.25));
        assert_eq!(events[0].percent, Some(25.0));
        assert!(!events[0].done);
        assert!(events[1].done);
        assert!(!active());
    }
}
