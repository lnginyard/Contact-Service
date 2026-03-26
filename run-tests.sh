#!/usr/bin/env bash
set -euo pipefail

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
LOCAL_JAVA_HOME="$HOME/.local/opt/jdk-21/Contents/Home"
LOCAL_MAVEN_BIN="$HOME/.local/opt/apache-maven-3.9.9/bin"

# Prefer user-local Java and Maven installs if present.
if [[ -x "$LOCAL_JAVA_HOME/bin/java" ]]; then
  export JAVA_HOME="$LOCAL_JAVA_HOME"
fi

if [[ -x "$LOCAL_MAVEN_BIN/mvn" ]]; then
  export PATH="$LOCAL_MAVEN_BIN:${JAVA_HOME:+$JAVA_HOME/bin:}$PATH"
fi

if ! command -v java >/dev/null 2>&1; then
  echo "Java is not installed or not on PATH."
  echo "Expected local path: $LOCAL_JAVA_HOME"
  exit 1
fi

if ! command -v mvn >/dev/null 2>&1; then
  echo "Maven is not installed or not on PATH."
  echo "Expected local path: $LOCAL_MAVEN_BIN"
  exit 1
fi

cd "$PROJECT_DIR"
mvn clean test
