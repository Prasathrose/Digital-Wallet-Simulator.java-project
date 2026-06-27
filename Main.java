import java.util.*;

public class  Main{

    static String name, mobile;
    static int pin;
    static double balance = 0;

    static ArrayList<String> history = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DIGITAL WALLET =====");

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Mobile Number: ");
        mobile = sc.nextLine();

        System.out.print("Create PIN: ");
        pin = sc.nextInt();

        System.out.println("\nWallet Created Successfully!");

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Money");
            System.out.println("2. Send Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Amount: ");
                    double add = sc.nextDouble();

                    balance += add;
                    history.add("Added ₹" + add);

                    System.out.println("Money Added Successfully.");
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Receiver Name: ");
                    String receiver = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double send = sc.nextDouble();

                    if (send > balance) {

                        System.out.println("Insufficient Balance.");

                    } else {

                        balance -= send;
                        history.add("Sent ₹" + send + " to " + receiver);

                        System.out.println("Money Sent Successfully.");
                    }

                    break;

                case 3:

                    System.out.println("Current Balance: ₹" + balance);
                    break;

                case 4:

                    System.out.println("\nTransaction History");

                    if (history.isEmpty()) {

                        System.out.println("No Transactions.");

                    } else {

                        for (String h : history)

                            System.out.println(h);

                    }

                    break;

                case 5:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

}