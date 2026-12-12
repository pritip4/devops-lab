# 1. Linux and shell
**Idea:** servers and CI agents run Linux; shell scripts glue the steps together.

**Do:** practise `ls -l`, `chmod`, `grep`, `find`, `tail -f`, `ps`, `kill`, `curl`, pipes.
Then complete `scripts/healthcheck.sh`.

**Test it** (start the app first: `cd app && mvn -q package -DskipTests && java -jar target/app.jar`):

    ./scripts/healthcheck.sh http://localhost:8080/health; echo $?   # 0
    ./scripts/healthcheck.sh http://localhost:8080/nope;   echo $?   # 1

**Interview:** What is the difference between `>` and `>>`? What does exit code 0 mean?
