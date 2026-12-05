#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

if [ ! -f "dist/JavaApplication2.jar" ]; then
  mkdir -p build/classes dist/lib
  cp -f lib/*.jar dist/lib/
  CP=$(printf "%s:" lib/*.jar | sed 's/:$//')
  javac -source 8 -target 8 -encoding UTF-8 -cp "$CP" -d build/classes src/javaapplication2/*.java
  cp -f src/javaapplication2/*.png src/javaapplication2/*.jpg build/classes/javaapplication2/
  {
    echo "Manifest-Version: 1.0"
    echo "Main-Class: javaapplication2.NewJFrame"
    first=1
    for f in dist/lib/*.jar; do
      if [ "$first" -eq 1 ]; then
        echo "Class-Path: lib/$(basename "$f")"
        first=0
      else
        echo "  lib/$(basename "$f")"
      fi
    done
  } > build/manifest.mf
  jar cfm dist/JavaApplication2.jar build/manifest.mf -C build/classes .
fi

java -jar dist/JavaApplication2.jar
