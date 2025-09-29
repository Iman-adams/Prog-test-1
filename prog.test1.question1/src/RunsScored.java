public class RunsScored {
    public static void main(String[] args) {
        // Single-dimensional arrays
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // Two-dimensional array
        int[][] runs = {
                {5000, 3800, 4200},
                {3500, 3100, 3900},
                {6200, 5000, 5200}
        };

        int[] totalRunsPerBatsman = new int[batsmen.length];
        int[] totalRunsPerStadium = new int[stadiums.length];

        for (int j = 0; j < batsmen.length; j++) {
            int batsmanTotal = 0;
            for (int i = 0; i < stadiums.length; i++) {
                batsmanTotal += runs[i][j];
            }
            totalRunsPerBatsman[j] = batsmanTotal;
        }

        for (int i = 0; i < stadiums.length; i++) {
            int stadiumTotal = 0;
            for (int j = 0; j < batsmen.length; j++) {
                stadiumTotal += runs[i][j];
            }
            totalRunsPerStadium[i] = stadiumTotal;
        }

        int highestScore = -1;
        String highestScorer = "";

        for (int i = 0; i < totalRunsPerBatsman.length; i++) {
            if (totalRunsPerBatsman[i] > highestScore) {
                highestScore = totalRunsPerBatsman[i];
                highestScorer = batsmen[i];
            }
        }

        int maxStadiumRuns = -1;
        String topStadium = "";

        for (int i = 0; i < totalRunsPerStadium.length; i++) {
            if (totalRunsPerStadium[i] > maxStadiumRuns) {
                maxStadiumRuns = totalRunsPerStadium[i];
                topStadium = stadiums[i];
            }
        }

        generateReport(batsmen, totalRunsPerBatsman, runs, stadiums, highestScorer, highestScore, topStadium, maxStadiumRuns);
    }

    public static void generateReport(String[] batsmen, int[] totalRunsPerBatsman, int[][] runs, String[] stadiums,
                                      String highestScorer, int highestScore, String topStadium, int maxStadiumRuns) {

        System.out.println("=========================================");
        System.out.println("   CRICKET BATTING PERFORMANCE REPORT    ");
        System.out.println("=========================================");

        System.out.println("\nRuns Scored by Each Batsman at Each Stadium\n");
        System.out.printf("%-15s", "Stadium/Batsman");
        for (String batsman : batsmen) {
            System.out.printf("%-20s", batsman);
        }
        System.out.println();
        for (int i = 0; i < stadiums.length; i++) {
            System.out.printf("%-15s", stadiums[i]);
            for (int j = 0; j < batsmen.length; j++) {
                System.out.printf("%-20d", runs[i][j]);
            }
            System.out.println();
        }

        System.out.println("\n-----------------------------------------\n");

        System.out.println("Total Career Runs Scored by Each Batsman\n");
        for (int i = 0; i < batsmen.length; i++) {
            System.out.printf("%-20s: %d runs\n", batsmen[i], totalRunsPerBatsman[i]);
        }

        System.out.println("\n-----------------------------------------\n");

        System.out.println("Highest Run Scorer\n");
        System.out.printf("%s has the highest total score with %d runs.\n", highestScorer, highestScore);

        System.out.println("\n-----------------------------------------\n");

        System.out.println("Stadium with the Most Total Runs\n");
        System.out.printf("%s has the most total runs with %d.\n", topStadium, maxStadiumRuns);

        System.out.println("=========================================");
    }
}