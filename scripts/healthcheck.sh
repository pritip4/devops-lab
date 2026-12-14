#!/usr/bin/env bash
url="$1"  

if [[ -z "$url" ]]; then
   echo "Usage: healthcheck.sh <url>"
   exit 1
fi

for attempt in 1 2 3; do
  echo "Attempt $attempt"
  code="$(curl -s -o /dev/null -w '%{http_code}' "$url")"    
  echo "$(date '+%F %T') attempt=$attempt url=$url code=$code" >> health.log
  if [[ "$code" == "200" ]]; then
    echo "PASS"
    exit 0
  fi
     
  if (( attempt < 3 )); then
        sleep 5
 fi
done
  echo "FAIL"
  exit 1