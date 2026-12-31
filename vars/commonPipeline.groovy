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



    stage("Trivy FS scan - ${serviceName}") {

        echo "Building service: ${serviceName}"

        dir(serviceName) {

            sh '''
            mkdir -p reports/${serviceName}

            trivy fs \
            --severity HIGH,CRITICAL \
            --scanners vuln,secret,misconfig \
            --format template \
            --template "@/usr/local/share/trivy/templates/html.tpl" \
            -o reports/${serviceName}/trivy-fs-reports/${serviceName}-report.html \
            .
            '''

            publishHTML(
            target: [
                allowMissing: false,
                alwaysLinkToLastBuild: false,
                keepAll: true,
                reportDir: 'reports/${serviceName}',
                reportFiles: 'trivy-fs-reports/${serviceName}-report.html',
                reportName: "Trivy FS Report - ${serviceName}"
            ]
        )
        }
    }


    

    stage("Maven Build - ${serviceName}") {

        echo "Building service: ${serviceName}"

        dir(serviceName) {

            sh 'mvn clean package'
        }
    }


    stage("Sonar-Scan - ${serviceName}") {

        echo "Building service: ${serviceName}"

        dir(serviceName) {

            sh 'mvn clean package'
        }
    }
    
    stage("Docker Build - ${serviceName}") {

        echo "Building Docker image: ${serviceName}"

        dir(serviceName) {

            sh """
                docker build -t ${imageName} .
            """
        }
    }
}
