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

        stage('Load Common Pipeline') {

            steps {

                script {

                    def commonPipeline =
                        load 'jenkins/commonPipeline.groovy'

                    if (params.SERVICE_NAME == 'ALL') {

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

                        services.each { service ->

                            commonPipeline.call(service)
                        }

                    } else {

                        commonPipeline.call(
                            params.SERVICE_NAME
                        )
                    }
                }
            }
        }
    }
}
