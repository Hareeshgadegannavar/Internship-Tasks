package Task5_FileBasedTaskManager;

public class Task {

        private int id;
        private String title;
        private String description;

        // Constructor
        public Task(int id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
        }

        // Getters
        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }

        // Setters
        public void setTitle(String title) {
            this.title = title;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        // Display task details
        public void displayTask() {
            System.out.println("Task ID: " + id);
            System.out.println("Title: " + title);
            System.out.println("Description: " + description);
            System.out.println("----------------------------");
        }


}
