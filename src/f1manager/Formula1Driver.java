package f1manager;

public class Formula1Driver extends Driver {
    private int firstPlaces;
    private int secondPlaces;
    private int thirdPlaces;

    private static final int[] POINTS_TABLE = {25,18,15,12,10,8,6,4,2,1};

    public Formula1Driver(String name, String location, String team) {
        super(name, location, team);
    }

    @Override
    public void recordFinish(int position) {
        racesParticipated++;
        if (position == 1) firstPlaces++;
        if (position == 2) secondPlaces++;
        if (position == 3) thirdPlaces++;
        if (position >= 1 && position <= 10) {
            points += POINTS_TABLE[position-1];
        }
    }

    public int getFirstPlaces() { return firstPlaces; }
    public int getSecondPlaces() { return secondPlaces; }
    public int getThirdPlaces() { return thirdPlaces; }

    public String toString() {
        return name + " | Team: " + team + " | Points: " + points +
                " | Races: " + racesParticipated +
                " | 1st: " + firstPlaces + " | 2nd: " + secondPlaces + " | 3rd: " + thirdPlaces;
    }
}
