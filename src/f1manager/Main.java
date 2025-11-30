package f1manager;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

import javax.swing.SwingUtilities;

public class Main {
    private static final String SAVE_PATH = "championship.dat";

    public static void main(String[] args) {
        Formula1ChampionshipManager manager = new Formula1ChampionshipManager();
        manager.loadFromFile(SAVE_PATH);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Driver name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Driver location: ");
                    String loc = sc.nextLine().trim();
                    System.out.print("Team (unique): ");
                    String team = sc.nextLine().trim();
                    try {
                        manager.addDriver(name, loc, team);
                        System.out.println("Driver added.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2":
                    System.out.print("Enter driver name or team to delete: ");
                    String key = sc.nextLine().trim();
                    boolean removed = manager.removeDriver(key);
                    System.out.println(removed ? "Removed." : "Not found.");
                    break;

                case "3":
                    System.out.print("Team to change driver for: ");
                    String changeTeam = sc.nextLine().trim();
                    System.out.print("New driver name: ");
                    String newName = sc.nextLine().trim();
                    System.out.print("New driver location: ");
                    String newLoc = sc.nextLine().trim();
                    boolean changed = manager.changeDriverForTeam(changeTeam, newName, newLoc);
                    System.out.println(changed ? "Driver changed." : "Failed.");
                    break;

                case "4":
                    System.out.print("Driver name to display stats: ");
                    String dn = sc.nextLine().trim();
                    manager.displayDriverStats(dn);
                    break;

                case "5":
                    manager.displayChampionshipTable();
                    break;

                case "6":
                    System.out.print("Race date (YYYY-MM-DD): ");
                    String dateStr = sc.nextLine().trim();
                    LocalDate date;
                    try {
                        date = LocalDate.parse(dateStr);
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format.");
                        break;
                    }

                    System.out.println("Enter finishing order as comma-separated driver names:");
                    //System.out.println("Example: Hamilton, Verstappen, Leclerc");
                    String order = sc.nextLine().trim();
                    if (order.isEmpty()) {
                        System.out.println("No order entered.");
                        break;
                    }
                    List<String> finishingOrder = Arrays.stream(order.split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .collect(Collectors.toList());
                    try {
                        manager.addRace(date, finishingOrder);
                        System.out.println("Race added.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "7":
                    boolean saved = manager.saveToFile(SAVE_PATH);
                    System.out.println(saved ? "Saved." : "Save failed.");
                    break;

                case "8":
                    boolean loaded = manager.loadFromFile(SAVE_PATH);
                    System.out.println(loaded ? "Loaded." : "Load failed.");
                    break;

                case "9":
                    SwingUtilities.invokeLater(() -> {
                        ChampionshipGUI gui = new ChampionshipGUI(manager);
                        gui.setVisible(true);
                    });
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.print("Save before exit? (y/n): ");
        String ans = sc.nextLine().trim();
        if (ans.equalsIgnoreCase("y")) {
            boolean saved = manager.saveToFile(SAVE_PATH);
            System.out.println(saved ? "Saved." : "Save failed.");
        }

       // System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println("\n--- Formula 1 Championship Manager ---");
        System.out.println("1. Create a new driver");
        System.out.println("2. Delete a driver/team");
        System.out.println("3. Change the driver for a team");
        System.out.println("4. Display statistics for a driver");
        System.out.println("5. Display the Driver Table");
        System.out.println("6. Add a completed race (date + positions)");
        System.out.println("7. Save to file");
        System.out.println("8. Load from file");
        System.out.println("9. Start Swing GUI");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }
}
