#!/bin/bash
# Runs every .m file in $MATLAB_DIR with GNU Octave (free, no MATLAB license needed).

MATLAB_DIR="files"
mkdir -p output

if ! command -v octave >/dev/null 2>&1; then
  echo "octave not found. Install it with: sudo apt-get install -y octave xvfb" >&2
  exit 1
fi

# Plots need a display; on a headless runner, give Octave a virtual one.
PREFIX=()
if [[ -z "$DISPLAY" ]] && command -v xvfb-run >/dev/null 2>&1; then
  PREFIX=(xvfb-run -a)
fi

octave --version | head -1

failed=()
for matlab_file in "$MATLAB_DIR"/*.m; do
  [[ -f "$matlab_file" ]] || continue
  echo "Running $matlab_file..."
  # Hidden figures so nothing pops up; run() cds into files/ like MATLAB's run does.
  if ! "${PREFIX[@]}" octave --no-gui --quiet --eval \
      "set(0, 'defaultfigurevisible', 'off'); run('$matlab_file'); close all;"; then
    failed+=("$matlab_file")
  fi
done

if (( ${#failed[@]} )); then
  echo "Failed: ${failed[*]}" >&2
  exit 1
fi
echo "All MATLAB files ran successfully with Octave."
