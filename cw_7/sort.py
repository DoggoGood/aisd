from pathlib import Path


directory = Path(__file__).resolve().parent
input_path = directory / "stolice.txt"
output_path = directory / "sorted.txt"

edges = []
for line_number, line in enumerate(input_path.read_text(encoding="utf-8").splitlines(), start=1):
    if not line.strip():
        continue

    try:
        distance = int(line.rsplit(maxsplit=1)[1])
    except (IndexError, ValueError) as error:
        raise ValueError(f"Invalid edge on line {line_number}: {line}") from error

    edges.append((distance, line))

edges.sort(key=lambda edge: edge[0])
output_path.write_text(
    "\n".join(line for _, line in edges) + ("\n" if edges else ""),
    encoding="utf-8",
)