//! The live storyboard runtime the generated [`osb_client`](crate::osb_client)
//! clients run on: one native engine instance, driven by typed JSON requests.

use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::client::parse;
use crate::error::Error;

/// Global options for the runtime that
/// [`create_storyboard_with`](crate::osb_client::create_storyboard_with) initializes.
#[derive(Clone, Debug)]
pub struct StoryboardOptions {
    /// The shared generator context options (including width and height).
    pub context: crate::osb_client::GeneratorContextOptions,
    /// Whether to dispose the runtime after the callback completes (default
    /// `true`). Set to `false` to keep the runtime alive for the caller.
    pub dispose: bool,
}

impl Default for StoryboardOptions {
    fn default() -> Self {
        StoryboardOptions {
            context: crate::osb_client::GeneratorContextOptions::default(),
            dispose: true,
        }
    }
}

impl StoryboardOptions {
    /// Creates storyboard options with the given width and height.
    pub fn new(width: f64, height: f64) -> Self {
        let mut options = Self::default();
        options.context.width = Some(width);
        options.context.height = Some(height);
        options
    }

    /// Creates storyboard options with the given width and default height.
    pub fn with_width(width: f64) -> Self {
        Self::new(width, 480.0)
    }
}

impl From<f64> for StoryboardOptions {
    fn from(width: f64) -> Self {
        Self::with_width(width)
    }
}

impl From<(f64, f64)> for StoryboardOptions {
    fn from((width, height): (f64, f64)) -> Self {
        Self::new(width, height)
    }
}

impl std::ops::Deref for StoryboardOptions {
    type Target = crate::osb_client::GeneratorContextOptions;

    fn deref(&self) -> &Self::Target {
        &self.context
    }
}

impl std::ops::DerefMut for StoryboardOptions {
    fn deref_mut(&mut self) -> &mut Self::Target {
        &mut self.context
    }
}

/// An SDK object that owns native resources and can be explicitly disposed.
pub trait Disposable {
    /// Releases the object's resources. Equivalent to dropping it.
    fn dispose(self);
}

/// A generator object lookup key: a numeric index or a name.
#[derive(Clone, Debug, PartialEq, Eq)]
pub enum ObjectLookup {
    /// Look up by numeric index.
    Index(usize),
    /// Look up by object name.
    Name(String),
}

/// Converts a name or integer index into an [`ObjectLookup`].
pub trait IntoObjectLookup {
    /// Converts the value into an object lookup key.
    fn into_object_lookup(self) -> ObjectLookup;
}

impl IntoObjectLookup for &str {
    fn into_object_lookup(self) -> ObjectLookup {
        ObjectLookup::Name(self.to_string())
    }
}
impl IntoObjectLookup for String {
    fn into_object_lookup(self) -> ObjectLookup {
        ObjectLookup::Name(self)
    }
}
impl IntoObjectLookup for &String {
    fn into_object_lookup(self) -> ObjectLookup {
        ObjectLookup::Name(self.clone())
    }
}
macro_rules! impl_object_index_lookup {
    ($($ty:ty),* $(,)?) => {
        $(impl IntoObjectLookup for $ty {
            fn into_object_lookup(self) -> ObjectLookup {
                ObjectLookup::Index(self as usize)
            }
        })*
    };
}
impl_object_index_lookup!(usize, isize, u8, u16, u32, u64, i8, i16, i32, i64);

/// A live storyboard runtime bound to the native engine. The generated
/// [`osb_client::Generator`](crate::osb_client::Generator) owns one; use its typed
/// methods instead of calling [`Runtime::exec`] directly.
pub struct Runtime {
    inner: osb_native::OsbTKRuntime,
}

impl Disposable for Runtime {
    fn dispose(self) {
        let _ = self;
    }
}

impl Runtime {
    /// Creates a runtime of the given storyboard resolution.
    pub fn new(width: f32, height: f32) -> Self {
        Runtime {
            inner: osb_native::OsbTKRuntime::new(width, height),
        }
    }

    /// Runs a typed JSON request against this runtime.
    pub fn exec<T: DeserializeOwned>(&mut self, mut request: Value) -> Result<T, Error> {
        if let Some(object) = request.as_object_mut() {
            object.insert(
                "filesystem".to_string(),
                json!(osb_core::io::filesystem().as_str()),
            );
        }
        parse(&osb_native::runtime_exec(
            &mut self.inner,
            &request.to_string(),
        ))
    }
}
