# Spring Mail 📧

A simple Spring Boot project for sending emails using a Gmail account and `spring-boot-starter-mail`.

## Features ✅
- This repository contains a small application that exposes an HTTP endpoint for sending emails.

## Project Structure 📂
- Main code: `src/main/java/dev/jhon0206/springmail`
- Email controller: `controller/MailController.java`
- Email service: `service/EmailService.java`
- Email DTO: `dto/EmailDto.java`
- Configuration: `src/main/resources/application.properties`

## Requirements 💻
- Java 25+ (Also works in Java 17+, change the version on the `pom.xml`)
- Maven (includes `mvnw` / `mvnw.cmd`, you can use the wrapper)
- A Gmail account with App Password authentication or an account configured to allow SMTP access via OAuth2 (recommended: App Password when using simple authentication).

**Security Warning**
Do not put your real password in public repositories. Use environment variables, local secret files, or a secrets manager for CI/CD.

# Getting Started
### 1. Clone the repository
```sh
git clone https://github.com/Jhon0206/spring_mail.git
cd spring_mail
```
## 2. Configure the application.properties

In `src/main/resources/application.properties`, add or update the following properties with your credentials:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=YOUR_APP_PASSWORD
spring.mail.protocol=smtp
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.test-connection=false
```
### 3. Build and Run

```sh
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080/`.

# API Endpoints 🌐
``POST /send-mail``
- This application exposes (for example) a `POST /mail/send` endpoint that receives a JSON object containing the fields from the `EmailDto`.
- **Example of the JSON body:**

```json
{
    "to": "recipient@example.com",
    "subject": "Test from Spring Mail",
    "text": "Hello, this is a test email."
}