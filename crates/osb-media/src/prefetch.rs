//! Renders export frames ahead of their encoder.
//!
//! Rendering (GPU or CPU compositing) and encoding (H.264, GIF, PNG, or the
//! ffmpeg pipe) take turns on one thread otherwise. Here a worker thread renders
//! the next frames while the caller encodes the current one, so an export takes
//! about as long as the slower of the two instead of their sum.

/// Frames rendered ahead of the encoder: enough to absorb jitter, few enough
/// to keep memory flat (each frame is `width * height * 4` bytes).
const FRAMES_AHEAD: usize = 3;

/// Calls `consume(index, rgba)` for frames `0..count` in order, with `render`
/// running ahead on a worker thread when `ahead` is set (and threads exist).
///
/// `render` must not depend on thread-local state other than the filesystem
/// context, which the worker copies from the caller. Progress reports belong in
/// `consume`, which runs on the caller's thread.
pub(crate) fn for_each_frame<E>(
    count: u64,
    ahead: bool,
    render: &(dyn Fn(u64) -> Vec<u8> + Sync),
    mut consume: impl FnMut(u64, Vec<u8>) -> Result<(), E>,
) -> Result<(), E> {
    #[cfg(not(target_arch = "wasm32"))]
    if ahead && count > 1 {
        let filesystem = osb_core::io::filesystem();
        return std::thread::scope(|scope| {
            let (sender, receiver) = std::sync::mpsc::sync_channel(FRAMES_AHEAD);
            scope.spawn(move || {
                osb_core::io::set_filesystem(filesystem);
                for index in 0..count {
                    // A closed channel means the encoder stopped (an error):
                    // stop rendering too.
                    if sender.send((index, render(index))).is_err() {
                        break;
                    }
                }
            });
            for (index, rgba) in receiver {
                consume(index, rgba)?;
            }
            Ok(())
        });
    }
    let _ = ahead;
    for index in 0..count {
        consume(index, render(index))?;
    }
    Ok(())
}

#[cfg(test)]
mod tests {
    use super::for_each_frame;

    #[test]
    fn delivers_every_frame_in_order() {
        for ahead in [false, true] {
            let mut seen = Vec::new();
            for_each_frame::<()>(50, ahead, &|index| vec![index as u8], |index, rgba| {
                assert_eq!(rgba, vec![index as u8]);
                seen.push(index);
                Ok(())
            })
            .unwrap();
            assert_eq!(seen, (0..50).collect::<Vec<_>>());
        }
    }

    #[test]
    fn stops_at_the_first_encoder_error() {
        let result = for_each_frame(1000, true, &|index| vec![index as u8], |index, _| {
            if index == 5 {
                Err(index)
            } else {
                Ok(())
            }
        });
        assert_eq!(result, Err(5));
    }
}
