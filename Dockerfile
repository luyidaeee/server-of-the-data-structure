# 构建阶段：使用 Eclipse Temurin 17 JDK
FROM eclipse-temurin:17-jdk-jammy AS build

# 维护者信息
LABEL maintainer="419097396@qq.com"

# 创建工作目录
WORKDIR /app

# 将 Maven Wrapper 文件复制到容器中
COPY mvnw ./
COPY .mvn ./.mvn
RUN chmod +x ./mvnw

# 确保 Windows 行尾转为 Unix 行尾
RUN sed -i 's/\r$//' ./mvnw

# 先复制 pom.xml 以缓存依赖
COPY pom.xml ./

# 预下载依赖（减少后续构建变动影响）
RUN ./mvnw -B dependency:go-offline

# 再复制源码并打包（跳过测试）
COPY src ./src
RUN ./mvnw -B clean package -DskipTests

# 运行阶段：使用更小的 JRE 镜像
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# 从构建阶段拷贝产物
COPY --from=build /app/target/_111-0.0.1-SNAPSHOT.jar /app/app.jar

# 暴露端口
EXPOSE 8080

# 启动命令
ENTRYPOINT ["java", "-jar", "/app/app.jar"]