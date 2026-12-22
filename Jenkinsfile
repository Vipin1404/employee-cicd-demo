
pipeline {

    agent any

    tools {
        jdk 'JDK17'
        maven 'm3'
    }
    }

    environment {
        IMAGE_NAME = 'employee-app'
        CONTAINER_NAME = 'employee-container'
    }

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Pulling source code from GitHub'
                checkout scm
            }
        }

        stage('Maven Build and Test') {
            steps {
                echo 'Building Employee application'
                sh 'mvn clean test package'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo 'Creating Docker image'
                sh 'docker build -t employee-app:latest .'
            }
        }

        stage('Deploy Docker Container') {
            steps {
                echo 'Deploying Employee application'

                sh '''
                    docker rm -f employee-container || true

                    docker run -d \
                    --name employee-container \
                    -p 8080:8080 \
                    employee-app:latest
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                echo 'Checking application'

                sh '''
                    for i in $(seq 1 15); do
                        if curl -fsS http://localhost:8080/employees; then
                            exit 0
                        fi
                        sleep 2
                    done

                    echo "Application health check failed"
                    docker logs employee-container
                    exit 1
                '''
            }
        }
    }

    post {
        success {
            echo 'Employee CI/CD Pipeline Successful!'
        }

        failure {
            echo 'Employee CI/CD Pipeline Failed!'
        }

        always {
            echo 'Pipeline execution completed'
        }
    }
}
