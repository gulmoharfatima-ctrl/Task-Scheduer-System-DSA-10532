# Task Scheduler System

A command-line Task Scheduler System implemented in Java that prioritizes and executes tasks using fundamental data structures and algorithms, including a custom **Min-Heap**, **Insertion Sort**, and a **FIFO Queue**.

## Features

- **Priority-Based Scheduling:** Tasks are assigned a priority level from `1` (highest priority) to `5` (lowest priority).
- **FIFO Tie-Breaking:** If two tasks share the same priority level, the task added earlier (`arrivalOrder`) is executed first.
- **Custom Min-Heap:** Efficiently manages pending tasks in memory (up to 100 tasks), ensuring $O(\log n)$ insertion and extraction of the highest-priority task.
- **Sorted Pending View:** Displays all pending tasks in their exact execution order without mutating the underlying heap structure.
- **Execution History:** Tracks and displays completed tasks in chronological order of execution.
- **Input Validation:** Handles invalid menu selections, non-numeric inputs, out-of-range priorities, and capacity limits gracefully.

---

## Data Structures & Algorithms Used

| Component | Implementation | Time Complexity | Purpose |
| :--- | :--- | :--- | :--- |
| **Task Queue** | Array-backed Min-Heap | Insert: $O(\log n)$<br>Extract: $O(\log n)$ | Always keeps the highest-priority (and earliest-arriving) task at the root (`index 0`). |
| **Pending Display** | Insertion Sort (on array copy) | $O(n^2)$ | Sorts a temporary snapshot of the heap to display pending tasks in execution order. |
| **Completed Log** | `java.util.LinkedList` (Queue) | Enqueue: $O(1)$ | Records executed tasks in First-In, First-Out (FIFO) order. |

---

## Prerequisites

- **Java Development Kit (JDK):** Version 8 or higher.

---

## Getting Started

### 1. Compile the Program
Open your terminal or command prompt, navigate to the directory containing `TaskScheduler.java`, and run:

```bash
javac TaskScheduler.java
```

### 2. Run the Application
Execute the compiled bytecode:

```bash
java TaskScheduler
```

---

## Usage Example

Once the program starts, interact with it through the console menu:

```text
===== TASK SCHEDULER SYSTEM =====
1. Add Task
2. Execute Next Task
3. View Pending Tasks
4. View Completed Tasks
5. Exit
Enter your choice: 1
Enter task name: Fix critical server bug
Enter priority (1-5): 1
Task added. ID: T1

===== TASK SCHEDULER SYSTEM =====
1. Add Task
2. Execute Next Task
3. View Pending Tasks
4. View Completed Tasks
5. Exit
Enter your choice: 1
Enter task name: Update documentation
Enter priority (1-5): 4
Task added. ID: T2

===== TASK SCHEDULER SYSTEM =====
1. Add Task
2. Execute Next Task
3. View Pending Tasks
4. View Completed Tasks
5. Exit
Enter your choice: 3
Pending Tasks:
T1 | Fix critical server bug | P1
T2 | Update documentation | P4

===== TASK SCHEDULER SYSTEM =====
1. Add Task
2. Execute Next Task
3. View Pending Tasks
4. View Completed Tasks
5. Exit
Enter your choice: 2
Executing T1: Fix critical server bug (P1)
```

---

## Code Structure

- **`Task`**: Represents an individual task with an auto-incremented `id`, `name`, `priority` (`1`–`5`), and `arrivalOrder`.
- **`TaskSchedulerManager`**: Encapsulates the Min-Heap array (`capacity = 100`), heapify-up/heapify-down operations, insertion sort display logic, and the completed tasks queue.
- **`TaskScheduler`**: Contains the `main` method and the interactive CLI loop.