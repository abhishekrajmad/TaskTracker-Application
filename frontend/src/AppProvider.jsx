import React, { createContext, useContext, useReducer, useEffect } from "react";
import axios from "axios";

// Action types
const FETCH_TASKLISTS = "FETCH_TASKLISTS";
const GET_TASKLIST = "GET_TASKLIST";
const CREATE_TASKLIST = "CREATE_TASKLIST";
const UPDATE_TASKLIST = "UPDATE_TASKLIST";
const DELETE_TASKLIST = "DELETE_TASKLIST";
const FETCH_TASKS = "FETCH_TASKS";
const CREATE_TASK = "CREATE_TASK";
const GET_TASK = "GET_TASK";
const UPDATE_TASK = "UPDATE_TASK";
const DELETE_TASK = "DELETE_TASK";

// Reducer
const reducer = (state, action) => {
  switch (action.type) {
    case FETCH_TASKLISTS:
      return { ...state, taskLists: action.payload };
    case GET_TASKLIST:
      return {
        ...state,
        taskLists: state.taskLists.some((wl) => wl.id === action.payload.id)
          ? state.taskLists.map((wl) =>
              wl.id === action.payload.id ? action.payload : wl
            )
          : [...state.taskLists, action.payload],
      };
    case CREATE_TASKLIST:
      return { ...state, taskLists: [...state.taskLists, action.payload] };
    case UPDATE_TASKLIST:
      return {
        ...state,
        taskLists: state.taskLists.map((wl) =>
          wl.id === action.payload.id ? action.payload : wl
        ),
      };
    case DELETE_TASKLIST:
      return {
        ...state,
        taskLists: state.taskLists.filter((wl) => wl.id !== action.payload),
      };
    case FETCH_TASKS:
      return {
        ...state,
        tasks: {
          ...state.tasks,
          [action.payload.taskListId]: action.payload.tasks,
        },
      };
    case CREATE_TASK:
      return {
        ...state,
        tasks: {
          ...state.tasks,
          [action.payload.taskListId]: [
            ...(state.tasks[action.payload.taskListId] || []),
            action.payload.task,
          ],
        },
      };
    case GET_TASK: {
      const existingTasks = state.tasks[action.payload.taskListId] || [];
      const taskExists = existingTasks.some(
        (task) => task.id === action.payload.task.id
      );

      const updatedTasks = taskExists
        ? existingTasks.map((task) =>
            task.id === action.payload.task.id ? action.payload.task : task
          )
        : [...existingTasks, action.payload.task];

      return {
        ...state,
        tasks: {
          ...state.tasks,
          [action.payload.taskListId]: updatedTasks,
        },
      };
    }
    case UPDATE_TASK:
      return {
        ...state,
        tasks: {
          ...state.tasks,
          [action.payload.taskListId]: state.tasks[
            action.payload.taskListId
          ].map((task) =>
            task.id === action.payload.taskId ? action.payload.task : task
          ),
        },
      };
    case DELETE_TASK:
      return {
        ...state,
        tasks: {
          ...state.tasks,
          [action.payload.taskListId]: state.tasks[
            action.payload.taskListId
          ].filter((task) => task.id !== action.payload.taskId),
        },
      };
    default:
      return state;
  }
};

// Initial state
const initialState = {
  taskLists: [],
  tasks: {},
};

const AppContext = createContext(undefined);

const jsonHeaders = {
  headers: { "Content-Type": "application/json" },
};

const API_BASE = "/api";

// Provider component
export const AppProvider = ({ children }) => {
  const [state, dispatch] = useReducer(reducer, initialState);

  // API calls
  const api = {
    fetchTaskLists: async () => {
      try {
        const response = await axios.get(
          `${API_BASE}/task-lists`,
          jsonHeaders
        );
        dispatch({ type: FETCH_TASKLISTS, payload: response.data });
        return response.data;
      } catch (error) {
        console.error("fetchTaskLists error:", error);
      }
    },
    getTaskList: async (id) => {
      try {
        const response = await axios.get(
          `${API_BASE}/task-lists/${id}`,
          jsonHeaders
        );
        dispatch({ type: GET_TASKLIST, payload: response.data });
        return response.data;
      } catch (error) {
        console.error("getTaskList error:", error);
      }
    },
    createTaskList: async (taskList) => {
      try {
        const response = await axios.post(
          `${API_BASE}/task-lists`,
          taskList,
          jsonHeaders
        );
        dispatch({ type: CREATE_TASKLIST, payload: response.data });
        return response.data;
      } catch (error) {
        console.error("createTaskList error:", error);
      }
    },
    updateTaskList: async (id, taskList) => {
      try {
        const response = await axios.put(
          `${API_BASE}/task-lists/${id}`,
          taskList,
          jsonHeaders
        );
        dispatch({ type: UPDATE_TASKLIST, payload: response.data });
        return response.data;
      } catch (error) {
        console.error("updateTaskList error:", error);
      }
    },
    deleteTaskList: async (id) => {
      try {
        await axios.delete(`${API_BASE}/task-lists/${id}`, jsonHeaders);
        dispatch({ type: DELETE_TASKLIST, payload: id });
      } catch (error) {
        console.error("deleteTaskList error:", error);
      }
    },

    // TASKS ------------- (backend must support these paths)
    fetchTasks: async (taskListId) => {
      try {
        const response = await axios.get(
          `${API_BASE}/task-lists/${taskListId}/tasks`,
          jsonHeaders
        );
        dispatch({
          type: FETCH_TASKS,
          payload: { taskListId, tasks: response.data },
        });
        return response.data;
      } catch (error) {
        console.error("fetchTasks error:", error);
      }
    },
    createTask: async (taskListId, task) => {
      try {
        const response = await axios.post(
          `${API_BASE}/task-lists/${taskListId}/tasks`,
          task,
          jsonHeaders
        );
        dispatch({
          type: CREATE_TASK,
          payload: { taskListId, task: response.data },
        });
        return response.data;
      } catch (error) {
        console.error("createTask error:", error);
      }
    },
    getTask: async (taskListId, taskId) => {
      try {
        const response = await axios.get(
          `${API_BASE}/task-lists/${taskListId}/tasks/${taskId}`,
          jsonHeaders
        );
        dispatch({
          type: GET_TASK,
          payload: { taskListId, task: response.data },
        });
        return response.data;
      } catch (error) {
        console.error("getTask error:", error);
      }
    },
    updateTask: async (taskListId, taskId, task) => {
      try {
        const response = await axios.put(
          `${API_BASE}/task-lists/${taskListId}/tasks/${taskId}`,
          task,
          jsonHeaders
        );
        dispatch({
          type: UPDATE_TASK,
          payload: { taskListId, taskId, task: response.data },
        });
        return response.data;
      } catch (error) {
        console.error("updateTask error:", error);
      }
    },
    deleteTask: async (taskListId, taskId) => {
      try {
        await axios.delete(
          `${API_BASE}/task-lists/${taskListId}/tasks/${taskId}`,
          jsonHeaders
        );
        dispatch({ type: DELETE_TASK, payload: { taskListId, taskId } });
      } catch (error) {
        console.error("deleteTask error:", error);
      }
    },
  };

  useEffect(() => {
    api.fetchTaskLists();
  }, []);

  return (
    <AppContext.Provider value={{ state, api }}>
      {children}
    </AppContext.Provider>
  );
};

// Custom hook
export const useAppContext = () => {
  const context = useContext(AppContext);
  if (context === undefined) {
    throw new Error("useAppContext must be used within an AppProvider");
  }
  return context;
};
