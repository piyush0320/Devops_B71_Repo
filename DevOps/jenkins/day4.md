## Mevan 
- https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html


### maven is an Build tool 
- maven will gave you an Artifacet to deploy it on application.
- all the dependances where check from `pom.xml` file for java based application
- but for the other application like pakage.json file and its and final deployment file
- maven is an build tool and there are many more tools like maven
- Build tools are essential software utilities that automate the process of converting source code into executable applications. [referance](https://www.geeksforgeeks.org/java/what-is-a-build-tool/)

## What Exactly Does a Build Tool Do?
A build tool manages and automates the entire build lifecycle of a software project. It converts raw source code into a deployable artifact by executing tasks in the correct order. This ensures the application is reliable, tested, and ready for deployment.

## meven phases 
- https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html

### Developers -- 
### Maven Phases
- Although hardly a comprehensive list, these are the most common default lifecycle phases executed.

- validate: validate the project is correct and all necessary information is available (varify details)
- compile: compile the source code of the project 
- test: test the compiled source code using a suitable unit testing framework. These tests should not require the code be packaged or deployed
- package: take the compiled code and package it in its distributable format, such as a JAR.
- integration-test: process and deploy the package if necessary into an environment where integration tests can be run
- verify: run any checks to verify the package is valid and meets quality criteria
- install: install the package into the local repository, for use as a dependency in other projects locally
- deploy: done in an integration or release environment, copies the final package to the remote repository for sharing with other developers and projects.

### There are two other Maven lifecycles of note beyond the default list above. They are
- clean: cleans up artifacts created by prior builds
- site: generates site documentation for this project

Phases are actually mapped to underlying goals. The specific goals executed per phase is dependant upon the packaging type of the project. For example, package executes jar:jar if the project type is a JAR, and war:war if the project type is - you guessed it - a WAR.
An interesting thing to note is that phases and goals may be executed in sequence.


## add Build stage in jenkins pipeline 
```groovy
pipeline {
    agent { label 'project'}
     tools {
        maven 'maven'
    }

    environment {
        S3_BUCKET = "project-insure-me-build-artifacts-store"
        REGION = "ap-south-1"
        ARTIFACT = "target/Insurance-0.0.1-SNAPSHOT.jar"
    }

    stages {

        stage('Code Pull') {
            steps {
                checkout scmGit(
                    branches: [[name: '*/main']],
                    userRemoteConfigs: [[url: 'https://github.com/mukundDeo9325/Project-InsureMe1.git']]
                )
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Upload to S3') {
            steps {
                withCredentials([
                    aws(
                        credentialsId: 'aws-cred',
                        accessKeyVariable: 'AWS_ACCESS_KEY_ID',
                        secretKeyVariable: 'AWS_SECRET_ACCESS_KEY'
                    )
                ]) {
                    sh '''
                        aws s3 cp ${ARTIFACT} s3://${S3_BUCKET}/Artifacts/ --region ${REGION}
                    '''
                }
            }
        }
    }
}
```


--- 

# Maven

Official Docs: https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html  

---

## What is Maven?

Maven is a **build automation tool** primarily used for **Java projects**.  
It helps in:
- Compiling code  
- Managing dependencies  
- Running tests  
- Packaging applications  

Maven generates a **deployable artifact** such as `.jar` or `.war`.

---

## Key Points

- All configurations are defined in the `pom.xml` file  
- Automatically downloads dependencies from a central repository  
- Works mainly for Java-based applications  

### Other Ecosystem Examples
- Node.js → `package.json`  
- Python → `requirements.txt`  

- Other build tools: **Gradle, Ant**

---

## What is a Build Tool?

A build tool automates converting **source code into a deployable application**.

### It Handles:
- Compilation  
- Dependency management  
- Testing  
- Packaging  
- Deployment  

---

## Maven Lifecycle Phases

Maven follows a structured **build lifecycle**.

### Default Lifecycle Phases

- **validate**  
  Validates project structure and required information  

- **compile**  
  Compiles source code  

- **test**  
  Runs unit tests  

- **package**  
  Packages code into `.jar` or `.war`  

- **integration-test**  
  Runs integration tests in a test environment  

- **verify**  
  Checks quality and correctness  

- **install**  
  Installs artifact into local repository  

- **deploy**  
  Uploads artifact to remote repository  

---

## Other Maven Lifecycles

- **clean**  
  Removes previous build artifacts  

- **site**  
  Generates project documentation  

---

## Quick Summary

- Maven = Build tool (Java)  
- Uses `pom.xml`  
- Automates dependency management  
- Follows lifecycle (validate → deploy)  
- Produces artifacts (JAR/WAR)  

---
