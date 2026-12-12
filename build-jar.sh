#!/usr/bin/env bash
set -e
echo "Building WZF_VISUAL 1.21.4 Fabric JAR..."
if command -v gradle >/dev/null 2>&1; then
  gradle build
else
  echo "Gradle topilmadi. Iltimos Java 21 va Gradle 8.11+ o'rnating yoki GitHub Actions workflowdan foydalaning."
  exit 1
fi
echo "Tayyor! build/libs/ papkasidan WZF_VISUAL-1.0.0.jar faylini Minecraft mods/ papkasiga tashlang."
