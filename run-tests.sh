#!/usr/bin/env bash
# Compile everything and run the tests. Needs JDK 17+ (records and switch arrows are used).
set -euo pipefail
rm -rf out && mkdir out
javac -Xlint:all -d out $(find src -name "*.java")
java -cp out dsa.TestRunner
