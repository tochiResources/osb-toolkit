use super::*;

fn doc(body: &str) -> String {
    format!(
        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<AfterEffectsProject xmlns=\"x\">{body}</AfterEffectsProject>\n"
    )
}

#[test]
fn rebuilds_the_chunk_tree() {
    let xml = r#"<?xml version="1.0"?>
<AfterEffectsProject xmlns="http://www.adobe.com/products/aftereffects">
  <!-- comment -->
  <ExEn><string>javascript-1.0</string></ExEn>
  <nhed bdata="00 01 0a ff"/>
  <Fold><string>Root &amp; co</string></Fold>
</AfterEffectsProject>"#;
    let root = read_root(xml).unwrap();
    assert_eq!(root.identifier, "Egg!");
    assert_eq!(
        root.sublist_find("ExEn").unwrap().blocks[0].text(),
        "javascript-1.0"
    );
    assert_eq!(
        root.find_type("nhed").unwrap().bytes().unwrap(),
        &[0, 1, 10, 255]
    );
    assert_eq!(
        root.sublist_find("Fold").unwrap().blocks[0].text(),
        "Root & co"
    );
}

#[test]
fn maps_special_elements_and_trailer() {
    let xml = doc(concat!(
        "<head bdata=\"00ff\"/><Pin><sspc bdata=\"01\"/></Pin><Pefl>\n</Pefl>",
        "<tdsn><string>A &amp; B&#x41;</string></tdsn><numS><string>-3</string></numS>",
        "<ppSn><string>150.000000000</string></ppSn><btdk bdata=\"414243\"/>",
        "<Comment>x<a bdata=\"00\"/></Comment>",
        "<ProjectXMPMetadata><![CDATA[<?xpacket begin?>]]></ProjectXMPMetadata>"
    ));
    let file = parse(xml.as_bytes()).unwrap();
    assert_eq!(file.trailer, b"<?xpacket begin?>");
    assert_eq!(file.chunks[0].id, *b"head");
    assert_eq!(
        file.list(b"Pin ").unwrap().children()[0].bytes(),
        Some(&[1u8][..])
    );
    assert_eq!(file.chunks[3].id, *b"tdsn");
    assert_eq!(file.chunks[3].text(), "A & BA");
    assert_eq!(file.chunks[4].bytes(), Some(&(-3i32).to_be_bytes()[..]));
    assert_eq!(file.chunks[5].bytes(), Some(&150f64.to_be_bytes()[..]));
    assert_eq!(file.list(b"btdk").unwrap().bytes(), Some(&b"ABC"[..]));
    let bytes = crate::tree::write(&file).unwrap();
    assert_eq!(crate::tree::parse(&bytes).unwrap(), file);
    // The low-allocation index produces the same tree.
    let drafts = index_aepx(xml.as_bytes(), Limits::default()).unwrap();
    assert_eq!(drafts.to_file(), file);
    assert_eq!(drafts.index().to_file(), file);
    let ranged = index_aepx(xml.as_bytes(), Limits::default()).unwrap();
    let trailer = ranged
        .buffer
        .get(ranged.trailer.0..ranged.trailer.1)
        .unwrap_or(&[]);
    assert_eq!(trailer, b"<?xpacket begin?>");
}

#[test]
fn file_reference_becomes_alias_json() {
    let xml = doc(concat!(
        "<Als2><fileReference ascendcount_base=\"1\" ascendcount_target=\"1\" fullpath=\"C:\\a\\&quot;b.png\" ",
        "platform=\"Win\" server_name=\"N\" server_volume_name=\"V\" target_is_folder=\"0\"/></Als2>"
    ));
    let file = parse(xml.as_bytes()).unwrap();
    let alas = file.chunks[0].children()[0].bytes().unwrap();
    assert_eq!(
        std::str::from_utf8(alas).unwrap(),
        r#"{"ascendcount_base":1,"ascendcount_target":1,"fullpath":"C:\\a\\\"b.png","platform":1,"server_name":"N","server_volume_name":"V","target_is_folder":false}"#
    );
}

#[test]
fn rejects_bad_and_hostile_documents() {
    let bad = [
        doc("<a bdata=\"0\"/>"),
        doc("<a bdata=\"zz\"/>"),
        doc("<string>&nbsp;</string>"),
        doc("<string>&#0;</string>"),
        doc("<string>&amp</string>"),
        doc("<a>"),
        doc("<a></b>"),
        doc("<numS><string>x</string></numS>"),
        doc("<numS></numS>"),
        doc("<ppSn><string>1e400</string></ppSn>"),
        doc("<a b></a>"),
        doc("<a b=c></a>"),
        "<?xml version=\"1.0\"?><!DOCTYPE x [<!ENTITY a \"b\">]><AfterEffectsProject/>".into(),
        "<?xml version=\"1.0\"?><Other/>".into(),
        "<?xml version=\"1.0\"?>".into(),
        "<AfterEffectsProject/><AfterEffectsProject/>".into(),
        "<AfterEffectsProject/>junk".into(),
        "<AfterEffectsProject><!-- x".into(),
    ];
    for input in &bad {
        assert!(
            matches!(parse(input.as_bytes()), Err(AeError::Xml { .. })),
            "{input}"
        );
    }
    assert!(parse(b"<AfterEffectsProject>\xff</AfterEffectsProject>").is_err());
    assert!(matches!(read_root("<svg/>"), Err(AeError::Xml { .. })));
    assert!(matches!(
        read_root("<AfterEffectsProject><Fold>"),
        Err(AeError::Xml { .. })
    ));
}

#[test]
fn enforces_depth_and_chunk_limits() {
    let mut xml = String::from("<AfterEffectsProject>");
    for _ in 0..70 {
        xml.push_str("<a>");
    }
    xml.push_str("</a>");
    for _ in 0..70 {
        xml.push_str("</a>");
    }
    xml.push_str("</AfterEffectsProject>");
    assert!(matches!(parse(xml.as_bytes()), Err(AeError::TooDeep)));
    let many = doc("<a/><a/><a/>");
    assert!(matches!(
        parse_with_limits(
            many.as_bytes(),
            Limits {
                max_depth: 64,
                max_chunks: 2
            }
        ),
        Err(AeError::TooManyChunks)
    ));
    assert!(is_aepx(b"\xef\xbb\xbf  <?xml version=\"1.0\"?>"));
    assert!(is_aepx(b"<AfterEffectsProject>"));
    assert!(!is_aepx(b"RIFX\0\0\0\x04Egg!"));
}
