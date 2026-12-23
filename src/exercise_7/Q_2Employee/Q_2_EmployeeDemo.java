package exercise_7.Q_2Employee;

public class Q_2_EmployeeDemo {

    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println(
                    "Please provide exactly 3 employee IDs."
            );
            System.out.println(
                    "Example: java Q_2_EmployeeDemo 101 102 103"
            );
            return;
        }

        Employee e1, e2, e3;

        try {
            int id1 = Integer.parseInt(args[0]);
            int id2 = Integer.parseInt(args[1]);
            int id3 = Integer.parseInt(args[2]);

            if (id1 <= 0 || id2 <= 0 || id3 <= 0) {
                System.out.println("Employee IDs must be positive.");
                return;
            }

            e1 = new Employee(id1);
            e2 = new Employee(id2);
            e3 = new Employee(id3);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! IDs must be integers.");
            return;
        }

        System.out.println("Employee Details:");

        System.out.println("Employee 1 ID: " + e1.get_id());
        System.out.println("Employee 2 ID: " + e2.get_id());
        System.out.println("Employee 3 ID: " + e3.get_id());

        System.out.println("\nChecking Equality:");

        System.out.println("Employee 1 == Employee 2: "
                + e1.equals(e2));

        System.out.println("Employee 2 == Employee 3: "
                + e2.equals(e3));

        System.out.println("\nRequesting Garbage Collection...");

        e1 = null;

        System.gc();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Sleep interrupted.");
        }

        System.out.println("Main method completed.");
    }
}

