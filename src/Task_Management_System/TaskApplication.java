package Task_Management_System;

public class TaskApplication {

    public static void main(String[] args) {

        TaskLinkedList list = new TaskLinkedList();

        list.addTask(new Task(101,"Design UI","Pending"));
        list.addTask(new Task(102,"Develop Backend","In Progress"));
        list.addTask(new Task(103,"Testing","Pending"));

        System.out.println("All Tasks");

        list.displayTasks();

        System.out.println();

        System.out.println("Searching");

        System.out.println(list.searchTask(102));

        System.out.println();

        list.deleteTask(102);

        System.out.println("After Deletion");

        list.displayTasks();

    }

}