public abstract class CricketClass implements iCricket{

    protected String batsmanName;
    protected String stadiumName;
    protected int totalRunsScored;

    public CricketClass(String batsmanName, String stadiumName, int totalRunsScored){
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.totalRunsScored = totalRunsScored;
    }

    @Override
    public String getBatsman(){
        return batsmanName;
    }

    @Override
    public String getStadium(){
        return stadiumName;
    }

    @Override
    public int getRunsScored(){
        return totalRunsScored;
    }

    public abstract void printReport();
}