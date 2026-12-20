#!/usr/bin/env python3
"""Generate the tiny, hand-authored pixel-art item icons shipped with Sprint 01."""
from pathlib import Path
import struct
import zlib

OUT = Path(__file__).resolve().parents[1] / "src/main/resources/assets/cloudzeveryday/textures/item"
PALETTE = {
    "_": (0, 0, 0, 0),
    "o": (39, 36, 37, 255),   # outline
    "s": (102, 70, 47, 255),  # shaded leather
    "b": (143, 94, 54, 255),  # leather
    "h": (194, 143, 86, 255), # highlight
    "m": (51, 89, 112, 255),  # dark metal
    "c": (82, 157, 183, 255), # glass
    "w": (219, 190, 126, 255),# warm detail
    "r": (163, 65, 54, 255),  # accent
    "g": (89, 115, 65, 255),  # canvas
    "k": (25, 26, 29, 255),   # speaker grille
}


def canvas():
    return [["_" for _ in range(16)] for _ in range(16)]


def rect(p, x1, y1, x2, y2, color):
    for y in range(y1, y2 + 1):
        for x in range(x1, x2 + 1):
            p[y][x] = color


def outline_box(p, x1, y1, x2, y2, fill):
    rect(p, x1, y1, x2, y2, "o")
    rect(p, x1 + 1, y1 + 1, x2 - 1, y2 - 1, fill)


def png(path, pixels):
    raw = b"".join(b"\x00" + b"".join(bytes(PALETTE[c]) for c in row) for row in pixels)
    def chunk(kind, data):
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xffffffff)
    image = (b"\x89PNG\r\n\x1a\n"
             + chunk(b"IHDR", struct.pack(">2I5B", 16, 16, 8, 6, 0, 0, 0))
             + chunk(b"IDAT", zlib.compress(raw, 9))
             + chunk(b"IEND", b""))
    path.write_bytes(image)


def camera():
    p = canvas()
    outline_box(p, 2, 5, 13, 12, "m")
    rect(p, 4, 4, 7, 5, "o")
    rect(p, 5, 4, 6, 4, "h")
    rect(p, 10, 6, 11, 7, "w")
    rect(p, 5, 7, 10, 11, "o")
    rect(p, 6, 8, 9, 10, "c")
    rect(p, 7, 8, 8, 9, "h")
    p[11][10] = "r"
    return p


def pouch():
    p = canvas()
    rect(p, 1, 4, 14, 6, "o")
    rect(p, 2, 5, 13, 5, "h")
    outline_box(p, 3, 6, 12, 13, "b")
    rect(p, 4, 7, 11, 8, "h")
    rect(p, 6, 9, 9, 11, "s")
    rect(p, 7, 9, 8, 10, "w")
    rect(p, 4, 12, 11, 12, "s")
    return p


def shoulder_bag():
    p = canvas()
    rect(p, 4, 2, 5, 4, "o")
    rect(p, 5, 2, 6, 3, "h")
    rect(p, 6, 3, 7, 5, "o")
    rect(p, 7, 4, 9, 5, "s")
    outline_box(p, 3, 5, 13, 13, "g")
    rect(p, 4, 6, 12, 7, "h")
    outline_box(p, 5, 8, 11, 12, "b")
    rect(p, 7, 9, 9, 10, "w")
    rect(p, 7, 11, 9, 11, "s")
    return p


def backpack():
    p = canvas()
    rect(p, 3, 3, 4, 12, "s")
    rect(p, 11, 3, 12, 12, "s")
    outline_box(p, 4, 2, 11, 14, "g")
    rect(p, 5, 3, 10, 4, "h")
    outline_box(p, 5, 8, 10, 12, "b")
    rect(p, 6, 9, 9, 9, "h")
    rect(p, 7, 10, 8, 11, "s")
    rect(p, 6, 13, 9, 13, "s")
    return p


def boombox():
    p = canvas()
    outline_box(p, 1, 5, 14, 12, "m")
    rect(p, 4, 3, 11, 4, "o")
    rect(p, 5, 3, 10, 3, "h")
    for x in (3, 10):
        rect(p, x, 7, x + 3, 10, "o")
        rect(p, x + 1, 8, x + 2, 9, "k")
        p[8][x + 1] = "s"
    rect(p, 7, 6, 8, 6, "r")
    rect(p, 7, 11, 8, 11, "w")
    return p


if __name__ == "__main__":
    OUT.mkdir(parents=True, exist_ok=True)
    for name, make in {
        "digital_camera": camera,
        "hip_pouch": pouch,
        "shoulder_bag": shoulder_bag,
        "large_backpack": backpack,
        "boombox": boombox,
    }.items():
        png(OUT / f"{name}.png", make())
    print(f"Generated five 16x16 item textures in {OUT}")
