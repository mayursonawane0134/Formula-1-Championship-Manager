package f1manager;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class Formula1ChampionshipManager implements ChampionshipManager, Serializable {
    private static final long serialVersionUID = 1L;

    private HashMap<String,Formula1Driver> driversByTeam = new HashMap<>();
    private HashMap<String,Formula1Driver> driversByName = new HashMap<>();
    private ArrayList<Race> races = new ArrayList<>();

    // ---------------- Driver Management ----------------
    public void addDriver(String name, String location, String team) {
        if (driversByTeam.containsKey(team)) {
            System.out.println("Team already has a driver!");
            return;
        }
        Formula1Driver d = new Formula1Driver(name, location, team);
        driversByTeam.put(team, d);
        driversByName.put(name, d);
    }

    public boolean removeDriver(String driverNameOrTeam) {
        Formula1Driver d = driversByName.get(driverNameOrTeam);
        if (d == null) d = driversByTeam.get(driverNameOrTeam);
        if (d == null) return false;
        driversByName.remove(d.getName());
        driversByTeam.remove(d.getTeam());
        return true;
    }

    public boolean changeDriverForTeam(String team, String newDriverName, String newDriverLocation) {
        if (!driversByTeam.containsKey(team)) return false;
        Formula1Driver newDriver = new Formula1Driver(newDriverName, newDriverLocation, team);
        driversByName.remove(driversByTeam.get(team).getName());
        driversByTeam.put(team, newDriver);
        driversByName.put(newDriverName, newDriver);
        return true;
    }

    public Formula1Driver getDriver(String driverName) {
        return driversByName.get(driverName);
    }

    public List<Formula1Driver> getAllDrivers() {
        return new ArrayList<>(driversByName.values());
    }

    // ---------------- Race Management ----------------
    public void addRace(LocalDate date, List<String> finishingOrder) {
        LinkedHashMap<String,Integer> results = new LinkedHashMap<>();
        for (int i=0; i<finishingOrder.size(); i++) {
            String name = finishingOrder.get(i);
            results.put(name, i+1);
            Formula1Driver d = driversByName.get(name);
            if (d != null) d.recordFinish(i+1);
        }
        races.add(new Race(date, results));
    }

    public List<Race> getAllRaces() { return races; }

    // ---------------- Display ----------------
    public void displayDriverStats(String driverName) {
        Formula1Driver d = driversByName.get(driverName);
        if (d != null) System.out.println(d);
        else System.out.println("Driver not found.");
    }

    public void displayChampionshipTable() {
        ArrayList<Formula1Driver> list = new ArrayList<>(driversByName.values());
        Collections.sort(list, new Comparator<Formula1Driver>() {
            public int compare(Formula1Driver a, Formula1Driver b) {
                if (b.getPoints() != a.getPoints())
                    return b.getPoints() - a.getPoints();
                return b.getFirstPlaces() - a.getFirstPlaces();
            }
        });
        for (Formula1Driver d : list) System.out.println(d);
    }

    // ---------------- Persistence ----------------
    public boolean saveToFile(String filePath) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath));
            oos.writeObject(this);
            oos.close();
            return true;
        } catch(Exception e) { return false; }
    }

    public boolean loadFromFile(String filePath) {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath));
            Formula1ChampionshipManager loaded = (Formula1ChampionshipManager) ois.readObject();
            this.driversByName = loaded.driversByName;
            this.driversByTeam = loaded.driversByTeam;
            this.races = loaded.races;
            ois.close();
            return true;
        } catch(Exception e) { return false; }
    }

    // ---------------- Random Race Generation ----------------
    public Race generateRandomRace(LocalDate date) {
        List<String> driverNames = new ArrayList<>();
        for (Formula1Driver d : getAllDrivers()) {
            driverNames.add(d.getName());
        }
        Collections.shuffle(driverNames, new Random());

        addRace(date, driverNames);
        return races.get(races.size() - 1);
    }

    public Race generateProbabilisticRace(LocalDate date) {
        List<Formula1Driver> all = getAllDrivers();
        if (all.isEmpty()) throw new IllegalStateException("No drivers available");

        Random rnd = new Random();
        List<Formula1Driver> grid = new ArrayList<>(all);
        Collections.shuffle(grid, rnd);

        double[] probs = new double[grid.size()];
        if (grid.size() >= 1) probs[0] = 0.40;
        if (grid.size() >= 2) probs[1] = 0.30;
        if (grid.size() >= 3) probs[2] = 0.10;
        if (grid.size() >= 4) probs[3] = 0.10;
        for (int i = 4; i <= 8 && i < grid.size(); i++) probs[i] = 0.02;

        double r = rnd.nextDouble();
        double cumulative = 0.0;
        int winnerIndex = 0;
        for (int i = 0; i < grid.size(); i++) {
            cumulative += probs[i];
            if (r <= cumulative) {
                winnerIndex = i;
                break;
            }
        }

        Formula1Driver winner = grid.get(winnerIndex);

        List<String> finishingOrder = new ArrayList<>();
        finishingOrder.add(winner.getName());
        for (Formula1Driver d : grid) {
            if (!d.equals(winner)) finishingOrder.add(d.getName());
        }

        addRace(date, finishingOrder);
        return races.get(races.size() - 1);
    }
}
