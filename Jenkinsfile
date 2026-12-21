
pipeline {
    agent any

    stages {
        stage('Git Checkout') {
            steps {
                echo 'Checking out source code'
            }
        }

        stage('Maven Version') {
            steps {
                sh 'mvn -version'
            }
        }

        stage('Maven Build') {
            steps {
                sh 'mvn clean install'
            }
        }
    }
}
