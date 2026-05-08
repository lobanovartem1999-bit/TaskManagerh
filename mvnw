#!/usr/bin/env sh
set -eu

# Небольшой учебный Maven Wrapper без бинарного jar-файла в репозитории.
# При первом запуске он скачает Maven в папку .mvn, после этого будет использовать локальную копию.

MAVEN_VERSION="${MAVEN_VERSION:-3.9.9}"
SCRIPT_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
MAVEN_DIR="$SCRIPT_DIR/.mvn/apache-maven-$MAVEN_VERSION"
ARCHIVE="$SCRIPT_DIR/.mvn/apache-maven-$MAVEN_VERSION-bin.tar.gz"
DOWNLOAD_URL="https://archive.apache.org/dist/maven/maven-3/$MAVEN_VERSION/binaries/apache-maven-$MAVEN_VERSION-bin.tar.gz"

if [ ! -x "$MAVEN_DIR/bin/mvn" ]; then
  mkdir -p "$SCRIPT_DIR/.mvn"
  if [ ! -f "$ARCHIVE" ]; then
    echo "Скачиваю Maven $MAVEN_VERSION..."
    curl -fsSL "$DOWNLOAD_URL" -o "$ARCHIVE"
  fi
  tar -xzf "$ARCHIVE" -C "$SCRIPT_DIR/.mvn"
fi

exec "$MAVEN_DIR/bin/mvn" "$@"
