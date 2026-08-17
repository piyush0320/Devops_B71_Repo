# Jenkins agent set up 
## Setting up a Jenkins agent (historically called a "slave") allows you to offload build tasks from your main Jenkins server to other machines. This is essential for scaling and for running builds on different operating systems.
- Setting up a Jenkins agent via SSH is the most professional and common method for Linux-based environments. In this setup, the Jenkins Controller acts as an SSH client.
----
## step 1 : Prepare the Agent Machine (Linux)
1. Install Java: The agent needs Java to run.
```bash
sudo apt update
sudo apt install fontconfig openjdk-21-jre
java -version
```
2. SSH Key Pair: You need a way for Jenkins to log in without a password.
- We need Private Key of slave node for pairing with Jenkins.
-----
## step 2 : Add Credentials to Jenkins Dashboard
- Jenkins needs to "hold" the private key to perform the login.
1. Go to Manage Jenkins > Credentials > System > Global credentials.
2. Click Add Credentials.
3. Select SSH Username with private key.
4. ID: jenkins-agent-key (something easy to remember).
5. Username: ubuntu   ## user which is preasent in machine like jenkins 
6. Private Key: Select Enter directly and paste the contents of your Private Key
7. Click Create.
---------
## step 3 : Create the Node in Dashboard
Now, tell Jenkins where the agent machine is located.

1. Go to Manage Jenkins > Nodes > New Node.

2. Give it a name and select Permanent Agent.

3. Configure:

- Remote root directory: /home/ubuntu     ## login user home dir ; user must be preasent in /home/user dir 

- Labels: linux-agent

- Launch method: Select Launch agents via SSH.

- Host: Enter the IP address or Domain Name of the agent machine.

- Credentials: Select the jenkins-agent-key you created in step 2.

- Host Key Verification Strategy: * For beginners: Select Non-verifying Verification Strategy. (In production, you'd use "Known hosts file" for better security).

4. Save.
