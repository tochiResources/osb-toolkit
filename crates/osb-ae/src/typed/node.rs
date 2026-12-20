//! Read-only borrowed nodes over either the owned chunk tree ([`AepFile`])
//! or the flat [`TreeIndex`].

use crate::rifx;
use crate::tree::{AepFile, Chunk, EntryKind, TreeIndex};

/// A borrowed chunk from either tree representation.
#[derive(Debug, Clone, Copy)]
pub struct Node<'f, 'a> {
    pub(crate) kind: NodeKind<'f, 'a>,
}

#[derive(Debug, Clone, Copy)]
pub(crate) enum NodeKind<'f, 'a> {
    Chunk(&'f Chunk),
    Index { tree: &'f TreeIndex<'a>, at: usize },
}

impl<'f, 'a: 'f> Node<'f, 'a> {
    /// Wrap a chunk of the owned tree.
    pub fn from_chunk(chunk: &'f Chunk) -> Self {
        Node {
            kind: NodeKind::Chunk(chunk),
        }
    }

    /// Wrap an entry of the flat index.
    pub fn from_index(tree: &'f TreeIndex<'a>, at: usize) -> Option<Self> {
        tree.entries().get(at)?;
        Some(Node {
            kind: NodeKind::Index { tree, at },
        })
    }

    fn entry(&self) -> Option<&'f crate::tree::IndexEntry<'a>> {
        match self.kind {
            NodeKind::Chunk(_) => None,
            NodeKind::Index { tree, at } => tree.entries().get(at),
        }
    }

    /// The four-byte chunk id.
    pub fn id(self) -> [u8; 4] {
        match self.kind {
            NodeKind::Chunk(chunk) => chunk.id,
            NodeKind::Index { .. } => self.entry().map(|entry| entry.id).unwrap_or(*b"    "),
        }
    }

    /// The id as a lossy string.
    pub fn id_str(self) -> String {
        String::from_utf8_lossy(&self.id()).into_owned()
    }

    /// True when the chunk id equals `id`.
    pub fn is(self, id: &[u8; 4]) -> bool {
        &self.id() == id
    }

    /// The list type of a parsed or opaque `LIST`.
    pub fn list_type(self) -> Option<[u8; 4]> {
        match self.kind {
            NodeKind::Chunk(chunk) => chunk.list_type(),
            NodeKind::Index { .. } => self
                .entry()
                .filter(|entry| matches!(entry.kind, EntryKind::List | EntryKind::OpaqueList))
                .map(|entry| entry.list_type),
        }
    }

    /// True for a parsed or opaque list with this type.
    pub fn is_list(self, list_type: &[u8; 4]) -> bool {
        self.list_type() == Some(*list_type)
    }

    /// True when this is an opaque list (damaged or past the depth limit).
    pub fn is_opaque_list(self) -> bool {
        match self.kind {
            NodeKind::Chunk(chunk) => {
                matches!(chunk.body, crate::tree::Body::OpaqueList { .. })
            }
            NodeKind::Index { .. } => self
                .entry()
                .is_some_and(|entry| entry.kind == EntryKind::OpaqueList),
        }
    }

    /// The data bytes of a data chunk (or after a list type of an opaque list).
    pub fn bytes(self) -> Option<&'f [u8]> {
        match self.kind {
            NodeKind::Chunk(chunk) => chunk.bytes(),
            NodeKind::Index { .. } => {
                let entry = self.entry()?;
                matches!(entry.kind, EntryKind::Data | EntryKind::OpaqueList).then_some(entry.data)
            }
        }
    }

    /// Child chunks of a list or nested chunk.
    pub fn children(self) -> Nodes<'f, 'a> {
        match self.kind {
            NodeKind::Chunk(chunk) => Nodes {
                repr: NodesRepr::Slice(chunk.children().iter()),
            },
            NodeKind::Index { tree, at } => {
                let end = tree
                    .entries()
                    .get(at)
                    .map(|entry| entry.end as usize)
                    .unwrap_or(at.saturating_add(1));
                Nodes {
                    repr: NodesRepr::Index {
                        tree,
                        next: at.saturating_add(1),
                        end,
                    },
                }
            }
        }
    }

    /// The first child with this id.
    pub fn child(self, id: &[u8; 4]) -> Option<Node<'f, 'a>> {
        self.children().find(|child| child.is(id))
    }

    /// The first child list with this list type.
    pub fn child_list(self, list_type: &[u8; 4]) -> Option<Node<'f, 'a>> {
        self.children().find(|child| child.is_list(list_type))
    }

    /// Text of a data or `Utf8` child (see [`Chunk::text`]).
    pub fn text(self) -> String {
        match self.kind {
            NodeKind::Chunk(chunk) => chunk.text(),
            NodeKind::Index { .. } => match self.bytes() {
                Some(bytes) => rifx::block_text(bytes),
                None => self
                    .children()
                    .next()
                    .map(|child| child.text())
                    .unwrap_or_default(),
            },
        }
    }
}

/// Iterator over sibling nodes.
pub struct Nodes<'f, 'a> {
    repr: NodesRepr<'f, 'a>,
}

enum NodesRepr<'f, 'a> {
    Slice(std::slice::Iter<'f, Chunk>),
    Index {
        tree: &'f TreeIndex<'a>,
        next: usize,
        end: usize,
    },
}

impl<'f, 'a: 'f> Iterator for Nodes<'f, 'a> {
    type Item = Node<'f, 'a>;

    fn next(&mut self) -> Option<Self::Item> {
        match &mut self.repr {
            NodesRepr::Slice(iter) => iter.next().map(Node::from_chunk),
            NodesRepr::Index { tree, next, end } => {
                if *next >= *end {
                    return None;
                }
                let at = *next;
                let entry = tree.entries().get(at)?;
                *next = (entry.end as usize).max(at.saturating_add(1));
                Some(Node {
                    kind: NodeKind::Index { tree, at },
                })
            }
        }
    }
}

/// The top-level chunks and trailer of either tree representation.
#[derive(Debug, Clone, Copy)]
pub struct Root<'f, 'a> {
    pub(crate) kind: RootKind<'f, 'a>,
}

#[derive(Debug, Clone, Copy)]
pub(crate) enum RootKind<'f, 'a> {
    File(&'f AepFile),
    Index(&'f TreeIndex<'a>),
}

impl<'f, 'a: 'f> Root<'f, 'a> {
    /// Root of the owned chunk tree.
    pub fn of_file(file: &'f AepFile) -> Self {
        Root {
            kind: RootKind::File(file),
        }
    }

    /// Root of the flat index.
    pub fn of_index(index: &'f TreeIndex<'a>) -> Self {
        Root {
            kind: RootKind::Index(index),
        }
    }

    /// Top-level chunks.
    pub fn chunks(&self) -> Nodes<'f, 'a> {
        match self.kind {
            RootKind::File(file) => Nodes {
                repr: NodesRepr::Slice(file.chunks.iter()),
            },
            RootKind::Index(index) => Nodes {
                repr: NodesRepr::Index {
                    tree: index,
                    next: 0,
                    end: index.entries().len(),
                },
            },
        }
    }

    /// The first top-level chunk with this id.
    pub fn chunk(&self, id: &[u8; 4]) -> Option<Node<'f, 'a>> {
        self.chunks().find(|chunk| chunk.is(id))
    }

    /// The first top-level list of this type.
    pub fn list(&self, list_type: &[u8; 4]) -> Option<Node<'f, 'a>> {
        self.chunks().find(|chunk| chunk.is_list(list_type))
    }

    /// Bytes after the declared container end.
    pub fn trailer(&self) -> &'f [u8] {
        match self.kind {
            RootKind::File(file) => &file.trailer,
            RootKind::Index(index) => index.trailer(),
        }
    }

    /// The XMP packet in the trailer, when present.
    pub fn xmp(&self) -> Option<&'f [u8]> {
        let trailer = self.trailer();
        let start = trailer
            .windows(b"<?xpacket begin".len())
            .position(|window| window == b"<?xpacket begin")?;
        let rest = trailer.get(start..)?;
        let end = rest
            .windows(b"<?xpacket end".len())
            .position(|window| window == b"<?xpacket end")?;
        let tail = rest.get(end..)?;
        let close = tail.windows(2).position(|window| window == b"?>")?;
        rest.get(..end.checked_add(close)?.checked_add(2)?)
    }
}

impl<'f, 'a: 'f> From<&'f AepFile> for Root<'f, 'a> {
    fn from(file: &'f AepFile) -> Self {
        Root::of_file(file)
    }
}

impl<'f, 'a: 'f> From<&'f TreeIndex<'a>> for Root<'f, 'a> {
    fn from(index: &'f TreeIndex<'a>) -> Self {
        Root::of_index(index)
    }
}
