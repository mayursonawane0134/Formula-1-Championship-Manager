package f1manager;

import java.time.LocalDate;
import java.util.List;

public interface ChampionshipManager {
    void addDriver(String name, String location, String team);
    boolean removeDriver(String driverNameOrTeam);
    boolean changeDriverForTeam(String team, String newDriverName, String newDriverLocation);

    Formula1Driver getDriver(String driverName);
    List<Formula1Driver> getAllDrivers();

    void addRace(LocalDate date, List<String> finishingOrder);
    List<Race> getAllRaces();

    void displayDriverStats(String driverName);
    void displayChampionshipTable();

    boolean saveToFile(String filePath);
    boolean loadFromFile(String filePath);
}
