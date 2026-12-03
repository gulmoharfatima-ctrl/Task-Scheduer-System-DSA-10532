
import java.util.*;

class Task {
    int id;
    String name;
    int priority;
    int arrivalOrder;

    Task(int id, String name, int priority, int arrivalOrder) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }

    void display() {
        System.out.println("T" + id + " | " + name + " | P" + priority);
    }
}

class TaskSchedulerManager {

    Task[] heap = new Task[100];
    int size = 0;
    int taskId = 1;
    int arrival = 1;

    Queue<Task> completed = new LinkedList<>();

    // Compare priority and arrival order
    boolean isSmaller(Task a, Task b) {
        if (a.priority != b.priority) {
            return a.priority < b.priority;
        }
        return a.arrivalOrder < b.arrivalOrder;
    }

    
    void addTask(String name, int priority) {

        if (priority < 1 || priority > 5) {
            System.out.println(
                "Invalid priority. Enter a value from 1 to 5."
            );
            return;
        }

        if (size == heap.length) {
            System.out.println("Task storage is full.");
            return;
        }

        Task task = new Task(taskId++, name, priority, arrival++);

        heap[size] = task;
        int index = size;
        size++;

        
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (isSmaller(heap[index], heap[parent])) {
                Task temp = heap[index];
                heap[index] = heap[parent];
                heap[parent] = temp;

                index = parent;
            } else {
                break;
            }
        }

        System.out.println("Task added. ID: T" + task.id);
    }

    
    void executeTask() {

        if (size == 0) {
            System.out.println("No tasks pending.");
            return;
        }

        Task task = heap[0];

        System.out.println(
            "Executing T" + task.id + ": " +
            task.name + " (P" + task.priority + ")"
        );

        completed.add(task);

        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;

        // Heapify Down
        int index = 0;

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size &&
                isSmaller(heap[left], heap[smallest])) {
                smallest = left;
            }

            if (right < size &&
                isSmaller(heap[right], heap[smallest])) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            Task temp = heap[index];
            heap[index] = heap[smallest];
            heap[smallest] = temp;

            index = smallest;
        }
    }

    // Display pending tasks using Insertion Sort
    void viewPendingTasks() {

        if (size == 0) {
            System.out.println("Pending tasks: 0");
            return;
        }

        Task[] copy = Arrays.copyOf(heap, size);

        // Insertion Sort
        for (int i = 1; i < copy.length; i++) {

            Task key = copy[i];
            int j = i - 1;

            while (j >= 0 && isSmaller(key, copy[j])) {
                copy[j + 1] = copy[j];
                j--;
            }

            copy[j + 1] = key;
        }

        System.out.println("Pending Tasks:");

        for (Task task : copy) {
            task.display();
        }
    }

    // Display completed tasks using FIFO Queue
    void viewCompletedTasks() {

        if (completed.isEmpty()) {
            System.out.println("No completed tasks.");
            return;
        }

        System.out.println("Completed Tasks:");

        for (Task task : completed) {
            System.out.print("T" + task.id + " ");
        }

        System.out.println();
    }
}

public class TaskScheduler {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskSchedulerManager scheduler = new TaskSchedulerManager();

        int choice = 0;

        do {
            System.out.println("\n===== TASK SCHEDULER SYSTEM =====");
            System.out.println("1. Add Task");
            System.out.println("2. Execute Next Task");
            System.out.println("3. View Pending Tasks");
            System.out.println("4. View Completed Tasks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter task name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter priority (1-5): ");

                    try {
                        int priority = Integer.parseInt(
                            sc.nextLine().trim()
                        );

                        scheduler.addTask(name, priority);

                    } catch (NumberFormatException e) {
                        System.out.println(
                            "Invalid priority. Enter a value from 1 to 5."
                        );
                    }
                    break;

                case 2:
                    scheduler.executeTask();
                    break;

                case 3:
                    scheduler.viewPendingTasks();
                    break;

                case 4:
                    scheduler.viewCompletedTasks();
                    break;

                case 5:
                    System.out.println(
                        "Exiting Task Scheduler System."
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Try again."
                    );
            }

        } while (choice != 5);

        sc.close();
    }
}
