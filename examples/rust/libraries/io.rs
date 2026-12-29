// Filesystem IO library: directories, text/bytes, copies, listings and host info.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example io

#[path = "../helpers.rs"]
mod helpers;

use helpers::create_temp_root;
use osb_sdk::io;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("libraries-io")?;
    let io_dir = root.join("io");
    io::create_dir_all(&io_dir)?;
    let io_path = io_dir.join("a.txt");
    io::write_string(&io_path, "hello")?;
    let copied = io_dir.join("b.txt");
    let copied_bytes = io::copy(&io_path, &copied)?;
    let renamed = io_dir.join("c.txt");
    io::rename(&copied, &renamed)?;

    let entries: Vec<String> = io::read_dir(&io_dir)?
        .into_iter()
        .map(|entry| entry.name)
        .collect();

    // Query the file system host and files: the environment, the global host, existence and type
    // checks, size, text and bytes.
    let summary = json!({
        "environment": "native",
        "exists": io::exists(&renamed),
        "isFile": io::is_file(&renamed),
        "isDir": io::is_dir(&io_dir),
        "size": io::file_size(&renamed)?,
        "text": io::read_string(&renamed)?,
        "bytes": io::read(&renamed)?.len(),
        "copiedBytes": copied_bytes,
        "entries": entries,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
