import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════╗");
        System.out.println("║   To-Do List CLI App     ║");
        System.out.println("╚══════════════════════════╝");

        while (true) {
            System.out.println("\n1. Add Task\n2. Complete Task\n3. Delete Task\n4. List All\n5. List Pending\n6. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Task title: ");
                    manager.addTask(scanner.nextLine().trim());
                    break;
                case "2":
                    System.out.print("Task ID to complete: ");
                    manager.completeTask(Integer.parseInt(scanner.nextLine().trim()));
                    break;
                case "3":
                    System.out.print("Task ID to delete: ");
                    manager.deleteTask(Integer.parseInt(scanner.nextLine().trim()));
                    break;
                case "4": manager.listTasks(); break;
                case "5": manager.listPending(); break;
                case "6": System.out.println("Bye!"); return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
