import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
        }
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }
}