// Generator transaction rollback/commit behavior.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example transactions

use osb_sdk::models::OsbOrigin;
use osb_sdk::osb_client::CreateSpriteOptions;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // Changes made inside a transaction are dropped by `rollback_transaction`...
            sb.begin_transaction()?;

            sb.get_layer("Foreground")?
                .create_sprite(CreateSpriteOptions::new(
                    "sb/temporary.png".into(),
                    OsbOrigin::Centre,
                ))?;

            let rolled_back = sb.rollback_transaction()?;
            let after_rollback = sb.sprite_count()?;

            sb.begin_transaction()?;

            // ...and kept by `commit_transaction`.
            sb.get_layer("Foreground")?
                .create_sprite(CreateSpriteOptions::new(
                    "sb/committed.png".into(),
                    OsbOrigin::Centre,
                ))?;

            let committed = sb.commit_transaction()?;
            let after_commit = sb.sprite_count()?;

            let summary = json!({
                "rolledBack": rolled_back,
                "committed": committed,
                "generatorRolledBack": after_rollback == 0,
                "generatorCommitted": after_commit == 1,
                "afterRollback": after_rollback,
                "afterCommit": after_commit,
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
