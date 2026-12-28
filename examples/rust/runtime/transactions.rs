// Runtime and generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example transactions

use osb_sdk::models::OsbOrigin;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // Changes made inside a transaction are dropped by `rollbackTransaction`...
            sb.begin_transaction()?;

            {
                let foreground_handle = sb.get_layer("Foreground")?;
                let mut foreground = sb.group(foreground_handle);
                foreground.create_sprite("sb/temporary.png", OsbOrigin::Centre)?;
            }

            let rolled_back = sb.rollback_transaction()?.value;
            let after_rollback = sb.sprite_count()?;

            sb.begin_transaction()?;

            {
                let foreground_handle = sb.get_layer("Foreground")?;
                let mut foreground = sb.group(foreground_handle);

                // ...and kept by `commitTransaction`.
                foreground.create_sprite("sb/committed.png", OsbOrigin::Centre)?;
            }

            let committed = sb.commit_transaction()?.value;
            let after_commit = sb.sprite_count()?;

            // The `Transaction` guard rolls back on drop unless committed.
            {
                let mut transaction = sb.transaction()?;

                {
                    let foreground_handle = transaction.get_layer("Foreground")?;
                    let mut foreground = transaction.group(foreground_handle);
                    foreground.create_sprite("sb/guard-dropped.png", OsbOrigin::Centre)?;
                }
            }

            let after_guard_drop = sb.sprite_count()?;

            {
                let mut transaction = sb.transaction()?;

                {
                    let foreground_handle = transaction.get_layer("Foreground")?;
                    let mut foreground = transaction.group(foreground_handle);
                    foreground.create_sprite("sb/guard-committed.png", OsbOrigin::Centre)?;
                }

                transaction.commit()?;
            }

            let after_guard_commit = sb.sprite_count()?;

            let summary = json!({
                "rolledBack": rolled_back,
                "committed": committed,
                "generatorRolledBack": after_rollback == 0,
                "generatorCommitted": after_commit == 1,
                "afterRollback": after_rollback,
                "afterCommit": after_commit,
                "afterGuardDrop": after_guard_drop,
                "afterGuardCommit": after_guard_commit,
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
