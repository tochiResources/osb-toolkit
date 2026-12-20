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

#[test]
fn stats_files_and_directories() {
    let dir = temp_dir_create("osb-io-stat").unwrap();
    let file = dir.join("a.txt");
    write_string(&file, "hello").unwrap();

    let file_stat = stat(&file).unwrap();
    assert!(file_stat.is_file && !file_stat.is_dir && !file_stat.is_symlink);
    assert_eq!(file_stat.size, 5);
    assert!(file_stat.modified_ms.unwrap() > 1.6e12);

    let dir_stat = stat(&dir).unwrap();
    assert!(dir_stat.is_dir && !dir_stat.is_file);
    assert_eq!(dir_stat.size, 0);
    assert!(stat(dir.join("missing")).is_err());

    set_modified_ms(&file, 1_000_000_000_000.0).unwrap();
    assert_eq!(modified_ms(&file).unwrap().round(), 1_000_000_000_000.0);
    touch(&file).unwrap();
    assert!(modified_ms(&file).unwrap() > 1.6e12);
    touch(dir.join("new.txt")).unwrap();
    assert_eq!(file_size(dir.join("new.txt")).unwrap(), 0);

    append(&file, b" world").unwrap();
    assert_eq!(read_string(&file).unwrap(), "hello world");
    assert!(absolute(&file).unwrap().ends_with("a.txt"));
    assert!(Path::new(&absolute(&file).unwrap()).is_absolute());

    remove_dir_all(&dir).unwrap();
}

#[test]
fn lists_entries_with_stats_recursively() {
    let dir = temp_dir_create("osb-io-entries").unwrap();
    write_string(dir.join("b.txt"), "bb").unwrap();
    create_dir_all(dir.join("sub")).unwrap();
    write_string(dir.join("sub/c.txt"), "ccc").unwrap();

    let flat: Vec<String> = list_entries(&dir, false)
        .unwrap()
        .into_iter()
        .map(|entry| entry.path)
        .collect();
    assert_eq!(flat, vec!["b.txt", "sub"]);

    let deep = list_entries(&dir, true).unwrap();
    let paths: Vec<&str> = deep.iter().map(|entry| entry.path.as_str()).collect();
    assert_eq!(paths, vec!["b.txt", "sub", "sub/c.txt"]);
    assert_eq!(deep[2].name, "c.txt");
    assert_eq!(deep[2].stat.size, 3);
    assert!(deep[1].stat.is_dir);

    remove_file(dir.join("sub/c.txt")).unwrap();
    remove_dir(dir.join("sub")).unwrap();
    assert!(!exists(dir.join("sub")));
    remove_dir_all(&dir).unwrap();
}

#[test]
fn stats_and_times_in_memory_context() {
    let _guard = with_filesystem(FilesystemContext::Memory);
    let file = Path::new("/osb-io-memory-stat/x.bin");
    write(file, [1, 2, 3]).unwrap();
    let file_stat = stat(file).unwrap();
    assert!(file_stat.is_file);
    assert_eq!(file_stat.size, 3);
    assert!(file_stat.modified_ms.is_some());
    assert!(stat("/osb-io-memory-stat").unwrap().is_dir);

    set_modified_ms(file, 42.0).unwrap();
    assert_eq!(modified_ms(file).unwrap(), 42.0);
    append(file, [4]).unwrap();
    assert_eq!(read(file).unwrap(), vec![1, 2, 3, 4]);

    rename(file, "/osb-io-memory-stat/y.bin").unwrap();
    let entries = list_entries("/osb-io-memory-stat", true).unwrap();
    assert_eq!(entries.len(), 1);
    assert_eq!(entries[0].path, "y.bin");
    assert_eq!(
        absolute("/osb-io-memory-stat/../osb-io-memory-stat/y.bin").unwrap(),
        "/osb-io-memory-stat/y.bin"
    );
    remove_dir_all("/osb-io-memory-stat").unwrap();
}
