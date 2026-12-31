@Library('microservices-library') _

def services = [
    'bank-service',
    'cart-service',
    'email-service',
    'kyc-service',
    'loan-service',
    'payment-gateway',
    'profile-service',
    'transaction-service',
    'user-service',
    'wallet-service'
]

pipeline {

    agent any

    parameters {

        choice(
            name: 'SERVICE_NAME',

            choices: [
                'bank-service',
                'cart-service',
                'email-service',
                'kyc-service',
                'loan-service',
                'payment-gateway',
                'profile-service',
                'transaction-service',
                'user-service',
                'wallet-service',
                'ALL'
            ],

            description: 'Select the microservice to build'
        )
    }

    stages {

        stage('Checkout') {

            steps {

                checkout scm
            }
        }

        stage('Execute Shared Library') {

            steps {

                script {

                    if (params.SERVICE_NAME == 'ALL') {

                        services.each { service ->

                            commonPipeline(service)
                        }

                    } else {

                        commonPipeline(
                            params.SERVICE_NAME
                        )
                    }
                }
            }
        }
    }
}
