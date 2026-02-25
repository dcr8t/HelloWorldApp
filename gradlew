#!/usr/bin/env sh
# Gradle wrapper script for Unix-based systems

DIR="$(cd "$(dirname "$0")" && pwd)"
java -jar "$DIR/gradle/wrapper/gradle-wrapper.jar" "$@"
