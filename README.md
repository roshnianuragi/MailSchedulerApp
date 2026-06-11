# Mail Scheduler Application

## Overview

Mail Scheduler Application is a Spring Boot based project that automates email delivery. The application allows users to send emails manually through REST APIs and also supports automated weekly email reports using Spring Scheduler.

The project demonstrates the implementation of email services, scheduling, asynchronous processing, file attachments, inline image support, exception handling, and REST API development using Spring Boot.

---

## Features

### Manual Email Sending

* Send emails using REST APIs.
* Support for HTML email content.
* Send emails with file attachments.
* Display inline images inside email templates.

### Automated Weekly Reports

* Automatically sends weekly reports using Spring Scheduler.
* Configured to run every Monday at 9:00 AM.
* Attaches all available report files from the configured reports directory.

### Asynchronous Processing

* Uses Spring Async support.
* Email processing runs in a separate thread.
* Improves application responsiveness.

### Exception Handling

* Custom exception handling for email-related failures.
* Proper validation for missing files and resources.

---

## Technologies Used

* Java 21
* Spring Boot
* Spring Mail
* Spring Scheduler
* Spring Async
* Maven
* REST API
* Gmail SMTP

---

## Project Structure

```text
src/main/java
|
|-- controller
|     |-- MailWorkController.java
|
|-- service
|     |-- EmailService.java
|
|-- scheduler
|     |-- WeeklyReportScheduler.java
|
|-- exception
|     |-- EmailSendException.java
|
|-- resources
|     |-- FilePathResource.java
|
|-- record
|     |-- RequestWork.java
|
|-- MailSchedulerAppApplication.java
```

---

## System Workflow

### Manual Email Flow

1. Client sends request to `/sendMail`.
2. Controller receives request data.
3. Service creates MIME email.
4. Inline image is attached.
5. Optional attachment is added.
6. Email is sent using Gmail SMTP.

### Weekly Report Flow

1. Scheduler triggers every Monday at 9:00 AM.
2. EmailService collects report files.
3. Weekly email template is generated.
4. Inline image is attached.
5. Report files are attached.
6. Email is delivered automatically.

---

## API Endpoint

### Send Email

**POST**

```http
http://localhost:8080/sendMail
```

### Request Body

```json
{
  "toEmail": "example@gmail.com",
  "subject": "Test Mail",
  "body": "<h1>Hello User</h1>",
  "filePath": "D:/Reports/sample.pdf"
}
```

### Success Response

```text
Send Successfully...
```

---

## Scheduler Configuration

The application uses Spring Scheduler for automatic email delivery.

```java
@Scheduled(cron = "0 0 9 * * MON")
```

This configuration executes the scheduled task every Monday at 9:00 AM.

---

## Email Template Features

* HTML Email Support
* Inline Logo/Image
* Professional Email Layout
* File Attachments
* Automated Weekly Reports

---

## Exception Handling

The application throws custom exceptions in the following cases:

* Image file not found
* Report folder not found
* Email sending failure
* Invalid attachment path

Custom Exception:

```java
EmailSendException
```

---

## Future Enhancements

* Database Integration
* Email History Tracking
* Dynamic Scheduling
* Multiple Recipients Support
* Email Templates Management
* Admin Dashboard

---

## Author

Roshni Anuragi

B.Tech Graduate | Java Developer

---

## Conclusion

This project demonstrates practical implementation of Spring Boot concepts including REST APIs, Scheduling, Asynchronous Processing, Email Services, File Handling, Exception Handling, and MIME Message Processing.

The application can be used as a foundation for enterprise-level notification and reporting systems.
