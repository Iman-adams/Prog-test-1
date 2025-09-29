public class CricketRunsScored extends CricketClass {

    public CricketRunsScored(String batsmanName, String stadiumName, int totalRunsScored) {
        super(batsmanName, stadiumName, totalRunsScored);
    }

    @Override
    public void printReport() {
        System.out.println("\n*");
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("*");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM:        " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
        System.out.println("*\n");
    }
}