//! Pull sessions for raw binary frame generators.
//!
//! `call.open` runs an operation, buffers its progress/result frames in an
//! object-store slot and returns the slot id. `call.next` pulls one frame at a
//! time, and `call.close` releases the slot. Sessions are process-local and
//! independent of the live runtime object store, mirroring how the raw layer
//! keeps operation frames out of the typed high-level API.

use std::collections::{BTreeMap, VecDeque};
use std::sync::{Mutex, OnceLock};

#[derive(Default, serde::Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SessionOpened {
    pub session: u32,
}

#[derive(Default, serde::Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SessionClosed {
    pub closed: bool,
}

struct Store {
    next_id: u32,
    sessions: BTreeMap<u32, VecDeque<Vec<u8>>>,
}

fn store() -> &'static Mutex<Store> {
    static STORE: OnceLock<Mutex<Store>> = OnceLock::new();
    STORE.get_or_init(|| {
        Mutex::new(Store {
            next_id: 1,
            sessions: BTreeMap::new(),
        })
    })
}

fn lock() -> std::sync::MutexGuard<'static, Store> {
    store().lock().unwrap_or_else(|error| error.into_inner())
}

/// Stores buffered frames for a new session and returns its id.
pub fn open(frames: Vec<Vec<u8>>) -> u32 {
    let mut store = lock();
    let id = loop {
        let candidate = store.next_id;
        store.next_id = store.next_id.wrapping_add(1).max(1);
        if candidate != 0 && !store.sessions.contains_key(&candidate) {
            break candidate;
        }
    };
    store.sessions.insert(id, frames.into());
    id
}

/// Pulls the next frame from a session, or `Ok(None)` when exhausted.
pub fn next(session: u32) -> Result<Option<Vec<u8>>, String> {
    let mut store = lock();
    let Some(queue) = store.sessions.get_mut(&session) else {
        return Err(format!("unknown raw session: {session}"));
    };
    Ok(queue.pop_front())
}

/// Releases a session. Returns whether the session existed.
pub fn close(session: u32) -> bool {
    lock().sessions.remove(&session).is_some()
}

/// Number of live sessions (for tests and diagnostics).
pub fn live_count() -> usize {
    lock().sessions.len()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn sessions_pull_frames_and_release_slots() {
        let id = open(vec![vec![1], vec![2]]);
        assert_ne!(id, 0);
        assert_eq!(next(id).unwrap(), Some(vec![1]));
        assert_eq!(next(id).unwrap(), Some(vec![2]));
        assert_eq!(next(id).unwrap(), None);
        assert!(close(id));
        assert!(!close(id));
        assert!(next(id).is_err());
    }
}

/// The number of open sessions.
pub fn open_count() -> usize {
    lock().sessions.len()
}
