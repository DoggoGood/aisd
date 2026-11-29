from pathlib import Path


directory = Path(__file__).resolve().parent
input_path = directory / "stolice.txt"
output_path = directory / "cities.txt"

cities = set()
for line_number, line in enumerate(input_path.read_text(encoding="utf-8").splitlines(), start=1):
    if not line.strip():
        continue

    try:
        left, right = line.split("<->", maxsplit=1)
        city_a = left.strip()
        city_b = right.rsplit(maxsplit=1)[0].strip()
    except (IndexError, ValueError) as error:
        raise ValueError(f"Invalid edge on line {line_number}: {line}") from error

    cities.update((city_a, city_b))

output_path.write_text("\n".join(sorted(cities)) + ("\n" if cities else ""), encoding="utf-8")
