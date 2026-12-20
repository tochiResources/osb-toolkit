//! Big-endian byte decoders shared by the typed view.

pub(crate) fn array<const N: usize>(data: &[u8], at: usize) -> Option<[u8; N]> {
    data.get(at..at.checked_add(N)?)?.try_into().ok()
}

pub(crate) fn be_u16(data: &[u8], at: usize) -> Option<u16> {
    array::<2>(data, at).map(u16::from_be_bytes)
}

pub(crate) fn be_u32(data: &[u8], at: usize) -> Option<u32> {
    array::<4>(data, at).map(u32::from_be_bytes)
}

pub(crate) fn be_i32(data: &[u8], at: usize) -> Option<i32> {
    array::<4>(data, at).map(i32::from_be_bytes)
}

pub(crate) fn be_f32(data: &[u8], at: usize) -> Option<f32> {
    array::<4>(data, at).map(f32::from_be_bytes)
}

pub(crate) fn be_f64(data: &[u8], at: usize) -> Option<f64> {
    array::<8>(data, at).map(f64::from_be_bytes)
}

pub(crate) fn le_u16(data: &[u8], at: usize) -> Option<u16> {
    array::<2>(data, at).map(u16::from_le_bytes)
}

pub(crate) fn le_u32(data: &[u8], at: usize) -> Option<u32> {
    array::<4>(data, at).map(u32::from_le_bytes)
}

pub(crate) fn until_nul(data: &[u8]) -> &[u8] {
    data.split(|byte| *byte == 0).next().unwrap_or(&[])
}

pub(crate) fn text(data: &[u8]) -> String {
    String::from_utf8_lossy(data).into_owned()
}

/// A NUL-terminated string starting at `at`, at most `max` bytes.
pub(crate) fn cstr(data: &[u8], at: usize, max: usize) -> Option<String> {
    let slice = data.get(at..at.checked_add(max)?)?;
    Some(text(until_nul(slice)))
}

pub(crate) fn doubles(data: &[u8], at: usize, count: usize) -> Option<Vec<f64>> {
    (0..count)
        .map(|index| be_f64(data, at.checked_add(index.checked_mul(8)?)?))
        .collect()
}
