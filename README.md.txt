# Digital Citizen Reporting System 🚀

A robust Spring Boot application designed to manage, filter, and automate insurance reporting.

## 🌟 Key Features
- **Dynamic Search:** Filter citizen records using Spring Data JPA (Query by Example).
- **Excel Reporting:** Export data to `.xls` format using **Apache POI**.
- **PDF Reporting:** Generate professional PDF reports using **OpenPDF**.
- **Email Automation:** Automated report delivery with attachments via **JavaMailSender**.
- **Clean Architecture:** Built with a modular, layered approach (Controller-Service-Repository).

## 🛠 Tech Stack
- **Backend:** Java 17, Spring Boot 3.2.3, Spring Data JPA
- **Database:** MySQL
- **Frontend:** JSP, Bootstrap
- **Tools:** Maven, Eclipse STS

## 📂 Project Structure
- `src/main/java/example/util`: Utility classes for file generation & email.
- `src/main/java/example/service`: Business logic for reporting.
- `src/main/java/example/controller`: Request handling and download logic.