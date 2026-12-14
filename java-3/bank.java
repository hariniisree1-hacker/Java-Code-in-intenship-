class Main {
    public static void main(String[] args) {
        int balance = 5000;
        int withdraw = 7000;

        try {
            if (withdraw > balance) {
                throw new Exception("Insufficient Balance");
            }
            System.out.println("Remaining Balance = " + (balance - withdraw));
        }
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}