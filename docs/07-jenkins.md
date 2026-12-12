# 7. Jenkins
**Idea:** the same pipeline on a server you manage. Read `Jenkinsfile`.

**Do:** install Jenkins with its agent on a Linux or WSL machine that has Docker and the
Compose plugin, create a Pipeline job from your GitHub repo, and run it.
The `junit` step shows the test results.

**Try:** add a parameter to choose the test group; trigger a build on a schedule.

**Interview:** declarative vs scripted pipeline? Controller vs agent?
