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
}
