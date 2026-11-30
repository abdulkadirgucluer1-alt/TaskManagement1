package TaskManagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.LinkedList;

public class TaskManager {

    LinkedList<Task> listTask = new LinkedList<>();
    int taskId = 1;

    public void addTask(Task t) {
        t.id = taskId;
        listTask.add(t);
        taskId++;
        saveTasks();
    }

    public void completedTask(int id) {
        for (Task t : listTask) {
            if (t.id == id) {
                t.completed = true;
                System.out.println("COMPLETE SUCCESSFULLY ! ");
            } else {
                System.out.println("WRONG ID ! ");
            }
        }
        saveTasks();

    }

    public void deleteTask(int id) {
        Iterator<Task> it = listTask.iterator();
        boolean found = false;

        while (it.hasNext()) {
            Task t = it.next();
            if (t.id == id) {
                it.remove();
                saveTasks();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("WRONG ID!");
        }

    }

    public void ListTasks() {
        for (Task t : listTask) {
            System.out.println("ID: " + t.id);
            System.out.println("TITLE :" + t.title);
            System.out.println("DESCRIPTION :" + t.description);
            System.out.println("STATUS :" + t.completed);
            System.out.println("PRIORITY : " + getPriorityName(t));
            System.out.println();

        }
    }

    public void print(Task t) {
        System.out.println("ID: " + t.id);
        System.out.println("TITLE :" + t.title);
        System.out.println("DESCRIPTION :" + t.description);
        System.out.println("STATUS :" + t.completed);
        System.out.println("PRIORITY : " + getPriorityName(t));
        System.out.println();
    }

    public void saveTasks() {
        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get("tasks.txt"), StandardCharsets.UTF_8)) {

            for (Task t : listTask) {
                writer.write(t.id + "|" + t.title + "|"
                        + t.description + "|" + t.completed + "|" + t.priority);

                writer.newLine();
            }

            System.out.println("TASKS SAVED SUCCESSFULLY!");

        } catch (IOException e) {
            System.out.println("FILE WRITING ERROR : " + e.getMessage());
        }
    }

    public void loadTasks() {
        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get("tasks.txt"), StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", 5);

                Task t = new Task();

                t.id = Integer.parseInt(data[0]);
                t.title = data[1];
                t.description = data[2];
                t.completed = Boolean.parseBoolean(data[3]);
                t.priority = Integer.parseInt(data[4]);

                listTask.add(t);

                if (t.id >= taskId) {
                    taskId = t.id + 1;
                }
            }

        } catch (IOException e) {
            System.out.println("FILE READING ERROR: " + e.getMessage());
        }
    }

    public void searchTask(String keyword) {
        keyword = keyword.toLowerCase();
        boolean found = false;

        for (Task t : listTask) {
            String title = t.title.toLowerCase();
            String desc = t.description.toLowerCase();
            if (title.contains(keyword) || desc.contains(keyword)) {
                System.out.println("FOUNDED ! ");
                found = true;
                print(t);
            }
        }
        if (found == false) {
            System.out.println("NOT FOUND ! ");
        }
    }

    public String getPriorityName(Task t) {
        int prio = t.priority;
        String temp = "";
        switch (prio) {
            case 1 ->
                temp = "HIGH";
            case 2 ->
                temp = "MEDIUM";
            case 3 ->
                temp = "LOW";
            default -> {
            }
        }
        return temp;

    }

    public void sortTask() {

        System.out.println("SORT METHOD WORKING!");

        for (int i = 0; i < listTask.size() - 1; i++) {

            for (int j = 0; j < listTask.size() - 1 - i; j++) {

                Task first = listTask.get(j);
                Task second = listTask.get(j + 1);

                System.out.println(first.title + " : " + first.priority
                        + " | " + second.title + " : " + second.priority);

                if (first.priority > second.priority) {

                    listTask.set(j, second);
                    listTask.set(j + 1, first);

                    System.out.println("SWAPPED!");
                }
            }
        }
        System.out.println("AFTER SORT:");

        for (Task t : listTask) {
            System.out.println(t.title + " : " + t.priority);
        }
        saveTasks();
    }
}
