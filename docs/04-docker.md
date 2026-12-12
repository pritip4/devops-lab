# 4. Docker
**Idea:** package the app and its runtime into one image. Read `app/Dockerfile`.

**Do:**

    docker build -t devops-lab:1.0 app
    docker run -d --name lab -p 8080:8080 devops-lab:1.0
    docker logs lab
    docker rm -f lab

**Try:** why is there a separate build stage? Compare `docker images` sizes without it.

**Interview:** image vs container? CMD vs ENTRYPOINT?
