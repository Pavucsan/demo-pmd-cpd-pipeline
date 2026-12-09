#!/bin/sh

set -eu

repo_root=$(git rev-parse --show-toplevel)
cd "$repo_root"

git config --local core.hooksPath .githooks
chmod +x .githooks/pre-commit

echo "Git hooks enabled for this clone (.githooks)."
