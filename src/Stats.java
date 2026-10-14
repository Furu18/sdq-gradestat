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
        return range()[1];
    }

    public int min() {
        return range()[0];
    }

    private int[] range() {
        int min = 0, max = 0;
        for (int s : scores) {
            min = Math.min(min, s);
            max = Math.max(max, s);
        }
        return new int[] {min, max};
    }

    public double stddev() {
        double avg = average();
        double sum = 0;
        for (int s : scores) {
            sum += (s - avg) * (s - avg);
        }
        return Math.sqrt(sum / scores.size());
    }
}
