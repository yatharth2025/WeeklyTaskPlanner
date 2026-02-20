package runner;

import entity.WorkItem;
import logic.WeekAllocator;
import storage.WorkRepository;

import java.util.List;
import java.util.Scanner;

public class MainController {

    public void start() {

        Scanner sc = new Scanner(System.in);
        WorkRepository repo = new WorkRepository();
        WeekAllocator allocator = new WeekAllocator();

        while (true) {

            System.out.println("\n1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Optimize Revenue (DP)");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            String input = sc.nextLine();

            if (!input.matches("[1-4]")) {
                System.out.println("❌ Invalid choice");
                continue;
            }

            int choice = Integer.parseInt(input);

            // ADD TASK
            if (choice == 1) {

                System.out.print("Task title: ");
                String title = sc.nextLine();

                System.out.print("Deadline (1-5): ");
                int d = Integer.parseInt(sc.nextLine());

                System.out.print("Revenue: ");
                int r = Integer.parseInt(sc.nextLine());

                repo.addWork(title, d, r);
                System.out.println("✅ Task added");
            }

            // DELETE TASK
            else if (choice == 2) {

                System.out.print("Enter task ID to delete: ");
                int id = Integer.parseInt(sc.nextLine());
                repo.deleteWork(id);
            }

            // OPTIMIZE USING DP
            else if (choice == 3) {

                List<WorkItem> list = repo.fetchAllWork();

                if (list.isEmpty()) {
                    System.out.println("No tasks available");
                    continue;
                }

                int result = allocator.calculateOptimalRevenue(list);
                System.out.println("\n✅ Optimal Weekly Revenue: ₹" + result);
            }

            // EXIT
            else {
                System.out.println("Program closed");
                break;
            }
        }
    }
}