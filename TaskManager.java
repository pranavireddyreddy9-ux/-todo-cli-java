import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String title) {
        tasks.add(new Task(nextId++, title));
        System.out.println("✅ Task added.");
    }

    public void completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markComplete();
                System.out.println("✅ Task " + id + " marked complete.");
                return;
            }
        }
        System.out.println("❌ Task not found.");
    }

    public void deleteTask(int id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        System.out.println(removed ? "🗑️ Task deleted." : "❌ Task not found.");
    }

    public void listTasks() {
        if (tasks.isEmpty()) { System.out.println("No tasks yet."); return; }
        System.out.println("\n── Your Tasks ──");
        tasks.forEach(System.out::println);
        long done = tasks.stream().filter(Task::isCompleted).count();
        System.out.println("── " + done + "/" + tasks.size() + " completed ──\n");
    }

    public void listPending() {
        List<Task> pending = tasks.stream().filter(t -> !t.isCompleted()).collect(Collectors.toList());
        if (pending.isEmpty()) { System.out.println("All tasks done! 🎉"); return; }
        System.out.println("\n── Pending Tasks ──");
        pending.forEach(System.out::println);
        System.out.println();
    }
}
