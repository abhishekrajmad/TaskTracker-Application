# TaskTracker - Task Management Application

A minimal yet effective task management application designed to practice full-stack development. Users can create, update, prioritize, and track tasks with due dates — built with **Java Spring Boot, PostgreSQL, and React**.

## Tech Stack

### Backend
- Java
- Spring Boot
- JPA / Hibernate
- PostgreSQL

### Frontend
- React 18
- Vite
- Tailwind CSS
- NextUI
- Axios
- React Router


## Features

| Category | Features |
|---------|----------|
| Task Management | Create, update, delete tasks |
| Task Metadata | Due dates, priorities (HIGH / MEDIUM / LOW), completion status |
| Organization | Multiple task lists |
| Productivity | Created / updated timestamps for all tasks |
| Connectivity | Full REST API communication between React and Spring Boot |
| Execution | No authentication required — runs locally |


## Project Structure

```
TaskTracker/
│ README.md
│ LICENSE
│
├─ backend/ # Java Spring Boot API (JPA + PostgreSQL)
│ ├─ src/
│ └─ pom.xml
│
└─ frontend/ # React UI (MIT licensed from Devtiro Ltd)
├─ src/
└─ README.md # Original developer's documentation
```

## Backend API Overview

The backend exposes the following REST endpoints to handle task lists and tasks:

### Task Lists
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/task-lists` | Get all task lists |
| GET | `/api/task-lists/{id}` | Get a specific task list |
| POST | `/api/task-lists` | Create a new task list |
| PUT | `/api/task-lists/{id}` | Update a task list |
| DELETE | `/api/task-lists/{id}` | Delete a task list |

### Tasks
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/task-lists/{id}/tasks` | Get all tasks for a task list |
| GET | `/api/task-lists/{id}/tasks/{taskId}` | Get a specific task |
| POST | `/api/task-lists/{id}/tasks` | Create a new task |
| PUT | `/api/task-lists/{id}/tasks/{taskId}` | Update a task |
| DELETE | `/api/task-lists/{id}/tasks/{taskId}` | Delete a task |


## Running the Project Locally

### 🔧 Prerequisites
- Java 17+
- Maven
- PostgreSQL
- Node.js + npm

---

### Backend Setup
```bash
cd backend
mvn spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
The UI will launch at `http://localhost:5173` 


## Attribution
The frontend UI is based on the open-source project by **Devtiro Ltd**, licensed under the MIT License.
Backend logic and full-stack integration were implemented by **Abhishek Raj Madaram**.


