//! Locates the Node-API import library when cross-linking the Windows native
//! library. Node, Bun and Deno all expose the Node-API symbols at runtime; on
//! Unix-like systems a dynamic library resolves them from the host process,
//! while Windows needs Node's import library at link time.

use std::env;
use std::fs;
use std::path::PathBuf;
use std::process::Command;

fn main() {
    println!("cargo:rerun-if-env-changed=OSBTK_NODE_LIB");
    println!("cargo:rerun-if-env-changed=OSBTK_NODE_VERSION");
    let target_os = env::var("CARGO_CFG_TARGET_OS").unwrap_or_default();
    if target_os == "windows" {
        let arch = match env::var("CARGO_CFG_TARGET_ARCH").as_deref() {
            Ok("x86") => "ia32",
            Ok("aarch64") => "arm64",
            _ => "x64",
        };
        let directory = find_node_lib(arch).unwrap_or_else(|| {
            panic!(
                "could not find node.lib for Node-API linking; run `npx node-gyp install` or set OSBTK_NODE_LIB to its path"
            )
        });
        println!("cargo:rustc-link-search=native={}", directory.display());
        println!("cargo:rustc-link-lib=node");
    } else if target_os == "macos" {
        println!("cargo:rustc-cdylib-link-arg=-undefined");
        println!("cargo:rustc-cdylib-link-arg=dynamic_lookup");
    }
}

fn find_node_lib(arch: &str) -> Option<PathBuf> {
    if let Ok(path) = env::var("OSBTK_NODE_LIB") {
        let path = PathBuf::from(path);
        if let Some(directory) = path.parent().filter(|_| path.is_file()) {
            return Some(directory.to_path_buf());
        }
    }
    let version = env::var("OSBTK_NODE_VERSION")
        .ok()
        .or_else(node_version)
        .unwrap_or_default();
    let mut roots = Vec::new();
    if let Ok(local) = env::var("LOCALAPPDATA") {
        roots.push(PathBuf::from(local).join("node-gyp").join("Cache"));
    }
    if let Ok(home) = env::var("USERPROFILE") {
        roots.push(PathBuf::from(home).join(".node-gyp").join("Cache"));
    }
    if let Ok(home) = env::var("HOME") {
        roots.push(PathBuf::from(home).join(".cache").join("node-gyp"));
    }
    for root in &roots {
        if !version.is_empty() {
            let directory = root.join(&version).join(arch);
            if directory.join("node.lib").is_file() {
                return Some(directory);
            }
        }
    }
    for root in &roots {
        let Ok(entries) = fs::read_dir(root) else {
            continue;
        };
        let mut versions: Vec<_> = entries
            .flatten()
            .map(|entry| entry.path())
            .filter(|path| path.is_dir())
            .collect();
        versions.sort();
        versions.reverse();
        for version_dir in versions {
            let directory = version_dir.join(arch);
            if directory.join("node.lib").is_file() {
                return Some(directory);
            }
        }
    }
    None
}

fn node_version() -> Option<String> {
    let output = Command::new("node")
        .args(["-p", "process.versions.node"])
        .output()
        .ok()?;
    if !output.status.success() {
        return None;
    }
    Some(String::from_utf8_lossy(&output.stdout).trim().to_string())
}
