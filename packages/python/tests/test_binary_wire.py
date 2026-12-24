"""Binary wire codec and raw pull transport tests."""

from __future__ import annotations

import unittest

import osbtk
from osbtk import wire


class BinaryWireTests(unittest.TestCase):
    def test_matches_cross_language_conformance_vector(self) -> None:
        value = {"a": [1, "x", True, None], "b": -2, "c": 1.5}
        encoded = wire.encode_wire_value(value)
        self.assertEqual(
            encoded.hex(),
            "0903000000010000006108040000000301000000000000000601000000780200010000006203"
            "feffffffffffffff010000006305000000000000f83f",
        )
        self.assertEqual(wire.decode_wire_value(encoded), value)

    def test_round_trips_binary_frames(self) -> None:
        frame = wire.encode_wire_frame(wire.FRAME_RESULT, {"ok": True, "bytes": b"\x00\xff"})
        frames = wire.decode_wire_frames(frame)
        self.assertEqual(frames, [wire.RawFrame(wire.FRAME_RESULT, {"ok": True, "bytes": b"\x00\xff"})])

    def test_raw_client_pulls_operation_frames(self) -> None:
        client = osbtk.RawClient()
        frames = client.call({"op": "Engine.version"})
        result = next(frame for frame in frames if frame.kind == wire.FRAME_RESULT)
        self.assertEqual(result.value["version"], osbtk.version())

    def test_raw_generator_is_a_pull_iterator(self) -> None:
        generator = osbtk.RawClient().open({"op": "Engine.version"})
        kinds = [frame.kind for frame in generator]
        self.assertIn(wire.FRAME_RESULT, kinds)
        self.assertEqual(list(generator), [])

    def test_byte_model_fields_decode_as_bytes(self) -> None:
        packed = osbtk.exec_value(
            {"op": "Project.pack", "entries": [{"path": "a.txt", "bytes": b"hi"}]}
        )
        self.assertIsInstance(packed["bytes"], bytes)
        listing = osbtk.exec_value({"op": "Project.list", "bytes": packed["bytes"]})
        self.assertEqual(listing, {"entries": [{"path": "a.txt", "size": 2}]})


if __name__ == "__main__":
    unittest.main()
