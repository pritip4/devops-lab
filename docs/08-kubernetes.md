# 8. Kubernetes
**Idea:** keep the desired number of containers running. Read `k8s/app.yaml`.

**Do:**

    kind create cluster
    docker build -t devops-lab:1.0 app
    kind load docker-image devops-lab:1.0
    kubectl apply -f k8s/
    kubectl get pods
    kubectl port-forward svc/lab-app 8080:80

Delete a pod and watch it come back. Then set a wrong image tag and debug it with
`kubectl describe pod`.

**Interview:** Deployment vs Pod? Readiness vs liveness probe?
