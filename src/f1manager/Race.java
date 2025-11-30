package f1manager;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class Race {
    private LocalDate date;
    private LinkedHashMap<String,Integer> results;

    public Race(LocalDate date, LinkedHashMap<String,Integer> results) {
        this.date = date;
        this.results = results;
    }

    public LocalDate getDate() { return date; }
    public Map<String,Integer> getResults() { return results; }

    public String describe() {
        StringBuilder sb = new StringBuilder("Race on " + date + "\n");
        for (Map.Entry<String,Integer> e : results.entrySet()) {
            sb.append(e.getKey() + " finished at position " + e.getValue() + "\n");
        }
        return sb.toString();
    }
}
