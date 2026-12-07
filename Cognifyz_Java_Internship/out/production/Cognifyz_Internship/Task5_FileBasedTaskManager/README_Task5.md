# Task 5: File-Based Task Manager

## 1. Project Overview

The File-Based Task Manager is a Java console application that allows users to manage tasks and store them permanently using file handling.

Unlike Task 3, where tasks were stored temporarily in an ArrayList, this application saves task information in a text file named `tasks.txt`.

The application automatically loads previously saved tasks when it starts.

## 2. Objective

The objective of this project is to enhance the basic CRUD application by implementing file storage so that task data can be saved and loaded from a text file.

## 3. Features

- Add new tasks.
- View all saved tasks.
- Update existing tasks.
- Delete tasks.
- Automatically save task information to a text file.
- Load previously saved tasks when the application starts.
- Handle file reading and writing errors.
- Validate user input and task IDs.

## 4. Technologies Used

- Programming Language: Java
- IDE: IntelliJ IDEA
- JDK: Java Development Kit 25
- Data Structure: ArrayList
- File Handling: FileReader, FileWriter, BufferedReader, PrintWriter
- Interface: Console-based

## 5. Java Concepts Used

- Classes and Objects
- Encapsulation
- ArrayList
- Constructors
- Getters and Setters
- CRUD Operations
- File Input and Output
- Exception Handling
- Loops and Conditional Statements
- Scanner Class

## 6. Project Structure

```text
Task5_FileBasedTaskManager/
│
├── src/
│   └── task5_filetaskmanager/
│       ├── Task.java
│       └── TaskManager.java
│
├── tasks.txt
│
├── Screenshots/
│   ├── 01_Add_Task.png
│   ├── 02_View_Tasks.png
│   ├── 03_Update_Task.png
│   ├── 04_Delete_Task.png
│   ├── 05_Data_Persistence.png
│   ├── 06_Tasks_Text_File.png
│   └── 07_Source_Code.png
│
└── README.md
```

Note: The tasks.txt file is created automatically when the first task is saved. Its location depends on the program's working directory.

## 7. How to Run the Program

1. Open IntelliJ IDEA.
2. Open the Task5_FileBasedTaskManager project.
3. Navigate to the task5_filetaskmanager package.
4. Open TaskManager.java.
5. Run the main() method.
6. Choose an option from the menu.
7. Add, view, update, or delete tasks.
8. Select Exit to close the application.

## 8. Application Menu

```text
===== FILE-BASED TASK MANAGER =====
1. Add Task
2. View Tasks
3. Update Task
4. Delete Task
5. Exit

Enter your choice:
```

## 9. File Storage

The application uses a text file named `tasks.txt` to store task information.

Each task is saved in the following format:

```text
TaskID|TaskTitle|TaskDescription
```

Example:

```text
1|Learn Advanced Java|Practice Java file handling
```

The application uses:

- FileWriter and PrintWriter to save task information.
- FileReader and BufferedReader to load task information.
- Exception handling to manage file-related errors.

## 10. Testing

The following operations were tested:

- Adding a new task.
- Viewing saved tasks.
- Updating an existing task.
- Deleting a task.
- Closing and reopening the application.
- Verifying that previously saved tasks are still available.
- Checking the contents of the tasks.txt file.

## 11. Error Handling

The application includes error handling for:

- Invalid menu choices.
- Invalid task IDs.
- Incorrect numeric input.
- File reading errors.
- File writing errors.
- Invalid task records in the storage file.

## 12. Difference Between Task 3 and Task 5

| Task 3 | Task 5 |
|---|---|
| Uses ArrayList for temporary storage | Uses ArrayList and file storage |
| Data is lost after closing the program | Data remains saved in a text file |
| Basic CRUD operations | CRUD operations with persistence |
| No file handling | Uses Java file I/O |

## 13. Conclusion

The File-Based Task Manager demonstrates how Java file handling can be used to store and retrieve information permanently.

Through this project, I practised CRUD operations, ArrayList, file input and output, and exception handling.

This project improved my understanding of persistent data storage and Java application development.