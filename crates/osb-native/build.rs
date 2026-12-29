//! Collects the operation names the runtime dispatcher handles itself.
//!
//! Every `"Tag.operation"` string literal in the non-test code under
//! `src/runtime/` is treated as a runtime-handled operation.
//! `runtime_exec_binary` sends every other operation straight to the typed
//! binary dispatch instead of building a JSON value tree, so this list must
//! never miss one: scanning the source keeps it in step with the code (an
//! extra literal only costs the slower path).

use std::collections::BTreeSet;
use std::path::Path;

fn collect(directory: &Path, names: &mut BTreeSet<String>) {
    let Ok(entries) = std::fs::read_dir(directory) else {
        return;
    };
    for entry in entries.flatten() {
        let path = entry.path();
        if path.is_dir() {
            collect(&path, names);
            continue;
        }
        let file_name = path
            .file_name()
            .and_then(|name| name.to_str())
            .unwrap_or("");
        if !file_name.ends_with(".rs")
            || file_name == "tests.rs"
            || file_name.ends_with("_tests.rs")
        {
            continue;
        }
        println!("cargo:rerun-if-changed={}", path.display());
        let Ok(source) = std::fs::read_to_string(&path) else {
            continue;
        };
        // Test modules name operations they call, not ones the runtime handles.
        let source = source.split("#[cfg(test)]").next().unwrap_or("");
        for literal in source.split('"').skip(1).step_by(2) {
            let Some((tag, name)) = literal.split_once('.') else {
                continue;
            };
            let is_tag = tag.chars().next().is_some_and(|c| c.is_ascii_uppercase())
                && tag.chars().all(|c| c.is_ascii_alphanumeric());
            let is_name = name.chars().next().is_some_and(|c| c.is_ascii_lowercase())
                && name.chars().all(|c| c.is_ascii_alphanumeric());
            if is_tag && is_name {
                names.insert(literal.to_string());
            }
        }
    }
}

fn main() {
    let root = Path::new(env!("CARGO_MANIFEST_DIR"))
        .join("src")
        .join("runtime");
    println!("cargo:rerun-if-changed={}", root.display());
    let mut names = BTreeSet::new();
    collect(&root, &mut names);
    let body: String = names
        .iter()
        .map(|name| format!("    {name:?},\n"))
        .collect();
    let out = Path::new(&std::env::var("OUT_DIR").unwrap()).join("runtime_op_names.rs");
    std::fs::write(
        out,
        format!("/// Operations the runtime handles itself (sorted).\npub(crate) static RUNTIME_OP_NAMES: &[&str] = &[\n{body}];\n"),
    )
    .unwrap();
}
