public class Task {// Task.java
// Represents a single Task in simple GUI version
        private String title;
        private boolean isCompleted;

        // Constructor
        public Task(String title) {
            this.title = title;
            this.isCompleted = false;
        }

        public String getTitle() {
            return title;
        }

        public boolean isCompleted() {
            return isCompleted;
        }

        // Mark the task as done
        public void markCompleted() {
            this.isCompleted = true;
        }

        // Show text in JList
        @Override
        public String toString() {
            return title + (isCompleted ? " (Done)" : " (Pending)");
        }
    }

