package f1manager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChampionshipGUI extends JFrame {
    private Formula1ChampionshipManager manager;
    private DefaultTableModel model;
    private JTable table;
    private JTextArea raceArea;

    public ChampionshipGUI(Formula1ChampionshipManager manager) {
        this.manager = manager;
        setTitle("F1 Championship");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Table setup
        model = new DefaultTableModel(new Object[]{"Driver","Team","Points","Races","1st","2nd","3rd"},0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JButton refreshBtn = new JButton("Refresh Table");
        JButton randomRaceBtn = new JButton("Random Race");
        JButton probabilisticRaceBtn = new JButton("Probabilistic Race");
        JPanel panel = new JPanel();
        panel.add(refreshBtn);
        panel.add(randomRaceBtn);
        panel.add(probabilisticRaceBtn);
        add(panel, BorderLayout.NORTH);

        // Race area
        raceArea = new JTextArea(10,60);
        raceArea.setEditable(false);
        add(new JScrollPane(raceArea), BorderLayout.SOUTH);

        // Actions
        refreshBtn.addActionListener(e -> refreshTable());
        randomRaceBtn.addActionListener(e -> {
            if (manager.getAllDrivers().isEmpty()) {
                JOptionPane.showMessageDialog(this,"No drivers available.");
                return;
            }
            Race race = manager.generateRandomRace(LocalDate.now());
            refreshTable();
            raceArea.setText(race.describe());
        });
        probabilisticRaceBtn.addActionListener(e -> {
            if (manager.getAllDrivers().isEmpty()) {
                JOptionPane.showMessageDialog(this,"No drivers available.");
                return;
            }
            Race race = manager.generateProbabilisticRace(LocalDate.now());
            refreshTable();
            raceArea.setText(race.describe());
        });

        // Initial table
        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Formula1Driver> drivers = new ArrayList<>(manager.getAllDrivers());
        Collections.sort(drivers, (a,b) -> b.getPoints() - a.getPoints());
        for (Formula1Driver d : drivers) {
            model.addRow(new Object[]{
                    d.getName(), d.getTeam(), d.getPoints(),
                    d.getRacesParticipated(), d.getFirstPlaces(),
                    d.getSecondPlaces(), d.getThirdPlaces()
            });
        }
    }
}
