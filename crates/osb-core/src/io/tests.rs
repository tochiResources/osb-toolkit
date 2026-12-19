use super::*;

#[test]
fn round_trips_bytes_and_text() {
    let path = temp_path("osb-io-roundtrip");
    write(&path, b"hello").unwrap();
    assert_eq!(read(&path).unwrap(), b"hello");
    write_string(&path, "line1\nline2\n").unwrap();
    assert_eq!(read_lines(&path).unwrap(), vec!["line1", "line2"]);
    assert!(is_file(&path));
    assert_eq!(file_size(&path).unwrap(), 12);
    remove_file(&path).unwrap();
}

#[test]
fn atomic_write_replaces_contents() {
    let path = temp_path("osb-io-atomic");
    write_atomic(&path, b"one").unwrap();
    write_atomic(&path, b"two").unwrap();
    assert_eq!(read(&path).unwrap(), b"two");
    remove_file(&path).unwrap();
}

#[test]
fn lists_and_removes_a_tree() {
    let dir = temp_dir_create("osb-io-tree").unwrap();
    write(dir.join("a.txt"), b"a").unwrap();
    create_dir_all(dir.join("nested")).unwrap();
    write(dir.join("nested").join("b.txt"), b"b").unwrap();

    let names: Vec<_> = read_dir(&dir)
        .unwrap()
        .into_iter()
        .map(|e| e.name)
        .collect();
    assert_eq!(names, vec!["a.txt", "nested"]);
    assert!(read_dir(&dir).unwrap()[1].is_dir);

    remove_dir_all(&dir).unwrap();
    assert!(!exists(&dir));
}

#[test]
fn errors_carry_the_path_and_convert_to_io() {
    let path = temp_path("osb-io-missing");
    let error = read(&path).unwrap_err();
    assert_eq!(error.kind(), std::io::ErrorKind::NotFound);
    assert_eq!(error.path(), path.as_path());
    let io: std::io::Error = error.into();
    assert_eq!(io.kind(), std::io::ErrorKind::NotFound);
}

#[test]
fn writes_report_whether_they_persisted_in_memory_context() {
    let path = temp_path("osb-io-memory");
    let native = write_string(&path, "native").unwrap();
    assert!(native.written);
    assert_eq!(native.content, "native");
    assert_eq!(native.filepath, display(&path));
    remove_file(&path).unwrap();

    let _guard = with_filesystem(FilesystemContext::Memory);
    let written = write_string(&path, "memory").unwrap();
    assert!(!written.written);
    assert_eq!(written.content, "memory");
    assert_eq!(written.filepath, display(&path));
    assert!(exists(&path));
    assert_eq!(read_string(&path).unwrap(), "memory");
    let bytes = write(&path, b"bytes").unwrap();
    assert!(!bytes.written);
    assert_eq!(bytes.content, b"bytes");
    remove_file(&path).unwrap();
    assert!(!exists(&path));
}
