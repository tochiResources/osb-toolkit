//! Writes the OpenAPI document to stdout, for the SDK codegen pipeline:
//! `cargo run -p osb-api --bin osbtk-openapi > packages/openapi/osbtk.openapi.json`.

fn main() {
    // The combined utoipa document is deeply nested; build it on a worker with
    // a larger stack so the Windows default main-thread stack is plenty.
    let document = std::thread::Builder::new()
        .stack_size(32 * 1024 * 1024)
        .spawn(osb_api::openapi_json)
        .expect("spawn openapi builder")
        .join()
        .expect("build openapi document");
    println!("{document}");
}
