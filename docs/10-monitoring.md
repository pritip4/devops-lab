# 10. Monitoring
**Idea:** know the app is unhealthy before a user tells you.

**Do:**

    docker compose -f docker-compose.yml -f monitoring/compose.yml up -d --build app prometheus grafana

Open Prometheus on port 9090 and query `app_requests_total`. In Grafana (port 3000,
first login admin / admin) add data source `http://prometheus:9090` and graph
`rate(app_requests_total[1m])`.

**Interview:** metrics vs logs vs traces?
