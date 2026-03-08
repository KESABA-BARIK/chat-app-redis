# Redis Chat Application 

## Overview

This project implements a **simple chat backend system** using **Spring Boot and Redis** as the primary data store.
The application supports creating chat rooms, joining chat rooms, sending messages, retrieving chat history, and real-time messaging using **Redis Pub/Sub**.

The system is designed as a **RESTful backend service** and can be tested using **Postman**.

---

## Technology Stack

* Java 17
* Spring Boot
* Spring Web
* Spring Data Redis
* Redis
* Docker (for running Redis)
* Maven
* JUnit (for testing)

---

## System Architecture

The application follows a **layered architecture** to maintain separation of concerns.

Client (Postman)
↓
Controller Layer – Handles REST API requests
↓
Service Layer – Business logic
↓
Repository Layer – Redis data operations
↓
Redis Database

---

## Redis Data Structures Used

| Feature             | Redis Data Structure |
| ------------------- | -------------------- |
| Chat Rooms          | Hash                 |
| Participants        | Set                  |
| Chat Messages       | List                 |
| Real-time Messaging | Pub/Sub              |

Example Redis Keys:

chat:rooms
chat:room:{roomId}:users
chat:room:{roomId}:messages
chatroom:{roomId}

---

## API Endpoints

### 1. Create Chat Room

POST `/api/chatapp/chatrooms`

Request:

```
{
 "roomName": "general"
}
```

Response:

```
{
 "message": "Chat room general created successfully",
 "status": "success"
}
```

---

### 2. Join Chat Room

POST `/api/chatapp/chatrooms/{roomId}/join`

Request:

```
{
 "participant": "guest_user"
}
```

Response:

```
{
 "message": "User guest_user joined chat room general",
 "status": "success"
}
```

---

### 3. Send Message

POST `/api/chatapp/chatrooms/{roomId}/messages`

Request:

```
{
 "participant": "guest_user",
 "message": "Hello everyone!"
}
```

Response:

```
{
 "message": "Message sent successfully",
 "status": "success"
}
```

---

### 4. Retrieve Chat History

GET `/api/chatapp/chatrooms/{roomId}/messages?limit=10`

Response:

```
{
 "message": "Messages retrieved",
 "status": "success",
 "data": [
  {
   "participant": "guest_user",
   "message": "Hello everyone!",
   "timestamp": "2024-01-01T10:00:00Z"
  }
 ]
}
```

---

## Real-Time Messaging

Redis **Pub/Sub** is used to broadcast messages to subscribers.

When a message is sent:

1. The message is stored in a Redis **List**.
2. The message is **published to a Redis channel**.
3. All subscribers listening to the channel receive the message instantly.

Channel pattern:

```
chatroom:{roomId}
```

Example:

```
chatroom:general
```

---

## Error Handling

The application handles common error scenarios such as:

* Creating duplicate chat rooms
* Sending messages to non-existent chat rooms
* Joining invalid rooms
* Invalid request inputs

All errors return consistent JSON responses.

Example:

```
{
 "message": "Chat room does not exist",
 "status": "error"
}
```

---

## Running the Project

### 1. Start Redis

Run Redis using Docker:

```
docker run -p 6379:6379 redis
```

---

### 2. Run the Spring Boot Application

```
mvn spring-boot:run
```

Application will start on:

```
http://localhost:8080
```

---

### 3. Test APIs

Use **Postman** to test the APIs in this order:

1. Create Chat Room
2. Join Chat Room
3. Send Messages
4. Retrieve Chat History

---

## Testing

JUnit tests cover the following scenarios:

* Chat room creation
* Joining chat rooms
* Sending messages
* Retrieving message history
* Error handling scenarios

---

## Key Features

* REST-compliant APIs
* Redis-based chat storage
* Real-time messaging using Pub/Sub
* Modular layered architecture
* Input validation and error handling
* Easily testable using Postman

---

## Author
**KESABA-BARIK**

* GitHub: https://github.com/KESABA-BARIK
* Email: [kesababarik007@gmail.com](mailto:kesababarik007@gmail.com)

Backend Assignment Implementation
Developed using **Spring Boot and Redis** for FreightFox Backend Assignment.
