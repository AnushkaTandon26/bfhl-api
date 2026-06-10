#!/usr/bin/env sh
set -e

MVN_VERSION="3.9.9"
BASE_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
MVN_HOME="$BASE_DIR/.mvn/wrapper/dists/apache-maven-$MVN_VERSION"
MVN_BIN="$MVN_HOME/bin/mvn"
ARCHIVE="$BASE_DIR/.mvn/wrapper/dists/apache-maven-$MVN_VERSION-bin.tar.gz"
URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$MVN_VERSION/apache-maven-$MVN_VERSION-bin.tar.gz"

if [ ! -x "$MVN_BIN" ]; then
  mkdir -p "$BASE_DIR/.mvn/wrapper/dists"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL "$URL" -o "$ARCHIVE"
  elif command -v wget >/dev/null 2>&1; then
    wget -q "$URL" -O "$ARCHIVE"
  else
    echo "curl or wget is required to download Maven." >&2
    exit 1
  fi
  tar -xzf "$ARCHIVE" -C "$BASE_DIR/.mvn/wrapper/dists"
  rm -f "$ARCHIVE"
fi

exec "$MVN_BIN" "$@"
