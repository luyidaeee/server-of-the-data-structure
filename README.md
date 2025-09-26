# 项目文档

## 项目简介
这是一个基于Java的Spring Boot项目，结合WebSocket和MySQL数据库，实现用户管理、好友系统、学习记录、动作记录等功能。项目还集成了前端资源，支持实时通信和用户交互。

## 技术栈
- Java 17
- Spring Boot
- WebSocket
- MySQL
- Maven
- 前端：HTML, CSS, JavaScript

## 项目结构
- `src/main/java`：Java源代码
- `src/main/resources`：资源文件，包括前端静态资源和配置文件
- `Dockerfile`：用于构建Docker镜像
- `pom.xml`：Maven项目配置文件

## 功能模块

### 用户管理
- 用户注册、登录
- 用户信息更新
- 用户等级和经验值管理

### 好友系统
- 添加、删除好友
- 查询好友列表

### 学习记录
- 学习历史记录
- 课程和算法学习统计

### 动作记录
- 动作数据的上传和下载

### 登录日志
- 记录用户登录时间
- 统计活跃天数

### WebSocket通信
- 实时消息推送
- 用户间通信

## 安装与部署

### 本地运行
1. 安装JDK 17
2. 安装MySQL并配置数据库
3. 修改`application.properties`中的数据库配置
4. 使用Maven构建项目：
   ```bash
   mvn clean install
   ```
5. 运行项目：
   ```bash
   java -jar target/_111-0.0.1-SNAPSHOT.jar
   ```

### Docker部署
1. 构建Docker镜像：
   ```bash
   docker build -t server_data_structure .
   ```
2. 运行Docker容器：
   ```bash
   docker run -p 8080:8080 server_data_structure
   ```

## API文档

### 用户相关
- **注册**：`POST /api/register`
- **登录**：`POST /api/login`
- **用户信息**：`GET /api/me/space?username=xxx`
- **更新用户信息**：`PUT /api/me/space`

### 好友相关
- **添加好友**：`POST /api/addFriends`
- **删除好友**：`POST /api/deleteFriends`
- **获取好友列表**：`GET /api/friends?username=xxx`

### 学习记录
- **生成学习记录**：`POST /api/me/studyrecord/generatenewrecord`
- **生成练习记录**：`POST /api/me/studyrecord/newpractice`
- **获取学习历史**：`GET /api/me/studyrecord/history`
- **获取练习历史**：`GET /api/me/studyrecord/Practicehistory`
- **统计算法数量**：`GET /api/me/studyrecord/countalgorithm`
- **统计课程数量**：`GET /api/me/studyrecord/countcourse`

### 动作记录
- **上传动作**：`POST /api/upload_action`
- **下载动作**：`GET /api/download_action`

### 登录日志
- **获取最后登录时间**：`GET /api/me/studyrecord/lastlogin`
- **统计活跃天数**：`GET /api/me/studyrecord/activedays`
- **获取用户等级**：`GET /api/me/studyrecord/userlevel`
- **获取用户经验值**：`GET /api/me/studyrecord/userexp`

## 数据库设计
- `user`：用户信息表
- `friend`：好友关系表
- `learning_history`：学习记录表
- `action`：动作记录表
- `login_log`：登录日志表

## 前端资源
- 静态资源位于`src/main/resources/static`
- 包含JavaScript、CSS、图片等资源

## WebSocket配置
- WebSocket端点：`/ws`
- 使用STOMP协议
- 消息代理：`/topic`

## 贡献指南
- Fork项目
- 创建新分支
- 提交代码
- 创建Pull Request

## 许可证
MIT License