import java.util.Scanner;

public class max{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] tasks = {10, 20, 30};
        int[] server0 = new int[3];
        int[] server1 = new int[3];
        int count0 = 0, count1 = 0;

        System.out.println("Assign tasks to server 0 or 1:");

        for (int i = 0; i < tasks.length; i++) {
            System.out.print("Enter server (0 or 1) for task " + tasks[i] + ": ");
            int s = scanner.nextInt();

            if (s == 0) {
                server0[count0] = tasks[i];
                count0++;
            } else if (s == 1) {
                server1[count1] = tasks[i];
                count1++;
            } else {
                System.out.println("Invalid server. Task skipped.");
            }
        }

        System.out.print("Server 0 tasks: ");
        for (int i = 0; i < count0; i++) {
            System.out.print(server0[i] + " ");
        }

        System.out.print("\nServer 1 tasks: ");
        for (int i = 0; i < count1; i++) {
            System.out.print(server1[i] + " ");
        }

        scanner.close();
    }
}
