自动测试类位置：sso-demo/src/test/java/com/zoe/ssodemo/SsoDemoApplicationTests.java

1.构建镜像
docker build -t xxxxx:xxx
docker image save xxxx

2.试运行单例
docker run -it xxxx:xxx bash

3.k8s部署
kubectl apply deployment.yaml

4.日志观测
kubectl log xxxx

