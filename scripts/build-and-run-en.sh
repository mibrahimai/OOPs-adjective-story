#!/usr/bin/env bash
set -euo pipefail

# Build and run the English variant
SRC="OOPs-adjective-story-en/src/Main.java"
OUT_DIR="out-en"

if [[ ! -f "$SRC" ]]; then
  echo "Source file $SRC not found." >&2
  exit 2
fi

mkdir -p "$OUT_DIR"

echo "Compiling $SRC (prefer --release 21)..."
if javac --release 21 -d "$OUT_DIR" "$SRC" 2>/dev/null; then
  echo "Compiled with --release 21"
else
  echo "Warning: --release 21 not supported by the installed javac. Falling back to default javac (will target the installed JDK version)." >&2
  javac -d "$OUT_DIR" "$SRC"
fi

echo "Running Main (working dir: OOPs-adjective-story-en)..."
(
  cd OOPs-adjective-story-en
  java -cp "../$OUT_DIR" Main
)
