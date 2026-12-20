#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
if ! command -v java >/dev/null; then
  echo "Bitte Java 21 installieren: https://adoptium.net"
  exit 1
fi
if [ ! -x .gradle-local/gradle-8.12/bin/gradle ]; then
  mkdir -p .gradle-local
  curl -fL https://services.gradle.org/distributions/gradle-8.12-bin.zip -o .gradle-local/gradle.zip
  unzip -q -o .gradle-local/gradle.zip -d .gradle-local
fi
.gradle-local/gradle-8.12/bin/gradle build
echo "Fertig: build/libs/serverblocker-1.2.0.jar (nicht die -sources.jar)"
