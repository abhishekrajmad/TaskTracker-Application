# React + JavaScript + Vite

This is a React task management application built with Vite, JavaScript, and modern React features.

## Getting Started

### Prerequisites

- Node.js (v18 or higher recommended)
- npm or yarn

### Installation

1. Install dependencies:
```bash
npm install
```

### Development

Run the development server:
```bash
npm run dev
```

The app will be available at `http://localhost:5173`

### Build

Build for production:
```bash
npm run build
```

### Preview

Preview the production build:
```bash
npm run preview
```

## Features

- Create and manage task lists
- Add, edit, and delete tasks
- Track task completion status
- Set task priorities (HIGH, MEDIUM, LOW)
- Set due dates for tasks
- View progress for task lists

## Tech Stack

- **React 18** - UI library
- **Vite** - Build tool and dev server
- **NextUI** - UI component library
- **React Router** - Routing
- **Axios** - HTTP client
- **Tailwind CSS** - Styling

## Project Structure

```
src/
  ├── components/          # React components
  ├── domain/             # Domain models (TaskPriority, TaskStatus)
  ├── App.jsx             # Main app component
  ├── AppProvider.jsx     # Context provider for state management
  └── main.jsx            # Entry point
```

## API

The application expects a backend API running on `http://localhost:8080` with the following endpoints:

- `GET /api/task-lists` - Get all task lists
- `GET /api/task-lists/:id` - Get a specific task list
- `POST /api/task-lists` - Create a new task list
- `PUT /api/task-lists/:id` - Update a task list
- `DELETE /api/task-lists/:id` - Delete a task list
- `GET /api/task-lists/:id/tasks` - Get all tasks for a task list
- `GET /api/task-lists/:id/tasks/:taskId` - Get a specific task
- `POST /api/task-lists/:id/tasks` - Create a new task
- `PUT /api/task-lists/:id/tasks/:taskId` - Update a task
- `DELETE /api/task-lists/:id/tasks/:taskId` - Delete a task
