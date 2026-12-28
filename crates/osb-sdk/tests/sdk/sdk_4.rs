use super::*;

#[test]
fn exports_osu_and_osz_archives() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\n[Metadata]\nTitle:Roundtrip\nArtist:A\nCreator:C\nVersion:V\n\n[TimingPoints]\n0,500,4,2,1,100,1,0\n\n[HitObjects]\n256,192,1000,1,0\n";
    let beatmap = osb_sdk::Client::parse_beatmap(text).unwrap();
    let exported = osb_sdk::Client::export_osu(beatmap).unwrap();
    assert!(exported.text.contains("AudioFilename: song.mp3"));
    assert!(exported.text.contains("Title:Roundtrip"));

    let directory = osb_core::io::temp_dir_guard("osbtk-sdk-osz").unwrap();
    let osu_path = directory.join("roundtrip.osu");
    std::fs::write(&osu_path, &exported.text).unwrap();
    let archive = directory.join("roundtrip.osz");
    let manifest = osb_sdk::Client::export_osz(
        archive.to_str().unwrap(),
        vec![osu_path.to_str().unwrap().to_string()],
    )
    .unwrap();
    assert_eq!(manifest.files, vec!["roundtrip.osu".to_string()]);
    let imported = osb_sdk::Client::import_osz(
        archive.to_str().unwrap(),
        directory.join("extracted").to_str().unwrap(),
    )
    .unwrap();
    assert!(imported.osu_text.is_some());
}

#[test]
fn transactions_rollback_and_commit() {
    let mut sb = Generator::new((640.0, 480.0));
    sb.begin_transaction().unwrap();
    sb.get_layer("Foreground")
        .unwrap()
        .create_sprite(CreateSpriteOptions::new(
            "sb/temporary.png".into(),
            OsbOrigin::Centre,
        ))
        .unwrap();
    assert_eq!(sb.sprite_count().unwrap(), 1);
    assert!(sb.rollback_transaction().unwrap());
    assert_eq!(sb.sprite_count().unwrap(), 0);

    sb.begin_transaction().unwrap();
    sb.get_layer("Foreground")
        .unwrap()
        .create_sprite(CreateSpriteOptions::new(
            "sb/kept.png".into(),
            OsbOrigin::Centre,
        ))
        .unwrap();
    assert!(sb.commit_transaction().unwrap());
    assert_eq!(sb.sprite_count().unwrap(), 1);
}

#[test]
fn removes_duplicate_osu_timing_points() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\n[TimingPoints]\n0,500,4,2,1,100,1,0\n0,500,4,2,1,100,1,0\n\n[HitObjects]\n256,192,1000,1,0\n";
    let result = osb_sdk::Client::optimize_osu(text).unwrap();
    assert_eq!(result.stats.timing_points_removed, 1);
    let parsed = osb_sdk::Client::parse_beatmap(&result.text).unwrap();
    assert_eq!(parsed.timing_points.len(), 1);
}
