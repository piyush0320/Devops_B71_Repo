
## Jenkins Build Locking
- Build locking is applied to prevent multiple simultaneous builds from conflicting
- especially important when writing to a shared S3 bucket or running on the same Maven workspace.

### 1. `disableConcurrentBuilds()`

Prevents more than one instance of this job from running at the same time. Any new trigger will wait (or abort) until the current run completes.

```groovy
options {
    disableConcurrentBuilds()
}
```

### 2. `lock(resource: 'project-build')`

Acquires a named lock from the **Lockable Resources Plugin**. This is useful when multiple jobs share the same build resource (same S3 bucket, same Maven workspace, etc.).

```groovy
options {
    lock(resource: 'project-build')
}
```

> **Important:** The lock is automatically released after the build completes — whether it succeeds or fails — so no manual cleanup is needed.

---

## Full Pipeline Code

```groovy
pipeline {
    agent { label 'project' }
    tools {
        maven 'maven'
    }
    options {
        disableConcurrentBuilds()        // Prevents parallel runs of this job
        lock(resource: 'project-build')  // Locks a named resource across jobs
    }
    environment {
        S3_BUCKET = "project-insure-me-build-artifacts-store"
        REGION    = "ap-south-1"
        ARTIFACT  = "target/Insurance-0.0.1-SNAPSHOT.jar"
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
    post {
        success {
            echo "Build and upload to S3 succeeded."
        }
        failure {
            echo "Build failed. Lock will be released automatically."
        }
    }
}
```

---

## Stage-Level Lock (S3 Upload Only)

If you only want to lock the S3 upload step (not the entire pipeline), you can apply the lock at the stage level. This allows multiple builds to run the Code Pull and Build stages in parallel, while serializing the upload:

```groovy
stage('Upload to S3') {
    steps {
        lock(resource: 's3-upload-lock') {  // Only this stage is locked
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
```

This is recommended when you want to avoid overwriting artifacts from a parallel build in the same S3 path.

---

## Locking Strategy — Quick Reference

| Goal                                          | Solution                          |
|-----------------------------------------------|-----------------------------------|
| Prevent parallel runs of the same job         | `disableConcurrentBuilds()`       |
| Protect a shared resource across multiple jobs | `lock(resource: '...')`          |
| Lock a specific agent or node label           | `lock(label: '...', quantity: 1)` |
| Only lock the S3 upload step                  | `lock()` inside the stage         |

---

## Post-Build Actions

The `post` block ensures build status is always reported and the lock is always released:

```groovy
post {
    success {
        echo "Build and upload to S3 succeeded."
    }
    failure {
        echo "Build failed. Lock will be released automatically."
    }
}
```

> The Lockable Resources Plugin guarantees lock release even if the pipeline crashes or is aborted.

---

## Plugins Required

Install the following plugins from **Manage Jenkins → Plugins**:

| Plugin                        | Purpose                                         |
|-------------------------------|-------------------------------------------------|
| **Lockable Resources Plugin** | Enables `lock(resource: ...)` functionality     |
| **Pipeline**                  | Core pipeline support                           |
| **Git Plugin**                | GitHub checkout support                         |
| **AWS Credentials Plugin**    | Enables `aws(credentialsId: ...)` binding       |
| **Throttle Concurrent Builds**| Optional: limit builds across multiple jobs     |

---

## Repository

- **GitHub:** [https://github.com/mukundDeo9325/Project-InsureMe1](https://github.com/mukundDeo9325/Project-InsureMe1)
- **Branch:** `main`
- **Artifact Path:** `target/Insurance-0.0.1-SNAPSHOT.jar`
- **S3 Destination:** `s3://project-insure-me-build-artifacts-store/Artifacts/`

---
