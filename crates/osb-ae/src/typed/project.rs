//! Typed read-only view over the chunk tree: project, items, compositions,
//! layers, the property tree and keyframe lists.
//!
//! A view reads either the owned [`AepFile`] ([`Project::new`]) or the flat
//! [`TreeIndex`] ([`Project::from_index`]); both give the same answers. Every
//! accessor returns `None` or an empty value on damaged data.

use super::bytes::{be_u16, be_u32, doubles, text, until_nul};
use super::keys::{KeyLayout, KeyList};
use super::node::{Node, Root};
use crate::tree::{AepFile, TreeIndex};

/// The name a user gave a property or group (`tdsn/Utf8`), or `None` for the
/// sentinel `-_0_/-` and empty names.
pub(crate) fn user_name(node: Node<'_, '_>) -> Option<String> {
    let name = node.child(b"tdsn")?.child(b"Utf8")?.bytes().map(text)?;
    (!name.is_empty() && name != "-_0_/-").then_some(name)
}

/// The content of a `Utf8` child as text.
pub(crate) fn utf8_child(node: Node<'_, '_>) -> Option<String> {
    node.child(b"Utf8").and_then(Node::bytes).map(text)
}

/// A match name from a `tdmn` body.
fn match_name(body: &[u8]) -> String {
    text(until_nul(body))
}

fn match_name_is(body: &[u8], name: &str) -> bool {
    let bytes = until_nul(body);
    bytes == name.as_bytes()
        || (name.contains('\u{FFFD}') && String::from_utf8_lossy(bytes) == name)
}

/// The typed project view.
#[derive(Debug, Clone, Copy)]
pub struct Project<'f, 'a: 'f> {
    pub(crate) root: Root<'f, 'a>,
    pub(crate) fold: Node<'f, 'a>,
    pub(crate) effect_defs: Option<Node<'f, 'a>>,
}

impl<'f, 'a: 'f> Project<'f, 'a> {
    /// View of an owned chunk tree; `None` when it has no `LIST Fold`.
    pub fn new(file: &'f AepFile) -> Option<Self> {
        Self::of(Root::of_file(file))
    }

    /// View of a flat index; `None` when it has no `LIST Fold`.
    pub fn from_index(index: &'f TreeIndex<'a>) -> Option<Self> {
        Self::of(Root::of_index(index))
    }

    /// View of either tree.
    pub fn of(root: Root<'f, 'a>) -> Option<Self> {
        root.list(b"Fold").map(|fold| Project {
            root,
            fold,
            effect_defs: root.list(b"EfdG"),
        })
    }

    /// The underlying raw root node.
    pub fn raw(&self) -> Root<'f, 'a> {
        self.root
    }

    /// Top-level items in the project panel.
    pub fn items(&self) -> impl Iterator<Item = Item<'f, 'a>> + 'f {
        self.fold
            .children()
            .filter(|chunk| chunk.is_list(b"Item"))
            .map(|chunk| Item { chunk })
    }

    /// True when the root folder list could not be read as chunks.
    pub fn items_unreadable(&self) -> bool {
        self.fold.is_opaque_list()
    }

    /// Every item including those inside folders, depth-first.
    pub fn all_items(&self) -> Vec<Item<'f, 'a>> {
        let mut out = Vec::new();
        let mut stack: Vec<Item<'f, 'a>> = self.items().collect();
        stack.reverse();
        while let Some(item) = stack.pop() {
            let mut children: Vec<Item<'f, 'a>> = item.children().collect();
            children.reverse();
            out.push(item);
            stack.extend(children);
        }
        out
    }

    /// The project settings (`nhed`, colour chunks, time display).
    pub fn settings(&self) -> super::settings::ProjectSettings {
        super::settings::ProjectSettings::of(self.root)
    }

    /// Project-level effect definitions.
    pub fn effect_defs(&self) -> Option<Node<'f, 'a>> {
        self.effect_defs
    }
}

/// What a project item is (the first 16-bit word of `idta`).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum ItemKind {
    Folder,
    Composition,
    Footage,
    Other(u16),
}

/// A project item (`LIST Item`).
#[derive(Debug, Clone, Copy)]
pub struct Item<'f, 'a: 'f> {
    pub(crate) chunk: Node<'f, 'a>,
}

impl<'f, 'a: 'f> Item<'f, 'a> {
    pub fn chunk(&self) -> Node<'f, 'a> {
        self.chunk
    }

    pub fn kind(&self) -> Option<ItemKind> {
        let idta = self.chunk.child(b"idta")?.bytes()?;
        Some(match be_u16(idta, 0)? {
            1 => ItemKind::Folder,
            4 => ItemKind::Composition,
            7 => ItemKind::Footage,
            other => ItemKind::Other(other),
        })
    }

    pub fn name(&self) -> Option<String> {
        utf8_child(self.chunk).filter(|name| !name.is_empty())
    }

    pub fn children(&self) -> impl Iterator<Item = Item<'f, 'a>> + 'f {
        self.chunk
            .child_list(b"Sfdr")
            .into_iter()
            .flat_map(Node::children)
            .filter(|child| child.is_list(b"Item"))
            .map(|chunk| Item { chunk })
    }

    pub fn has_folder_contents(&self) -> bool {
        self.chunk.child_list(b"Sfdr").is_some()
    }

    pub fn folder_contents_unreadable(&self) -> bool {
        self.chunk
            .child_list(b"Sfdr")
            .is_some_and(|node| node.is_opaque_list())
    }

    pub fn comp(&self) -> Option<Comp<'f, 'a>> {
        self.chunk.child(b"cdta").map(|_| Comp { item: self.chunk })
    }
}

/// Composition time base.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct TimeBase {
    pub frame_duration: u32,
    pub timescale: u32,
}

impl TimeBase {
    pub fn frame_rate(&self) -> Option<f64> {
        (self.frame_duration != 0)
            .then(|| f64::from(self.timescale) / f64::from(self.frame_duration))
    }

    pub fn seconds(&self, units: i32) -> Option<f64> {
        (self.timescale != 0).then(|| f64::from(units) / f64::from(self.timescale))
    }
}

/// A composition item.
#[derive(Debug, Clone, Copy)]
pub struct Comp<'f, 'a: 'f> {
    pub(crate) item: Node<'f, 'a>,
}

impl<'f, 'a: 'f> Comp<'f, 'a> {
    pub fn time_base(&self) -> Option<TimeBase> {
        let cdta = self.item.child(b"cdta")?.bytes()?;
        if cdta.get(0..4) == Some(&[0, 1, 0, 1][..]) {
            let time_scale = u32::from(be_u16(cdta, 5)?) * 256 + u32::from(*cdta.get(7)?);
            Some(TimeBase {
                frame_duration: time_scale.max(1),
                timescale: be_u32(cdta, 8)?,
            })
        } else {
            Some(TimeBase {
                frame_duration: be_u32(cdta, 4)?,
                timescale: be_u32(cdta, 8)?,
            })
        }
    }

    pub fn layers(&self) -> impl Iterator<Item = Layer<'f, 'a>> + 'f {
        self.item
            .children()
            .filter(|child| child.is_list(b"Layr"))
            .map(|chunk| Layer { chunk })
    }
}

/// A layer (`LIST Layr`).
#[derive(Debug, Clone, Copy)]
pub struct Layer<'f, 'a: 'f> {
    pub(crate) chunk: Node<'f, 'a>,
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    pub fn chunk(&self) -> Node<'f, 'a> {
        self.chunk
    }

    pub fn name(&self) -> Option<String> {
        utf8_child(self.chunk).filter(|name| !name.is_empty())
    }

    pub fn is_three_d(&self) -> Option<bool> {
        let ldta = self.chunk.child(b"ldta")?.bytes()?;
        Some(ldta.get(38)? & 0x04 != 0)
    }

    pub fn properties(&self) -> Option<PropGroup<'f, 'a>> {
        self.chunk
            .child_list(b"tdgp")
            .map(|chunk| PropGroup { chunk })
    }
}

/// A node of the property tree.
#[derive(Debug, Clone, Copy)]
pub enum PropNode<'f, 'a: 'f> {
    Group(PropGroup<'f, 'a>),
    Property(Property<'f, 'a>),
    Other(Node<'f, 'a>),
}

impl<'f, 'a: 'f> PropNode<'f, 'a> {
    fn of(chunk: Node<'f, 'a>) -> Self {
        if chunk.is_list(b"tdgp") {
            PropNode::Group(PropGroup { chunk })
        } else if chunk.is_list(b"tdbs") {
            PropNode::Property(Property { chunk })
        } else {
            PropNode::Other(chunk)
        }
    }
}

/// A match name with the node it names.
#[derive(Debug, Clone)]
pub struct PropEntry<'f, 'a: 'f> {
    pub match_name: String,
    pub node: PropNode<'f, 'a>,
}

/// A property group (`LIST tdgp`).
#[derive(Debug, Clone, Copy)]
pub struct PropGroup<'f, 'a: 'f> {
    pub(crate) chunk: Node<'f, 'a>,
}

impl<'f, 'a: 'f> PropGroup<'f, 'a> {
    pub fn from_chunk(chunk: Node<'f, 'a>) -> Option<Self> {
        chunk.is_list(b"tdgp").then_some(PropGroup { chunk })
    }

    pub fn chunk(&self) -> Node<'f, 'a> {
        self.chunk
    }

    pub fn user_name(&self) -> Option<String> {
        user_name(self.chunk)
    }

    pub fn flags(&self) -> Option<u32> {
        be_u32(self.chunk.child(b"tdsb")?.bytes()?, 0)
    }

    /// Entries in file order.
    pub fn entries(&self) -> Vec<PropEntry<'f, 'a>> {
        let mut out = Vec::new();
        let mut pending: Option<String> = None;
        for child in self.chunk.children() {
            if child.is(b"tdmn") {
                pending = child.bytes().map(match_name);
            } else if child.id() == *b"LIST" {
                if let Some(name) = pending.take() {
                    out.push(PropEntry {
                        match_name: name,
                        node: PropNode::of(child),
                    });
                }
            }
        }
        out
    }

    pub fn names(&self) -> Vec<String> {
        self.entries()
            .into_iter()
            .map(|entry| entry.match_name)
            .collect()
    }

    /// First entry with this match name.
    pub fn get(&self, name: &str) -> Option<PropNode<'f, 'a>> {
        let mut pending: Option<&[u8]> = None;
        for child in self.chunk.children() {
            if child.is(b"tdmn") {
                pending = child.bytes();
            } else if child.id() == *b"LIST" {
                if let Some(body) = pending.take() {
                    if match_name_is(body, name) {
                        return Some(PropNode::of(child));
                    }
                }
            }
        }
        None
    }

    /// Follows a path of match names through nested groups.
    pub fn find(&self, path: &[&str]) -> Option<PropNode<'f, 'a>> {
        let (first, rest) = path.split_first()?;
        let node = self.get(first)?;
        if rest.is_empty() {
            return Some(node);
        }
        match node {
            PropNode::Group(group) => group.find(rest),
            _ => None,
        }
    }

    /// All nested groups/properties in file order, including entries reached
    /// through a `parT` block sequence.
    pub fn sub_group(&self, name: &str) -> Option<PropGroup<'f, 'a>> {
        match self.get(name)? {
            PropNode::Group(group) => Some(group),
            _ => None,
        }
    }
}

/// A property (`LIST tdbs`).
#[derive(Debug, Clone, Copy)]
pub struct Property<'f, 'a: 'f> {
    pub(crate) chunk: Node<'f, 'a>,
}

impl<'f, 'a: 'f> Property<'f, 'a> {
    pub fn from_chunk(chunk: Node<'f, 'a>) -> Option<Self> {
        chunk.is_list(b"tdbs").then_some(Property { chunk })
    }

    pub fn chunk(&self) -> Node<'f, 'a> {
        self.chunk
    }

    pub fn user_name(&self) -> Option<String> {
        user_name(self.chunk)
    }

    pub fn header(&self) -> Option<&'f [u8]> {
        self.chunk.child(b"tdb4")?.bytes()
    }

    pub fn dims(&self) -> Option<u8> {
        let header = self.header()?;
        let value = be_u16(header, 2)?;
        u8::try_from(value).ok()
    }

    pub fn is_animated(&self) -> bool {
        self.chunk.child_list(b"list").is_some()
    }

    pub fn static_value(&self) -> Option<Vec<f64>> {
        let dims = usize::from(self.dims()?);
        let cdat = self.chunk.child(b"cdat")?.bytes()?;
        doubles(cdat, 0, dims)
    }

    pub fn keys(&self) -> Option<KeyList<'f>> {
        let list = KeyList::from_chunk(self.chunk.child_list(b"list")?)?;
        let header = self.header();
        let size = list.header.record_size;
        let layout = header.and_then(|header| {
            let components = *header.get(3)?;
            let n = u32::from(components);
            let (spatial_size, plain_size) = (56 + 24 * n, 8 + 40 * n);
            let spatial = if size == spatial_size && size != plain_size {
                true
            } else if size == plain_size && size != spatial_size {
                false
            } else {
                *header.get(7)? != 0
            };
            Some(KeyLayout {
                components,
                spatial,
            })
        });
        Some(KeyList { layout, ..list })
    }
}

/// A marker with its comment and cue fields.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct Marker {
    pub time_seconds: f64,
    pub time_units: i32,
    pub comment: String,
    pub duration_seconds: Option<f64>,
    pub chapter: String,
    pub url: String,
    pub frame_target: String,
    pub cue_point_name: String,
    pub label: Option<u8>,
    pub cue_type: Option<CueType>,
    pub cue_params: Vec<(String, String)>,
}

/// The cue point type of a marker.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum CueType {
    Event,
    Navigation,
    Other(u32),
}

fn find_list<'f, 'a: 'f>(node: Node<'f, 'a>, list_type: &[u8; 4]) -> Option<Node<'f, 'a>> {
    if node.is_list(list_type) {
        return Some(node);
    }
    let mut stack = vec![node];
    while let Some(current) = stack.pop() {
        if current.is_list(list_type) {
            return Some(current);
        }
        let mut children: Vec<_> = current.children().collect();
        children.reverse();
        stack.extend(children);
    }
    None
}

fn markers_in<'f, 'a: 'f>(holder: Node<'f, 'a>) -> Vec<Marker> {
    let mrst = if holder.is_list(b"Layr") {
        holder
            .child_list(b"tdgp")
            .and_then(|root| find_list(root, b"mrst"))
    } else {
        find_list(holder, b"mrst")
    };
    let Some(mrst) = mrst else {
        return Vec::new();
    };
    let Some(property) = mrst.child_list(b"tdbs").and_then(Property::from_chunk) else {
        return Vec::new();
    };
    let Some(keys) = property.keys() else {
        return Vec::new();
    };
    let scale = property.time_scale().unwrap_or(0);
    let mut details = Vec::new();
    let mut stack = vec![mrst];
    while let Some(node) = stack.pop() {
        if node.is_list(b"Nmrd") {
            details.push(node);
            continue;
        }
        let mut children: Vec<_> = node.children().collect();
        children.reverse();
        stack.extend(children);
    }
    keys.keyframes()
        .zip(details)
        .filter_map(|(key, nmrd)| {
            let time_units = key.time_units()?;
            let mut strings = nmrd
                .children()
                .filter(|child| child.is(b"Utf8"))
                .map(|child| child.bytes().map(text).unwrap_or_default());
            let mut next = || strings.next().unwrap_or_default();
            let (comment, chapter, url, frame_target, cue_point_name) =
                (next(), next(), next(), next(), next());
            let extras: Vec<String> = strings.collect();
            let header = nmrd.child(b"NmHd").and_then(Node::bytes);
            let duration_seconds = header.and_then(|bytes| {
                let (duration, per_second) = (be_u32(bytes, 8)?, be_u32(bytes, 12)?);
                (per_second != 0).then(|| f64::from(duration) / f64::from(per_second))
            });
            let pairs = header
                .and_then(|bytes| be_u32(bytes, 4))
                .and_then(|count| usize::try_from(count).ok())
                .unwrap_or(0);
            let cue_params = extras
                .as_chunks::<2>()
                .0
                .iter()
                .take(pairs)
                .map(|[k, v]| (k.clone(), v.clone()))
                .collect();
            let cue_type = header
                .and_then(|bytes| be_u32(bytes, 0))
                .map(|kind| match kind {
                    4 => CueType::Event,
                    5 => CueType::Navigation,
                    other => CueType::Other(other),
                });
            Some(Marker {
                time_seconds: key.seconds(scale).unwrap_or(0.0),
                time_units,
                comment,
                duration_seconds,
                chapter,
                url,
                frame_target,
                cue_point_name,
                label: header.and_then(|bytes| bytes.get(16).copied()),
                cue_type,
                cue_params,
            })
        })
        .collect()
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    /// The layer's markers (`mrst`).
    pub fn markers(&self) -> Vec<Marker> {
        markers_in(self.chunk)
    }
}

impl<'f, 'a: 'f> Comp<'f, 'a> {
    /// The composition's markers (`SecL` / `mrst`).
    pub fn markers(&self) -> Vec<Marker> {
        self.item
            .child_list(b"SecL")
            .map(markers_in)
            .unwrap_or_default()
    }
}
