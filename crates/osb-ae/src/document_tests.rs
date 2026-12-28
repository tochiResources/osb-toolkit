use super::*;
use crate::tree::{Body, Chunk, LIST_ID};

fn data(id: &[u8; 4], bytes: &[u8]) -> Chunk {
    Chunk::data(*id, bytes.to_vec())
}

fn list(list_type: &[u8; 4], children: Vec<Chunk>) -> Chunk {
    Chunk::list(*list_type, children)
}

fn nested(id: &[u8; 4], children: Vec<Chunk>) -> Chunk {
    Chunk {
        id: *id,
        body: Body::Chunks(children),
        pad: None,
    }
}

fn document_tree() -> AepFile {
    let alias = br#"{"ascendcount_base":1,"ascendcount_target":1,"fullpath":"C:\\a\\\"b.png","platform":1,"server_name":"N","server_volume_name":"V","target_is_folder":false}"#;
    let mut num = vec![0u8; 4];
    num.copy_from_slice(&(-3i32 as u32).to_be_bytes());
    AepFile {
        chunks: vec![
            data(b"head", &[0, 0, 0, 0, 0x0f, 0x11, 0x0e, 0x02]),
            data(b"numS", &num),
            data(b"ppSn", &150.0f64.to_be_bytes()),
            data(b"emp ", &[]),
            data(b"raw ", &[0xde, 0xad, 0xbe, 0xef]),
            data(b"alas", alias),
            data(b"Utf8", b"Hello & <world>"),
            nested(b"tdsn", vec![data(b"Utf8", b"abc")]),
            Chunk {
                id: LIST_ID,
                body: Body::OpaqueList {
                    list_type: *b"btdk",
                    data: b"ABC".to_vec(),
                },
                pad: Some(0),
            },
            list(b"Fold", vec![list(b"Pin ", vec![data(b"sspc", &[1, 2])])]),
        ],
        trailer: b"<?xpacket begin?>a]]>b<?xpacket end?>".to_vec(),
    }
}

#[test]
fn document_roundtrips_binary_and_xml_losslessly() {
    let tree = document_tree();
    let document = AeDocument::from_file(tree.clone());
    let binary = document.write_aep().unwrap();
    // Streaming writes the same bytes as the in-memory writer.
    let mut streamed = Vec::new();
    let (written, _) = document.write_aep_to(&mut streamed).unwrap();
    assert_eq!(streamed, binary);
    assert_eq!(written, binary.len() as u64);
    assert_eq!(document.encoded_len().unwrap(), written);
    let parsed_binary = AeDocument::parse_aep(&binary).unwrap();
    assert_eq!(parsed_binary.file(), &tree);
    assert!(parsed_binary.view().is_some());
    assert_eq!(parsed_binary.trailer(), tree.trailer);
    assert!(parsed_binary.xmp().is_some());

    let report = document.aepx_report().unwrap();
    assert!(report.is_lossless(), "{:?}", report.losses);
    assert!(!report.limitations.is_empty());
    let xml = document.write_aepx(false).unwrap();
    let parsed_xml = AeDocument::parse_aepx(&xml).unwrap();
    assert_eq!(parsed_xml.file(), &tree);
    // The parsed XML writes back to the same binary tree.
    let parsed_xml_binary = parsed_xml.write_aep().unwrap();
    assert_eq!(
        AeDocument::parse_aep(&parsed_xml_binary).unwrap().file(),
        &tree
    );
}

#[test]
fn xml_parser_maps_back_to_the_document() {
    let xml = br#"<?xml version="1.0"?>
<AfterEffectsProject>
  <nhed bdata="00010aff"/>
  <Fold><string>Root &amp; co</string><Fold/></Fold>
  <numS><string>-3</string></numS>
  <ppSn><string>150.0</string></ppSn>
  <btdk bdata="414243"/>
  <tdsn><string>x</string></tdsn>
  <ProjectXMPMetadata><![CDATA[<?xpacket begin?>]]></ProjectXMPMetadata>
</AfterEffectsProject>"#;
    let document = AeDocument::parse_aepx(xml).unwrap();
    let root = document.chunks();
    assert_eq!(root[0].id, *b"nhed");
    assert_eq!(root[2].bytes(), Some(&[0xff, 0xff, 0xff, 0xfd][..]));
    assert_eq!(root[3].bytes(), Some(&150.0f64.to_be_bytes()[..]));
    assert_eq!(root[4].list_type(), Some(*b"btdk"));
    assert_eq!(document.trailer(), b"<?xpacket begin?>");
    let xml_again = document.write_aepx(false).unwrap();
    assert_eq!(
        AeDocument::parse_aepx(&xml_again).unwrap().file(),
        document.file()
    );
}

#[test]
fn xml_writer_reports_losses_and_respects_allow_losses() {
    let mut odd = data(b"name", b"abc");
    odd.pad = Some(0x7f);
    let mut tree = AepFile {
        chunks: vec![odd],
        trailer: Vec::new(),
    };
    let mut document = AeDocument::from_file(tree.clone());
    let report = document.aepx_report().unwrap();
    assert_eq!(report.categories().get("pad-byte"), Some(&1));
    match document.write_aepx(false) {
        Err(AeError::Lossy(error_report)) => assert_eq!(error_report.total(), 1),
        other => panic!("expected a loss error, got {other:?}"),
    }
    let allowed = document.write_aepx(true).unwrap();
    let reparsed = AeDocument::parse_aepx(&allowed).unwrap();
    assert_eq!(reparsed.chunks()[0].pad, Some(0));

    let mut opaque = tree.chunks[0].clone();
    opaque.id = LIST_ID;
    opaque.body = Body::OpaqueList {
        list_type: *b"Fold",
        data: b"raw".to_vec(),
    };
    opaque.pad = None;
    document.file_mut().chunks = vec![opaque];
    let report = document.aepx_report().unwrap();
    assert_eq!(report.categories().get("opaque-list"), Some(&1));
    assert!(document.write_aepx(false).is_err());

    tree.chunks = vec![data(b"head", &[1, 2])];
    tree.trailer = vec![0xff, 0xfe];
    let document = AeDocument::from_file(tree);
    let report = document.aepx_report().unwrap();
    assert_eq!(report.categories().get("trailer"), Some(&1));
    assert!(document.write_aepx(false).is_err());
    let allowed = document.write_aepx(true).unwrap();
    assert!(AeDocument::parse_aepx(&allowed)
        .unwrap()
        .trailer()
        .is_empty());

    // Non-UTF-8 Utf8 bytes and non-canonical alias JSON fall back to bdata.
    let mut tree = document_tree();
    tree.chunks.push(data(b"Utf8", &[0xff, 0x00]));
    tree.chunks.push(data(b"alas", b"{ not json }"));
    let document = AeDocument::from_file(tree.clone());
    let report = document.aepx_report().unwrap();
    assert_eq!(report.categories().get("utf8-bdata"), Some(&1));
    assert_eq!(report.categories().get("alas-bdata"), Some(&1));
    let allowed = document.write_aepx(true).unwrap();
    let reparsed = AeDocument::parse_aepx(&allowed).unwrap();
    let last_two = &reparsed.chunks()[reparsed.chunks().len() - 2..];
    assert_eq!(last_two[0].id, *b"Utf8");
    assert_eq!(last_two[0].bytes(), Some(&[0xff, 0x00][..]));
    assert_eq!(last_two[1].id, *b"alas");
    assert_eq!(last_two[1].bytes(), Some(&b"{ not json }"[..]));
}

#[test]
fn depth_limit_and_empty_document_behave() {
    let mut deep = data(b"cdat", b"x");
    for _ in 0..300 {
        deep = list(b"tdgp", vec![deep]);
    }
    let document = AeDocument::from_file(AepFile {
        chunks: vec![deep],
        trailer: Vec::new(),
    });
    assert!(matches!(document.write_aepx(false), Err(AeError::TooDeep)));
    let empty = AeDocument::new();
    assert_eq!(empty.write_aep().unwrap(), b"RIFX\0\0\0\x04Egg!");
    let xml = empty.write_aepx(false).unwrap();
    assert_eq!(AeDocument::parse_aepx(&xml).unwrap().chunks().len(), 0);
}
