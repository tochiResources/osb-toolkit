//! Typed `serde::Serialize` encoder for the binary wire format.
//!
//! Handlers that already return typed `osb-api` structs can serialize straight
//! into the effective wire format without building an intermediate JSON string
//! or `serde_json::Value` tree.

use serde::{ser, Serialize};

use crate::wire::{
    TAG_ARRAY, TAG_BYTES, TAG_F64, TAG_FALSE, TAG_I64, TAG_MAP, TAG_NULL, TAG_STR, TAG_TRUE,
    TAG_U64,
};

#[derive(Debug)]
pub struct WireError(pub String);

impl std::fmt::Display for WireError {
    fn fmt(&self, formatter: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        formatter.write_str(&self.0)
    }
}

impl std::error::Error for WireError {}

impl From<String> for WireError {
    fn from(message: String) -> Self {
        WireError(message)
    }
}

impl ser::Error for WireError {
    fn custom<T: std::fmt::Display>(message: T) -> Self {
        WireError(message.to_string())
    }
}

fn write_len(out: &mut Vec<u8>, len: usize) -> Result<(), WireError> {
    let len = u32::try_from(len).map_err(|_| WireError("wire value is too large".to_string()))?;
    out.extend_from_slice(&len.to_le_bytes());
    Ok(())
}

fn write_key(out: &mut Vec<u8>, key: &str) -> Result<(), WireError> {
    write_len(out, key.len())?;
    out.extend_from_slice(key.as_bytes());
    Ok(())
}

fn write_str_value(out: &mut Vec<u8>, value: &str) -> Result<(), WireError> {
    out.push(TAG_STR);
    write_len(out, value.len())?;
    out.extend_from_slice(value.as_bytes());
    Ok(())
}

/// Serializes a typed value directly into the binary wire format.
pub fn to_wire_bytes<T: Serialize + ?Sized>(value: &T) -> Result<Vec<u8>, String> {
    let mut out = Vec::new();
    value
        .serialize(&mut WireSerializer { out: &mut out })
        .map_err(|error| error.0)?;
    Ok(out)
}

pub struct WireSerializer<'a> {
    out: &'a mut Vec<u8>,
}

pub struct CompoundSeq<'a> {
    out: &'a mut Vec<u8>,
    items: Vec<u8>,
    count: usize,
}

pub struct CompoundMap<'a> {
    entries: Vec<(String, Vec<u8>)>,
    out: &'a mut Vec<u8>,
    variant: Option<&'static str>,
}

impl<'a> ser::Serializer for &'a mut WireSerializer<'_> {
    type Ok = ();
    type Error = WireError;
    type SerializeSeq = CompoundSeq<'a>;
    type SerializeTuple = CompoundSeq<'a>;
    type SerializeTupleStruct = CompoundSeq<'a>;
    type SerializeTupleVariant = CompoundSeq<'a>;
    type SerializeMap = CompoundMap<'a>;
    type SerializeStruct = CompoundMap<'a>;
    type SerializeStructVariant = CompoundMap<'a>;

    fn is_human_readable(&self) -> bool {
        true
    }

    fn serialize_bool(self, value: bool) -> Result<(), WireError> {
        self.out.push(if value { TAG_TRUE } else { TAG_FALSE });
        Ok(())
    }

    fn serialize_i8(self, value: i8) -> Result<(), WireError> {
        self.serialize_i64(i64::from(value))
    }
    fn serialize_i16(self, value: i16) -> Result<(), WireError> {
        self.serialize_i64(i64::from(value))
    }
    fn serialize_i32(self, value: i32) -> Result<(), WireError> {
        self.serialize_i64(i64::from(value))
    }
    fn serialize_i64(self, value: i64) -> Result<(), WireError> {
        self.out.push(TAG_I64);
        self.out.extend_from_slice(&value.to_le_bytes());
        Ok(())
    }
    fn serialize_i128(self, value: i128) -> Result<(), WireError> {
        self.serialize_i64(i64::try_from(value).map_err(|_| WireError("i128 out of range".into()))?)
    }
    fn serialize_u8(self, value: u8) -> Result<(), WireError> {
        self.serialize_u64(u64::from(value))
    }
    fn serialize_u16(self, value: u16) -> Result<(), WireError> {
        self.serialize_u64(u64::from(value))
    }
    fn serialize_u32(self, value: u32) -> Result<(), WireError> {
        self.serialize_u64(u64::from(value))
    }
    fn serialize_u64(self, value: u64) -> Result<(), WireError> {
        if let Ok(value) = i64::try_from(value) {
            self.serialize_i64(value)
        } else {
            self.out.push(TAG_U64);
            self.out.extend_from_slice(&value.to_le_bytes());
            Ok(())
        }
    }
    fn serialize_u128(self, value: u128) -> Result<(), WireError> {
        self.serialize_u64(u64::try_from(value).map_err(|_| WireError("u128 out of range".into()))?)
    }
    fn serialize_f32(self, value: f32) -> Result<(), WireError> {
        self.serialize_f64(f64::from(value))
    }
    fn serialize_f64(self, value: f64) -> Result<(), WireError> {
        if value.is_finite() {
            self.out.push(TAG_F64);
            self.out.extend_from_slice(&value.to_le_bytes());
        } else {
            self.out.push(TAG_NULL);
        }
        Ok(())
    }
    fn serialize_char(self, value: char) -> Result<(), WireError> {
        self.serialize_str(&value.to_string())
    }
    fn serialize_str(self, value: &str) -> Result<(), WireError> {
        write_str_value(self.out, value)
    }
    fn serialize_bytes(self, value: &[u8]) -> Result<(), WireError> {
        self.out.push(TAG_BYTES);
        write_len(self.out, value.len())?;
        self.out.extend_from_slice(value);
        Ok(())
    }
    fn serialize_none(self) -> Result<(), WireError> {
        self.out.push(TAG_NULL);
        Ok(())
    }
    fn serialize_some<T: Serialize + ?Sized>(self, value: &T) -> Result<(), WireError> {
        value.serialize(self)
    }
    fn serialize_unit(self) -> Result<(), WireError> {
        self.out.push(TAG_NULL);
        Ok(())
    }
    fn serialize_unit_struct(self, _name: &'static str) -> Result<(), WireError> {
        self.serialize_unit()
    }
    fn serialize_unit_variant(
        self,
        _name: &'static str,
        _index: u32,
        variant: &'static str,
    ) -> Result<(), WireError> {
        self.serialize_str(variant)
    }
    fn serialize_newtype_struct<T: Serialize + ?Sized>(
        self,
        _name: &'static str,
        value: &T,
    ) -> Result<(), WireError> {
        value.serialize(self)
    }
    fn serialize_newtype_variant<T: Serialize + ?Sized>(
        self,
        _name: &'static str,
        _index: u32,
        variant: &'static str,
        value: &T,
    ) -> Result<(), WireError> {
        self.out.push(TAG_MAP);
        write_len(self.out, 1)?;
        write_key(self.out, variant)?;
        value.serialize(self)
    }
    fn serialize_seq(self, _len: Option<usize>) -> Result<Self::SerializeSeq, WireError> {
        Ok(CompoundSeq {
            out: self.out,
            items: Vec::new(),
            count: 0,
        })
    }
    fn serialize_tuple(self, len: usize) -> Result<Self::SerializeTuple, WireError> {
        let seq = self.serialize_seq(Some(len))?;
        // Tuple serializer writes into the same placeholder approach.
        Ok(seq)
    }
    fn serialize_tuple_struct(
        self,
        _name: &'static str,
        len: usize,
    ) -> Result<Self::SerializeTupleStruct, WireError> {
        self.serialize_seq(Some(len))
    }
    fn serialize_tuple_variant(
        self,
        _name: &'static str,
        _index: u32,
        variant: &'static str,
        len: usize,
    ) -> Result<Self::SerializeTupleVariant, WireError> {
        self.out.push(TAG_MAP);
        write_len(self.out, 1)?;
        write_key(self.out, variant)?;
        self.serialize_seq(Some(len))
    }
    fn serialize_map(self, _len: Option<usize>) -> Result<Self::SerializeMap, WireError> {
        Ok(CompoundMap {
            entries: Vec::new(),
            out: self.out,
            variant: None,
        })
    }
    fn serialize_struct(
        self,
        _name: &'static str,
        _len: usize,
    ) -> Result<Self::SerializeStruct, WireError> {
        Ok(CompoundMap {
            entries: Vec::new(),
            out: self.out,
            variant: None,
        })
    }
    fn serialize_struct_variant(
        self,
        _name: &'static str,
        _index: u32,
        variant: &'static str,
        _len: usize,
    ) -> Result<Self::SerializeStructVariant, WireError> {
        Ok(CompoundMap {
            entries: Vec::new(),
            out: self.out,
            variant: Some(variant),
        })
    }
}

impl ser::SerializeSeq for CompoundSeq<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_element<T: Serialize + ?Sized>(&mut self, value: &T) -> Result<(), WireError> {
        let encoded = to_wire_bytes(value)?;
        self.items.extend_from_slice(&encoded);
        self.count += 1;
        Ok(())
    }
    fn end(self) -> Result<(), WireError> {
        self.out.push(TAG_ARRAY);
        write_len(self.out, self.count)?;
        self.out.extend_from_slice(&self.items);
        Ok(())
    }
}

impl ser::SerializeTuple for CompoundSeq<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_element<T: Serialize + ?Sized>(&mut self, value: &T) -> Result<(), WireError> {
        ser::SerializeSeq::serialize_element(self, value)
    }
    fn end(self) -> Result<(), WireError> {
        ser::SerializeSeq::end(self)
    }
}

impl ser::SerializeTupleStruct for CompoundSeq<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_field<T: Serialize + ?Sized>(&mut self, value: &T) -> Result<(), WireError> {
        ser::SerializeSeq::serialize_element(self, value)
    }
    fn end(self) -> Result<(), WireError> {
        ser::SerializeSeq::end(self)
    }
}

impl ser::SerializeTupleVariant for CompoundSeq<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_field<T: Serialize + ?Sized>(&mut self, value: &T) -> Result<(), WireError> {
        ser::SerializeSeq::serialize_element(self, value)
    }
    fn end(self) -> Result<(), WireError> {
        ser::SerializeSeq::end(self)
    }
}

impl CompoundMap<'_> {
    fn finish(self) -> Result<(), WireError> {
        let write_map =
            |out: &mut Vec<u8>, entries: &[(String, Vec<u8>)]| -> Result<(), WireError> {
                out.push(TAG_MAP);
                write_len(out, entries.len())?;
                for (key, value) in entries {
                    write_key(out, key)?;
                    out.extend_from_slice(value);
                }
                Ok(())
            };
        if let Some(variant) = self.variant {
            self.out.push(TAG_MAP);
            write_len(self.out, 1)?;
            write_key(self.out, variant)?;
            write_map(self.out, &self.entries)?;
        } else {
            write_map(self.out, &self.entries)?;
        }
        Ok(())
    }
}

impl ser::SerializeMap for CompoundMap<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_key<T: Serialize + ?Sized>(&mut self, key: &T) -> Result<(), WireError> {
        let encoded = to_wire_bytes(key)?;
        let tag = encoded.first().copied().unwrap_or(TAG_NULL);
        if tag != TAG_STR {
            return Err(WireError("wire map keys must be strings".into()));
        }
        let len = u32::from_le_bytes(encoded[1..5].try_into().unwrap()) as usize;
        let name = std::str::from_utf8(&encoded[5..5 + len])
            .map_err(|error| WireError(error.to_string()))?
            .to_string();
        self.entries.push((name, Vec::new()));
        Ok(())
    }
    fn serialize_value<T: Serialize + ?Sized>(&mut self, value: &T) -> Result<(), WireError> {
        let encoded = to_wire_bytes(value)?;
        let entry = self
            .entries
            .last_mut()
            .ok_or_else(|| WireError("wire map value without key".into()))?;
        entry.1 = encoded;
        Ok(())
    }
    fn end(self) -> Result<(), WireError> {
        self.finish()
    }
}

impl ser::SerializeStruct for CompoundMap<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_field<T: Serialize + ?Sized>(
        &mut self,
        key: &'static str,
        value: &T,
    ) -> Result<(), WireError> {
        let encoded = to_wire_bytes(value)?;
        self.entries.push((key.to_string(), encoded));
        Ok(())
    }
    fn end(self) -> Result<(), WireError> {
        self.finish()
    }
}

impl ser::SerializeStructVariant for CompoundMap<'_> {
    type Ok = ();
    type Error = WireError;
    fn serialize_field<T: Serialize + ?Sized>(
        &mut self,
        key: &'static str,
        value: &T,
    ) -> Result<(), WireError> {
        let encoded = to_wire_bytes(value)?;
        self.entries.push((key.to_string(), encoded));
        Ok(())
    }
    fn end(self) -> Result<(), WireError> {
        self.finish()
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn matches_value_wire_encoding() {
        let value = serde_json::json!({
            "a": [1, "x", true, null],
            "b": -2,
            "c": 1.5,
            "nested": { "flag": false }
        });
        assert_eq!(
            to_wire_bytes(&value).unwrap(),
            crate::wire::encode_value_bytes(&value).unwrap()
        );
    }

    #[derive(Serialize)]
    enum Mode {
        Plain,
        Newtype(u32),
        Struct { value: f64 },
    }

    #[derive(Serialize)]
    struct Sample {
        mode: Mode,
        items: Vec<i64>,
        bytes: serde_bytes_compat::Bytes,
    }

    mod serde_bytes_compat {
        pub struct Bytes(pub Vec<u8>);
        impl serde::Serialize for Bytes {
            fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
                serializer.serialize_bytes(&self.0)
            }
        }
    }

    #[test]
    fn encodes_structs_enums_and_bytes() {
        let sample = Sample {
            mode: Mode::Plain,
            items: vec![1, -2],
            bytes: serde_bytes_compat::Bytes(vec![1, 2, 3]),
        };
        let decoded = crate::wire::decode_value(&to_wire_bytes(&sample).unwrap()).unwrap();
        assert_eq!(decoded["mode"], "Plain");
        assert_eq!(decoded["items"], serde_json::json!([1, -2]));
        assert_eq!(decoded["bytes"], serde_json::json!([1, 2, 3]));

        // Data-carrying variants decode to the same shape serde_json gives them.
        for mode in [Mode::Newtype(7), Mode::Struct { value: 1.5 }] {
            let expected = serde_json::to_value(&mode).unwrap();
            let decoded = crate::wire::decode_value(&to_wire_bytes(&mode).unwrap()).unwrap();
            assert_eq!(decoded, expected);
        }
    }
}
