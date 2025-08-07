import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int bubblegum = 202;
        int toffee = 118;
        int ice_cream = 2250;
        int milk_chocolate = 1680;
        int doughnut = 1075;
        int pancake = 80;
        int income = bubblegum + toffee + ice_cream + milk_chocolate + doughnut + pancake;
        System.out.println("Earned amount:");
        System.out.println("Bubblegum: $" + bubblegum);
        System.out.println("Toffee: $" + toffee);
        System.out.println("Ice cream: $" + ice_cream);
        System.out.println("Milk chocolate: $" +  milk_chocolate);
        System.out.println("Doughnut: $" +  doughnut);
        System.out.println("Pancake: $" +  pancake);
        System.out.println();
        System.out.println("Income: $" +  income);
        System.out.println("Staff expenses:");
        int staff = scanner.nextInt();
        System.out.println("Other expenses:");
        int  other = scanner.nextInt();
        System.out.println("Net income: $" + (income - staff - other));

    }
}