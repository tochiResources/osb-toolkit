//! Typed `serde::Deserialize` decoder for the binary wire format.
//!
//! The binary bridge can decode requests straight into typed `osb-api` models
//! instead of materializing a `serde_json::Value` tree first. The decoder also
//! keeps raw byte fields (`TAG_BYTES`) as byte buffers when the target type asks
//! for bytes, avoiding number-array copies.

use std::fmt;

use serde::de::value::StrDeserializer;
use serde::de::{self, DeserializeSeed, EnumAccess, MapAccess, SeqAccess, VariantAccess, Visitor};
use serde::Deserializer;

use crate::wire::{
    TAG_ARRAY, TAG_BYTES, TAG_F64, TAG_FALSE, TAG_I64, TAG_MAP, TAG_NULL, TAG_STR, TAG_TRUE,
    TAG_U64,
};

#[derive(Debug, Clone, PartialEq, Eq)]
pub struct WireDeError(pub String);

impl fmt::Display for WireDeError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(&self.0)
    }
}

impl std::error::Error for WireDeError {}

impl de::Error for WireDeError {
    fn custom<T: fmt::Display>(message: T) -> Self {
        WireDeError(message.to_string())
    }
}

/// The operation metadata read from the head of a binary request map.
#[derive(Debug, Default, Clone, PartialEq, Eq)]
pub struct RequestHead {
    pub op: Option<String>,
    pub op_id: Option<u32>,
    pub filesystem: Option<String>,
}

impl RequestHead {
    /// Resolves the operation name, preferring the string `op` when present.
    pub fn operation(&self) -> Option<String> {
        if let Some(op) = self.op.as_deref().filter(|op| !op.is_empty()) {
            return Some(op.to_string());
        }
        self.op_id
            .and_then(crate::op_ids::op_name)
            .map(str::to_string)
    }
}

#[derive(Clone, Copy)]
pub struct WireDeserializer<'de> {
    bytes: &'de [u8],
}

impl<'de> WireDeserializer<'de> {
    pub fn new(bytes: &'de [u8]) -> Self {
        Self { bytes }
    }

    fn error(message: impl Into<String>) -> WireDeError {
        WireDeError(message.into())
    }

    fn take(&mut self, count: usize) -> Result<&'de [u8], WireDeError> {
        if self.bytes.len() < count {
            return Err(Self::error("truncated wire value"));
        }
        let (head, tail) = self.bytes.split_at(count);
        self.bytes = tail;
        Ok(head)
    }

    fn read_u8(&mut self) -> Result<u8, WireDeError> {
        Ok(self.take(1)?[0])
    }

    fn read_len(&mut self) -> Result<usize, WireDeError> {
        let raw = self.take(4)?;
        Ok(u32::from_le_bytes([raw[0], raw[1], raw[2], raw[3]]) as usize)
    }

    fn read_i64(&mut self) -> Result<i64, WireDeError> {
        let raw: [u8; 8] = self.take(8)?.try_into().unwrap();
        Ok(i64::from_le_bytes(raw))
    }

    fn read_u64(&mut self) -> Result<u64, WireDeError> {
        let raw: [u8; 8] = self.take(8)?.try_into().unwrap();
        Ok(u64::from_le_bytes(raw))
    }

    fn read_f64(&mut self) -> Result<f64, WireDeError> {
        let raw: [u8; 8] = self.take(8)?.try_into().unwrap();
        Ok(f64::from_le_bytes(raw))
    }

    fn read_str_bytes(&mut self) -> Result<&'de str, WireDeError> {
        let len = self.read_len()?;
        let raw = self.take(len)?;
        std::str::from_utf8(raw).map_err(|error| Self::error(error.to_string()))
    }

    fn peek_tag(&self) -> Result<u8, WireDeError> {
        self.bytes
            .first()
            .copied()
            .ok_or_else(|| Self::error("truncated wire value tag"))
    }

    /// Consumes one complete wire value from the front of `self.bytes`.
    pub fn skip_value(&mut self) -> Result<(), WireDeError> {
        enum Frame {
            Array(usize),
            Map { remaining: usize, expect_key: bool },
        }
        let mut stack: Vec<Frame> = Vec::new();
        'value: loop {
            if let Some(Frame::Map { expect_key, .. }) = stack.last_mut() {
                if *expect_key {
                    let len = self.read_len()?;
                    self.take(len)?;
                    *expect_key = false;
                }
            }
            let tag = self.read_u8()?;
            match tag {
                TAG_NULL | TAG_FALSE | TAG_TRUE => {}
                TAG_I64 | TAG_U64 | TAG_F64 => {
                    self.take(8)?;
                }
                TAG_STR | TAG_BYTES => {
                    let len = self.read_len()?;
                    self.take(len)?;
                }
                TAG_ARRAY => {
                    let len = self.read_len()?;
                    if len > 0 {
                        stack.push(Frame::Array(len));
                        continue 'value;
                    }
                }
                TAG_MAP => {
                    let len = self.read_len()?;
                    if len > 0 {
                        stack.push(Frame::Map {
                            remaining: len,
                            expect_key: true,
                        });
                        continue 'value;
                    }
                }
                other => {
                    return Err(Self::error(format!("unknown wire value tag: {other}")));
                }
            }
            // A scalar or empty container completed: unwind/advance parents.
            loop {
                match stack.last_mut() {
                    None => return Ok(()),
                    Some(Frame::Array(remaining)) => {
                        if *remaining <= 1 {
                            stack.pop();
                            continue;
                        }
                        *remaining -= 1;
                        break;
                    }
                    Some(Frame::Map {
                        remaining,
                        expect_key,
                    }) => {
                        *remaining -= 1;
                        if *remaining == 0 {
                            stack.pop();
                            continue;
                        }
                        *expect_key = true;
                        break;
                    }
                }
            }
        }
    }

    /// Returns the raw bytes of one complete wire value and advances past it.
    pub fn read_raw_value(&mut self) -> Result<&'de [u8], WireDeError> {
        let start = self.bytes;
        self.skip_value()?;
        let consumed = start.len() - self.bytes.len();
        Ok(&start[..consumed])
    }
}

/// Sequence access over the shared cursor: each element is decoded in place,
/// so nested values are read once instead of being skipped to find their end
/// and then decoded again.
struct WireSeqAccess<'a, 'de> {
    de: &'a mut WireDeserializer<'de>,
    remaining: usize,
}

impl WireSeqAccess<'_, '_> {
    /// Skips elements the visitor left unread, keeping the cursor aligned.
    fn finish(&mut self) -> Result<(), WireDeError> {
        while self.remaining > 0 {
            self.remaining -= 1;
            self.de.skip_value()?;
        }
        Ok(())
    }
}

impl<'de> SeqAccess<'de> for WireSeqAccess<'_, 'de> {
    type Error = WireDeError;

    fn next_element_seed<T: DeserializeSeed<'de>>(
        &mut self,
        seed: T,
    ) -> Result<Option<T::Value>, WireDeError> {
        if self.remaining == 0 {
            return Ok(None);
        }
        self.remaining -= 1;
        seed.deserialize(&mut *self.de).map(Some)
    }

    fn size_hint(&self) -> Option<usize> {
        Some(self.remaining)
    }
}

/// Map access over the shared cursor (see [`WireSeqAccess`]).
struct WireMapAccess<'a, 'de> {
    de: &'a mut WireDeserializer<'de>,
    remaining: usize,
    /// A key was read whose value has not been decoded yet.
    value_pending: bool,
}

impl WireMapAccess<'_, '_> {
    /// Skips entries the visitor left unread, keeping the cursor aligned.
    fn finish(&mut self) -> Result<(), WireDeError> {
        if self.value_pending {
            self.value_pending = false;
            self.de.skip_value()?;
        }
        while self.remaining > 0 {
            self.remaining -= 1;
            let len = self.de.read_len()?;
            self.de.take(len)?;
            self.de.skip_value()?;
        }
        Ok(())
    }
}

impl<'de> MapAccess<'de> for WireMapAccess<'_, 'de> {
    type Error = WireDeError;

    fn next_key_seed<K: DeserializeSeed<'de>>(
        &mut self,
        seed: K,
    ) -> Result<Option<K::Value>, WireDeError> {
        if self.value_pending {
            self.value_pending = false;
            self.de.skip_value()?;
        }
        if self.remaining == 0 {
            return Ok(None);
        }
        self.remaining -= 1;
        let key = self.de.read_str_bytes()?;
        self.value_pending = true;
        seed.deserialize(StrDeserializer::<WireDeError>::new(key))
            .map(Some)
    }

    fn next_value_seed<V: DeserializeSeed<'de>>(
        &mut self,
        seed: V,
    ) -> Result<V::Value, WireDeError> {
        self.value_pending = false;
        seed.deserialize(&mut *self.de)
    }

    fn size_hint(&self) -> Option<usize> {
        Some(self.remaining)
    }
}

struct UnitEnumAccess<'de> {
    variant: &'de str,
}

struct UnitVariantAccess;

impl<'de> EnumAccess<'de> for UnitEnumAccess<'de> {
    type Error = WireDeError;
    type Variant = UnitVariantAccess;

    fn variant_seed<V: DeserializeSeed<'de>>(
        self,
        seed: V,
    ) -> Result<(V::Value, Self::Variant), WireDeError> {
        let value = seed.deserialize(StrDeserializer::<WireDeError>::new(self.variant))?;
        Ok((value, UnitVariantAccess))
    }
}

impl<'de> VariantAccess<'de> for UnitVariantAccess {
    type Error = WireDeError;

    fn unit_variant(self) -> Result<(), WireDeError> {
        Ok(())
    }

    fn newtype_variant_seed<T: DeserializeSeed<'de>>(
        self,
        _seed: T,
    ) -> Result<T::Value, WireDeError> {
        Err(WireDeError("unit variant carries no value".into()))
    }

    fn tuple_variant<V: Visitor<'de>>(
        self,
        _len: usize,
        _visitor: V,
    ) -> Result<V::Value, WireDeError> {
        Err(WireDeError("unit variant carries no tuple".into()))
    }

    fn struct_variant<V: Visitor<'de>>(
        self,
        _fields: &'static [&'static str],
        _visitor: V,
    ) -> Result<V::Value, WireDeError> {
        Err(WireDeError("unit variant carries no struct".into()))
    }
}

struct TaggedEnumAccess<'de> {
    variant: &'de str,
    value: &'de [u8],
}

struct TaggedVariantAccess<'de> {
    value: &'de [u8],
}

impl<'de> EnumAccess<'de> for TaggedEnumAccess<'de> {
    type Error = WireDeError;
    type Variant = TaggedVariantAccess<'de>;

    fn variant_seed<V: DeserializeSeed<'de>>(
        self,
        seed: V,
    ) -> Result<(V::Value, Self::Variant), WireDeError> {
        let value = seed.deserialize(StrDeserializer::<WireDeError>::new(self.variant))?;
        Ok((value, TaggedVariantAccess { value: self.value }))
    }
}

impl<'de> VariantAccess<'de> for TaggedVariantAccess<'de> {
    type Error = WireDeError;

    fn unit_variant(self) -> Result<(), WireDeError> {
        match self.value {
            [TAG_NULL] | [] => Ok(()),
            _ => Err(WireDeError("expected a null unit variant payload".into())),
        }
    }

    fn newtype_variant_seed<T: DeserializeSeed<'de>>(
        self,
        seed: T,
    ) -> Result<T::Value, WireDeError> {
        seed.deserialize(WireDeserializer::new(self.value))
    }

    fn tuple_variant<V: Visitor<'de>>(
        self,
        _len: usize,
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        WireDeserializer::new(self.value).deserialize_any(visitor)
    }

    fn struct_variant<V: Visitor<'de>>(
        self,
        _fields: &'static [&'static str],
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        WireDeserializer::new(self.value).deserialize_any(visitor)
    }
}

impl<'de> Deserializer<'de> for &mut WireDeserializer<'de> {
    type Error = WireDeError;

    fn deserialize_any<V: Visitor<'de>>(self, visitor: V) -> Result<V::Value, WireDeError> {
        let tag = self.read_u8()?;
        match tag {
            TAG_NULL => visitor.visit_unit(),
            TAG_FALSE => visitor.visit_bool(false),
            TAG_TRUE => visitor.visit_bool(true),
            TAG_I64 => visitor.visit_i64(self.read_i64()?),
            TAG_U64 => visitor.visit_u64(self.read_u64()?),
            TAG_F64 => visitor.visit_f64(self.read_f64()?),
            TAG_STR => {
                if self.bytes.len() < 4 {
                    return Err(WireDeError("truncated wire string".into()));
                }
                let len = self.read_len()?;
                let raw = self.take(len)?;
                let text =
                    std::str::from_utf8(raw).map_err(|error| WireDeError(error.to_string()))?;
                visitor.visit_borrowed_str(text)
            }
            TAG_BYTES => {
                let len = self.read_len()?;
                let raw = self.take(len)?;
                visitor.visit_borrowed_bytes(raw)
            }
            TAG_ARRAY => {
                let len = self.read_len()?;
                let mut access = WireSeqAccess {
                    de: self,
                    remaining: len,
                };
                let value = visitor.visit_seq(&mut access)?;
                access.finish()?;
                Ok(value)
            }
            TAG_MAP => {
                let len = self.read_len()?;
                let mut access = WireMapAccess {
                    de: self,
                    remaining: len,
                    value_pending: false,
                };
                let value = visitor.visit_map(&mut access)?;
                access.finish()?;
                Ok(value)
            }
            other => Err(WireDeError(format!("unknown wire value tag: {other}"))),
        }
    }

    fn deserialize_option<V: Visitor<'de>>(self, visitor: V) -> Result<V::Value, WireDeError> {
        if self.peek_tag()? == TAG_NULL {
            self.read_u8()?;
            visitor.visit_none()
        } else {
            visitor.visit_some(self)
        }
    }

    fn deserialize_unit<V: Visitor<'de>>(self, visitor: V) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_unit_struct<V: Visitor<'de>>(
        self,
        _name: &'static str,
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_newtype_struct<V: Visitor<'de>>(
        self,
        _name: &'static str,
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        visitor.visit_newtype_struct(self)
    }

    fn deserialize_seq<V: Visitor<'de>>(self, visitor: V) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_tuple<V: Visitor<'de>>(
        self,
        _len: usize,
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_tuple_struct<V: Visitor<'de>>(
        self,
        _name: &'static str,
        _len: usize,
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_map<V: Visitor<'de>>(self, visitor: V) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_struct<V: Visitor<'de>>(
        self,
        _name: &'static str,
        _fields: &'static [&'static str],
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_enum<V: Visitor<'de>>(
        self,
        _name: &'static str,
        _variants: &'static [&'static str],
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        let tag = self.read_u8()?;
        match tag {
            TAG_STR => {
                let variant = self.read_str_bytes()?;
                visitor.visit_enum(UnitEnumAccess { variant })
            }
            TAG_MAP => {
                let len = self.read_len()?;
                if len != 1 {
                    return Err(WireDeError(
                        "externally tagged wire enum must have one entry".into(),
                    ));
                }
                let variant = self.read_str_bytes()?;
                let raw = self.read_raw_value()?;
                visitor.visit_enum(TaggedEnumAccess {
                    variant,
                    value: raw,
                })
            }
            other => Err(WireDeError(format!(
                "expected a wire enum, found tag {other}"
            ))),
        }
    }

    fn deserialize_identifier<V: Visitor<'de>>(self, visitor: V) -> Result<V::Value, WireDeError> {
        self.deserialize_any(visitor)
    }

    fn deserialize_ignored_any<V: Visitor<'de>>(
        self,
        visitor: V,
    ) -> Result<V::Value, WireDeError> {
        self.skip_value()?;
        visitor.visit_unit()
    }

    serde::forward_to_deserialize_any! {
        bool i8 i16 i32 i64 i128 u8 u16 u32 u64 u128 f32 f64 char str string
        bytes byte_buf
    }
}

/// A by-value deserializer over one wire value (used for enum payloads);
/// forwards to the shared-cursor implementation.
macro_rules! forward_by_value {
    ($($method:ident($($arg:ident: $ty:ty),*)),* $(,)?) => {
        $(
            fn $method<V: Visitor<'de>>(
                mut self,
                $($arg: $ty,)*
                visitor: V,
            ) -> Result<V::Value, WireDeError> {
                (&mut self).$method($($arg,)* visitor)
            }
        )*
    };
}

impl<'de> Deserializer<'de> for WireDeserializer<'de> {
    type Error = WireDeError;

    forward_by_value! {
        deserialize_any(),
        deserialize_bool(),
        deserialize_i8(),
        deserialize_i16(),
        deserialize_i32(),
        deserialize_i64(),
        deserialize_i128(),
        deserialize_u8(),
        deserialize_u16(),
        deserialize_u32(),
        deserialize_u64(),
        deserialize_u128(),
        deserialize_f32(),
        deserialize_f64(),
        deserialize_char(),
        deserialize_str(),
        deserialize_string(),
        deserialize_bytes(),
        deserialize_byte_buf(),
        deserialize_option(),
        deserialize_unit(),
        deserialize_unit_struct(name: &'static str),
        deserialize_newtype_struct(name: &'static str),
        deserialize_seq(),
        deserialize_tuple(len: usize),
        deserialize_tuple_struct(name: &'static str, len: usize),
        deserialize_map(),
        deserialize_struct(name: &'static str, fields: &'static [&'static str]),
        deserialize_enum(name: &'static str, variants: &'static [&'static str]),
        deserialize_identifier(),
        deserialize_ignored_any(),
    }
}

/// Decodes a complete typed value directly from binary wire bytes in one pass.
pub fn from_wire_bytes<'de, T: serde::Deserialize<'de>>(bytes: &'de [u8]) -> Result<T, String> {
    let mut de = WireDeserializer::new(bytes);
    let value = T::deserialize(&mut de).map_err(|error| error.to_string())?;
    if !de.bytes.is_empty() {
        return Err("wire value has trailing bytes".to_string());
    }
    Ok(value)
}

/// Reads the top-level operation metadata from a binary request map without
/// building a value tree.
pub fn request_head(bytes: &[u8]) -> Result<RequestHead, String> {
    let mut de = WireDeserializer::new(bytes);
    let tag = de.peek_tag().map_err(|error| error.to_string())?;
    if tag != TAG_MAP {
        return Err("wire request must be a map".to_string());
    }
    de.read_u8().map_err(|error| error.to_string())?;
    let len = de.read_len().map_err(|error| error.to_string())?;
    let mut head = RequestHead::default();
    for _ in 0..len {
        let key = de.read_str_bytes().map_err(|error| error.to_string())?;
        let raw = de.read_raw_value().map_err(|error| error.to_string())?;
        match key {
            "op" => {
                let mut value = WireDeserializer::new(raw);
                if value.peek_tag().map_err(|error| error.to_string())? == TAG_STR {
                    value.read_u8().ok();
                    let text = value.read_str_bytes().map_err(|error| error.to_string())?;
                    head.op = Some(text.to_string());
                }
            }
            "opId" => {
                let mut value = WireDeserializer::new(raw);
                let id = match value.peek_tag().map_err(|error| error.to_string())? {
                    TAG_I64 => {
                        value.read_u8().ok();
                        value.read_i64().ok().and_then(|id| u32::try_from(id).ok())
                    }
                    TAG_U64 => {
                        value.read_u8().ok();
                        value.read_u64().ok().and_then(|id| u32::try_from(id).ok())
                    }
                    _ => None,
                };
                head.op_id = id;
            }
            "filesystem" => {
                let mut value = WireDeserializer::new(raw);
                if value.peek_tag().map_err(|error| error.to_string())? == TAG_STR {
                    value.read_u8().ok();
                    let text = value.read_str_bytes().map_err(|error| error.to_string())?;
                    head.filesystem = Some(text.to_string());
                }
            }
            _ => {}
        }
    }
    Ok(head)
}

/// Returns the raw wire bytes of a top-level map field.
pub fn raw_field<'de>(bytes: &'de [u8], field: &str) -> Result<Option<&'de [u8]>, String> {
    let mut de = WireDeserializer::new(bytes);
    if de.peek_tag().map_err(|error| error.to_string())? != TAG_MAP {
        return Err("wire request must be a map".to_string());
    }
    de.read_u8().map_err(|error| error.to_string())?;
    let len = de.read_len().map_err(|error| error.to_string())?;
    for _ in 0..len {
        let key = de.read_str_bytes().map_err(|error| error.to_string())?;
        let raw = de.read_raw_value().map_err(|error| error.to_string())?;
        if key == field {
            return Ok(Some(raw));
        }
    }
    Ok(None)
}

/// Reads an unsigned 32-bit integer field from a top-level request map.
pub fn field_u32(bytes: &[u8], field: &str) -> Result<Option<u32>, String> {
    let Some(raw) = raw_field(bytes, field)? else {
        return Ok(None);
    };
    let mut de = WireDeserializer::new(raw);
    let tag = de.peek_tag().map_err(|error| error.to_string())?;
    de.read_u8().map_err(|error| error.to_string())?;
    let value: u64 = match tag {
        TAG_I64 => u64::try_from(de.read_i64().map_err(|error| error.to_string())?)
            .map_err(|_| format!("field `{field}` is out of range"))?,
        TAG_U64 => de.read_u64().map_err(|error| error.to_string())?,
        TAG_F64 => {
            let number = de.read_f64().map_err(|error| error.to_string())?;
            if number.is_finite() && number >= 0.0 && number.fract() == 0.0 {
                number as u64
            } else {
                return Err(format!("field `{field}` must be an integer"));
            }
        }
        _ => return Err(format!("field `{field}` must be an integer")),
    };
    u32::try_from(value)
        .map(Some)
        .map_err(|_| format!("field `{field}` is out of range"))
}

/// Decodes one value from `bytes` for callers that only need the typed request.
pub fn decode_value_bytes<T: serde::de::DeserializeOwned>(bytes: &[u8]) -> Result<T, String> {
    from_wire_bytes(bytes)
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::wire::encode_value_bytes;
    use serde::{Deserialize, Serialize};

    #[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
    #[serde(rename_all = "camelCase")]
    struct Sample {
        name: String,
        #[serde(default)]
        count: Option<u32>,
        #[serde(default)]
        flag: bool,
        #[serde(default)]
        values: Vec<f64>,
        #[serde(with = "osb_api::binary", default)]
        bytes: Vec<u8>,
        #[serde(default)]
        mode: Mode,
        #[serde(default)]
        extra: Option<Unknown>,
    }

    #[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize)]
    #[serde(rename_all = "lowercase")]
    enum Mode {
        #[default]
        Auto,
        Fast(u32),
        Custom {
            factor: f64,
        },
    }

    #[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
    struct Unknown {
        anything: Vec<String>,
    }

    #[test]
    fn decodes_typed_structs_from_wire_bytes() {
        let sample = Sample {
            name: "hello".into(),
            count: Some(42),
            flag: true,
            values: vec![1.5, -2.0],
            bytes: vec![0, 127, 255],
            mode: Mode::Fast(7),
            extra: None,
        };
        let bytes = crate::wire_serde::to_wire_bytes(&sample).unwrap();
        let decoded: Sample = super::from_wire_bytes(&bytes).unwrap();
        assert_eq!(decoded, sample);
    }

    #[test]
    fn decodes_raw_bytes_tag_into_byte_vector() {
        let json = serde_json::json!({ "name": "x", "bytes": [1, 2, 3] });
        let bytes = encode_value_bytes(&json).unwrap();
        let decoded: Sample = super::from_wire_bytes(&bytes).unwrap();
        assert_eq!(decoded.name, "x");
        assert_eq!(decoded.bytes, vec![1, 2, 3]);
    }

    #[test]
    fn matches_json_decoding_for_struct_enums_and_defaults() {
        let json = serde_json::json!({
            "name": "x",
            "mode": { "custom": { "factor": 1.25 } },
        });
        let decoded: Sample = super::from_wire_bytes(&encode_value_bytes(&json).unwrap()).unwrap();
        assert_eq!(decoded.mode, Mode::Custom { factor: 1.25 });
        assert_eq!(decoded.count, None);
        assert!(!decoded.flag);
        let text = serde_json::to_string(&json).unwrap();
        let expected: Sample = serde_json::from_str(&text).unwrap();
        assert_eq!(decoded, expected);
    }

    #[test]
    fn decodes_unit_and_newtype_enum_variants() {
        let json = serde_json::json!({
            "name": "x",
            "mode": { "fast": 9 },
        });
        let decoded: Sample = super::from_wire_bytes(&encode_value_bytes(&json).unwrap()).unwrap();
        assert_eq!(decoded.mode, Mode::Fast(9));
        let json = serde_json::json!({ "name": "x", "mode": "auto" });
        let decoded: Sample = super::from_wire_bytes(&encode_value_bytes(&json).unwrap()).unwrap();
        assert_eq!(decoded.mode, Mode::Auto);
    }

    #[test]
    fn reads_request_head_without_full_value_decode() {
        let json = serde_json::json!({
            "op": "ImportPlan.create",
            "opId": 123u32,
            "filesystem": "memory",
            "storyboard": { "sprites": [1, 2, 3] }
        });
        let bytes = encode_value_bytes(&json).unwrap();
        let head = super::request_head(&bytes).unwrap();
        assert_eq!(head.op.as_deref(), Some("ImportPlan.create"));
        assert_eq!(head.op_id, Some(123));
        assert_eq!(head.filesystem.as_deref(), Some("memory"));
        assert_eq!(head.operation().as_deref(), Some("ImportPlan.create"));
    }

    #[test]
    fn malformed_and_arbitrary_wire_bytes_do_not_panic() {
        let seed = 0x1234_5678u32;
        let mut state = seed;
        for len in 0..64usize {
            let mut bytes = vec![0u8; len];
            for byte in &mut bytes {
                state = state.wrapping_mul(1_664_525).wrapping_add(1_013_904_223);
                *byte = (state >> 24) as u8;
            }
            let _ = super::request_head(&bytes);
            let _ = super::from_wire_bytes::<Sample>(&bytes);
            let _ = super::from_wire_bytes::<serde_json::Value>(&bytes);
        }
    }
}
