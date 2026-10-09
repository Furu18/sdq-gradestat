import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GradeStat {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        in.readLine(); // skip the header line
        List<Integer> scores = new ArrayList<>();
        String line;
        while ((line = in.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split(",");
            scores.add(Integer.parseInt(fields[1].trim()));
        }
        Stats stats = new Stats(scores);
        System.out.println("count: " + stats.count());
        System.out.printf(Locale.ROOT, "average: %.1f%n", stats.average());
        System.out.println("max: " + stats.max());
        System.out.println("min: " + stats.min());
        System.out.printf(Locale.ROOT, "median: %.1f%n", stats.median());
    }
}
