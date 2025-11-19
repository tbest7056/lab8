import java.util.*;
public class Toolkit {
    public static void main(String[] args) { Scanner in = new Scanner(System.in); int choice;
        do {
            System.out.println("\n--- Toolkit ---");
            System.out.println("1. Area of Circle");
            System.out.println("2. Smallest in Number ");
            System.out.println("3. Largest in Number");
            System.out.println("4.Password");
            System.out.println("5. End");
            System.out.print("Select one of the above: ");
            choice = in.nextInt();
            switch (choice) { case 1:  System.out.print("Enter radius: ");
                    double r = in.nextDouble();
                    System.out.println("Area = " + areaOfCircle(r));
                    break;
                case 2:  int[] a1 = getArray(in);
                    System.out.println("Smallest = " + findMin(a1));
                    break;
                case 3:  int[] a2 = getArray(in);
                    System.out.println("Largest = " + findMax(a2));
                    break;
                case 4:  System.out.print("Password length: ");
                    int len = in.nextInt();
                    System.out.println("Password: " + Password(len));
                    break;
                case 5: System.out.println("Goodbye!");
            }
        } while (choice != 5);
    }
    public static double areaOfCircle(double radius) { return 3.14 * radius * radius;
    }
    public static int findMin(int[] nums) {
        int min = nums[0]; for (int n : nums) if (n < min) min = n;
        return min;
    }
    public static int findMax(int[] nums) {
        int max = nums[0]; for (int n : nums) if (n > max) max = n;
        return max;
    }
    public static String Password(int length) {
        String chars = "abc123"; String pass = ""; Random rand = new Random();
        for (int i = 0; i < length; i++) pass += chars.charAt(rand.nextInt(chars.length()));
        return pass;
    }
    public static int[] getArray(Scanner in) { System.out.print("How many numbers? ");
        int size = in.nextInt(); int[] arr = new int[size]; System.out.println("Enter numbers:");
        for (int i = 0; i < size; i++) arr[i] = in.nextInt();
        return arr;
    }
}