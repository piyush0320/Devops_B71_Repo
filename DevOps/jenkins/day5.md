## Sonarqube
- https://medium.com/@mrdevsecops/introduction-to-sonarqube-and-its-features-27c2e030068a

## Note 
- SonarQube is a powerful tool for improving code quality in software development.
- SonarQube is an open-source platform developed by SonarSource for continuously inspecting code quality.
- It supports 30 major programming languages with various plugins.
- It acts as a code inspector, analyzing code to identify errors, bugs, issues, mistakes, duplication, and security vulnerabilities.
- SonarQube is developed using the Java programming language.
- Think of it as a digital assistant that helps programmers create reliable and secure software.
- SonarQube provides integration with different build tools like Maven, Ant, Gradle, MSBuild, and continuous integration (Azure DevOps, Atlassian Bamboo, Jenkins, Hudson, etc.).

## Installation steps 
### install docker
````
sudo apt install docker.io -y
sudo systemctl start docker
sudo usermod -aG docker jenkins
sudo usermod -aG docker ubuntu
newgrp docker
sudo chmod 777 /var/run/docker.sock
````

**SonarQube**
````
docker run -d --name sonar -p 9000:9000 sonarqube:lts-community
````
![sonarqube](./images/sq1.png)
![sonarqube](./images/sq2.png)
![sonarqube](./images/sq3.png)
![sonarqube](./images/sq4.png)
```groovy 
pipeline {
    agent any 
    tools{
        maven 'maven'
    }
environment {
    SCANNER_HOME =  tool 'sonar-scanner'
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
                    waitForQualityGate abortPipeline: false, credentialsId: 'sonar-cred'
                }
            }
        }
   

    }
}
```

