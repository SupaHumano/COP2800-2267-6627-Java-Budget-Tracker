#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")/.."
ROOT="$PWD"
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT
mkdir -p "$TMP/classes" "$TMP/work"

javac -encoding UTF-8 -d "$TMP/classes" \
  "$ROOT/Main.java" "$ROOT/BudgetManager.java" "$ROOT/Transaction.java" \
  "$ROOT/tests/BudgetManagerTest.java"
java -cp "$TMP/classes" BudgetManagerTest

cd "$TMP/work"
cat > input.txt <<'INPUT'
1
abc
1.000
1800

Part time job
2026-02-30
2026-12-01
2
0
650
Rent
Housing
2026-12-02
4
5
7
INPUT
java -cp "$TMP/classes" Main < input.txt > output.txt

test "$(grep -Fc 'Enter a positive number with no more than two decimal places.' output.txt)" -ge 3
grep -Fq 'Description cannot be blank.' output.txt
grep -Fq 'Enter a valid date' output.txt
grep -Fq 'Total income     +$1,800.00' output.txt
grep -Fq 'Total expenses   -$650.00' output.txt
grep -Fq 'Remaining balance $1,150.00' output.txt
grep -Fq 'Saved 2 transactions to transactions.csv.' output.txt

printf '3\n4\n6\n4\n7\n' | java -cp "$TMP/classes" Main > reopened.txt
grep -Fq 'Loaded 2 saved transactions.' reopened.txt
grep -Fq 'Part time job' reopened.txt
grep -Fq 'Remaining balance $1,150.00' reopened.txt

echo 'PASS: interactive entry, balance, save, restart, auto-load, manual load'
