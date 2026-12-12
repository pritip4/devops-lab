#!/usr/bin/env bash
set -u
url="${1:-}"
if [[ -z "$url" ]]; then
  echo "Usage: $0 <url>" >&2
  exit 1
fi
delay="${DELAY:-5}"
for attempt in 1 2 3; do
  code=$(curl -s -o /dev/null -w '%{http_code}' --max-time 10 "$url")
  echo "$(date '+%F %T') attempt=$attempt url=$url code=$code" >> health.log
  [[ "$code" == "200" ]] && exit 0
  (( attempt < 3 )) && sleep "$delay"
done
exit 1
