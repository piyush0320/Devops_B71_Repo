## Docker Architecture 
![](./images/dockerarchitecture.png)
---

# COMMANDS
`docekr ps` list all running container 

`docker ps -a` list all the container 
```
container ID —> uniq ID for each container 
Image —> template to run container 
Command —> dockerfile command which run this container 
Created —> time created ago 
status —> status of container 
                 |-> running —> container is running 
                 |-> Exited —> container is stoped and removed with error code (0 - ok , 137- 
                 |-> stopped —> container is stooped 
size —> size of container 
```


`docker inspect` —> high level information about : image,container, network, volume, (components) 

`docker rm -f <cont_ID>` to remove container 

`docker pull` pull image from docker hub 

`docker run -d <image>` run container in baground 

`docker exec -it <cont_ID> shell`  —> to interact with container 


`docker run -d -P —name test-nginx nginx` —> run container on random port of bridge network type 
`-P` —> on random port 
`-p` —> run on specified port 

`docker run -d -p 80:80 —name test-nginx2 nginx` —> run on specified port 80 

`80:__ —> run on desired port` 
`__:80 —> nginx is runing on 80 port in dockerfile Exposed port `

`docker run -d —expose 8080 -p 8080:80 —name nginx-test nginx` same as privious command 

---

`docker prun images` —> remove all the unused images 
`docker container prun` —> removed all the stooped container 
- not recomended as it remove all the container and images which are not running and unflaged images 


---
std out --> application success loggs 
std error ---> application error logs 
## Error logs 
```.tf
0: Success. The container command finished successfully and exited on its own.
1: General error. This indicates a generic application error, runtime failure, or a container misconfiguration.
127: Command not found. The shell could not find the script or binary specified in the container's entrypoint or command.
137: Process killed. The container was forcefully terminated (SIGKILL). This most commonly happens when the system runs out of memory (OOM killer) or when docker stop times out and forces a shutdown.
143: Graceful termination. The container received a request to stop (SIGTERM) and exited cleanly within the allowed time fram
```
---
## Dockerfile 
- set of instrucation to build an docker image 
- docker deamon create an docker iamage
- naming of instrucation file should be only `dockerfile` 

```
FROM -----  ## base image decided as application is runnning on which platform like node nginx ubuntu etc
ENV ---- ## environment varaible to call out specified function (password and username id )
WORKDIR --- ## specified an working dir for the docker to work in ; where all the commands exicute 
ADD ---- ## local system data add to docker container when its running and also can download data from urls
COPY --- ## copy files from local system to container
EXPOSE --- ## port on which the application is running on # componies never expose their application on defalt port
RUN ----- ## run commands ; linux based command (yum , apt )
ARG ----- ## run repetative arguments
# hashtag will be counted as comment in file

EXPOSE ---- ## exposed container on specified port

VOLUME ---- ## attach volume

CMD ---- ## last step ; same as application restarting apk
## cmd differe from application to application 
```

```Dockerfile
FROM nginx:latest   

RUN mkdir -p /mnt && apt-get update && apt-get install -y unzip

ADD https://templatemo.com/download/templatemo_606_string_master /mnt/template.zip

RUN unzip /mnt/template.zip -d /mnt

RUN cp -r /mnt/templatemo_606_string_master/* /usr/share/nginx/html/

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
```
```bash
docker run -d \
  -p 80:80 \
  -v /mnt/data:/usr/share/nginx/html \
  --name nginx-template \
  nginx-template
```




















