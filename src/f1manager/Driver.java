package f1manager;

import java.io.Serializable;

public abstract class Driver implements Serializable {
    protected String name;
    protected String location;
    protected String team;
    protected int points;
    protected int racesParticipated;

    public Driver(String name, String location, String team) {
        this.name = name;
        this.location = location;
        this.team = team;
        this.points = 0;
        this.racesParticipated = 0;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getTeam() { return team; }
    public int getPoints() { return points; }
    public int getRacesParticipated() { return racesParticipated; }

    public abstract void recordFinish(int position);
}
