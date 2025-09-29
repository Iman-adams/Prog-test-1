import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the cricketer name: ");
        String batsman = scanner.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = scanner.nextLine();

        int runsScored;
        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a numerical value for runs.");
            System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
            scanner.next();
        }
        runsScored = scanner.nextInt();

        CricketRunsScored record = new CricketRunsScored(batsman, stadium, runsScored);

        record.printReport();
    }
}