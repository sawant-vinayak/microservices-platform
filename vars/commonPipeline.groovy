def call(String serviceName) {

    def registry = 'vsawantvinay'

    def commit = sh(
        script: 'git rev-parse --short=7 HEAD',
        returnStdout: true
    ).trim()

    def imageTag = "${commit}-${env.BUILD_NUMBER}"

    def imageName = "${registry}/${serviceName}:${imageTag}"

    echo "Selected Service: ${serviceName}"

    echo "Docker Image: ${imageName}"

    

    stage("Maven Build - ${serviceName}") {

        echo "Building service: ${serviceName}"

        dir(serviceName) {

            sh 'mvn clean package'
        }
    }

    stage("Docker Build - ${serviceName}") {

        echo "Building Docker image: ${serviceName}"

        dir(serviceName) {

            sh """
                docker build -t ${serviceName}:latest .
            """
        }
    }
}
