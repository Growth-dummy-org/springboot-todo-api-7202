package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Todo> items = new ArrayList<>();
    private long seq = 0;

    public List<Todo> findAll() {
        return items;
    }

    public Todo create(String name) {
        Todo item = new Todo(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Todo item) {
        System.out.println("created todo " + item.getId());
    }
}
