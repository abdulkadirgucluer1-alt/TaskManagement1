package TaskManagement;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        TaskManager mn = new TaskManager();
        mn.loadTasks();
        Scanner sn = new Scanner(System.in);

        while (true) {
            System.out.println("*******TASK MANAGER*******");
            System.out.println("1-ADD TASK\n2-DELETE TASK\n3-LIST TASKS\n4-COMPLETE TASK\n5-SEARCH\n6-SORT BY PRIORITY\n7-EXIT");
            System.out.println();
            System.out.print("CHOOSE: ");
            int choose = sn.nextInt();
            sn.nextLine();
            System.out.println();
            if (choose == 1) {
                Task task = new Task();
                System.out.print("ENTER THE TITLE : ");
                task.title = sn.nextLine();
                System.out.print("ENTER THE DESCRIPTION : ");
                task.description = sn.nextLine();
                task.completed = false;
                System.out.println("CHOOSE THE PRIORITY : \n1-HIGH\n2-MEDIUM\n3-LOW");
                task.priority=sn.nextInt();
                mn.addTask(task);
            } else if (choose == 2) {
                System.out.println("ENTER THE ID OF THE TASK  TO BE DELETED : ");
                int id = sn.nextInt();
                mn.deleteTask(id);
            } else if (choose == 3) {
                mn.ListTasks();
            }else if(choose==4){
                System.out.print("ENTER THE ID : ");
                int id=sn.nextInt();
                mn.completedTask(id);
            }
            else if(choose==5){
                
                System.out.println("ENTER THE KEY WORD : ");
                String key=sn.nextLine();
                mn.searchTask(key);
                
            }
            else if(choose==6){
                mn.sortTask();
                mn.ListTasks();
                        
            }
            else if (choose == 7) {
                System.out.println("LOGGED OUT.");
                break;
            } else {
                System.out.println("Invalid input !");
            }
            System.out.println();
        }
    }
}
