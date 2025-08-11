
pipeline {
  agent any
  tools { jdk 'jdk17' maven 'maven3' }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build & Test') {
      steps { sh 'mvn -B -e clean test -Dheadless=true -Dbrowser=chrome' }
    }
  }
  post {
    always {
      archiveArtifacts artifacts: 'target/extent-reports/**', fingerprint: true, onlyIfSuccessful: false
      archiveArtifacts artifacts: 'target/cucumber.html', fingerprint: true, onlyIfSuccessful: false
      junit 'target/surefire-reports/*.xml'
    }
  }
}
