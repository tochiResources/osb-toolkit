use super::*;
use crate::error::AeError;

fn block(id: &[u8; 4], data: &[u8]) -> Vec<u8> {
    let mut out = Vec::new();
    out.extend_from_slice(id);
    out.extend_from_slice(&(data.len() as u32).to_be_bytes());
    out.extend_from_slice(data);
    if data.len() % 2 == 1 {
        out.push(0);
    }
    out
}

fn list(list_type: &[u8; 4], children: &[Vec<u8>]) -> Vec<u8> {
    let mut body = Vec::new();
    body.extend_from_slice(list_type);
    for child in children {
        body.extend_from_slice(child);
    }
    block(&LIST_ID, &body)
}

fn file(children: &[Vec<u8>], trailer: &[u8]) -> Vec<u8> {
    let mut body = Vec::new();
    body.extend_from_slice(b"Egg!");
    for child in children {
        body.extend_from_slice(child);
    }
    let mut out = Vec::new();
    out.extend_from_slice(b"RIFX");
    out.extend_from_slice(&(body.len() as u32).to_be_bytes());
    out.extend_from_slice(&body);
    out.extend_from_slice(trailer);
    out
}

#[test]
fn parses_writes_byte_for_byte_with_pad_and_trailer() {
    let mut odd = block(b"name", b"abc");
    // Change the pad byte after the odd body to prove it is kept.
    *odd.last_mut().unwrap() = 0x7f;
    let xmp = b"<?xpacket begin=''?><x:xmpmeta/><?xpacket end='w'?>";
    let bytes = file(
        &[
            block(b"nhed", &[0u8; 16]),
            list(b"Fold", &[odd, list(b"Pin ", &[block(b"sspc", &[1])])]),
        ],
        xmp,
    );
    let parsed = parse(&bytes).unwrap();
    assert_eq!(parsed.chunks[1].children()[0].pad, Some(0x7f));
    assert_eq!(parsed.trailer, xmp);
    assert!(parsed.xmp().unwrap().starts_with(b"<?xpacket begin"));
    assert_eq!(write(&parsed).unwrap(), bytes);
    let legacy = parsed.to_legacy_list();
    assert_eq!(legacy.identifier, "Egg!");
    assert_eq!(legacy.sublist_find("Fold").unwrap().blocks[0].text(), "abc");
}

#[test]
fn keeps_opaque_lists_and_nested_chunks() {
    let mut opaque_body = b"btdk".to_vec();
    opaque_body.extend_from_slice(b"not chunks at all");
    let opaque = block(&LIST_ID, &opaque_body);
    let nested = block(b"tdsn", &block(b"Utf8", b"A & B"));
    let bytes = file(&[opaque, nested, block(b"head", &[0xde, 0xad])], b"");
    let parsed = parse(&bytes).unwrap();
    match &parsed.chunks[0].body {
        Body::OpaqueList { list_type, data } => {
            assert_eq!(list_type, b"btdk");
            assert_eq!(data, b"not chunks at all");
        }
        other => panic!("expected opaque list, got {other:?}"),
    }
    assert!(matches!(&parsed.chunks[1].body, Body::Chunks(children) if children.len() == 1));
    assert_eq!(parsed.chunks[1].text(), "A & B");
    assert_eq!(write(&parsed).unwrap(), bytes);
}

#[test]
fn malformed_inner_list_is_opaque_but_top_level_errors() {
    let mut bad_list_body = b"Fold".to_vec();
    bad_list_body.extend_from_slice(b"short");
    let bytes = file(&[block(&LIST_ID, &bad_list_body)], b"");
    let parsed = parse(&bytes).unwrap();
    assert!(matches!(parsed.chunks[0].body, Body::OpaqueList { .. }));
    assert_eq!(write(&parsed).unwrap(), bytes);

    let mut truncated = file(&[block(b"head", b"ok")], b"");
    truncated.truncate(truncated.len() - 1);
    assert!(matches!(parse(&truncated), Err(AeError::Truncated { .. })));
    let mut bad_form = file(&[], b"");
    bad_form[8..12].copy_from_slice(b"BAD!");
    assert!(matches!(parse(&bad_form), Err(AeError::BadFormType(_))));
}

#[test]
fn depth_and_chunk_limits_bound_nesting() {
    let mut inner = block(b"cdat", b"x");
    for _ in 0..70 {
        inner = list(b"tdgp", &[inner]);
    }
    let bytes = file(&[inner], b"");
    let parsed = parse_with_limits(
        &bytes,
        Limits {
            max_depth: 8,
            max_chunks: 1000,
        },
    )
    .unwrap();
    let walk = parsed.walk();
    assert!(walk
        .iter()
        .any(|(_, chunk)| matches!(chunk.body, Body::OpaqueList { .. })));
    assert!(walk.len() <= 9, "walk had {} chunks", walk.len());
    assert_eq!(write(&parsed).unwrap(), bytes);

    let many = file(
        &[
            block(b"aaaa", b""),
            block(b"bbbb", b""),
            block(b"cccc", b""),
        ],
        b"",
    );
    assert!(matches!(
        parse_with_limits(
            &many,
            Limits {
                max_depth: 64,
                max_chunks: 2
            }
        ),
        Err(AeError::TooManyChunks)
    ));
    // A huge declared size inside a list does not allocate; the list stays opaque.
    let mut huge_body = b"Fold".to_vec();
    huge_body.extend_from_slice(&[0xff; 8]);
    let mut huge = Vec::new();
    huge.extend_from_slice(b"RIFX");
    let declared = (4u32 + 8 + huge_body.len() as u32).to_be_bytes();
    huge.extend_from_slice(&declared);
    huge.extend_from_slice(b"Egg!");
    huge.extend_from_slice(b"LIST");
    huge.extend_from_slice(&(huge_body.len() as u32).to_be_bytes());
    huge.extend_from_slice(&huge_body);
    if huge_body.len() % 2 == 1 {
        huge.push(0);
    }
    let parsed = parse(&huge).unwrap();
    assert!(matches!(parsed.chunks[0].body, Body::OpaqueList { .. }));
}

#[test]
fn flat_index_matches_the_owned_tree() {
    let bytes = file(
        &[
            block(b"nhed", &[0u8; 16]),
            list(b"Fold", &[list(b"Item", &[block(b"Utf8", b"Hello")])]),
        ],
        b"trailer",
    );
    let file = parse(&bytes).unwrap();
    let index = TreeIndex::parse(&bytes).unwrap();
    assert_eq!(index.len(), file.walk().len());
    assert_eq!(index.trailer(), b"trailer");
    assert_eq!(index.chunk(b"nhed").unwrap().kind, EntryKind::Data);
    let fold_at = index
        .entries()
        .iter()
        .position(|entry| entry.is_list(b"Fold"))
        .unwrap();
    let children = index.children(fold_at);
    assert_eq!(children.len(), 1);
    assert!(children[0].is_list(b"Item"));
    assert_eq!(index.to_file(), file);
    let rebuilt = TreeIndex::from_file(&file).unwrap();
    assert_eq!(rebuilt.entries(), index.entries());
    assert_eq!(rebuilt.to_file(), file);
}
