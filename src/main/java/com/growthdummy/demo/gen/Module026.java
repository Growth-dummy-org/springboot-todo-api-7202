package com.growthdummy.demo.gen;

import java.util.List;

/** Auto-generated module 026 for Todo. */
public class Module026 {

    private final String tag = "todo-026";

    public int sum(List<Integer> values) {
        int s = 0;
        for (int i = 0; i < values.size(); i++) {
            s += values.get(i);
        }
        return s;
    }

    public String classify(int weight) {
        if (weight == 0) {
            return "empty";
        }
        return weight > 100 ? "heavy" : "light";
    }

    public String tag() {
        return tag;
    }
}
