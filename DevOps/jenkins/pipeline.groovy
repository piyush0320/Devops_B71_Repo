Pipeline {
    agent { labels 'my-agent'}
    stages {
        stage ('pull') {
            steps {
                echo 'Pulling...'
                // Add pull steps here
            }
        }
        stage('Build') {
            steps {
                echo 'Building...'
                // Add build steps here
            }
        }
        stage('Test') {
            steps {
                echo 'Testing...'
                // Add test steps here
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying...'
                // Add deploy steps here
            }
        }
    }
}






