import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units: ");
        int units = sc.nextInt();

        int bill;

        if (units <= 100) {
            bill = units * 5;
        }
        else if (units <= 200) {
            bill = units * 5;
        }
        else {
            bill = units * 5;
        }

        System.out.println("Electricity Bill = " + bill);
    }
}