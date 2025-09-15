import java.util.Scanner;

public class RockPaperScissors {
    // Method to get computer choice using Math.random
    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3); // 0,1,2
        if (choice == 0) return "rock";
        else if (choice == 1) return "paper";
        else return "scissors";
    }

    // Method to find winner
    public static String findWinner(String user, String computer) {
        if (user.equals(computer)) return "draw";

        if (user.equals("rock") && computer.equals("scissors")) return "user";
        if (user.equals("scissors") && computer.equals("paper")) return "user";
        if (user.equals("paper") && computer.equals("rock")) return "user";

        return "computer";
    }

    // Method to calculate win stats
    public static String[][] calculateStats(int userWins, int computerWins, int totalGames) {
        String[][] stats = new String[2][3];

        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f", (userWins * 100.0) / totalGames);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f", (computerWins * 100.0) / totalGames);

        return stats;
    }

    // Method to display game results
    public static void displayResults(int gameNumber, String user, String computer, String winner) {
        System.out.println("Game " + gameNumber + ": User = " + user + ", Computer = " + computer + " → Winner: " + winner);
    }

    // Method to display stats
    public static void displayStats(String[][] stats) {
        System.out.println("\nFinal Stats:");
        System.out.println("Player\tWins\tWin %");
        System.out.println("-------------------------");
        for (String[] row : stats) {
            System.out.println(row[0] + "\t" + row[1] + "\t" + row[2] + "%");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int games = sc.nextInt();
        sc.nextLine(); // consume newline

        int userWins = 0, computerWins = 0;

        for (int i = 1; i <= games; i++) {
            System.out.print("Enter your choice (rock/paper/scissors): ");
            String userChoice = sc.nextLine().toLowerCase();
            String computerChoice = getComputerChoice();

            String winner = findWinner(userChoice, computerChoice);

            if (winner.equals("user")) userWins++;
            else if (winner.equals("computer")) computerWins++;

            displayResults(i, userChoice, computerChoice, winner);
        }

        String[][] stats = calculateStats(userWins, computerWins, games);
        displayStats(stats);

        sc.close();
    }
}
