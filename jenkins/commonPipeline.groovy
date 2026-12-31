def call(serviceName) {

    stage('Maven Build') {

        echo "Building service: ${serviceName}"

        dir(serviceName) {

            sh 'mvn clean package'
        }
    }

    stage('Docker Build') {

        echo "Building Docker image: ${serviceName}"

        dir(serviceName) {

            sh """
                docker build -t ${serviceName}:latest .
            """
        }
    }
}

return this
