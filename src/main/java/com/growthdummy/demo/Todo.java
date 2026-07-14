package com.growthdummy.demo;

public class Todo {
    private Long id;
    private String name;
    private String category;

    public Todo() {
    }

    public Todo(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
