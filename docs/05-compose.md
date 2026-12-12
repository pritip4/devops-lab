# 5. Docker Compose and Selenium
**Idea:** run the app, a browser and the tests together. Read `docker-compose.yml`.

**Do:**

    docker compose up -d --build app selenium
    docker compose run --rm tests
    docker compose down

**Try:** replace the `sleep 10` with healthchecks and `depends_on: condition: service_healthy`.

**Interview:** why do tests use `http://app:8080` and not `localhost`?
