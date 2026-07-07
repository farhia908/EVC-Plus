
// Farhia abdi shire
// ID: C1240178

import java.util.Scanner;
public class EVC_plus {
    static Scanner sc = new Scanner(System.in);

    // User balance
    static double balance = 1000;

    //Default PIN
    static int PIN = 6678;

    // Store transaction history
    static String[] history = new String[100];

    // number of saved transactions
    static int count = 0;

    public static void main(String[] args) {
        //Display welcome message
        System.out.println("======= EVC PLUS =======");

        System.out.print("Input code:");
        String inputCode = sc.nextLine();
        if (!inputCode .equals("*770#")){
            System.out.print("Invalid code.");
            return;
        }
        // Validate PIN
        int userPin;
        while (true) {
            System.out.print("Fadlan Gali PIN kaaga: ");
            if (sc.hasNextInt()) {
                userPin = sc.nextInt();
                if (userPin >= 1000 && userPin <= 9999) {
                    break;
                } else
                    System.out.println("PIN kaaga u in uu noqdaa 4 digit.");
            }else
                System.out.println("PIN kaaga u in uu noqdaa number.");
        }
        // verify PIN
        if (userPin != PIN){
            System.out.println("Wrong PIN");
            return;
        }

        //Menu loop
        int choice;
        do {

            System.out.println("\n----- EVC PLUS -----.");
            System.out.println("1. Itus Haraaga");
            System.out.println("2. Kaarka Hadalka");
            System.out.println("3. Bixi Bill");
            System.out.println("4. Uwareeji EVCPlus");
            System.out.println("5. Warbixin Kooban");
            System.out.println("6. Salaam Bank ");
            System.out.println("7. Maareynta");
            System.out.println("8. Bill Payment");
            System.out.println("0. Exit");

            System.out.println("Choose: ");
            choice = sc.nextInt();

            //Execute Selected options
            switch (choice) {
                case 1:
                    showBalance();
                    break;
                case 2:
                    airtime();
                    break;
                case 3:
                    payBill();
                    break;
                case 4:
                    transferMoney();
                    break;
                case 5:
                    minStatement();
                    break;
                case 6:
                    salaamBank();
                    break;
                case 7:
                    management();
                    break;
                case 8:
                    billPayment();
                    break;
                case 0:
                    System.out.println("Mahadsanid.");
                    break;
                default:
                    System.out.println("Invalid choice. ");
            }

            // Continue until user select exit
        } while (choice != 0);
    }

    // method display user's current balance
    public static void showBalance() {
        System.out.println("Haraagaagu waa: $" + balance);
    }

    // Method for airtime services
    public static void airtime() {
        System.out.println("\n ==== KAARKA HADALKA ==== ");
        System.out.println("1. Ku Shubo ");
        System.out.println("2. Ugu Shub Qof Kale");

        System.out.print("Dooro:");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Geli lacagta: ");
                double amount = sc.nextDouble();
                if (amount <= balance) {
                    balance = balance - amount;
                    System.out.println("Waxaad ku shubatay $" + amount);
                    System.out.print("New balance: "+ balance);

                } else
                    System.out.println("Haraaga kuguma filna. ");
                break;
            case 2:
                String phone;
                while (true) {
                    System.out.print("Geli phone number: ");
                    phone = sc.next();

                    if (phone.matches("61\\d{7}"))
                        break;
                    else
                        System.out.println("number kaaga waa in uu noqda 7 digit");
                }
                System.out.print("Geli lacagta:");
                amount = sc.nextInt();
                if (amount <= balance) {
                    balance = balance - amount;
                    history[count++] = "Airtime: $" + amount;
                    history[count++] = "Airtime to: $" + phone +  "$"  + amount;
                    System.out.print("Waxaad $" + " " + amount + " " + "ugu shubtay" + " " + phone);
                    System.out.println("New Balance: $ " + balance);
                } else
                    System.out.println("Haraagaaga kuma filna. ");
                break;
            default:
                System.out.println("Invalid choice");

        }


    }

    //Method for paying utility bills
    public static void payBill() {
        System.out.println("\n ==== BIXI BILL ==== ");
        System.out.println("1. Koronto ");
        System.out.println("2. Biyo");
        System.out.println("3.Internet");

        System.out.print("DOORO: ");
        int choice = sc.nextInt();
        System.out.println("Geli lacagta:");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient Balance.");
            return;
        }
        balance = balance - amount;

        switch (choice) {
            case 1:
                System.out.println("Lacagta Korontada waad bixisay.");
                history[count++] = "Koronto: $ " + amount;
                break;

            case 2:
                System.out.println("Lacagta Biyaha waad bixisay.");
                history[count++] = "Biyo: $ " + amount;
                break;

            case 3:
                System.out.println("Lacagta Internet waad bixisay.");
                history[count++] = "Internet: $ " + amount;
                break;

            default:
                System.out.println("Invalid choice.");

                balance += amount;
                return;
        }
        System.out.println("Payment successful");
        System.out.print("New balance: $" + balance);
    }

    // method for transferring money to another EVC Plus user
    public static void transferMoney() {
        System.out.println("\n==== Uwareeji EVCPlus ====");

        sc.nextLine();
        String phone;
        while (true) {
            System.out.print("Geli phone number: ");
            phone = sc.next();

            if (phone.matches("61\\d{7}"))
                break;
            else
                System.out.println("number kaaga waa in uu noqda 7 digit");
        }
        System.out.print("Geli lacagta: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount.");
            return;
        }
        if (amount <= balance) {
            balance = balance - amount;
            history[count++] = "Transfer: $" + amount + "To" + phone;
            System.out.println("Waxaad $" + amount + "U wareejisay" + phone);
            System.out.println("Haraagaagu waa $ " + balance);
        } else
            System.out.println("Haraaga kuma filna.");
    }

    // Method for viewing transactions history
    public static void minStatement() {
        System.out.println("\n ==== Warbixin Koobin ==== ");
        System.out.println("1. Last Action");
        System.out.println("2. Wareejintii u dambsay");
        System.out.println("Dooro: ");
        int choice = sc.nextInt();
        switch (choice){
            case 1:
                if (count == 0)
                    System.out.println("Wax transaction ah majiran. ");
                else {
                    System.out.println("Last Action: " + history[count - 1]);
                }
                break;
            case 2:
                boolean found= false;
                for (int i = count - 1; i >=0; i--) {
                    if (history[i].startsWith("Transfer")) {
                        System.out.println("Wareejinti u dambaysay: ");
                        System.out.println(history[i]);
                        found = true;
                        break;
                    }
                }
                if (!found)
                    System.out.println("Wax wareejin ah lama helin.");
                break;
            default:
                System.out.println("Invalid choice.");
        }

    }

    // method for salaam banking services
    public static void salaamBank() {
        System.out.println("\n ===== Salaam Bank =====");
        System.out.println("1. Lacag dhigasho ");
        System.out.println("2.Lacag la bixid ");

        System.out.print("DOORO: ");
        int choice= sc.nextInt();

        switch (choice){
            case 1:
                System.out.print("Geli Lacagta deposit: ");
                double deposit= sc.nextInt();
                balance += deposit;
                history [count ++]= "deposit $ " + deposit;
                System.out.println("Deposit Success");
                System.out.print("New Balance: $ " + balance);
                break;

            case 2:
                System.out.print("Geli lacagta: ");
                double withdraw = sc.nextDouble();
                if (withdraw <= balance){
                    balance -= withdraw;
                    history [count ++]= "Withdraw $ " + withdraw;
                    System.out.println("Withdraw Success. ");
                    System.out.print("New Balance: " + balance);
                }
                else
                    System.out.println("Insufficient Balance. ");
                break;
            default:
                System.out.println("Invalid choice");

        }
    }

    //Method for changing the account PIN
    public static void management() {
        System.out.println("\n ===== MAAREYNTA =====");
        System.out.println("1. Change PIN ");
        System.out.println("Dooro: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.println("Old PIN: ");
            int oldPin = sc.nextInt();
            if (oldPin == PIN) {
                System.out.println("New PIN");
                PIN = sc.nextInt();
                System.out.println("PIN Successfully Changed. ");
            } else
                System.out.println("Wrong PIN. ");
        }
    }

    // Method for company bill payment
    public static void billPayment() {
        System.out.println("\n ===== Bill Payment =====");

        sc.nextLine();
        System.out.print("Company Name: ");
        String company = sc.next();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        if (amount <= balance) {
            balance = balance - amount;
            history[count++] = "Bill Payment $ " + amount + " to" + company;
            System.out.println("Payment Successful. ");
            System.out.println("Blalance: $ " + balance);
        }else
            System.out.println("Insufficient Balance. ");

    }
}