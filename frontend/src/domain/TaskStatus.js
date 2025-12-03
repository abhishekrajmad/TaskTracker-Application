export const TaskStatus = {
  OPEN: "OPEN",
  CLOSED: "CLOSED",
};

export function isTaskStatus(value) {
  return Object.values(TaskStatus).includes(value);
}

