import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new Exception("Not eligible for voting");
            }
            System.out.println("Eligible for voting");
        }
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}