package demo;

import java.util.List;

public class Stats {
    public int average(int total, int count) {
        return total / count;
    }

    public int parse(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
        }
        return 0;
    }
}
