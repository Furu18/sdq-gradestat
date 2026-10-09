import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Stats {
    private final List<Integer> scores;

    public Stats(List<Integer> scores) {
        this.scores = scores;
    }

    public int count() {
        return scores.size();
    }

    public double average() {
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return (double) sum / scores.size();
    }

    public int max() {
        int max = Integer.MIN_VALUE;
        for (int s : scores) {
            max = Math.max(max, s);
        }
        return max;
    }

    public int min() {
        int min = Integer.MAX_VALUE;
        for (int s : scores) {
            min = Math.min(min, s);
        }
        return min;
    }

    public double median() {
        List<Integer> sorted = new ArrayList<>(scores);
        Collections.sort(sorted);
        int n = sorted.size();
        if (n % 2 == 0) {
            return (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
        }
        return sorted.get(n / 2);
    }
}
