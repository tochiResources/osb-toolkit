//! Schema migrations keyed by SQLite's `PRAGMA user_version`.
//!
//! A migration is the SQL that takes a database to one version. [`migrate`]
//! runs, in version order and in one transaction, every migration above the
//! database's current version up to the target, stamping each version as it
//! goes: a failing step rolls the whole run back, so a database is never left
//! between versions.

use super::{sql_error, with_database};

/// The SQL that brings a database up to `version`.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Migration {
    /// The schema version this step produces (at least 1).
    pub version: i64,
    /// The statements to run (any number, `;`-separated).
    pub sql: String,
}

/// What [`migrate`] did.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Migrated {
    /// The version before the run.
    pub from: i64,
    /// The version after the run.
    pub to: i64,
    /// The versions applied, in order.
    pub applied: Vec<i64>,
}

/// Runs the migrations above the database's version, up to `target` (default:
/// the highest version given), in one transaction. Fails, changing nothing,
/// when versions repeat or are below 1, when the database is already newer
/// than `target`, or when a step fails.
pub fn migrate(
    handle: u64,
    migrations: &[Migration],
    target: Option<i64>,
) -> Result<Migrated, String> {
    let mut steps: Vec<&Migration> = migrations.iter().collect();
    steps.sort_by_key(|step| step.version);
    if let Some(step) = steps.iter().find(|step| step.version < 1) {
        return Err(format!(
            "migration versions start at 1, not {}",
            step.version
        ));
    }
    if let Some(pair) = steps
        .windows(2)
        .find(|pair| pair[0].version == pair[1].version)
    {
        return Err(format!("two migrations have version {}", pair[0].version));
    }
    let target = target
        .or_else(|| steps.last().map(|step| step.version))
        .unwrap_or(0);
    if target < 0 {
        return Err(format!("the target version cannot be negative ({target})"));
    }

    with_database(handle, |database| {
        if database.readonly {
            return Err("a read-only SQLite database cannot be migrated".to_string());
        }
        let transaction = database.connection.transaction().map_err(sql_error)?;
        let from: i64 = transaction
            .pragma_query_value(None, "user_version", |row| row.get(0))
            .map_err(sql_error)?;
        if from > target {
            return Err(format!(
                "the database is at version {from}, newer than the target version {target}"
            ));
        }
        let mut applied = Vec::new();
        for step in steps
            .iter()
            .filter(|step| step.version > from && step.version <= target)
        {
            transaction.execute_batch(&step.sql).map_err(|error| {
                format!("migration {} failed: {}", step.version, sql_error(error))
            })?;
            transaction
                .pragma_update(None, "user_version", step.version)
                .map_err(sql_error)?;
            applied.push(step.version);
        }
        if target > applied.last().copied().unwrap_or(from) {
            transaction
                .pragma_update(None, "user_version", target)
                .map_err(sql_error)?;
        }
        transaction.commit().map_err(sql_error)?;
        Ok(Migrated {
            from,
            to: target,
            applied,
        })
    })
}
