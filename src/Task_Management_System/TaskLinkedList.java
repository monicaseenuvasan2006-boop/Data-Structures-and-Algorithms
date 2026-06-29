package Task_Management_System;

public class TaskLinkedList {

    private TaskNode head;
    
    private class TaskNode {

        Task data;
        TaskNode next;

        public TaskNode(Task data) {
            this.data = data;
            this.next = null;
        }

    }

    // Add Task
    public void addTask(Task task) {

        TaskNode newNode = new TaskNode(task);

        if (head == null) {
            head = newNode;
            return;
        }

        TaskNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Search Task
    public Task searchTask(int taskId) {

        TaskNode temp = head;

        while (temp != null) {

            if (temp.data.getTaskId() == taskId) {
                return temp.data;
            }

            temp = temp.next;
        }

        return null;
    }

    // Display All Tasks
    public void displayTasks() {

        if (head == null) {
            System.out.println("Task List is Empty.");
            return;
        }

        TaskNode temp = head;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    // Delete Task
    public void deleteTask(int taskId) {

        if (head == null) {
            System.out.println("Task List is Empty.");
            return;
        }

        // Delete first node
        if (head.data.getTaskId() == taskId) {
            head = head.next;
            System.out.println("Task Deleted Successfully.");
            return;
        }

        TaskNode temp = head;

        while (temp.next != null && temp.next.data.getTaskId() != taskId) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Task Not Found.");
            return;
        }

        temp.next = temp.next.next;
        System.out.println("Task Deleted Successfully.");
    }

}