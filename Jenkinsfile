pipeline {
  agent any
  stages {
    stage('Start')  { steps { sh 'docker compose up -d --build app selenium' } }
    stage('Test')   { steps { sh 'docker compose run --rm tests' } }
  }
  post {
    always {
      junit 'app/target/surefire-reports/TEST-*.xml'
      sh 'docker compose down'
    }
  }
}
