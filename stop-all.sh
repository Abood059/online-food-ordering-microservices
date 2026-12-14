#!/usr/bin/env bash
if [ -f logs/pids.txt ]; then
  while read -r pid; do
    kill "$pid" 2>/dev/null || true
  done < logs/pids.txt
  rm -f logs/pids.txt
fi
docker compose down
echo "All services stopped."
