# Project Documentation

## Project Overview
This is a Java-based Spring Boot project that integrates WebSocket and a MySQL database to implement functionalities such as user management, a friend system, study records, and action records. The project also includes front-end resources to support real-time communication and user interaction.

## Technology Stack
- Java 17
- Spring Boot
- WebSocket
- MySQL
- Maven
- Front-end: HTML, CSS, JavaScript

## Project Structure
- `src/main/java`: Java source code
- `src/main/resources`: Resource files, including front-end static resources and configuration files
- `Dockerfile`: Used to build Docker images
- `pom.xml`: Maven project configuration file

## Functional Modules

### User Management
- User registration and login
- User information update
- User level and experience management

### Friend System
- Add, delete friends
- Query friend list

### Study Records
- Study history tracking
- Statistics for courses and algorithm study

### Action Records
- Upload and download action data

### Login Logs
- Record user login times
- Count active days

### WebSocket Communication
- Real-time message push
- User-to-user communication

## Installation and Deployment

### Running Locally
1. Install JDK 17
2. Install MySQL and configure the database
3. Modify the database configuration in `application.properties`
4. Build the project using Maven:
   ```bash
   mvn clean install
   ```
5. Run the project:
   ```bash
   java -jar target/_111-0.0.1-SNAPSHOT.jar
   ```

### Docker Deployment
1. Build the Docker image:
   ```bash
   docker build -t server_data_structure .
   ```
2. Run the Docker container:
   ```bash
   docker run -p 8080:8080 server_data_structure
   ```

## API Documentation

### User-related
- **Register**: `POST /api/register`
- **Login**: `POST /api/login`
- **User Info**: `GET /api/me/space?username=xxx`
- **Update User Info**: `PUT /api/me/space`

### Friend-related
- **Add Friend**: `POST /api/addFriends`
- **Delete Friend**: `POST /api/deleteFriends`
- **Get Friend List**: `GET /api/friends?username=xxx`

### Study Records
- **Generate Study Record**: `POST /api/me/studyrecord/generatenewrecord`
- **Generate Practice Record**: `POST /api/me/studyrecord/newpractice`
- **Get Study History**: `GET /api/me/studyrecord/history`
- **Get Practice History**: `GET /api/me/studyrecord/Practicehistory`
- **Count Algorithms**: `GET /api/me/studyrecord/countalgorithm`
- **Count Courses**: `GET /api/me/studyrecord/countcourse`

### Action Records
- **Upload Action**: `POST /api/upload_action`
- **Download Action**: `GET /api/download_action`

### Login Logs
- **Get Last Login Time**: `GET /api/me/studyrecord/lastlogin`
- **Count Active Days**: `GET /api/me/studyrecord/activedays`
- **Get User Level**: `GET /api/me/studyrecord/userlevel`
- **Get User Experience**: `GET /api/me/studyrecord/userexp`

## Database Design
- `user`: User information table
- `friend`: Friend relationship table
- `learning_history`: Study record table
- `action`: Action record table
- `login_log`: Login log table

## Front-end Resources
- Static resources are located in `src/main/resources/static`
- Includes JavaScript, CSS, images, and other resources

## WebSocket Configuration
- WebSocket endpoint: `/ws`
- Using STOMP protocol
- Message broker: `/topic`

## Contribution Guide
- Fork the project
- Create a new branch
- Commit your code
- Create a Pull Request

## License
MIT License