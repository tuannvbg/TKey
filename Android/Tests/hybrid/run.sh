#!/bin/sh
# Telex / VNI / Telex + VNI typing test through the real engine. Run from anywhere: sh Android/Tests/hybrid/run.sh
cd "$(dirname "$0")" || exit 1
E=../../../Engine
CXX="${CXX:-c++}"
"$CXX" -std=c++17 -O0 -w -I"$E" -I"$E/platforms" hybrid_harness.cpp "$E/Engine.cpp" "$E/Vietnamese.cpp" "$E/SmartSwitchKey.cpp" "$E/Driver.cpp" "$E/TouchModel.cpp" -o "${TMPDIR:-/tmp}/tkey_hybrid_test" || exit 1
"${TMPDIR:-/tmp}/tkey_hybrid_test" cases.tsv
