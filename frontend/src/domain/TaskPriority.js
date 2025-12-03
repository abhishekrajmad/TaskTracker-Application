export const TaskPriority = {
  HIGH: "HIGH",
  MEDIUM: "MEDIUM",
  LOW: "LOW",
};

// Type guard for TaskPriority
export function isTaskPriority(value) {
  return Object.values(TaskPriority).includes(value);
}

