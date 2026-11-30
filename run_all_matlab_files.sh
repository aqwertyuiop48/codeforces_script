#!/bin/bash
# Runs every .m file in $MATLAB_DIR from a shell.
# setup-matlab (v2+) installs `matlab-batch`, MathWorks' batch-licensing wrapper;
# use it when present, otherwise fall back to plain `matlab -batch` (licensed installs).

MATLAB_DIR="files"

if command -v matlab-batch >/dev/null 2>&1; then
  RUN_MATLAB=(matlab-batch)
else
  RUN_MATLAB=(matlab -batch)
fi
echo "Using: ${RUN_MATLAB[*]}"

failed=()
for matlab_file in "$MATLAB_DIR"/*.m; do
  [[ -f "$matlab_file" ]] || continue
  echo "Running $matlab_file..."
  if ! "${RUN_MATLAB[@]}" "run('$matlab_file')"; then
    failed+=("$matlab_file")
  fi
done

if (( ${#failed[@]} )); then
  echo "Failed: ${failed[*]}" >&2
  exit 1
fi
