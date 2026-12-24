//! Serde helpers for raw byte model fields.
//!
//! JSON stays compatible (serde_json encodes bytes as arrays of numbers), while
//! the binary wire serializer encodes these fields with the compact `bytes` tag
//! instead of a number array.

use serde::de::{self, SeqAccess, Visitor};
use serde::{Deserializer, Serializer};

pub fn serialize<S>(value: &Vec<u8>, serializer: S) -> Result<S::Ok, S::Error>
where
    S: Serializer,
{
    serializer.serialize_bytes(value)
}

pub fn deserialize<'de, D>(deserializer: D) -> Result<Vec<u8>, D::Error>
where
    D: Deserializer<'de>,
{
    struct BytesVisitor;

    impl<'de> Visitor<'de> for BytesVisitor {
        type Value = Vec<u8>;

        fn expecting(&self, formatter: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
            formatter.write_str("a byte buffer or an array of byte values")
        }

        fn visit_bytes<E>(self, value: &[u8]) -> Result<Self::Value, E>
        where
            E: de::Error,
        {
            Ok(value.to_vec())
        }

        fn visit_byte_buf<E>(self, value: Vec<u8>) -> Result<Self::Value, E>
        where
            E: de::Error,
        {
            Ok(value)
        }

        fn visit_seq<A>(self, mut sequence: A) -> Result<Self::Value, A::Error>
        where
            A: SeqAccess<'de>,
        {
            let mut out = Vec::with_capacity(sequence.size_hint().unwrap_or(0).min(1_000_000));
            while let Some(byte) = sequence.next_element::<u8>()? {
                out.push(byte);
            }
            Ok(out)
        }
    }

    deserializer.deserialize_any(BytesVisitor)
}

#[cfg(test)]
mod tests {
    use serde::{Deserialize, Serialize};

    #[derive(Clone, Serialize, Deserialize, PartialEq, Eq, Debug)]
    struct Sample {
        #[serde(with = "crate::binary")]
        bytes: Vec<u8>,
    }

    #[test]
    fn json_round_trips_as_number_array() {
        let sample = Sample {
            bytes: vec![0, 1, 255],
        };
        let json = serde_json::to_string(&sample).unwrap();
        assert_eq!(json, r#"{"bytes":[0,1,255]}"#);
        assert_eq!(serde_json::from_str::<Sample>(&json).unwrap(), sample);
    }
}
