pipeline {
  agent any
  options { timeout(time: 10, unit: 'MINUTES') }
  environment { COMPOSE_PROJECT_NAME = 'jenkins-lab' }
  stages {
    stage('Build') {
      steps { sh 'docker compose build app' }
    }
    stage('Start and wait for healthy') {
      steps { sh 'docker compose up -d --wait app' }
    }
    stage('Smoke test') {
      steps { sh 'docker compose exec -T app curl -fsS http://localhost:8080/version' }
    }
  }
  post {
    always {
      sh 'docker compose logs app || true'
      sh 'docker compose down'
    }
  }
}