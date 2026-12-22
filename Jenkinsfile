
pipeline {

    agent any

    tools {
        jdk 'JDK17'
        maven 'm3'
    }

    environment {
        IMAGE_NAME = 'employee-app'
        CONTAINER_NAME = 'employee-container'
    }

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Getting source code from GitHub'
                checkout scm
            }
        }

        stage('Maven Build') {
            steps {
                echo 'Building Employee application'
                bat 'mvn clean test package'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image'
                bat 'docker build -t %IMAGE_NAME%:latest .'
            }
        }

        stage('Stop Old Container') {
            steps {
                bat 'docker rm -f %CONTAINER_NAME% || exit /b 0'
            }
        }

        stage('Deploy Application') {
            steps {
                echo 'Deploying Employee application'

                bat 'docker run -d --name %CONTAINER_NAME% -p 8081:8080 %IMAGE_NAME%:latest'
            }
        }

        stage('Verify Deployment') {
            steps {
                powershell '''
                    $success = $false

                    for ($i = 0; $i -lt 15; $i++) {
                        try {
                            $response = Invoke-WebRequest `
                                -Uri "http://localhost:8081/api/employees" `
                                -TimeoutSec 3

                            if ($response.StatusCode -eq 200) {
                                $success = $true
                                break
                            }
                        }
                        catch {
                            Start-Sleep -Seconds 2
                        }
                    }

                    if (-not $success) {
                        docker logs employee-container
                        throw "Deployment verification failed"
                    }

                    Write-Host "Application deployed successfully"
                '''
            }
        }
    }

    post {
        success {
            echo 'Employee CI/CD Pipeline SUCCESS'
        }

        failure {
            echo 'Employee CI/CD Pipeline FAILED'
        }

        always {
            echo 'Pipeline execution completed'
        }
    }
}
