## project url 
- https://github.com/mukundDeo9325/Project-InsureMe1.git

![](./images/jenkinsday6.png)
## Pipeline job1 
## Docker Error occur `permission denied` run in server 
```
sudo chmod 777 /var/run/docker.sock 
```
```groovy
pipeline {
    agent any 
    tools{
        maven 'maven'
    }
    environment {
     SCANNER_HOME = tool 'sonar-scanner'
     S3_BUCKET = "newbuckkjenkinsstuff"
     REGION = "ap-northeast-1"
     warFile = "target/Insurance-0.0.1-SNAPSHOT.jar"
     }
    stages {
        stage('code-pull'){
            steps{
                checkout scmGit(branches: [[name: '*/main']], extensions: [], userRemoteConfigs: [[url: 'https://github.com/mukundDeo9325/Project-InsureMe1.git']])
            }
        }
        stage('code-build'){
            steps{
                sh 'mvn clean package'
            }
        }
        stage("code-test") {
            steps {
                withSonarQubeEnv('sonar-server') {
                    sh '''
                        $SCANNER_HOME/bin/sonar-scanner \
                        -Dsonar.projectKey=InsureMe \
                        -Dsonar.projectName=InsureMe \
                        -Dsonar.sources=src \
                        -Dsonar.java.binaries=target/classes
                    '''
                }
            }
        }
        stage("code-test-quality gate") {
            steps {
                script {
                    waitForQualityGate abortPipeline: false, credentialsId: 'sonar-token'
                }
            }
        }
        stage('code-push'){
            steps{
                withCredentials([aws(accessKeyVariable: 'AWS_ACCESS_KEY_ID', credentialsId: 'aws-cred', secretKeyVariable: 'AWS_SECRET_ACCESS_KEY')]) {
                   sh 'aws s3 cp ${warFile} s3://${S3_BUCKET}/Artifacts/ --region ${REGION}'
                 }
            }
        }
       stage('docker-image'){
            steps{
                sh 'docker build -t mukunddeo9325/insureme-cdec71 .'
            }
        }
        stage('image-push'){
            steps {
       	       withCredentials([usernamePassword(credentialsId: 'docker-cred', passwordVariable: 'dockerHubPassword', usernameVariable: 'dockerHubUser')]) {
            	sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPassword}"
                sh 'docker push mukunddeo9325/insureme-cdec71'
               }
            }
        }
            stage('Trigger'){
            steps{
                build 'job2'
              }
           }
      }
}
```

## Job2 
```groovy
pipeline {
    agent { label 'agent' }

    stages {
         stage('code-deploy'){
            steps{
                sh 'docker run -itd --name insure-me -p 8089:8081 mukunddeo9325/insureme-cdec71'
            }
        }
    }
}
```



