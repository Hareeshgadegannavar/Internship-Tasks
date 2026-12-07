package Task3_TaskManagerCRUD;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    static int nextId = 1;

    // CREATE operation
    public static void addTask() {

        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        Task task = new Task(nextId, title, description);

        tasks.add(task);

        System.out.println("Task added successfully!");
        nextId++;
    }

    // READ operation
    public static void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n========== YOUR TASKS ==========");

        for (Task task : tasks) {
            task.displayTask();
        }
    }

    // UPDATE operation
    public static void updateTask() {

        System.out.print("Enter Task ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        for (Task task : tasks) {

            if (task.getId() == id) {

                System.out.print("Enter new title: ");
                String title = scanner.nextLine();

                System.out.print("Enter new description: ");
                String description = scanner.nextLine();

                task.setTitle(title);
                task.setDescription(description);

                System.out.println("Task updated successfully!");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    // DELETE operation
    public static void deleteTask() {

        System.out.print("Enter Task ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        for (Task task : tasks) {

            if (task.getId() == id) {

                tasks.remove(task);

                System.out.println("Task deleted successfully!");
                return;
            }
        }

        System.out.println("Task not found!");
    }

    // MAIN METHOD
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========== TASK MANAGER ==========");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();

            switch (input) {

                case "1":
                    addTask();
                    break;

                case "2":
                    viewTasks();
                    break;

                case "3":
                    updateTask();
                    break;

                case "4":
                    deleteTask();
                    break;

                case "5":
                    System.out.println("Thank you for using Task Manager!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
