#!/usr/bin/env bash
# Stage 1 exercise. Write it yourself, then compare with healthcheck.solution.sh
# Usage: ./healthcheck.sh <url>
# TODO 1: exit 1 with a usage message if no URL is given
# TODO 2: get the HTTP status code with curl
# TODO 3: try up to 3 times, 5 seconds apart
# TODO 4: append each attempt with a timestamp to health.log
# TODO 5: exit 0 on a 200, otherwise 1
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