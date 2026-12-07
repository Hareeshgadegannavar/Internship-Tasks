package Task5_FileBasedTaskManager;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

    public class TaskManager {

        private static ArrayList<Task> tasks = new ArrayList<>();
        private static Scanner scanner = new Scanner(System.in);
        private static final String FILE_NAME = "tasks.txt";
        private static int nextId = 1;

        public static void main(String[] args) {

            loadTasks();

            int choice = 0;

            do {
                System.out.println("\n===== FILE-BASED TASK MANAGER =====");
                System.out.println("1. Add Task");
                System.out.println("2. View Tasks");
                System.out.println("3. Update Task");
                System.out.println("4. Delete Task");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                String input = scanner.nextLine();

                try {
                    choice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number!");
                    continue;
                }

                switch (choice) {
                    case 1:
                        addTask();
                        break;
                    case 2:
                        viewTasks();
                        break;
                    case 3:
                        updateTask();
                        break;
                    case 4:
                        deleteTask();
                        break;
                    case 5:
                        saveTasks();
                        System.out.println("Thank you for using Task Manager!");
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 5);

            scanner.close();
        }

        // Add a new task
        private static void addTask() {

            System.out.print("Enter task title: ");
            String title = scanner.nextLine().replace("|", "/");

            System.out.print("Enter task description: ");
            String description = scanner.nextLine().replace("|", "/");

            Task task = new Task(nextId++, title, description);
            tasks.add(task);

            saveTasks();

            System.out.println("Task added and saved successfully!");
        }

        // View all tasks
        private static void viewTasks() {

            if (tasks.isEmpty()) {
                System.out.println("No tasks available.");
                return;
            }

            System.out.println("\n===== YOUR TASKS =====");

            for (Task task : tasks) {
                task.displayTask();
            }
        }

        // Update a task
        private static void updateTask() {

            System.out.print("Enter task ID to update: ");
            int id = readId();

            if (id == -1) return;

            for (Task task : tasks) {

                if (task.getId() == id) {

                    System.out.print("Enter new title: ");
                    String title = scanner.nextLine().replace("|", "/");

                    System.out.print("Enter new description: ");
                    String description = scanner.nextLine().replace("|", "/");

                    task.setTitle(title);
                    task.setDescription(description);

                    saveTasks();

                    System.out.println("Task updated and saved successfully!");
                    return;
                }
            }

            System.out.println("Task not found!");
        }

        // Delete a task
        private static void deleteTask() {

            System.out.print("Enter task ID to delete: ");
            int id = readId();

            if (id == -1) return;

            for (Task task : tasks) {

                if (task.getId() == id) {

                    tasks.remove(task);
                    saveTasks();

                    System.out.println("Task deleted successfully!");
                    return;
                }
            }

            System.out.println("Task not found!");
        }

        // Read and validate task ID
        private static int readId() {

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid task ID!");
                return -1;
            }
        }

        // Save tasks to text file
        private static void saveTasks() {

            try (PrintWriter writer = new PrintWriter(
                    new FileWriter(FILE_NAME))) {

                for (Task task : tasks) {

                    writer.println(
                            task.getId() + "|" +
                                    task.getTitle() + "|" +
                                    task.getDescription()
                    );
                }

            } catch (IOException e) {
                System.out.println("Error saving tasks: " + e.getMessage());
            }
        }

        // Load tasks from text file
        private static void loadTasks() {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                System.out.println("No previous task file found. Starting fresh.");
                return;
            }

            try (BufferedReader reader = new BufferedReader(
                    new FileReader(file))) {

                String line;

                while ((line = reader.readLine()) != null) {

                    String[] data = line.split("\\|", 3);

                    if (data.length == 3) {
                        try {
                            int id = Integer.parseInt(data[0]);

                            Task task = new Task(id, data[1], data[2]);
                            tasks.add(task);

                            if (id >= nextId) {
                                nextId = id + 1;
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Skipping invalid task record.");
                        }
                    }
                }

                System.out.println("Tasks loaded successfully!");

            } catch (IOException e) {
                System.out.println("Error loading tasks: " + e.getMessage());
            }
        }


}
