import json
import re
from pathlib import Path

FILE = Path("src/main/resources/datapacks/Sengoku Biome Sorter/data/minecraft/dimension/overworld.json")

# A wooded_badlands entry whose erosion range starts at -1
PATTERN = re.compile(
    r'("biome"\s*:\s*")minecraft:wooded_badlands'
    r'("\s*,\s*"parameters"\s*:\s*\{[^{}]*?"erosion"\s*:\s*\[\s*-1(?:\.0+)?\s*,)'
)

text = FILE.read_bytes().decode("utf-8")
new_text, count = PATTERN.subn(r"\g<1>minecraft:jagged_peaks\g<2>", text)

json.loads(new_text)  # stop here if the result is not valid JSON
FILE.write_bytes(new_text.encode("utf-8"))
print(f"Changed {count} entries to minecraft:jagged_peaks")