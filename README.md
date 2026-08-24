<<<<<<< HEAD
# Task CI/CD Project

A small full-stack application intended for Docker, Kubernetes, GitHub Actions and Argo CD practice.

## Local run with Docker Compose

Requirements:
- Docker Desktop

Run:

    docker compose up --build

Open:

    http://localhost:3000

Backend health:

    http://localhost:8080/api/tasks/health

## API

GET    /api/tasks
POST   /api/tasks
PUT    /api/tasks/{id}
DELETE /api/tasks/{id}

## Next CI/CD stages

1. Push this repository to GitHub.
2. Create a GitHub Actions CI workflow.
3. Push backend/frontend images to GHCR.
4. Create Kubernetes manifests.
5. Deploy locally to Kubernetes.
6. Create a separate GitOps repository.
7. Install Argo CD.
8. Configure Argo CD to watch the GitOps repository.
9. Move the same setup to EKS/ECR/RDS.
=======
# ts-github_pipeline
this is demo 
>>>>>>> 3d7b75240ac85db981794b491a35ecac6de02625
