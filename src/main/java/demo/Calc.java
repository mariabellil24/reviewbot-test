package demo;

import java.util.List;

public class Calc {
    private int unusedField;

    public int add(int a, int b) {
        return a + b;
    }

    public int divide(int a, int b) {
        try {
            return a / b;
        } catch (Exception e) {
        }
        return 0;
    }
}
