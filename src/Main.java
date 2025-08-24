import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int balance = 100;
        int bet;
        String[] row = new String[3];
        String[] slotRow = new String[3];
        int exit = 1;

        while(exit != 0) {
            System.out.println("Welcome to the SlotJ");
            System.out.println("Your current balance: " + balance);
            System.out.println("🏀🧿🔔🍒🍀🌈");
            if (balance <= 0)
                break;
            System.out.print("Enter your bet: ");
            bet = scanner.nextInt();
            scanner.nextLine();
            balance -= bet;
            if((0 <= balance) && (0 < bet)){
                System.out.println("🏀🧿🔔🍒🍀🌈");
                System.out.println("Enter your guesses");
                for (int i = 0; i < 3; i++){
                    System.out.print((i+1) + "->");
                    row[i] = scanner.nextLine();
                }
                System.out.println("Spinning.......");
                slotRow = spinningRow();

                if (row[0] == slotRow[0] && row[1] == slotRow[1] && row[2] == slotRow[2]){
                    balance = 2 * bet;
                    System.out.println("Congrats!!!");
                    System.out.println("You -> Slot");
                    for (int i = 0; i < 3; i++) {
                        System.out.println(row[i] + "  ->  " + slotRow[i]);
                    }
                    System.out.println("Your balance: " + balance);
                    System.out.println("Do you wish to continue? Press 0 to exit");
                    exit = scanner.nextInt();
                    scanner.nextLine();
                    if (exit != 0)
                        continue;
                }
                else {
                    System.out.println("Bad Luck!!!");
                    System.out.println("You -> Slot");
                    for (int i = 0; i < 3; i++) {
                        System.out.println(row[i] + "  ->  " + slotRow[i]);
                    }
                    System.out.println("Your balance: " + balance);
                    System.out.println("Do you wish to continue? Press 0 to exit");
                    exit = scanner.nextInt();
                    if (exit != 0)
                        continue;
                }

            } else if (0 > balance) {
                System.out.println("Insufficient balance!!");
                continue;
            } else if (bet < 0) {
                System.out.println("Bet cannot be negative!!");
                continue;
            }
            else {
                System.out.println("Invalid Input!!");
                continue;
            }
        }

    }

    static String[] spinningRow(){
        String[] symbols = {"🏀", "🧿", "🔔", "🍒", "🍀", "🌈"};
        String[] row = new String[3];
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }

        return row;
    }
}