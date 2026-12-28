//! Footage option blocks checked against bytes After Effects writes.

use super::*;

#[test]
fn jpeg_sequences_use_after_effects_zpeg_option_block() {
    let mut footage = FootageSpec::image("assets/anim0.jpg", 64, 64);
    footage.file_type = "ZPEG".to_string();
    footage.sequence = Some(SequenceSpec {
        prefix: "anim".to_string(),
        suffix: ".jpg".to_string(),
        start: 0,
        end: 2,
        digits: 1,
        files: Vec::new(),
    });
    // The JPEG option block from an After Effects-saved project.
    let expected = "5a50454700050000003a00000000000000000000000000000000000000004745504a\
                    ffffffff6a70656701000000010000000000000000000000";
    let hex: String = footage
        .opti()
        .iter()
        .map(|byte| format!("{byte:02x}"))
        .collect();
    assert_eq!(hex, expected);
}
