#!/usr/bin/env bash
# Stage 1 exercise. Write it yourself, then compare with healthcheck.solution.sh
# Usage: ./healthcheck.sh <url>
# TODO 1: exit 1 with a usage message if no URL is given
# TODO 2: get the HTTP status code with curl
# TODO 3: try up to 3 times, 5 seconds apart
# TODO 4: append each attempt with a timestamp to health.log
# TODO 5: exit 0 on a 200, otherwise 1
