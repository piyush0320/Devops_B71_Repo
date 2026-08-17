## Terraform blocks 
1. provider block 
2. terraform block
3. resource block
4. data block
5. output block
6. variable block
7. locals block
8. module block
9. backend block
10. workspace block
11. move block

## Terraform provider block
```.tf 
provider "aws" {
  region = "us-west-2"
  access_key = "your_access_key"
  secret_key = "your_secret_key"
}
```
```.tf 
provider "azurerm" {
    alias = "azure_cloud"
  resource_group_name = "example-resource-group"
}
```

```.tf 
terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 6.0"
    }
  }
}
```
```.tf 
resource "aws_instance" "example" {
  ami           = "ami-0c55b159cbfafe1f0"
  instance_type = "t2.micro"

  tags = {
    Name = "ExampleInstance"
  }
}
```

```.tf 
data "aws_vpc" "example" {
  filter {
    name   = "tag:Name"
    values = ["example-vpc"]
  }
}
```

```.tf
output "instance_id" {
  value = aws_instance.example.id
}
```

```.tf
variable "instance_type" {
  description = "Type of instance to create"
  type        = string
  default     = "t3.micro"
}
```
```.tf 
locals {
  instance_name = "example-instance"
}
```

```.tf
module "vpc" {
  source = "terraform-aws-modules/vpc/aws"
    version = "3.0.0"
    name = "example-vpc"    
```

```.tf 
backend "s3" {
  bucket = "my-terraform-state"
  key    = "path/to/my/key"
  region = "us-west-2"
}
```

```.tf
move {
  from = aws_instance.old_instance
  to   = aws_instance.new_instance
}
```
## Terraform workspace block
terraform workspace new dev

---








