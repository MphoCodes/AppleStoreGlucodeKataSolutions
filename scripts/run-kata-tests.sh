#!/usr/bin/env bash
set -euo pipefail

if command -v kotlinc >/dev/null 2>&1; then
  KOTLINC="$(command -v kotlinc)"
elif [[ -x "/Applications/Android Studio.app/Contents/plugins/Kotlin/kotlinc/bin/kotlinc" ]]; then
  KOTLINC="/Applications/Android Studio.app/Contents/plugins/Kotlin/kotlinc/bin/kotlinc"
else
  echo "kotlinc not found. Install Kotlin or Android Studio to run the kata tests." >&2
  exit 1
fi

mkdir -p build
find . -name '*.kt' -not -path './build/*' | sort > build/kotlin-files.txt
"$KOTLINC" @build/kotlin-files.txt -include-runtime -d build/kata-tests.jar
java -jar build/kata-tests.jar
