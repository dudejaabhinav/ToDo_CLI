#!/bin/bash
# ToDo CLI wrapper script
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
java -jar "$SCRIPT_DIR/target/ToDo_CLI-1.0-SNAPSHOT.jar" "$@"

