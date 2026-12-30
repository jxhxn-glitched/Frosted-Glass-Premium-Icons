#!/usr/bin/env python3
"""Validate the icon-pack XML and artwork references using Python's standard library."""

from pathlib import Path
import sys
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
ASSET_FILTER = ROOT / "app/src/main/assets/appfilter.xml"
RESOURCE_FILTER = ROOT / "app/src/main/res/xml/appfilter.xml"
ARTWORK_DIR = ROOT / "app/src/main/res/drawable-nodpi"


def fail(message: str) -> None:
    print(f"ERROR: {message}")
    raise SystemExit(1)


def parse(path: Path) -> ET.Element:
    if not path.is_file():
        fail(f"Required file is missing: {path.relative_to(ROOT)}")
    try:
        return ET.parse(path).getroot()
    except ET.ParseError as error:
        fail(f"Invalid XML in {path.relative_to(ROOT)}: {error}")


def validate_filter(path: Path, artwork: set[str]) -> tuple[int, list[str]]:
    root = parse(path)
    components: list[str] = []
    missing: list[str] = []

    for item in root.findall("item"):
        component = item.get("component")
        drawable = item.get("drawable")
        if not component or not drawable:
            fail(f"An item in {path.relative_to(ROOT)} is missing component or drawable")
        components.append(component)
        if drawable not in artwork:
            missing.append(drawable)

    if len(components) != len(set(components)):
        duplicates = sorted({value for value in components if components.count(value) > 1})
        fail(f"Duplicate component mappings in {path.relative_to(ROOT)}: {duplicates}")

    for element_name in ("iconback", "iconmask", "iconupon"):
        element = root.find(element_name)
        if element is None:
            continue
        for attribute in ("img1", "img2", "img3"):
            drawable = element.get(attribute)
            if drawable and drawable not in artwork:
                missing.append(drawable)

    return len(components), missing


def main() -> int:
    if not ARTWORK_DIR.is_dir():
        fail("Icon artwork directory is missing")

    artwork = {path.stem for path in ARTWORK_DIR.glob("*.png")}
    if not artwork:
        fail("No PNG artwork was found in drawable-nodpi")

    asset_count, asset_missing = validate_filter(ASSET_FILTER, artwork)
    resource_count, resource_missing = validate_filter(RESOURCE_FILTER, artwork)

    if asset_missing or resource_missing:
        fail(
            "XML references artwork files that do not exist: "
            f"assets={sorted(set(asset_missing))}, "
            f"res/xml={sorted(set(resource_missing))}"
        )

    if ASSET_FILTER.read_bytes() != RESOURCE_FILTER.read_bytes():
        fail("assets/appfilter.xml and res/xml/appfilter.xml differ")

    print("Icon-pack validation passed.")
    print(f"Artwork PNG files: {len(artwork)}")
    print(f"App/activity mappings: {asset_count}")
    print("Both appfilter.xml copies are valid and identical.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
