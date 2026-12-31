def call(String serviceName) {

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
