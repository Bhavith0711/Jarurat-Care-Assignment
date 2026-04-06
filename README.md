# Jarurat-Care-Assignment

# 📱 WhatsApp Chatbot Backend Simulation (Spring Boot)

## 🚀 Project Overview

This project is a simple backend simulation of a WhatsApp chatbot built using Java and Spring Boot. It provides a REST API that receives messages and responds with predefined replies.

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* REST API
* Maven

---

## 📌 Features

* POST API endpoint `/webhook`
* Accepts JSON input simulating WhatsApp messages
* Returns predefined responses:

  * "Hi" → "Hello"
  * "Bye" → "Goodbye"
  * अन्य (Other messages) → "I don't understand"
* Logs all incoming messages in the console
* Easy to test using Postman

---

## 📂 Project Structure

```
src/
 └── main/
     ├── java/
     │   └── com/example/chatbot/
     │       ├── controller/
     │       │   └── WebhookController.java
     │       ├── model/
     │       │   ├── MessageRequest.java
     │       │   └── MessageResponse.java
     │       └── ChatbotApplication.java
     └── resources/
         └── application.properties
```

---

## ▶️ How to Run the Project

### 1. Clone the repository

```
git clone https://github.com/your-username/whatsapp-chatbot.git
cd whatsapp-chatbot
```

### 2. Run the application

```
mvn spring-boot:run
```

### 3. Server will start at:

```
http://localhost:8080
```

---

## 🧪 API Testing (Using Postman)

### Endpoint:

```
POST http://localhost:8080/webhook
```

### Request Body:

```json
{
  "message": "Hi"
}
```

### Sample Responses:

#### Input:

```json
{
  "message": "Hi"
}
```

#### Output:

```json
{
  "reply": "Hello"
}
```

---

#### Input:

```json
{
  "message": "Bye"
}
```

#### Output:

```json
{
  "reply": "Goodbye"
}
```

---

#### Input:

```json
{
  "message": "Anything else"
}
```

#### Output:

```json
{
  "reply": "I don't understand"
}
```

---

## 📸 Screenshots

* API request in Postman
<img width="1225" height="681" alt="image" src="https://github.com/user-attachments/assets/56ab1461-5c83-4fbf-955d-235b7b7ba677" />
<img width="1199" height="693" alt="image" src="https://github.com/user-attachments/assets/ae2c58a6-f024-465e-baa2-3b9c80603aa6" />

* API response
* Console logs

---

## 🎥 Demo Video
 

https://github.com/user-attachments/assets/2ebbe5da-b47a-4d1f-bde4-8d56de882de1


* Project overview
* Running the application
* Testing API using Postman

---

## 🌐 Deployment (Bonus)

You can deploy this project using platforms like Render for free hosting.

---

## 📌 Future Improvements

* Add database integration
* Support more chatbot responses
* Integrate with real WhatsApp API
* Add NLP for smarter replies

---

## Made with 💕 Bhavith

---
