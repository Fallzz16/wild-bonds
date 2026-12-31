"""Validate the remapped Wild Bonds distribution. Run from repository root."""
import json
from pathlib import Path
from zipfile import ZipFile

props = dict(line.split("=", 1) for line in Path("gradle.properties").read_text().splitlines()
             if "=" in line and not line.startswith("#"))
version = props["mod_version"]
jar = Path("build/libs") / (props["archives_base_name"] + "-" + version + ".jar")
with ZipFile(jar) as archive:
    names = archive.namelist()
    if archive.testzip() is not None or len(names) != len(set(names)):
        raise SystemExit("JAR corrupto ou com entradas duplicadas")
    meta = json.loads(archive.read("fabric.mod.json"))
    if (meta["id"], meta["version"], meta["license"]) != (
            "wildbonds", version, "LicenseRef-Wild-Bonds-Community-1.0"):
        raise SystemExit("Metadados de lançamento divergentes")
    for doc in ("LICENSE", "ASSETS_LICENSE.md", "CLA.md", "CREDITS.md", "THIRD_PARTY.md"):
        if archive.read("META-INF/wildbonds/" + doc) != Path(doc).read_bytes():
            raise SystemExit("Aviso ausente ou desatualizado: " + doc)
    for entry in names:
        if (entry.startswith(("dev/wildbonds/lab/", "dev/wildbonds/gametest/", "net/minecraft/",
                              "assets/minecraft/", "data/minecraft/"))
                or entry.endswith(("/Audit.class", "/LabLens.class", "/AtlasPhoto.class", ".jar"))
                or "BondGameTests" in entry):
            raise SystemExit("Entrada alheia ao mod: " + entry)
print("JAR validado:", jar)
