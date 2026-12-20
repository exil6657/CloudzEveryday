#!/usr/bin/env python3
"""Fast, dependency-free validation for the Sprint 01 item resource set."""
import json
import struct
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/cloudzeveryday"
ITEMS = ("digital_camera", "hip_pouch", "shoulder_bag", "large_backpack", "boombox")


def check(condition, message):
    if not condition:
        raise SystemExit(f"FAIL: {message}")


def main():
    localization = json.loads((ASSETS / "lang/en_us.json").read_text(encoding="utf-8"))
    check("itemGroup.cloudzeveryday.equipment" in localization, "creative tab localization missing")

    for name in ITEMS:
        definition_path = ASSETS / f"items/{name}.json"
        model_path = ASSETS / f"models/item/{name}.json"
        texture_path = ASSETS / f"textures/item/{name}.png"
        definition = json.loads(definition_path.read_text(encoding="utf-8"))
        model = json.loads(model_path.read_text(encoding="utf-8"))
        check(definition.get("model", {}).get("model") == f"cloudzeveryday:item/{name}",
              f"item definition does not point to expected model: {name}")
        check(model.get("textures", {}).get("layer0") == f"cloudzeveryday:item/{name}",
              f"item model does not point to expected texture: {name}")
        check(f"item.cloudzeveryday.{name}" in localization, f"localization missing: {name}")
        data = texture_path.read_bytes()
        check(data[:8] == b"\x89PNG\r\n\x1a\n", f"not a PNG: {texture_path}")
        width, height, bit_depth, color_type = struct.unpack(">IIBB", data[16:26])
        check((width, height, bit_depth, color_type) == (16, 16, 8, 6),
              f"expected 16x16 8-bit RGBA texture: {texture_path}")

    metadata = json.loads((ROOT / "src/main/resources/fabric.mod.json").read_text(encoding="utf-8"))
    check(metadata.get("id") == "cloudzeveryday", "wrong mod id")
    check("dev.cloudz.everyday.CloudzEveryday" in metadata.get("entrypoints", {}).get("main", []),
          "common entrypoint missing")
    check("dev.cloudz.everyday.client.CloudzEverydayClient" in metadata.get("entrypoints", {}).get("client", []),
          "client entrypoint missing")
    print(f"PASS: {len(ITEMS)} item definitions, models, textures, names, and mod metadata validated")


if __name__ == "__main__":
    main()
