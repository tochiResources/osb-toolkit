#[allow(unused_imports)]
use super::*;

/// A transaction scope guard: reverts the runtime's storyboard unless committed.
pub struct Transaction<'a> {
    pub(super) sb: &'a mut Runtime,
    pub(super) committed: bool,
}

impl Transaction<'_> {
    /// Accepts the transaction's changes.
    pub fn commit(mut self) -> Result<(), Error> {
        self.sb.commit_transaction()?;
        self.committed = true;
        Ok(())
    }
}

impl std::ops::Deref for Transaction<'_> {
    type Target = Runtime;

    fn deref(&self) -> &Runtime {
        self.sb
    }
}

impl std::ops::DerefMut for Transaction<'_> {
    fn deref_mut(&mut self) -> &mut Runtime {
        self.sb
    }
}

impl Drop for Transaction<'_> {
    fn drop(&mut self) {
        if !self.committed {
            let _ = self.sb.rollback_transaction();
        }
    }
}
