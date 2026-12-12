# 3. Networking
**Idea:** most pipeline failures to debug are about ports, DNS or HTTP.

**Do** (with the app running):

    curl -v http://localhost:8080/health
    ss -ltnp | grep 8080
    nslookup github.com

Start a second copy of the app on the same port, read the error, then run it with `PORT=8090`.

**Interview:** what happens when you open a URL? 502 vs 503 vs 504?
