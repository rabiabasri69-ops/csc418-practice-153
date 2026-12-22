pipeline {
    agent any

    triggers {
        // Ask GitHub for new commits about every 2 minutes
        pollSCM('H/2 * * * *')
    }

    options {
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '15'))
    }

    environment {
        APP_NAME = 'shopcalc-153'
        APP_PORT = '8153'
        REG_NO   = 'FA23-BSE-153'
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/shopcalc.jar', fingerprint: true
            }
        }

        stage('Docker Image') {
            steps {
                sh 'docker build -t "$APP_NAME:$BUILD_NUMBER" .'
            }
        }

        stage('Approval') {
            steps {
                timeout(time: 15, unit: 'MINUTES') {
                    input message: "Deploy build ${env.BUILD_NUMBER} to port ${env.APP_PORT}?", ok: 'Deploy'
                }
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f "$APP_NAME" || true
                    docker run -d \
                        --name "$APP_NAME" \
                        --restart unless-stopped \
                        -p "$APP_PORT:8080" \
                        -e REG_NO="$REG_NO" \
                        "$APP_NAME:$BUILD_NUMBER"
                '''
            }
        }

        stage('Smoke Test') {
            steps {
                sh '''
                    BASE="http://localhost:$APP_PORT"

                    # Wait up to 30 seconds for the app to start
                    for i in $(seq 1 15); do
                        curl -fs "$BASE/health" && break
                        sleep 2
                    done

                    # score(x) = 2x + 10
                    A=$(curl -fs "$BASE/score?x=5")
                    B=$(curl -fs "$BASE/score?x=12")
                    echo "score(5) = $A (expected 20), score(12) = $B (expected 34)"
                    test "$A" = "20"
                    test "$B" = "34"
                '''
            }
        }
    }

    post {
        success {
            echo "SUCCESS: build ${env.BUILD_NUMBER} is live on port ${env.APP_PORT}"
        }
        failure {
            echo "FAILURE: build ${env.BUILD_NUMBER} failed. Open the red stage to see the error"
        }
        aborted {
            echo "ABORTED: build ${env.BUILD_NUMBER} was not approved, so nothing was deployed"
        }
        always {
            // Deletes every image that no container is using
            sh 'docker image prune -af'
        }
    }
}
