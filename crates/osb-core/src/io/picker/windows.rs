//! Windows modern Explorer common-item dialog (`IFileOpenDialog`).

use std::path::PathBuf;

use windows::core::{HRESULT, PCWSTR};
use windows::Win32::Foundation::RPC_E_CHANGED_MODE;
use windows::Win32::System::Com::{
    CoCreateInstance, CoInitializeEx, CoTaskMemFree, CoUninitialize, CLSCTX_INPROC_SERVER,
    COINIT_APARTMENTTHREADED, COINIT_DISABLE_OLE1DDE,
};
use windows::Win32::UI::Shell::Common::COMDLG_FILTERSPEC;
use windows::Win32::UI::Shell::{
    FileOpenDialog, FileSaveDialog, IFileDialog, IFileOpenDialog, IShellItem,
    SHCreateItemFromParsingName, FOS_ALLOWMULTISELECT, FOS_FILEMUSTEXIST, FOS_FORCEFILESYSTEM,
    FOS_NOCHANGEDIR, FOS_NOREADONLYRETURN, FOS_OVERWRITEPROMPT, FOS_PATHMUSTEXIST, FOS_PICKFOLDERS,
    SIGDN_FILESYSPATH,
};

use super::{
    default_extension, filter_patterns, PickKind, PickerError, PickerOptions, PickerResult,
};

const ERROR_CANCELLED: u32 = 1223;

struct ComGuard {
    should_uninitialize: bool,
}

impl Drop for ComGuard {
    fn drop(&mut self) {
        if self.should_uninitialize {
            unsafe {
                CoUninitialize();
            }
        }
    }
}

fn init_com() -> PickerResult<ComGuard> {
    let hr = unsafe { CoInitializeEx(None, COINIT_APARTMENTTHREADED | COINIT_DISABLE_OLE1DDE) };
    if hr == RPC_E_CHANGED_MODE {
        return Err(PickerError::Backend(
            "the calling thread already uses COM with a different threading model".to_string(),
        ));
    }
    if hr.is_err() {
        return Err(PickerError::Backend(format!(
            "COM initialization failed: {}",
            windows::core::Error::from_hresult(hr)
        )));
    }
    Ok(ComGuard {
        should_uninitialize: true,
    })
}

pub(super) fn run(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    let hr = unsafe { CoInitializeEx(None, COINIT_APARTMENTTHREADED | COINIT_DISABLE_OLE1DDE) };
    if hr == RPC_E_CHANGED_MODE {
        // The caller's thread is already an MTA. Shell pickers want an STA,
        // so host the dialog on a fresh STA thread instead of forcing the
        // caller to change its COM apartment.
        let kind_value = kind;
        let options = options.clone();
        return std::thread::spawn(move || run_with_com(kind_value, multiple, &options))
            .join()
            .map_err(|_| PickerError::Backend("picker thread panicked".to_string()))?;
    }
    if hr.is_err() {
        return Err(PickerError::Backend(format!(
            "COM initialization failed: {}",
            windows::core::Error::from_hresult(hr)
        )));
    }
    let _guard = ComGuard {
        should_uninitialize: true,
    };
    if kind == PickKind::SaveFile {
        run_save_dialog(options)
    } else {
        run_dialog(kind, multiple, options)
    }
}

fn run_with_com(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    let _guard = init_com()?;
    if kind == PickKind::SaveFile {
        run_save_dialog(options)
    } else {
        run_dialog(kind, multiple, options)
    }
}

fn wide(text: &str) -> Vec<u16> {
    text.encode_utf16().chain(std::iter::once(0)).collect()
}

unsafe fn set_title(dialog: &IFileDialog, options: &PickerOptions) -> PickerResult<()> {
    if let Some(title) = options.title.as_deref().filter(|title| !title.is_empty()) {
        let title = wide(title);
        dialog
            .SetTitle(PCWSTR(title.as_ptr()))
            .map_err(|error| PickerError::Backend(error.to_string()))?;
    }
    Ok(())
}

unsafe fn set_initial_directory(dialog: &IFileDialog, options: &PickerOptions) {
    if let Some(directory) = options
        .initial_directory
        .as_ref()
        .filter(|path| path.is_dir())
    {
        let directory = wide(&directory.to_string_lossy());
        if let Ok(folder) =
            SHCreateItemFromParsingName::<_, _, IShellItem>(PCWSTR(directory.as_ptr()), None)
        {
            let _ = dialog.SetFolder(&folder);
        }
    }
}

unsafe fn set_file_types(dialog: &IFileDialog, options: &PickerOptions) -> PickerResult<()> {
    if options.filters.is_empty() {
        return Ok(());
    }
    let mut names: Vec<Vec<u16>> = Vec::with_capacity(options.filters.len());
    let mut specs: Vec<Vec<u16>> = Vec::with_capacity(options.filters.len());
    for filter in &options.filters {
        let name = if filter.name.trim().is_empty() {
            "Files".to_string()
        } else {
            filter.name.clone()
        };
        names.push(wide(&name));
        specs.push(wide(&filter_patterns(filter).join(";")));
    }
    let filter_specs: Vec<COMDLG_FILTERSPEC> = names
        .iter()
        .zip(specs.iter())
        .map(|(name, spec)| COMDLG_FILTERSPEC {
            pszName: PCWSTR(name.as_ptr()),
            pszSpec: PCWSTR(spec.as_ptr()),
        })
        .collect();
    dialog
        .SetFileTypes(&filter_specs)
        .map_err(|error| PickerError::Backend(error.to_string()))
}

fn run_dialog(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    let dialog: IFileOpenDialog =
        unsafe { CoCreateInstance(&FileOpenDialog, None, CLSCTX_INPROC_SERVER) }.map_err(
            |error| PickerError::Backend(format!("could not create the Explorer picker: {error}")),
        )?;

    unsafe {
        let base: &IFileDialog = &dialog;
        let mut dialog_options = base
            .GetOptions()
            .map_err(|error| PickerError::Backend(error.to_string()))?;
        dialog_options |= FOS_FORCEFILESYSTEM | FOS_PATHMUSTEXIST | FOS_NOCHANGEDIR;
        if multiple {
            dialog_options |= FOS_ALLOWMULTISELECT;
        }
        if kind == PickKind::Folders {
            dialog_options |= FOS_PICKFOLDERS;
        } else {
            dialog_options |= FOS_FILEMUSTEXIST;
        }
        base.SetOptions(dialog_options)
            .map_err(|error| PickerError::Backend(error.to_string()))?;
        set_title(base, options)?;
        set_initial_directory(base, options);
        if kind == PickKind::Files {
            set_file_types(base, options)?;
        }

        if let Err(error) = base.Show(None) {
            if error.code() == HRESULT::from_win32(ERROR_CANCELLED) {
                return Ok(Vec::new());
            }
            return Err(PickerError::Backend(format!(
                "Explorer picker failed: {error}"
            )));
        }

        if multiple {
            match dialog.GetResults() {
                Ok(results) => {
                    let count = results
                        .GetCount()
                        .map_err(|error| PickerError::Backend(error.to_string()))?;
                    let mut paths = Vec::with_capacity(count as usize);
                    for index in 0..count {
                        let item = results
                            .GetItemAt(index)
                            .map_err(|error| PickerError::Backend(error.to_string()))?;
                        paths.push(shell_item_path(&item)?);
                    }
                    Ok(paths)
                }
                Err(_) => {
                    let item = base
                        .GetResult()
                        .map_err(|error| PickerError::Backend(error.to_string()))?;
                    Ok(vec![shell_item_path(&item)?])
                }
            }
        } else {
            let item = base
                .GetResult()
                .map_err(|error| PickerError::Backend(error.to_string()))?;
            Ok(vec![shell_item_path(&item)?])
        }
    }
}

fn run_save_dialog(options: &PickerOptions) -> PickerResult<Vec<PathBuf>> {
    let dialog: IFileDialog =
        unsafe { CoCreateInstance(&FileSaveDialog, None, CLSCTX_INPROC_SERVER) }.map_err(
            |error| PickerError::Backend(format!("could not create the Save picker: {error}")),
        )?;

    unsafe {
        let mut dialog_options = dialog
            .GetOptions()
            .map_err(|error| PickerError::Backend(error.to_string()))?;
        dialog_options |= FOS_FORCEFILESYSTEM
            | FOS_PATHMUSTEXIST
            | FOS_NOCHANGEDIR
            | FOS_OVERWRITEPROMPT
            | FOS_NOREADONLYRETURN;
        dialog
            .SetOptions(dialog_options)
            .map_err(|error| PickerError::Backend(error.to_string()))?;
        set_title(&dialog, options)?;
        set_initial_directory(&dialog, options);
        set_file_types(&dialog, options)?;
        if let Some(name) = options
            .suggested_name
            .as_deref()
            .filter(|name| !name.trim().is_empty())
        {
            let name = wide(name);
            dialog
                .SetFileName(PCWSTR(name.as_ptr()))
                .map_err(|error| PickerError::Backend(error.to_string()))?;
        }
        if let Some(extension) = default_extension(&options.filters) {
            let extension = wide(&extension);
            let _ = dialog.SetDefaultExtension(PCWSTR(extension.as_ptr()));
        }

        if let Err(error) = dialog.Show(None) {
            if error.code() == HRESULT::from_win32(ERROR_CANCELLED) {
                return Ok(Vec::new());
            }
            return Err(PickerError::Backend(format!("Save picker failed: {error}")));
        }
        let item = dialog
            .GetResult()
            .map_err(|error| PickerError::Backend(error.to_string()))?;
        Ok(vec![shell_item_path(&item)?])
    }
}

fn shell_item_path(item: &IShellItem) -> PickerResult<PathBuf> {
    unsafe {
        let name = item
            .GetDisplayName(SIGDN_FILESYSPATH)
            .map_err(|error| PickerError::Backend(error.to_string()))?;
        let path = name
            .to_string()
            .map(PathBuf::from)
            .map_err(|error| PickerError::Backend(error.to_string()));
        CoTaskMemFree(Some(name.0 as *const core::ffi::c_void));
        path
    }
}
