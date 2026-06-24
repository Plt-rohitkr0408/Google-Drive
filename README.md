# Google Drive Clone (Microservices)

## Overview

This project is a simplified Google Drive backend built using Spring Boot Microservices. It allows users to manage folders and files and perform search operations across the system.

The application is divided into three independent microservices:

1. **Folder Service** - Manages folders and folder hierarchy.
2. **File Service** - Handles file upload, download, and file management.
3. **Search Service** - Searches files and folders using inter-service communication via OpenFeign.

---

## Architecture

```text
                    +----------------+
                    | Search Service |
                    +--------+-------+
                             |
               +-------------+-------------+
               |                           |
               v                           v
      +----------------+         +----------------+
      | Folder Service |         |  File Service  |
      +----------------+         +----------------+
```

---

## Technologies Used

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Web
* OpenFeign
* H2 Database / MySQL
* Maven
* REST APIs

---

## Features

### Folder Service

* Create Folder
* Get Folder By Id
* Get All Folders
* Get Child Folders By Parent Id
* Delete Folder

### File Service

* Upload File
* Download File
* Get File By Id
* Get All Files
* Delete File

### Search Service

* Search Files By Name
* Search Folders By Name
* Global Search Across Files and Folders
* Communication with other microservices using Feign Client

---

## Project Structure

```text
google-drive/
│
├── folder-service/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   └── model/
│
├── file-service/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   └── model/
│
├── search-service/
│   ├── controller/
│   ├── client/
│   └── service/
│
└── README.md
```

---

## API Endpoints

### Folder Service

#### Create Folder

```http
POST /api/folders
```

Request Body

```json
{
  "name": "Documents",
  "parentId": null
}
```

#### Get Folder By Id

```http
GET /api/folders/{id}
```

#### Get All Folders

```http
GET /api/folders
```

#### Delete Folder

```http
DELETE /api/folders/{id}
```

---

### File Service

#### Upload File

```http
POST /api/files/upload
```

Form Data

```text
filename : resume.pdf
file     : <multipart-file>
folderId : 123
```

#### Download File

```http
GET /api/files/download/{id}
```

#### Get File By Id

```http
GET /api/files/{id}
```

#### Get All Files

```http
GET /api/files
```

#### Delete File

```http
DELETE /api/files/{id}
```

---

### Search Service

#### Search Files

```http
GET /api/search/files?searchText=resume
```

#### Search Folders

```http
GET /api/search/folders?searchText=document
```

#### Global Search

```http
GET /api/search?searchText=project
```

Response

```json
{
  "files": [],
  "folders": []
}
```

---

## Feign Client Example

```java
@FeignClient(name = "file-service")
public interface FileClient {

    @GetMapping("/api/files")
    List<Map<String, Object>> getAllFiles();
}
```

---
