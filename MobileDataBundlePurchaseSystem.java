import java.util.Scanner;

public class MobileDataPurchaseSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int balance;
        int price;

        System.out.print("Enter current airtime balance: ");
        balance = input.nextInt();

        System.out.print("Enter price of data bundle: ");
        price = input.nextInt();

        String results;

        if (price <= 0) {
            System.out.println("invalid balance");
        }else if (price <= balance) {
            System.out.println("purchase successful");
        }else {
            System.out.println("insufficient funds");
            
            return;
        }

        int remainingbalance = balance - price;

        System.out.println("\n-----PURCHASE RECEIPT-----");
            System.out.println("CURRENT AIRTIME BALANCE: " +balance);
            System.out.println("PRICE OF THE DATA BUNDLE PURCHASED: " + price);
            System.out.println("REMAINING BALANCE: " + remainingbalance);
            
            
        if (remainingbalance > 50){
            
         System.out.print("you qualify for a bonus offer");
           
        };

            input.close();

    }
}