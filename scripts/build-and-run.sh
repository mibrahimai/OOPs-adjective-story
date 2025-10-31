#!/usr/bin/env bash
set -euo pipefail

# Build and run the simple standalone Main.java using Java 21
# Assumes Main.java has no package (default package)

SRC="OOPs-adjective-story/src/Main.java"
OUT_DIR="out"

if [[ ! -f "$SRC" ]]; then
  echo "Source file $SRC not found." >&2
  exit 2
fi

mkdir -p "$OUT_DIR"

echo "Compiling $SRC with --release 21..."
javac --release 21 -d "$OUT_DIR" "$SRC"

echo "Running Main..."
java -cp "$OUT_DIR" Main
