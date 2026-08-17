```
EC2:
Q1) Benefits of capacity reservation?
Q2) How can we get a capacity guarantee with a discount?
Q3) You have a dedicated host physical server of 1TB, and your 256 GB application is already running now, you want to launch a machine of 912 GB, will it launch? Why? How?
Q4) There are multiple operations taking place on EC2, and I want to lower the cost (cost saving) in EC2 AWS.? / What are the cost savings in EC2? 
Q5) What are status checks?
Q6) Amazon EC2 purchasing options?

AMI:
 Q1) Create AMI AZ(a,b,c) region-specific 
Q2) types of AMI 
Q3) cross-region share ami 
Q4) cross-account share ami 
Q5) public & private sharing 
Q6)how many instances can you launch from ami in one region?

EBS:
 Q1) What is Amazon EBS? 
Q2)What are the types of EBS volumes?
      gp3, gp2, io1, io2, st1, sc1
Q3)Steps to attach and detach an EBS volume to an EC2 instance? (include Screenshots)
Q4)Can you create a multi-AZ EBS volume? 
Q5) What type of storage does EBS use?
Q6) What are IOPS?
Q7) Explain the difference between Provisioned IOPS and General Purpose SSD? 
Q8) You accidentally deleted an EBS volume. How can you restore it? 
Q9)You need to migrate your EBS volume from one AWS region to another. What steps will you take? 


```



```
What is virtualization ?
Benifits of virtualization.
what is VM
What is Hypervisor and its types.
Difference between Bare metal and Hosted Hypervisior.
Diff btw the cloud models (IaaS,PaaS,SasS).With examples
What is availability zone ?
Explain key pair.
What is public key
What is private key
What is Security Group in AWS ?
What is port ? (ssh-22,http-80,rdp=tcp-3389,https-443)
what is ec2 and its types.
what is status check in aws ?
What is jump server/bastion host ?
what is launch template
what are billing and purchasing options in aws
Diff between savings plan and reserved instance
what is EBS volumes and its types (SSD-4,HDD-2,Magnetic-1)
Mounting (Temporary and Permanent)
Snapshot and data lifecycle manager(snapshot polices) in AWS.
```
## imp Question on AWS 
```
1. What is the difference between Read Replica and Multi-AZ?
2. What are the types of Placement Groups?
3. You need to allow HTTP and HTTPS to public EC2 instances but block all other access. How?
4. How would you implement lifecycle policies to reduce S3 cost?
5. What is the difference between Read Replica and Multi-AZ?
6. Which database engines are supported by RDS?
7. What is the difference between an Application Load Balancer (ALB) and a Network Load Balancer (NLB) in AWS?
8. What are the EC2 purchasing options in AWS?
9. A newly launched EC2 in ASG is not receiving traffic. What could be the reasons?
10. What is the difference between NAT Gateway and Bastion Host?
11. What is the default VPC, and how is it different from a custom VPC?
12. How do you get charged for using Amazon CloudWatch?
13. You want to stop an EC2 instance if CPU utilization remains <10% for 1 hour. How will you do that?
```
---
```
What is virtualization ?
Benifits of virtualization.
what is VM
What is Hypervisor and its types.
Difference between Bare metal and Hosted Hypervisior.
Diff btw the cloud models (IaaS,PaaS,SassS).With examples
What is availability zone ?
Explain key pair.
What is public key
What is private key
What is Security Group in AWS ?
What is port ? (ssh-22,http-80,rdp=tcp-3389,https-443)
what is ec2 and its types.
what is status check in aws ?
What is jump server/bastion host ?
what is launch template
what are billing and purchasing options in aws
Diff between savings plan and reserved instance
what is EBS volumes and its types (SSD-4,HDD-2,Magnetic-1)
Mounting (Temporary and Permanent)
Snapshot and data lifecycle manager(snapshot polices) in AWS.
```
```
AWS
22. I have lost my pem file. How to connect with the ec2 instance?
23. What is the difference between L4 and L7 load balancer 
24. What is NAT getaway 
25. What is the difference between internet gateway and nat gateway 
26. Can be access one resource from one VPC to another resource from another VPC
27. What is VPC pairing connection ?
28. What is NACL
29. What is the difference between security group and NACL.
```


---
```
EC2:
Q1) Benefits of capacity reservation?
Q2) How can we get a capacity guarantee with a discount?
Q3) You have a dedicated host physical server of 1TB, and your 256 GB application is already running now, you want to launch a machine of        912 GB, will it launch? Why? How? 
Q4) What are status checks?
Q5) Amazon EC2 purchasing options?

EBS:
Q1) What is Amazon EBS? 
Q2)What are the types of EBS volumes?
Q3)Steps to attach and detach an EBS volume to an EC2 instance? (include Screenshots)
Q4)Can you create a multi-AZ EBS volume? 
Q5) What type of storage does EBS use?
Q6) What are IOPS?
Q7) Explain the difference between Provisioned IOPS and General Purpose SSD? 
Q8) You accidentally deleted an EBS volume. How can you restore it? 
Q9)You need to migrate your EBS volume from one AWS region to another. What steps will you take? 
```
## IMP questions on IAM, S3, CLI, CloudWatch, SNS (date-25/04/2026)
```
1.	Types of policies in IAM
2.	What is an Identity-based policy?
3.	What is an Inline policy?
4.	What is Programmatic access?
5.	What is role-based access control (Rback)?
6.	What is the Schedule Scaling policy? 
7.	What is the Predictive Scaling Policy?
8.	What are the storage classes in the S3 bucket?
9.	What is the object ACL?
10.	Encryptions in Bucket or S3?
11.	Diff between storage classes?
12.	What happens if we delete the latest object in the bucket?
13.	What are the Steps to follow for hosting a static website?
14.	How can you restrict any user from accessing your bucket – Bucket Policy
15.	What is the Minimum storage class duration 
16.	Can I change the storage class after I have once uploaded an object?
17.	What is intelligent teiring?
18.	What is One zone – Infrequent Access one zone
19.	What is cross-region replication?
20.	What is same-region replication?
21.	AWS CLI – How to create S3 and EC2 instances
22.	How can we see which user is configured?
23.	What are the requirements to launch an EC2 instance using CLI?
24.	What is CloudWatch Agent
25.	What is Metrics
26.	What is Logs
27.	How can we give EC2 access to the CloudWatch Agent? – What are the policies we use? – Admin and server policy
28.	What are alarms and their types?
29.	What is CloudWatch logging?
30.	What are CloudWatch events?
31.	What is SNS and its types
32.	What is Topics
33.	What is Subscription
```

# AWS Interview Questions

---

## Cloud Fundamentals

- What are the Cloud Service Models?
- What are Regions and Availability Zones in AWS?

---

## EC2 & Compute

- What is EC2?
- What are EC2 Instance Types?
- What is an AMI (Amazon Machine Image)?
- What is the difference between a Public IP and a Private IP?
- What is a Security Group?
- What is a Status Check in EC2?
- What are the Purchasing Options for an EC2 Instance?

---

## Storage (EBS, S3, EFS)

- What are the EBS Volume Types?
- What is the difference between an AMI and an EBS Snapshot?
- What is EFS (Elastic File System)?
- What is S3 (Simple Storage Service)?
- What is S3 Lifecycle?
- What are the S3 Properties?
- What are the S3 Storage Classes?

---

## IAM (Access Control)

- What is IAM (Identity and Access Management)?
- What is the difference between Console Access and Programmatic Access?
- What is the difference between IAM Policies and IAM Roles?

---

## Networking (VPC)

- What is a VPC (Virtual Private Cloud)?
- What is a Subnet?
- What is the difference between a Public Subnet and a Private Subnet?
- What is the difference between an IGW (Internet Gateway) and an Egress-Only Internet Gateway?
- What is a NAT Gateway?
- What is the difference between VPC Peering and Transit Gateway?
- What is the difference between NACL (Network Access Control List) and a Security Group?
- What are the limitations of a VPC?

---

## Load Balancing & Scaling

- What is a Load Balancer, and what are the types of Load Balancers in AWS?
- What is Auto Scaling in AWS?

---

## Database (RDS)

- What is RDS (Relational Database Service)?
- What is the difference between a Read Replica and a Multi-AZ Deployment?

---

## Monitoring & DNS

- What are the components of CloudWatch?
- What is Route 53?
- What are DNS Records?
- What are the Routing Policies in Route 53?

---

## Advanced Services (CloudFront, Lambda)

- What is CloudFront (CDN)?
- What is AWS Lambda?


