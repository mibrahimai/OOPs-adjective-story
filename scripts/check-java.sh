#!/usr/bin/env bash
set -euo pipefail

# Check installed Java version and warn if it's older than 21.
if ! command -v java >/dev/null 2>&1; then
  echo "java not found in PATH. Please install Java 21 (or newer)." >&2
  exit 2
fi

VER=$(java -version 2>&1 | head -n1)
echo "Detected Java: $VER"

# Try to parse major version
MAJOR=$(java -XshowSettings:properties -version 2>&1 | awk -F '"' '/java.version/ {print $2}' | sed -E 's/^([0-9]+).*/\1/') || true

if [[ -z "$MAJOR" ]]; then
  echo "Couldn't parse Java major version. Please ensure you have Java 21 or newer." >&2
  exit 1
fi

if (( MAJOR < 21 )); then
  echo "Warning: Java major version is $MAJOR — please install Java 21 (LTS) or newer." >&2
  exit 3
fi

echo "Java major version is $MAJOR — OK to proceed." 
